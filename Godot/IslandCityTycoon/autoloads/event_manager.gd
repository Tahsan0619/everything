extends Node
## EventManager — Random events system.

signal event_started(event_data: Dictionary)
signal event_ended(event_data: Dictionary)

var events: Array[Dictionary] = [
	{
		"id": "tax_bonus",
		"name": "Tax Bonus",
		"description": "+20% income for 2 minutes!",
		"icon": "💰",
		"type": "positive",
		"duration": 120.0,
		"effect": "income_bonus",
		"value": 1.2,
	},
	{
		"id": "tourism_boom",
		"name": "Tourism Boom",
		"description": "+30% happiness for 3 minutes!",
		"icon": "🎉",
		"type": "positive",
		"duration": 180.0,
		"effect": "happiness_bonus",
		"value": 0.3,
	},
	{
		"id": "storm",
		"name": "Storm",
		"description": "-10% happiness for 1 minute",
		"icon": "⛈️",
		"type": "negative",
		"duration": 60.0,
		"effect": "happiness_penalty",
		"value": -0.1,
	},
	{
		"id": "building_fire",
		"name": "Building Fire",
		"description": "A building caught fire! Repair cost: $200",
		"icon": "🔥",
		"type": "negative",
		"duration": 0.0,
		"effect": "fire",
		"value": 200.0,
	},
	{
		"id": "festival",
		"name": "Festival",
		"description": "+50% happiness for 1 minute!",
		"icon": "🎪",
		"type": "positive",
		"duration": 60.0,
		"effect": "happiness_bonus",
		"value": 0.5,
	},
	{
		"id": "recession",
		"name": "Economic Recession",
		"description": "-15% income for 2 minutes",
		"icon": "📉",
		"type": "negative",
		"duration": 120.0,
		"effect": "income_bonus",
		"value": 0.85,
	},
]

var active_events: Array[Dictionary] = []
var _event_timer: Timer
var _next_event_time: float = 0.0
var _happiness_modifier: float = 0.0
var _accumulated_time: float = 0.0

func _ready() -> void:
	_event_timer = Timer.new()
	_event_timer.wait_time = 1.0
	_event_timer.timeout.connect(_on_tick)
	_event_timer.autostart = true
	add_child(_event_timer)
	_schedule_next_event()

func _schedule_next_event() -> void:
	_next_event_time = randf_range(300.0, 900.0)  # 5-15 game minutes
	_accumulated_time = 0.0

func _on_tick() -> void:
	if GameState.is_paused:
		return
	var delta = GameState.game_speed
	_accumulated_time += delta
	# Check if it's time for a new event
	if _accumulated_time >= _next_event_time and GameState.buildings.size() > 0:
		_trigger_random_event()
		_schedule_next_event()
	# Update active event timers
	var to_remove: Array[int] = []
	for i in range(active_events.size()):
		if active_events[i]["remaining"] > 0:
			active_events[i]["remaining"] -= delta
			if active_events[i]["remaining"] <= 0:
				to_remove.append(i)
	# Remove expired events (reverse order)
	to_remove.reverse()
	for idx in to_remove:
		var evt = active_events[idx]
		_end_event(evt)
		active_events.remove_at(idx)

func _trigger_random_event() -> void:
	var event_template = events[randi() % events.size()]
	var active_event = event_template.duplicate()
	active_event["remaining"] = active_event["duration"]
	active_event["start_time"] = Time.get_ticks_msec()
	_apply_event(active_event)
	if active_event["duration"] > 0:
		active_events.append(active_event)
	event_started.emit(active_event)
	AudioManager.play_event()

func _apply_event(event_data: Dictionary) -> void:
	match event_data["effect"]:
		"income_bonus":
			GameEconomy.apply_income_bonus(event_data["value"], event_data["duration"])
		"happiness_bonus":
			_happiness_modifier += event_data["value"]
		"happiness_penalty":
			_happiness_modifier += event_data["value"]
		"fire":
			_set_random_building_on_fire()

func _end_event(event_data: Dictionary) -> void:
	match event_data["effect"]:
		"happiness_bonus", "happiness_penalty":
			_happiness_modifier -= event_data["value"]
	event_ended.emit(event_data)

func _set_random_building_on_fire() -> void:
	var building_ids = GameState.buildings.keys()
	if building_ids.is_empty():
		return
	var bid = building_ids[randi() % building_ids.size()]
	var info = GameState.buildings[bid]
	if not info.get("is_on_fire", false):
		info["is_on_fire"] = true

func repair_fire(building_id: String) -> bool:
	if not GameState.buildings.has(building_id):
		return false
	var info = GameState.buildings[building_id]
	if not info.get("is_on_fire", false):
		return false
	if GameState.money < 200.0:
		return false
	GameState.money -= 200.0
	info["is_on_fire"] = false
	return true

func dismiss_event(event_id: String) -> void:
	for i in range(active_events.size()):
		if active_events[i]["id"] == event_id:
			_end_event(active_events[i])
			active_events.remove_at(i)
			return

func get_happiness_modifier() -> float:
	return _happiness_modifier

func get_active_event_remaining() -> float:
	if active_events.is_empty():
		return 0.0
	return active_events[0].get("remaining", 0.0)

func get_save_data() -> Dictionary:
	return {
		"accumulated_time": _accumulated_time,
		"next_event_time": _next_event_time,
		"happiness_modifier": _happiness_modifier,
	}

func load_save_data(data: Dictionary) -> void:
	_accumulated_time = data.get("accumulated_time", 0.0)
	_next_event_time = data.get("next_event_time", 300.0)
	_happiness_modifier = data.get("happiness_modifier", 0.0)
