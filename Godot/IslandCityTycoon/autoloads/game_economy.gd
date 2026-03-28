extends Node
## GameEconomy — Handles all economic calculations, income ticks, and balance configuration.

signal income_collected(building_id: String, amount: float)
signal expense_deducted(building_id: String, amount: float)
signal bankruptcy_warning()

# --- Balance Config ---
var balance: Dictionary = {
	"small_house": {"cost": 500, "rent": 50.0, "maintenance": 10.0, "upgrade_cost": 300, "capacity": 2},
	"medium_house": {"cost": 1500, "rent": 130.0, "maintenance": 25.0, "upgrade_cost": 900, "capacity": 4},
	"large_house": {"cost": 4000, "rent": 300.0, "maintenance": 60.0, "upgrade_cost": 2400, "capacity": 8},
	"apartment": {"cost": 8000, "rent": 600.0, "maintenance": 120.0, "upgrade_cost": 5000, "capacity": 20},
	"shop": {"cost": 2000, "income": 200.0, "maintenance": 40.0, "upgrade_cost": 1200, "capacity": 0},
	"office": {"cost": 5000, "income": 500.0, "maintenance": 100.0, "upgrade_cost": 3000, "capacity": 0},
	"hospital": {"cost": 10000, "income": 300.0, "maintenance": 200.0, "upgrade_cost": 6000, "capacity": 0},
	"school": {"cost": 8000, "income": 150.0, "maintenance": 150.0, "upgrade_cost": 5000, "capacity": 0},
	"park": {"cost": 800, "income": 0.0, "maintenance": 5.0, "upgrade_cost": 500, "capacity": 0},
	"road_straight": {"cost": 100, "income": 0.0, "maintenance": 0.0, "upgrade_cost": 0, "capacity": 0},
	"road_curve": {"cost": 100, "income": 0.0, "maintenance": 0.0, "upgrade_cost": 0, "capacity": 0},
	"road_intersection": {"cost": 100, "income": 0.0, "maintenance": 0.0, "upgrade_cost": 0, "capacity": 0},
	"road_tjunction": {"cost": 100, "income": 0.0, "maintenance": 0.0, "upgrade_cost": 0, "capacity": 0},
	"road_deadend": {"cost": 100, "income": 0.0, "maintenance": 0.0, "upgrade_cost": 0, "capacity": 0},
	"tree": {"cost": 50, "income": 0.0, "maintenance": 0.0, "upgrade_cost": 0, "capacity": 0},
	"lamp": {"cost": 75, "income": 0.0, "maintenance": 2.0, "upgrade_cost": 0, "capacity": 0},
	"land_purchase_base": 200,
}

# Level multipliers for upgrades
const LEVEL_INCOME_MULTIPLIER: Array[float] = [1.0, 1.6, 2.5]
const LEVEL_MAINTENANCE_MULTIPLIER: Array[float] = [1.0, 1.3, 1.8]

var _income_timer: Timer
var _income_interval: float = 30.0  # seconds between income ticks
var _income_bonus: float = 1.0
var _income_bonus_timer: float = 0.0

func _ready() -> void:
	_income_timer = Timer.new()
	_income_timer.wait_time = 1.0  # Tick every second, collect every 60 game-seconds
	_income_timer.timeout.connect(_on_income_tick)
	_income_timer.autostart = true
	add_child(_income_timer)

var _accumulated_time: float = 0.0

func _on_income_tick() -> void:
	if GameState.is_paused:
		return
	_accumulated_time += GameState.game_speed
	# Handle income bonus expiry
	if _income_bonus_timer > 0.0:
		_income_bonus_timer -= GameState.game_speed
		if _income_bonus_timer <= 0.0:
			_income_bonus = 1.0
			_income_bonus_timer = 0.0
	# Collect income every 60 game-seconds
	if _accumulated_time >= _income_interval:
		_accumulated_time -= _income_interval
		_collect_income()
		_deduct_expenses()
		GameState.recalculate_economy()

func _collect_income() -> void:
	var day_multiplier = _get_day_night_income_multiplier()
	for bid in GameState.buildings:
		var info = GameState.buildings[bid]
		if info.get("is_on_fire", false):
			continue
		if info.get("construction_progress", 1.0) < 1.0:
			continue
		var btype = info.get("type", "")
		var level = info.get("level", 1)
		var level_idx = clampi(level - 1, 0, 2)
		var base_income = _get_building_income(btype)
		var occupancy = info.get("occupancy", 1.0)
		var income_amount = base_income * LEVEL_INCOME_MULTIPLIER[level_idx] * occupancy * day_multiplier * _income_bonus
		if income_amount > 0:
			info["income_per_tick"] = income_amount
			GameState.money += income_amount
			income_collected.emit(bid, income_amount)

func _deduct_expenses() -> void:
	for bid in GameState.buildings:
		var info = GameState.buildings[bid]
		var btype = info.get("type", "")
		var level = info.get("level", 1)
		var level_idx = clampi(level - 1, 0, 2)
		var base_maint = get_maintenance(btype)
		var maint_amount = base_maint * LEVEL_MAINTENANCE_MULTIPLIER[level_idx]
		if maint_amount > 0:
			info["maintenance_per_tick"] = maint_amount
			if GameState.money < maint_amount:
				bankruptcy_warning.emit()
			GameState.money -= maint_amount
			expense_deducted.emit(bid, maint_amount)

func _get_day_night_income_multiplier() -> float:
	var t = GameState.game_time
	if t > 0.25 and t < 0.75:
		return 1.0  # Day
	return 0.6  # Night

func _get_building_income(btype: String) -> float:
	if not balance.has(btype):
		return 0.0
	var b = balance[btype]
	if b.has("rent"):
		return b["rent"]
	if b.has("income"):
		return b["income"]
	return 0.0

func get_cost(btype: String) -> float:
	if balance.has(btype):
		return float(balance[btype].get("cost", 0))
	return 0.0

func get_maintenance(btype: String) -> float:
	if balance.has(btype):
		return float(balance[btype].get("maintenance", 0))
	return 0.0

func get_upgrade_cost(btype: String, current_level: int) -> float:
	if balance.has(btype):
		return float(balance[btype].get("upgrade_cost", 0)) * current_level
	return 0.0

func get_income_display(btype: String) -> float:
	return _get_building_income(btype)

func can_afford(btype: String) -> bool:
	return GameState.money >= get_cost(btype)

func can_afford_amount(amount: float) -> bool:
	return GameState.money >= amount

func apply_income_bonus(multiplier: float, duration: float) -> void:
	_income_bonus = multiplier
	_income_bonus_timer = duration

func get_refund(btype: String) -> float:
	return get_cost(btype) * 0.3

func upgrade_building(building_id: String) -> bool:
	if not GameState.buildings.has(building_id):
		return false
	var info = GameState.buildings[building_id]
	var level = info.get("level", 1)
	if level >= 3:
		return false
	var cost = get_upgrade_cost(info["type"], level)
	if GameState.money < cost:
		return false
	GameState.money -= cost
	info["level"] = level + 1
	return true

func get_total_income() -> float:
	return GameState.income_per_minute

func get_total_maintenance() -> float:
	return GameState.expenses_per_minute

func get_capacity(btype: String) -> int:
	return BuildingRegistry.get_capacity(btype)

func get_building_income(btype: String, level: int = 1) -> float:
	var base = _get_building_income(btype)
	var level_idx = clampi(level - 1, 0, 2)
	return base * LEVEL_INCOME_MULTIPLIER[level_idx]
