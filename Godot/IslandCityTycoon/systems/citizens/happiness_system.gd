extends Node
class_name HappinessSystem
## HappinessSystem — Calculates happiness for all buildings in batches.

const BATCH_SIZE: int = 10
const RECALC_INTERVAL: float = 30.0

var _road_network: RoadNetwork
var _timer: Timer
var _building_ids_queue: Array = []
var _batch_timer: Timer

func setup(road_net: RoadNetwork) -> void:
	_road_network = road_net
	_timer = Timer.new()
	_timer.wait_time = RECALC_INTERVAL
	_timer.timeout.connect(_start_recalculation)
	_timer.autostart = true
	add_child(_timer)
	_batch_timer = Timer.new()
	_batch_timer.wait_time = 0.1  # Process batches across frames
	_batch_timer.timeout.connect(_process_batch)
	add_child(_batch_timer)

func _start_recalculation() -> void:
	if GameState.is_paused:
		return
	_building_ids_queue = GameState.buildings.keys().duplicate()
	_batch_timer.start()

func _process_batch() -> void:
	if _building_ids_queue.is_empty():
		_batch_timer.stop()
		# Update occupancy after happiness recalc
		_update_occupancy()
		GameState.recalculate_population()
		return
	var count = 0
	while count < BATCH_SIZE and not _building_ids_queue.is_empty():
		var bid = _building_ids_queue.pop_front()
		_calculate_happiness(bid)
		count += 1

func _calculate_happiness(building_id: String) -> void:
	if not GameState.buildings.has(building_id):
		return
	var info = GameState.buildings[building_id]
	var btype = info.get("type", "")
	var pos = info.get("grid_pos", Vector2i.ZERO)
	if pos is Dictionary:
		pos = Vector2i(int(pos.get("x", 0)), int(pos.get("y", 0)))
	var happiness: float = 0.0
	# Road access bonus
	var has_road = _road_network.has_road_access(pos) if _road_network else false
	info["has_road_access"] = has_road
	if has_road:
		happiness += 0.3
	# Park within 3 tiles
	if _has_building_within(pos, "park", 3) or _has_building_within(pos, "tree", 3):
		happiness += 0.2
	# Shop within 5 tiles
	if _has_building_within(pos, "shop", 5):
		happiness += 0.15
	# Hospital within 8 tiles
	if _has_building_within(pos, "hospital", 8):
		happiness += 0.1
	# School within 8 tiles
	if _has_building_within(pos, "school", 8):
		happiness += 0.1
	# No empty lots next door
	if not _has_empty_neighbor(pos):
		happiness += 0.05
	# Overcrowding penalty
	if _is_overcrowded(pos):
		happiness -= 0.2
	# Event modifiers
	happiness += EventManager.get_happiness_modifier()
	happiness = clampf(happiness, 0.0, 1.0)
	info["happiness"] = happiness

func _has_building_within(center: Vector2i, building_type: String, radius: int) -> bool:
	for dx in range(-radius, radius + 1):
		for dy in range(-radius, radius + 1):
			if abs(dx) + abs(dy) > radius:
				continue
			if dx == 0 and dy == 0:
				continue
			var p = center + Vector2i(dx, dy)
			var bid = GameState.get_building_at(p)
			if bid != "":
				var info = GameState.get_building_info(bid)
				if info.get("type", "") == building_type:
					return true
	return false

func _has_empty_neighbor(pos: Vector2i) -> bool:
	var dirs = [Vector2i(1, 0), Vector2i(-1, 0), Vector2i(0, 1), Vector2i(0, -1)]
	for d in dirs:
		var p = pos + d
		if GameState.is_valid_grid_pos(p):
			var state = GameState.get_tile_state(p)
			if state == GameState.TileState.OWNED:
				return true
	return false

func _is_overcrowded(pos: Vector2i) -> bool:
	var total_occ: float = 0.0
	var count: int = 0
	for dx in range(-3, 4):
		for dy in range(-3, 4):
			var p = pos + Vector2i(dx, dy)
			var bid = GameState.get_building_at(p)
			if bid != "":
				var info = GameState.get_building_info(bid)
				if BuildingRegistry.get_capacity(info.get("type", "")) > 0:
					total_occ += info.get("occupancy", 0.0)
					count += 1
	if count > 0 and total_occ / count > 0.9:
		return true
	return false

func _update_occupancy() -> void:
	for bid in GameState.buildings:
		var info = GameState.buildings[bid]
		var btype = info.get("type", "")
		var capacity = BuildingRegistry.get_capacity(btype)
		if capacity <= 0:
			continue
		var happiness = info.get("happiness", 0.5)
		var current_occ = info.get("occupancy", 0.0)
		var has_road = info.get("has_road_access", false)
		if happiness > 0.5 and has_road:
			# Citizens move in
			current_occ = minf(current_occ + 0.1, 1.0)
		elif happiness < 0.3:
			# Citizens leave
			current_occ = maxf(current_occ - 0.15, 0.0)
		info["occupancy"] = current_occ
