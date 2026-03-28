extends Node
## ProgressionManager — Handles milestone unlocks and notifications.

signal building_unlocked(building_type: String)
signal milestone_reached(milestone_name: String)

# Milestone definitions: condition -> what to unlock
var milestones: Array[Dictionary] = [
	{"type": "population", "threshold": 10, "unlock": "medium_house", "name": "Growing Village", "met": false},
	{"type": "population", "threshold": 50, "unlock": "shop", "name": "Marketplace", "met": false},
	{"type": "population", "threshold": 100, "unlock": "apartment", "name": "Urban Housing", "met": false},
	{"type": "population", "threshold": 200, "unlock": "office", "name": "Business District", "met": false},
	{"type": "income", "threshold": 1000, "unlock": "hospital", "name": "Healthcare", "met": false},
	{"type": "income", "threshold": 3000, "unlock": "school", "name": "Education", "met": false},
	{"type": "day", "threshold": 10, "unlock": "park", "name": "City Beautification", "met": false},
	{"type": "day", "threshold": 30, "unlock": "large_house", "name": "Luxury Living", "met": false},
]

var _check_timer: Timer

func _ready() -> void:
	_check_timer = Timer.new()
	_check_timer.wait_time = 5.0
	_check_timer.timeout.connect(_check_milestones)
	_check_timer.autostart = true
	add_child(_check_timer)

func _check_milestones() -> void:
	if GameState.is_paused:
		return
	for milestone in milestones:
		if milestone["met"]:
			continue
		var met = false
		match milestone["type"]:
			"population":
				met = GameState.total_population >= milestone["threshold"]
			"income":
				met = GameState.income_per_minute >= milestone["threshold"]
			"day":
				met = GameState.game_day >= milestone["threshold"]
		if met:
			milestone["met"] = true
			var unlock = milestone["unlock"]
			if unlock not in GameState.unlocked_buildings:
				GameState.unlocked_buildings.append(unlock)
				building_unlocked.emit(unlock)
				milestone_reached.emit(milestone["name"])
				AudioManager.play_unlock()

func is_unlocked(building_type: String) -> bool:
	return building_type in GameState.unlocked_buildings

func get_unlock_requirement(building_type: String) -> String:
	for milestone in milestones:
		if milestone["unlock"] == building_type:
			match milestone["type"]:
				"population":
					return "Population: " + str(milestone["threshold"])
				"income":
					return "Income: $" + str(milestone["threshold"]) + "/min"
				"day":
					return "Day " + str(milestone["threshold"])
	return ""

func get_save_data() -> Dictionary:
	var met_list: Array = []
	for m in milestones:
		met_list.append(m["met"])
	return {"milestones_met": met_list}

func load_save_data(data: Dictionary) -> void:
	if data.has("milestones_met"):
		var met_list = data["milestones_met"]
		for i in range(mini(met_list.size(), milestones.size())):
			milestones[i]["met"] = met_list[i]
