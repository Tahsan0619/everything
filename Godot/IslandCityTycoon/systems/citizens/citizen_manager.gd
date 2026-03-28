extends Node2D
class_name CitizenManager
## CitizenManager — Spawns and manages walking citizen sprites on roads.

const MAX_ACTIVE_CITIZENS: int = 20
const CITIZEN_SPEED: float = 40.0
const SPAWN_INTERVAL: float = 3.0

var _citizens_pool: Array[Node2D] = []
var _active_citizens: Array[Dictionary] = []
var _road_network: RoadNetwork
var _spawn_timer: float = 0.0
var _citizens_enabled: bool = true

# Simple citizen colors for 4-directional placeholder sprites
const CITIZEN_COLORS: Array[Color] = [
	Color(0.9, 0.3, 0.3), Color(0.3, 0.3, 0.9),
	Color(0.3, 0.8, 0.3), Color(0.9, 0.8, 0.2),
	Color(0.8, 0.4, 0.8), Color(0.4, 0.8, 0.8),
]

func setup(road_net: RoadNetwork) -> void:
	_road_network = road_net
	_init_pool()

func _init_pool() -> void:
	for i in range(MAX_ACTIVE_CITIZENS):
		var citizen = _create_citizen_sprite()
		citizen.visible = false
		add_child(citizen)
		_citizens_pool.append(citizen)

func _create_citizen_sprite() -> Node2D:
	var node = Node2D.new()
	# Create a small colored rectangle as placeholder citizen
	var sprite = Sprite2D.new()
	var img = Image.create(8, 14, false, Image.FORMAT_RGBA8)
	var color = CITIZEN_COLORS[randi() % CITIZEN_COLORS.size()]
	# Head
	for x in range(2, 6):
		for y in range(0, 4):
			img.set_pixel(x, y, color.lightened(0.3))
	# Body
	for x in range(1, 7):
		for y in range(4, 10):
			img.set_pixel(x, y, color)
	# Legs
	for x in range(2, 4):
		for y in range(10, 14):
			img.set_pixel(x, y, color.darkened(0.3))
	for x in range(4, 6):
		for y in range(10, 14):
			img.set_pixel(x, y, color.darkened(0.3))
	sprite.texture = ImageTexture.create_from_image(img)
	sprite.scale = Vector2(2, 2)
	node.add_child(sprite)
	return node

func set_citizens_enabled(enabled: bool) -> void:
	_citizens_enabled = enabled
	if not enabled:
		_despawn_all()

func _despawn_all() -> void:
	for data in _active_citizens:
		data["node"].visible = false
	_active_citizens.clear()

func _process(delta: float) -> void:
	if GameState.is_paused or not _citizens_enabled:
		return
	var speed_delta = delta * GameState.game_speed
	_spawn_timer += speed_delta
	if _spawn_timer >= SPAWN_INTERVAL and _active_citizens.size() < MAX_ACTIVE_CITIZENS:
		_spawn_timer = 0.0
		_try_spawn_citizen()
	# Move active citizens
	var to_remove: Array[int] = []
	for i in range(_active_citizens.size()):
		var data = _active_citizens[i]
		var citizen_node = data["node"] as Node2D
		var path = data["path"] as Array[Vector2i]
		var path_idx = data["path_idx"] as int
		if path_idx >= path.size():
			citizen_node.visible = false
			to_remove.append(i)
			continue
		var target_iso = GameState.grid_to_iso(path[path_idx])
		var target_world = target_iso + Vector2(0, -10)  # Offset citizen above tile
		var dir = (target_world - citizen_node.position)
		if dir.length() < 3.0:
			data["path_idx"] = path_idx + 1
		else:
			citizen_node.position += dir.normalized() * CITIZEN_SPEED * speed_delta
			citizen_node.z_index = int(citizen_node.position.y / 10) + 500
	to_remove.reverse()
	for idx in to_remove:
		_active_citizens.remove_at(idx)

func _try_spawn_citizen() -> void:
	if not _road_network or _road_network.get_road_count() < 2:
		return
	var start = _road_network.get_random_road_pos()
	var finish = _road_network.get_random_road_pos()
	if start == finish or start == Vector2i(-1, -1) or finish == Vector2i(-1, -1):
		return
	var path = _road_network.find_path(start, finish)
	if path.size() < 2:
		return
	# Get an available citizen from pool
	var citizen_node: Node2D = null
	for c in _citizens_pool:
		if not c.visible:
			citizen_node = c
			break
	if citizen_node == null:
		return
	citizen_node.position = GameState.grid_to_iso(start) + Vector2(0, -10)
	citizen_node.visible = true
	_active_citizens.append({
		"node": citizen_node,
		"path": path,
		"path_idx": 0,
	})
