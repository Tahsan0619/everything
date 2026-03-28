extends Node2D
class_name BuildingPlacer
## BuildingPlacer — Handles building placement, demolition, and ghost preview.

signal building_placed_visual(grid_pos: Vector2i, building_type: String)
signal building_removed_visual(grid_pos: Vector2i)

var buildings_layer: Node2D
var _tile_highlight: TileHighlight
var _building_nodes: Dictionary = {}  # building_id -> Node2D

func setup(b_layer: Node2D, highlight: TileHighlight) -> void:
	buildings_layer = b_layer
	_tile_highlight = highlight
	GameState.building_placed.connect(_on_building_placed_state)

func _on_building_placed_state(_pos: Vector2i, _type: String) -> void:
	pass  # Visual is created in place_building

func can_place_building(building_type: String, grid_pos: Vector2i) -> bool:
	if not GameState.is_valid_grid_pos(grid_pos):
		return false
	var state = GameState.get_tile_state(grid_pos)
	if state != GameState.TileState.OWNED:
		return false
	if GameState.get_building_at(grid_pos) != "":
		return false
	# Check 2x2 buildings
	var bsize = BuildingRegistry.get_size(building_type)
	if bsize.x > 1 or bsize.y > 1:
		for dx in range(bsize.x):
			for dy in range(bsize.y):
				var p = grid_pos + Vector2i(dx, dy)
				if not GameState.is_valid_grid_pos(p):
					return false
				if GameState.get_tile_state(p) != GameState.TileState.OWNED:
					return false
				if GameState.get_building_at(p) != "":
					return false
	return true

func place_building(building_type: String, grid_pos: Vector2i) -> bool:
	if not can_place_building(building_type, grid_pos):
		return false
	var cost = GameEconomy.get_cost(building_type)
	if GameState.money < cost:
		return false
	GameState.money -= cost
	# Set zone
	var cat = BuildingRegistry.get_category(building_type)
	var zone: int
	match cat:
		BuildingRegistry.Category.RESIDENTIAL:
			zone = GameState.ZoneType.RESIDENTIAL
		BuildingRegistry.Category.COMMERCIAL:
			zone = GameState.ZoneType.COMMERCIAL
		BuildingRegistry.Category.ROAD:
			zone = GameState.ZoneType.ROAD
		_:
			zone = GameState.ZoneType.DECORATION
	GameState.set_tile_zone(grid_pos, zone)
	# Register building in state
	var bid = GameState.register_building(grid_pos, building_type)
	# Set initial economic values
	var info = GameState.buildings[bid]
	info["income_per_tick"] = GameEconomy.get_income_display(building_type)
	info["maintenance_per_tick"] = GameEconomy.get_maintenance(building_type)
	info["construction_progress"] = 0.0
	# Create visual
	_create_building_visual(bid, building_type, grid_pos)
	AudioManager.play_build()
	GameState.recalculate_economy()
	building_placed_visual.emit(grid_pos, building_type)
	return true

func _create_building_visual(building_id: String, building_type: String, grid_pos: Vector2i) -> void:
	var sprite = Sprite2D.new()
	var tex = BuildingRegistry.get_building_texture(building_type)
	sprite.texture = tex
	sprite.centered = true
	sprite.offset.y = (tex.get_height() / 2.0) - (GameState.TILE_HEIGHT / 2.0)
	sprite.position = GameState.grid_to_iso(grid_pos)
	sprite.z_index = grid_pos.x + grid_pos.y + 1
	# Construction animation - start transparent
	sprite.modulate = Color(1, 1, 1, 0)
	buildings_layer.add_child(sprite)
	# Store reference
	_building_nodes[building_id] = sprite
	if GameState.buildings.has(building_id):
		GameState.buildings[building_id]["node"] = sprite
	# Animate construction
	var tween = sprite.create_tween()
	tween.tween_property(sprite, "modulate", Color(1, 1, 1, 1), 3.0)
	tween.tween_callback(func():
		if GameState.buildings.has(building_id):
			GameState.buildings[building_id]["construction_progress"] = 1.0
	)

func demolish_building(grid_pos: Vector2i) -> bool:
	var bid = GameState.get_building_at(grid_pos)
	if bid == "":
		return false
	var info = GameState.get_building_info(bid)
	if info.is_empty():
		return false
	# Check if this road is the only connection to a building
	if BuildingRegistry.is_road(info.get("type", "")):
		if _is_critical_road(grid_pos):
			return false
	# Refund
	var refund = GameEconomy.get_refund(info.get("type", ""))
	GameState.money += refund
	# Remove visual
	if _building_nodes.has(bid):
		var node = _building_nodes[bid]
		if is_instance_valid(node):
			node.queue_free()
		_building_nodes.erase(bid)
	# Remove from state
	GameState.remove_building(grid_pos)
	AudioManager.play_bulldoze()
	GameState.recalculate_economy()
	building_removed_visual.emit(grid_pos)
	return true

func _is_critical_road(road_pos: Vector2i) -> bool:
	# Check if removing this road disconnects any building from the road network
	var neighbors = [
		road_pos + Vector2i(1, 0),
		road_pos + Vector2i(-1, 0),
		road_pos + Vector2i(0, 1),
		road_pos + Vector2i(0, -1),
	]
	for n in neighbors:
		var nbid = GameState.get_building_at(n)
		if nbid != "":
			var ninfo = GameState.get_building_info(nbid)
			if not BuildingRegistry.is_road(ninfo.get("type", "")):
				# This neighbor is a building - check if it has other road access
				if not _has_other_road_access(n, road_pos):
					return true
	return false

func _has_other_road_access(building_pos: Vector2i, exclude_road: Vector2i) -> bool:
	var check_dirs = [
		Vector2i(1, 0), Vector2i(-1, 0),
		Vector2i(0, 1), Vector2i(0, -1),
		Vector2i(1, 1), Vector2i(-1, -1),
		Vector2i(1, -1), Vector2i(-1, 1),
	]
	for d in check_dirs:
		var p = building_pos + d
		if p == exclude_road:
			continue
		if GameState.is_valid_grid_pos(p):
			var bid = GameState.get_building_at(p)
			if bid != "":
				var info = GameState.get_building_info(bid)
				if BuildingRegistry.is_road(info.get("type", "")):
					return true
	return false

func update_building_visual(building_id: String) -> void:
	if not GameState.buildings.has(building_id):
		return
	var info = GameState.buildings[building_id]
	if _building_nodes.has(building_id):
		var sprite = _building_nodes[building_id] as Sprite2D
		if is_instance_valid(sprite):
			var level = info.get("level", 1)
			sprite.texture = BuildingRegistry.get_building_texture(info["type"], level)
			sprite.offset.y = (sprite.texture.get_height() / 2.0) - (GameState.TILE_HEIGHT / 2.0)
			# Fire indicator
			if info.get("is_on_fire", false):
				sprite.modulate = Color(1.0, 0.6, 0.4, 1.0)
			else:
				sprite.modulate = Color(1, 1, 1, 1)

func rebuild_all_visuals() -> void:
	# Clear existing visuals
	for bid in _building_nodes:
		var node = _building_nodes[bid]
		if is_instance_valid(node):
			node.queue_free()
	_building_nodes.clear()
	# Rebuild from state
	for bid in GameState.buildings:
		var info = GameState.buildings[bid]
		var gp = info.get("grid_pos", Vector2i.ZERO)
		if gp is Dictionary:
			gp = Vector2i(int(gp.get("x", 0)), int(gp.get("y", 0)))
		var sprite = Sprite2D.new()
		sprite.texture = BuildingRegistry.get_building_texture(info["type"], info.get("level", 1))
		sprite.centered = true
		sprite.offset.y = (sprite.texture.get_height() / 2.0) - (GameState.TILE_HEIGHT / 2.0)
		sprite.position = GameState.grid_to_iso(gp)
		sprite.z_index = gp.x + gp.y + 1
		if info.get("is_on_fire", false):
			sprite.modulate = Color(1.0, 0.6, 0.4, 1.0)
		buildings_layer.add_child(sprite)
		_building_nodes[bid] = sprite
		info["node"] = sprite

func get_building_sprite(building_id: String) -> Sprite2D:
	if _building_nodes.has(building_id):
		return _building_nodes[building_id] as Sprite2D
	return null
