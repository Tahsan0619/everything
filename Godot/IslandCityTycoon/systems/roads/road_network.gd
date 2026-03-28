extends Node
class_name RoadNetwork
## RoadNetwork — Manages road connectivity, auto-tiling, and A* pathfinding.

var astar: AStar2D = AStar2D.new()
var _road_tiles: Dictionary = {}  # Vector2i -> road_type
var _next_astar_id: int = 0
var _pos_to_astar_id: Dictionary = {}  # Vector2i -> int

func _ready() -> void:
	GameState.building_placed.connect(_on_building_placed)
	GameState.building_removed.connect(_on_building_removed)

func _on_building_placed(grid_pos: Vector2i, building_type: String) -> void:
	if BuildingRegistry.is_road(building_type):
		add_road(grid_pos)

func _on_building_removed(grid_pos: Vector2i) -> void:
	remove_road(grid_pos)

func add_road(pos: Vector2i) -> void:
	if _road_tiles.has(pos):
		return
	_road_tiles[pos] = "road"
	# Add to A*
	var aid = _next_astar_id
	_next_astar_id += 1
	astar.add_point(aid, Vector2(pos.x, pos.y))
	_pos_to_astar_id[pos] = aid
	# Connect to neighboring roads
	_connect_neighbors(pos)
	# Update auto-tiling for this road and neighbors
	_update_road_visuals(pos)
	for n in _get_adjacent(pos):
		if _road_tiles.has(n):
			_update_road_visuals(n)

func remove_road(pos: Vector2i) -> void:
	if not _road_tiles.has(pos):
		return
	_road_tiles.erase(pos)
	if _pos_to_astar_id.has(pos):
		var aid = _pos_to_astar_id[pos]
		astar.remove_point(aid)
		_pos_to_astar_id.erase(pos)
	# Update neighbors
	for n in _get_adjacent(pos):
		if _road_tiles.has(n):
			_update_road_visuals(n)

func _connect_neighbors(pos: Vector2i) -> void:
	if not _pos_to_astar_id.has(pos):
		return
	var aid = _pos_to_astar_id[pos]
	for n in _get_adjacent(pos):
		if _pos_to_astar_id.has(n):
			var nid = _pos_to_astar_id[n]
			if not astar.are_points_connected(aid, nid):
				astar.connect_points(aid, nid)

func _get_adjacent(pos: Vector2i) -> Array[Vector2i]:
	return [
		pos + Vector2i(1, 0),
		pos + Vector2i(-1, 0),
		pos + Vector2i(0, 1),
		pos + Vector2i(0, -1),
	]

func _update_road_visuals(pos: Vector2i) -> void:
	# Count neighbors to determine auto-tile
	var neighbors: int = 0
	var n = _get_adjacent(pos)
	var has_n: Array[bool] = [false, false, false, false]  # E, W, S, N
	for i in range(4):
		if _road_tiles.has(n[i]):
			has_n[i] = true
			neighbors += 1
	# Determine road type based on neighbor count
	var auto_type: String = "road_straight"
	if neighbors == 0:
		auto_type = "road_deadend"
	elif neighbors == 1:
		auto_type = "road_deadend"
	elif neighbors == 2:
		# Check if opposite (straight) or perpendicular (curve)
		if (has_n[0] and has_n[1]) or (has_n[2] and has_n[3]):
			auto_type = "road_straight"
		else:
			auto_type = "road_curve"
	elif neighbors == 3:
		auto_type = "road_tjunction"
	elif neighbors == 4:
		auto_type = "road_intersection"
	# Update the building info to use the correct road type visual
	var bid = GameState.get_building_at(pos)
	if bid != "" and GameState.buildings.has(bid):
		GameState.buildings[bid]["auto_road_type"] = auto_type

func has_road_access(building_pos: Vector2i, max_distance: int = 2) -> bool:
	for dx in range(-max_distance, max_distance + 1):
		for dy in range(-max_distance, max_distance + 1):
			if abs(dx) + abs(dy) > max_distance:
				continue
			var p = building_pos + Vector2i(dx, dy)
			if _road_tiles.has(p):
				return true
	return false

func find_path(from_pos: Vector2i, to_pos: Vector2i) -> Array[Vector2i]:
	if not _pos_to_astar_id.has(from_pos) or not _pos_to_astar_id.has(to_pos):
		return []
	var from_id = _pos_to_astar_id[from_pos]
	var to_id = _pos_to_astar_id[to_pos]
	var path = astar.get_point_path(from_id, to_id)
	var result: Array[Vector2i] = []
	for p in path:
		result.append(Vector2i(int(p.x), int(p.y)))
	return result

func get_random_road_pos() -> Vector2i:
	var roads = _road_tiles.keys()
	if roads.is_empty():
		return Vector2i(-1, -1)
	return roads[randi() % roads.size()]

func get_road_count() -> int:
	return _road_tiles.size()

func is_road_at(pos: Vector2i) -> bool:
	return _road_tiles.has(pos)

func rebuild_network() -> void:
	# Clear everything
	astar.clear()
	_road_tiles.clear()
	_pos_to_astar_id.clear()
	_next_astar_id = 0
	# Rebuild from game state
	for bid in GameState.buildings:
		var info = GameState.buildings[bid]
		if BuildingRegistry.is_road(info.get("type", "")):
			var gp = info.get("grid_pos", Vector2i.ZERO)
			if gp is Dictionary:
				gp = Vector2i(int(gp.get("x", 0)), int(gp.get("y", 0)))
			add_road(gp)
