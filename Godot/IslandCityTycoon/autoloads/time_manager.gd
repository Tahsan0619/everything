extends Node
## TimeManager — Day/night cycle and game time management.

signal time_updated(game_time: float)
signal day_changed(new_day: int)
signal period_changed(period: String)  # "dawn", "day", "dusk", "night"

const REAL_SECONDS_PER_DAY: float = 240.0  # 4 real minutes = 1 game day
const DAWN_START: float = 0.2
const DAY_START: float = 0.3
const DUSK_START: float = 0.7
const NIGHT_START: float = 0.8

var _current_period: String = "day"
var _canvas_modulate: CanvasModulate = null

# Colors for each period
const COLOR_DAWN: Color = Color(1.0, 0.85, 0.7)
const COLOR_DAY: Color = Color(1.0, 1.0, 1.0)
const COLOR_DUSK: Color = Color(0.85, 0.7, 0.9)
const COLOR_NIGHT: Color = Color(0.4, 0.45, 0.65)

func _ready() -> void:
	pass

func setup(canvas_mod: CanvasModulate) -> void:
	_canvas_modulate = canvas_mod

func _process(delta: float) -> void:
	if GameState.is_paused:
		return
	var time_delta = (delta * GameState.game_speed) / REAL_SECONDS_PER_DAY
	GameState.game_time += time_delta
	if GameState.game_time >= 1.0:
		GameState.game_time -= 1.0
		GameState.game_day += 1
		day_changed.emit(GameState.game_day)
	_update_lighting(delta)
	time_updated.emit(GameState.game_time)

func _update_lighting(delta: float) -> void:
	if _canvas_modulate == null:
		return
	var t = GameState.game_time
	var target_color: Color
	var new_period: String
	if t < DAWN_START:
		target_color = COLOR_NIGHT
		new_period = "night"
	elif t < DAY_START:
		var blend = (t - DAWN_START) / (DAY_START - DAWN_START)
		target_color = COLOR_NIGHT.lerp(COLOR_DAY, blend)
		new_period = "dawn"
	elif t < DUSK_START:
		target_color = COLOR_DAY
		new_period = "day"
	elif t < NIGHT_START:
		var blend = (t - DUSK_START) / (NIGHT_START - DUSK_START)
		target_color = COLOR_DAY.lerp(COLOR_NIGHT, blend)
		new_period = "dusk"
	else:
		target_color = COLOR_NIGHT
		new_period = "night"
	_canvas_modulate.color = _canvas_modulate.color.lerp(target_color, delta * 0.5)
	if new_period != _current_period:
		_current_period = new_period
		period_changed.emit(_current_period)

func get_period() -> String:
	return _current_period

func is_night() -> bool:
	return _current_period == "night" or _current_period == "dusk"

func get_time_string() -> String:
	var hours = int(GameState.game_time * 24.0)
	var minutes = int(fmod(GameState.game_time * 24.0 * 60.0, 60.0))
	return "%02d:%02d" % [hours, minutes]

func get_save_data() -> Dictionary:
	return {
		"current_period": _current_period,
	}

func load_save_data(data: Dictionary) -> void:
	_current_period = data.get("current_period", "day")
