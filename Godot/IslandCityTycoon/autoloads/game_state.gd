extends Node
## GameState — Central game state singleton.
## Holds all shared game data: grid, tile states, building list, population, etc.

signal money_changed(new_amount: float)
signal population_changed(new_pop: int)
signal happiness_changed(new_avg: float)
signal game_speed_changed(new_speed: float)
signal tile_state_changed(grid_pos: Vector2i, new_state: int)
signal building_placed(grid_pos: Vector2i, building_type: String)
signal building_removed(grid_pos: Vector2i)
signal land_purchased(grid_pos: Vector2i)
signal game_paused(is_paused: bool)
signal mode_changed(new_mode: int)

# --- Constants ---
const GRID_WIDTH: int = 32
const GRID_HEIGHT: int = 32
const GRID_SIZE: int = 32  # Alias for square grid
const TILE_WIDTH: int = 132
const TILE_HEIGHT: int = 66
const START_OWNED_RADIUS: int = 2  # 5x5 center area
const CENTER: Vector2i = Vector2i(GRID_WIDTH / 2, GRID_HEIGHT / 2)

# --- Tile states ---
enum TileState { EMPTY = 0, LOCKED = 1, OWNED = 2, BUILT = 3, WATER = 4 }
enum ZoneType { NONE = 0, RESIDENTIAL = 1, COMMERCIAL = 2, ROAD = 3, DECORATION = 4 }

# --- Grid data ---
var tile_states: Array = []  # 2D: tile_states[x][y] = TileState
var tile_zones: Array = []   # 2D: tile_zones[x][y] = ZoneType
var tile_buildings: Array = []  # 2D: tile_buildings[x][y] = building_id or ""

# --- Building tracking ---
var buildings: Dictionary = {}  # building_id -> BuildingInfo dict
var next_building_id: int = 1

# --- Economy ---
var money: float = 10000.0:
	set(val):
		money = max(0.0, val)
		money_changed.emit(money)

# --- Population ---
var total_population: int = 0:
	set(val):
		total_population = val
		population_changed.emit(total_population)

var average_happiness: float = 0.5:
	set(val):
		average_happiness = clampf(val, 0.0, 1.0)
		happiness_changed.emit(average_happiness)

# Convenience aliases
var population: int:
	get: return total_population
	set(val): total_population = val

var happiness: float:
	get: return average_happiness
	set(val): average_happiness = val

# --- Time ---
var game_speed: float = 1.0:
	set(val):
		game_speed = val
		game_speed_changed.emit(game_speed)

var is_paused: bool = false:
	set(val):
		is_paused = val
		game_paused.emit(is_paused)

var game_day: int = 1
var game_time: float = 0.35  # 0.0 to 1.0 representing time of day (start mid-morning)

# --- Progression ---
var unlocked_buildings: Array[String] = ["small_house", "road_straight", "road_curve", "road_intersection", "tree", "lamp"]
var income_per_minute: float = 0.0
var expenses_per_minute: float = 0.0

# --- Mode ---
enum GameMode { NORMAL, BUILD, BULLDOZE, BUY_LAND }
var current_mode: GameMode = GameMode.NORMAL:
	set(val):
		current_mode = val
		mode_changed.emit(val)
var selected_building_type: String = ""

func _ready() -> void:
	_init_grid()

func _init_grid() -> void:
	tile_states.resize(GRID_WIDTH)
	tile_zones.resize(GRID_WIDTH)
	tile_buildings.resize(GRID_WIDTH)
	for x in range(GRID_WIDTH):
		tile_states[x] = []
		tile_zones[x] = []
		tile_buildings[x] = []
		tile_states[x].resize(GRID_HEIGHT)
		tile_zones[x].resize(GRID_HEIGHT)
		tile_buildings[x].resize(GRID_HEIGHT)
		for y in range(GRID_HEIGHT):
			tile_buildings[x][y] = ""
			tile_zones[x][y] = ZoneType.NONE
			# Determine initial tile state
			if _is_water_tile(x, y):
				tile_states[x][y] = TileState.WATER
			elif _is_owned_at_start(x, y):
				tile_states[x][y] = TileState.OWNED
			else:
				tile_states[x][y] = TileState.LOCKED

func _is_water_tile(x: int, y: int) -> bool:
	# Outer 2-tile border is water
	return x < 2 or y < 2 or x >= GRID_WIDTH - 2 or y >= GRID_HEIGHT - 2

func _is_owned_at_start(x: int, y: int) -> bool:
	return abs(x - CENTER.x) <= START_OWNED_RADIUS and abs(y - CENTER.y) <= START_OWNED_RADIUS

# --- Coordinate conversion ---
func grid_to_iso(grid_pos: Vector2i) -> Vector2:
	return Vector2(
		(grid_pos.x - grid_pos.y) * (TILE_WIDTH / 2),
		(grid_pos.x + grid_pos.y) * (TILE_HEIGHT / 2)
	)

func iso_to_grid(screen_pos: Vector2) -> Vector2i:
	var gx = int(round((screen_pos.x / (TILE_WIDTH / 2.0) + screen_pos.y / (TILE_HEIGHT / 2.0)) / 2.0))
	var gy = int(round((screen_pos.y / (TILE_HEIGHT / 2.0) - screen_pos.x / (TILE_WIDTH / 2.0)) / 2.0))
	return Vector2i(gx, gy)

func is_valid_grid_pos(pos: Vector2i) -> bool:
	return pos.x >= 0 and pos.x < GRID_WIDTH and pos.y >= 0 and pos.y < GRID_HEIGHT

func get_tile_state(pos: Vector2i) -> TileState:
	if not is_valid_grid_pos(pos):
		return TileState.WATER
	return tile_states[pos.x][pos.y] as TileState

func set_tile_state(pos: Vector2i, state: TileState) -> void:
	if is_valid_grid_pos(pos):
		tile_states[pos.x][pos.y] = state
		tile_state_changed.emit(pos, state)

func get_tile_zone(pos: Vector2i) -> ZoneType:
	if not is_valid_grid_pos(pos):
		return ZoneType.NONE
	return tile_zones[pos.x][pos.y] as ZoneType

func set_tile_zone(pos: Vector2i, zone: ZoneType) -> void:
	if is_valid_grid_pos(pos):
		tile_zones[pos.x][pos.y] = zone

func get_building_at(pos: Vector2i) -> String:
	if not is_valid_grid_pos(pos):
		return ""
	return tile_buildings[pos.x][pos.y]

func get_building_info(building_id: String) -> Dictionary:
	if buildings.has(building_id):
		return buildings[building_id]
	return {}

func register_building(pos: Vector2i, building_type: String) -> String:
	var bid = "b_" + str(next_building_id)
	next_building_id += 1
	buildings[bid] = {
		"id": bid,
		"type": building_type,
		"grid_pos": pos,
		"level": 1,
		"occupancy": 0.0,
		"happiness": 0.5,
		"income_per_tick": 0.0,
		"maintenance_per_tick": 0.0,
		"construction_progress": 0.0,
		"is_on_fire": false,
		"has_road_access": false,
		"node": null,
	}
	tile_buildings[pos.x][pos.y] = bid
	tile_states[pos.x][pos.y] = TileState.BUILT
	building_placed.emit(pos, building_type)
	return bid

func remove_building(pos: Vector2i) -> void:
	var bid = tile_buildings[pos.x][pos.y]
	if bid != "" and buildings.has(bid):
		var info = buildings[bid]
		if info.has("node") and info["node"] != null and is_instance_valid(info["node"]):
			info["node"].queue_free()
		buildings.erase(bid)
	tile_buildings[pos.x][pos.y] = ""
	tile_states[pos.x][pos.y] = TileState.OWNED
	tile_zones[pos.x][pos.y] = ZoneType.NONE
	building_removed.emit(pos)

func purchase_land(pos: Vector2i) -> bool:
	if get_tile_state(pos) != TileState.LOCKED:
		return false
	var cost = get_land_cost(pos)
	if money < cost:
		return false
	money -= cost
	set_tile_state(pos, TileState.OWNED)
	land_purchased.emit(pos)
	return true

func get_land_cost(pos: Vector2i) -> float:
	var dist = Vector2(pos - CENTER).length()
	return 200.0 * (1.0 + dist * 0.15)

func purchase_land_bulk(center_pos: Vector2i) -> bool:
	var tiles_to_buy: Array[Vector2i] = []
	var total_cost: float = 0.0
	for dx in range(-1, 2):
		for dy in range(-1, 2):
			var p = center_pos + Vector2i(dx, dy)
			if is_valid_grid_pos(p) and get_tile_state(p) == TileState.LOCKED:
				tiles_to_buy.append(p)
				total_cost += get_land_cost(p)
	total_cost *= 0.8  # 20% discount
	if money < total_cost or tiles_to_buy.is_empty():
		return false
	money -= total_cost
	for p in tiles_to_buy:
		set_tile_state(p, TileState.OWNED)
		land_purchased.emit(p)
	return true

func get_net_income() -> float:
	return income_per_minute - expenses_per_minute

func recalculate_economy() -> void:
	var total_income: float = 0.0
	var total_expenses: float = 0.0
	for bid in buildings:
		var info = buildings[bid]
		total_income += info.get("income_per_tick", 0.0)
		total_expenses += info.get("maintenance_per_tick", 0.0)
	income_per_minute = total_income
	expenses_per_minute = total_expenses

func recalculate_population() -> void:
	var pop: int = 0
	var total_happiness: float = 0.0
	var building_count: int = 0
	for bid in buildings:
		var info = buildings[bid]
		var btype = info.get("type", "")
		var capacity = BuildingRegistry.get_capacity(btype)
		if capacity > 0:
			pop += int(capacity * info.get("occupancy", 0.0))
			total_happiness += info.get("happiness", 0.5)
			building_count += 1
	total_population = pop
	if building_count > 0:
		average_happiness = total_happiness / building_count
	else:
		average_happiness = 0.5

func get_save_data() -> Dictionary:
	var ts: Array = []
	var tz: Array = []
	var tb: Array = []
	for x in range(GRID_WIDTH):
		ts.append(tile_states[x].duplicate())
		tz.append(tile_zones[x].duplicate())
		tb.append(tile_buildings[x].duplicate())
	var b_save: Dictionary = {}
	for bid in buildings:
		var info = buildings[bid].duplicate()
		info.erase("node")
		b_save[bid] = info
	return {
		"tile_states": ts,
		"tile_zones": tz,
		"tile_buildings": tb,
		"buildings": b_save,
		"next_building_id": next_building_id,
		"money": money,
		"game_day": game_day,
		"game_time": game_time,
		"game_speed": game_speed,
		"unlocked_buildings": unlocked_buildings.duplicate(),
		"total_population": total_population,
		"average_happiness": average_happiness,
		"income_per_minute": income_per_minute,
		"expenses_per_minute": expenses_per_minute,
	}

func load_save_data(data: Dictionary) -> void:
	if data.has("tile_states"):
		for x in range(mini(data["tile_states"].size(), GRID_WIDTH)):
			for y in range(mini(data["tile_states"][x].size(), GRID_HEIGHT)):
				tile_states[x][y] = data["tile_states"][x][y]
	if data.has("tile_zones"):
		for x in range(mini(data["tile_zones"].size(), GRID_WIDTH)):
			for y in range(mini(data["tile_zones"][x].size(), GRID_HEIGHT)):
				tile_zones[x][y] = data["tile_zones"][x][y]
	if data.has("tile_buildings"):
		for x in range(mini(data["tile_buildings"].size(), GRID_WIDTH)):
			for y in range(mini(data["tile_buildings"][x].size(), GRID_HEIGHT)):
				tile_buildings[x][y] = data["tile_buildings"][x][y]
	if data.has("buildings"):
		buildings = {}
		for bid in data["buildings"]:
			var info = data["buildings"][bid].duplicate()
			info["node"] = null
			# Convert grid_pos back to Vector2i if needed
			var gp = info.get("grid_pos", Vector2i.ZERO)
			if gp is Dictionary:
				info["grid_pos"] = Vector2i(int(gp.get("x", 0)), int(gp.get("y", 0)))
			buildings[bid] = info
	if data.has("next_building_id"):
		next_building_id = int(data["next_building_id"])
	if data.has("money"):
		money = float(data["money"])
	if data.has("game_day"):
		game_day = int(data["game_day"])
	if data.has("game_time"):
		game_time = float(data["game_time"])
	if data.has("game_speed"):
		game_speed = float(data["game_speed"])
	if data.has("unlocked_buildings"):
		unlocked_buildings.clear()
		for b in data["unlocked_buildings"]:
			unlocked_buildings.append(str(b))
	if data.has("total_population"):
		total_population = int(data["total_population"])
	if data.has("average_happiness"):
		average_happiness = float(data["average_happiness"])
	if data.has("income_per_minute"):
		income_per_minute = float(data["income_per_minute"])
	if data.has("expenses_per_minute"):
		expenses_per_minute = float(data["expenses_per_minute"])

func is_valid_cell(pos: Vector2i) -> bool:
	return is_valid_grid_pos(pos)

func reset_game() -> void:
	buildings.clear()
	next_building_id = 1
	money = 10000.0
	total_population = 0
	average_happiness = 0.5
	game_day = 1
	game_time = 0.0
	game_speed = 1.0
	is_paused = false
	current_mode = GameMode.NORMAL
	selected_building_type = ""
	income_per_minute = 0.0
	expenses_per_minute = 0.0
	unlocked_buildings = ["small_house", "road_straight", "road_curve", "road_intersection", "tree", "lamp"]
	_init_grid()
