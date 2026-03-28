extends Node
## SaveManager — Handles save/load to JSON files with 3 save slots.

signal save_completed(slot: int)
signal load_completed(slot: int)
signal save_failed(error: String)

const SAVE_DIR: String = "user://saves/"
const MAX_SLOTS: int = 3
const AUTO_SAVE_INTERVAL: float = 120.0  # 2 minutes

var _auto_save_timer: Timer
var current_slot: int = 0

func _ready() -> void:
	_ensure_save_dir()
	_auto_save_timer = Timer.new()
	_auto_save_timer.wait_time = AUTO_SAVE_INTERVAL
	_auto_save_timer.timeout.connect(_auto_save)
	_auto_save_timer.autostart = true
	add_child(_auto_save_timer)

func _notification(what: int) -> void:
	if what == NOTIFICATION_WM_CLOSE_REQUEST or what == NOTIFICATION_APPLICATION_PAUSED:
		save_game(current_slot)

func _ensure_save_dir() -> void:
	if not DirAccess.dir_exists_absolute(SAVE_DIR):
		DirAccess.make_dir_recursive_absolute(SAVE_DIR)

func _get_save_path(slot: int) -> String:
	return SAVE_DIR + "save_slot_" + str(slot) + ".json"

func save_game(slot: int) -> bool:
	var data: Dictionary = {}
	data["game_state"] = GameState.get_save_data()
	data["progression"] = ProgressionManager.get_save_data()
	data["time_manager"] = TimeManager.get_save_data()
	data["event_manager"] = EventManager.get_save_data()
	data["audio"] = {
		"music_volume": AudioManager.music_volume,
		"sfx_volume": AudioManager.sfx_volume,
	}
	data["save_timestamp"] = Time.get_datetime_string_from_system()
	data["version"] = "1.0.0"
	var json_string = JSON.stringify(data, "\t")
	var file = FileAccess.open(_get_save_path(slot), FileAccess.WRITE)
	if file == null:
		save_failed.emit("Cannot open save file")
		return false
	file.store_string(json_string)
	file.close()
	save_completed.emit(slot)
	return true

func load_game(slot: int) -> bool:
	var path = _get_save_path(slot)
	if not FileAccess.file_exists(path):
		return false
	var file = FileAccess.open(path, FileAccess.READ)
	if file == null:
		return false
	var json_string = file.get_as_text()
	file.close()
	var json = JSON.new()
	var err = json.parse(json_string)
	if err != OK:
		save_failed.emit("Invalid save file")
		return false
	var data = json.data
	if not data is Dictionary:
		return false
	if data.has("game_state"):
		GameState.load_save_data(data["game_state"])
	if data.has("progression"):
		ProgressionManager.load_save_data(data["progression"])
	if data.has("time_manager"):
		TimeManager.load_save_data(data["time_manager"])
	if data.has("event_manager"):
		EventManager.load_save_data(data["event_manager"])
	if data.has("audio"):
		AudioManager.music_volume = data["audio"].get("music_volume", 0.8)
		AudioManager.sfx_volume = data["audio"].get("sfx_volume", 1.0)
	current_slot = slot
	load_completed.emit(slot)
	return true

func has_save(slot: int) -> bool:
	return FileAccess.file_exists(_get_save_path(slot))

func get_save_info(slot: int) -> Dictionary:
	var path = _get_save_path(slot)
	if not FileAccess.file_exists(path):
		return {}
	var file = FileAccess.open(path, FileAccess.READ)
	if file == null:
		return {}
	var json_string = file.get_as_text()
	file.close()
	var json = JSON.new()
	if json.parse(json_string) != OK:
		return {}
	var data = json.data
	if not data is Dictionary:
		return {}
	return {
		"timestamp": data.get("save_timestamp", "Unknown"),
		"version": data.get("version", "0.0.0"),
		"day": data.get("game_state", {}).get("game_day", 0),
		"money": data.get("game_state", {}).get("money", 0),
		"population": data.get("game_state", {}).get("total_population", 0),
	}

func delete_save(slot: int) -> void:
	var path = _get_save_path(slot)
	if FileAccess.file_exists(path):
		DirAccess.remove_absolute(path)

func _auto_save() -> void:
	if not GameState.is_paused:
		save_game(current_slot)
