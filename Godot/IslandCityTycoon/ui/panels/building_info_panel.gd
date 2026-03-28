extends Control
class_name BuildingInfoPanel
## BuildingInfoPanel — Shows details about a selected building: level, income, occupancy, upgrade, repair.

signal upgrade_requested(grid_pos: Vector2i)
signal demolish_requested(grid_pos: Vector2i)
signal panel_closed()

var _panel: PanelContainer
var _current_pos: Vector2i = Vector2i(-1, -1)
var _name_label: Label
var _level_label: Label
var _income_label: Label
var _occupancy_label: Label
var _happiness_label: Label
var _road_label: Label
var _fire_label: Label
var _upgrade_btn: Button
var _demolish_btn: Button
var _repair_btn: Button
var _close_btn: Button
var _current_building_id: String = ""

func _ready() -> void:
	set_anchors_preset(Control.PRESET_FULL_RECT)
	mouse_filter = Control.MOUSE_FILTER_IGNORE
	_build_ui()
	visible = false

func _build_ui() -> void:
	_panel = PanelContainer.new()
	_panel.set_anchors_preset(Control.PRESET_CENTER)
	_panel.custom_minimum_size = Vector2(280, 0)
	_panel.grow_horizontal = Control.GROW_DIRECTION_BOTH
	_panel.grow_vertical = Control.GROW_DIRECTION_BOTH
	var sb = StyleBoxFlat.new()
	sb.bg_color = Color(0.1, 0.12, 0.18, 0.95)
	sb.corner_radius_bottom_left = 12
	sb.corner_radius_bottom_right = 12
	sb.corner_radius_top_left = 12
	sb.corner_radius_top_right = 12
	sb.border_color = Color(0.3, 0.35, 0.5)
	sb.border_width_left = 2
	sb.border_width_right = 2
	sb.border_width_top = 2
	sb.border_width_bottom = 2
	sb.content_margin_left = 16
	sb.content_margin_right = 16
	sb.content_margin_top = 12
	sb.content_margin_bottom = 12
	_panel.add_theme_stylebox_override("panel", sb)
	add_child(_panel)

	var vbox = VBoxContainer.new()
	vbox.add_theme_constant_override("separation", 8)
	_panel.add_child(vbox)

	# Header with close button
	var header = HBoxContainer.new()
	_name_label = Label.new()
	_name_label.add_theme_font_size_override("font_size", 18)
	_name_label.add_theme_color_override("font_color", Color(1.0, 0.95, 0.7))
	_name_label.size_flags_horizontal = Control.SIZE_EXPAND_FILL
	header.add_child(_name_label)
	_close_btn = Button.new()
	_close_btn.text = "✕"
	_close_btn.custom_minimum_size = Vector2(28, 28)
	_close_btn.pressed.connect(func(): hide_panel())
	header.add_child(_close_btn)
	vbox.add_child(header)

	# Separator
	var sep = HSeparator.new()
	vbox.add_child(sep)

	# Info rows
	_level_label = _add_info_row(vbox, "Level")
	_income_label = _add_info_row(vbox, "Income")
	_occupancy_label = _add_info_row(vbox, "Occupancy")
	_happiness_label = _add_info_row(vbox, "Happiness")
	_road_label = _add_info_row(vbox, "Road Access")
	_fire_label = _add_info_row(vbox, "Status")

	# Buttons
	var btn_hbox = HBoxContainer.new()
	btn_hbox.add_theme_constant_override("separation", 8)
	vbox.add_child(btn_hbox)

	_upgrade_btn = Button.new()
	_upgrade_btn.text = "⬆ Upgrade"
	_upgrade_btn.size_flags_horizontal = Control.SIZE_EXPAND_FILL
	_upgrade_btn.custom_minimum_size = Vector2(0, 36)
	var upgrade_sb = StyleBoxFlat.new()
	upgrade_sb.bg_color = Color(0.2, 0.5, 0.2)
	upgrade_sb.corner_radius_bottom_left = 6
	upgrade_sb.corner_radius_bottom_right = 6
	upgrade_sb.corner_radius_top_left = 6
	upgrade_sb.corner_radius_top_right = 6
	_upgrade_btn.add_theme_stylebox_override("normal", upgrade_sb)
	_upgrade_btn.pressed.connect(func(): _on_upgrade())
	btn_hbox.add_child(_upgrade_btn)

	_demolish_btn = Button.new()
	_demolish_btn.text = "🗑 Demolish"
	_demolish_btn.size_flags_horizontal = Control.SIZE_EXPAND_FILL
	_demolish_btn.custom_minimum_size = Vector2(0, 36)
	var demo_sb = StyleBoxFlat.new()
	demo_sb.bg_color = Color(0.5, 0.2, 0.2)
	demo_sb.corner_radius_bottom_left = 6
	demo_sb.corner_radius_bottom_right = 6
	demo_sb.corner_radius_top_left = 6
	demo_sb.corner_radius_top_right = 6
	_demolish_btn.add_theme_stylebox_override("normal", demo_sb)
	_demolish_btn.pressed.connect(func(): _on_demolish())
	btn_hbox.add_child(_demolish_btn)

	_repair_btn = Button.new()
	_repair_btn.text = "🛠 Repair ($200)"
	_repair_btn.size_flags_horizontal = Control.SIZE_EXPAND_FILL
	_repair_btn.custom_minimum_size = Vector2(0, 36)
	var repair_sb = StyleBoxFlat.new()
	repair_sb.bg_color = Color(0.7, 0.4, 0.1)
	repair_sb.corner_radius_bottom_left = 6
	repair_sb.corner_radius_bottom_right = 6
	repair_sb.corner_radius_top_left = 6
	repair_sb.corner_radius_top_right = 6
	_repair_btn.add_theme_stylebox_override("normal", repair_sb)
	_repair_btn.pressed.connect(func(): _on_repair())
	_repair_btn.visible = false
	btn_hbox.add_child(_repair_btn)

func _add_info_row(parent: VBoxContainer, label_text: String) -> Label:
	var hbox = HBoxContainer.new()
	var left = Label.new()
	left.text = label_text + ":"
	left.add_theme_font_size_override("font_size", 13)
	left.add_theme_color_override("font_color", Color(0.65, 0.65, 0.7))
	left.custom_minimum_size = Vector2(100, 0)
	hbox.add_child(left)
	var right = Label.new()
	right.add_theme_font_size_override("font_size", 13)
	right.add_theme_color_override("font_color", Color.WHITE)
	right.size_flags_horizontal = Control.SIZE_EXPAND_FILL
	hbox.add_child(right)
	parent.add_child(hbox)
	return right

func show_building(grid_pos: Vector2i) -> void:
	_current_pos = grid_pos
	var bid = GameState.get_building_at(grid_pos)
	if bid == "":
		return
	_current_building_id = bid
	var building_data: Dictionary = GameState.get_building_info(bid)
	if building_data.is_empty():
		return
	var btype: String = building_data.get("type", "")
	_name_label.text = BuildingRegistry.get_building_name(btype)
	var level: int = building_data.get("level", 1)
	var max_level: int = 3
	_level_label.text = str(level) + " / " + str(max_level)
	var income = GameEconomy.get_building_income(btype, level)
	_income_label.text = "+$" + str(int(income)) + "/min"
	_income_label.add_theme_color_override("font_color", Color(0.5, 0.9, 0.5))
	var capacity = BuildingRegistry.get_capacity(btype)
	var occupancy = building_data.get("occupancy", 0)
	if capacity > 0:
		_occupancy_label.text = str(int(occupancy * capacity)) + " / " + str(capacity)
		_occupancy_label.get_parent().visible = true
	else:
		_occupancy_label.get_parent().visible = false
	var happiness = building_data.get("happiness", 0.5)
	var emoji = "😊" if happiness > 0.65 else ("😐" if happiness > 0.35 else "😟")
	_happiness_label.text = emoji + " " + str(int(happiness * 100)) + "%"
	# Road access check
	var has_road = _check_road_access(grid_pos)
	_road_label.text = "✅ Connected" if has_road else "❌ No Road"
	_road_label.add_theme_color_override("font_color", Color(0.5, 0.9, 0.5) if has_road else Color(0.9, 0.4, 0.4))
	# Fire status
	var on_fire = building_data.get("is_on_fire", false)
	if on_fire:
		_fire_label.text = "🔥 ON FIRE"
		_fire_label.add_theme_color_override("font_color", Color(0.9, 0.4, 0.2))
		_fire_label.get_parent().visible = true
		_repair_btn.visible = true
		_repair_btn.disabled = GameState.money < 200.0
	else:
		_fire_label.get_parent().visible = false
		_repair_btn.visible = false
	# Upgrade button state
	if level >= max_level:
		_upgrade_btn.text = "MAX LEVEL"
		_upgrade_btn.disabled = true
	else:
		var upgrade_cost = GameEconomy.get_upgrade_cost(btype, level)
		_upgrade_btn.text = "⬆ Upgrade ($" + str(int(upgrade_cost)) + ")"
		_upgrade_btn.disabled = GameState.money < upgrade_cost
	visible = true

func _check_road_access(grid_pos: Vector2i) -> bool:
	var neighbors = [
		grid_pos + Vector2i(1, 0),
		grid_pos + Vector2i(-1, 0),
		grid_pos + Vector2i(0, 1),
		grid_pos + Vector2i(0, -1),
	]
	for n in neighbors:
		if GameState.is_valid_grid_pos(n):
			var bid = GameState.get_building_at(n)
			if bid != "":
				var info = GameState.get_building_info(bid)
				if BuildingRegistry.is_road(info.get("type", "")):
					return true
	return false

func _on_upgrade() -> void:
	upgrade_requested.emit(_current_pos)
	# Refresh after upgrade
	show_building(_current_pos)

func _on_demolish() -> void:
	demolish_requested.emit(_current_pos)
	hide_panel()

func _on_repair() -> void:
	if _current_building_id != "":
		if EventManager.repair_fire(_current_building_id):
			show_building(_current_pos)

func hide_panel() -> void:
	visible = false
	panel_closed.emit()

func show_for_building(building_id: String) -> void:
	var info = GameState.get_building_info(building_id)
	if info.is_empty():
		return
	var gp = info.get("grid_pos", Vector2i.ZERO)
	if gp is Dictionary:
		gp = Vector2i(int(gp.get("x", 0)), int(gp.get("y", 0)))
	show_building(gp)
