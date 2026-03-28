extends Control
class_name BuildMenu
## BuildMenu — Floating panel with building categories and cards.

signal building_selected(building_type: String)
signal menu_closed()

var _panel: PanelContainer
var _tab_container: VBoxContainer
var _card_container: GridContainer
var _close_btn: Button
var _category_buttons: Array[Button] = []
var _current_category: int = BuildingRegistry.Category.RESIDENTIAL
var _is_visible: bool = false

const CATEGORIES: Array[Dictionary] = [
	{"name": "Houses", "cat": BuildingRegistry.Category.RESIDENTIAL, "icon": "🏠"},
	{"name": "Commercial", "cat": BuildingRegistry.Category.COMMERCIAL, "icon": "🏢"},
	{"name": "Roads", "cat": BuildingRegistry.Category.ROAD, "icon": "🛣"},
	{"name": "Decorations", "cat": BuildingRegistry.Category.DECORATION, "icon": "🌳"},
]

func _ready() -> void:
	set_anchors_preset(Control.PRESET_FULL_RECT)
	mouse_filter = Control.MOUSE_FILTER_IGNORE
	_build_ui()

func _build_ui() -> void:
	# Full screen overlay background (semi-transparent)
	var overlay = ColorRect.new()
	overlay.color = Color(0, 0, 0, 0.3)
	overlay.set_anchors_preset(Control.PRESET_FULL_RECT)
	overlay.mouse_filter = Control.MOUSE_FILTER_STOP
	overlay.gui_input.connect(func(event):
		if event is InputEventMouseButton and event.pressed:
			hide_menu()
	)
	add_child(overlay)
	# Panel
	_panel = PanelContainer.new()
	_panel.set_anchors_preset(Control.PRESET_BOTTOM_WIDE)
	_panel.anchor_top = 0.45
	_panel.anchor_bottom = 1.0
	_panel.offset_top = 0
	_panel.offset_bottom = -58
	var sb = StyleBoxFlat.new()
	sb.bg_color = Color(0.12, 0.14, 0.2, 0.95)
	sb.corner_radius_top_left = 16
	sb.corner_radius_top_right = 16
	sb.content_margin_left = 12
	sb.content_margin_right = 12
	sb.content_margin_top = 8
	sb.content_margin_bottom = 8
	_panel.add_theme_stylebox_override("panel", sb)
	add_child(_panel)
	var vbox = VBoxContainer.new()
	vbox.add_theme_constant_override("separation", 8)
	_panel.add_child(vbox)
	# Header
	var header = HBoxContainer.new()
	var title = Label.new()
	title.text = "Build Menu"
	title.add_theme_font_size_override("font_size", 18)
	title.add_theme_color_override("font_color", Color.WHITE)
	header.add_child(title)
	var spacer = Control.new()
	spacer.size_flags_horizontal = Control.SIZE_EXPAND_FILL
	header.add_child(spacer)
	_close_btn = Button.new()
	_close_btn.text = "✕"
	_close_btn.custom_minimum_size = Vector2(32, 32)
	_close_btn.pressed.connect(func(): hide_menu())
	header.add_child(_close_btn)
	vbox.add_child(header)
	# Category tabs
	var tab_hbox = HBoxContainer.new()
	tab_hbox.add_theme_constant_override("separation", 6)
	for cat_info in CATEGORIES:
		var btn = Button.new()
		btn.text = cat_info["icon"] + " " + cat_info["name"]
		btn.add_theme_font_size_override("font_size", 13)
		btn.custom_minimum_size = Vector2(90, 32)
		var cat_val = cat_info["cat"]
		btn.pressed.connect(func(): _switch_category(cat_val))
		tab_hbox.add_child(btn)
		_category_buttons.append(btn)
	vbox.add_child(tab_hbox)
	# Scroll container for cards
	var scroll = ScrollContainer.new()
	scroll.size_flags_vertical = Control.SIZE_EXPAND_FILL
	scroll.horizontal_scroll_mode = ScrollContainer.SCROLL_MODE_DISABLED
	vbox.add_child(scroll)
	_card_container = GridContainer.new()
	_card_container.columns = 3
	_card_container.add_theme_constant_override("h_separation", 8)
	_card_container.add_theme_constant_override("v_separation", 8)
	_card_container.size_flags_horizontal = Control.SIZE_EXPAND_FILL
	scroll.add_child(_card_container)
	# Load initial category
	_switch_category(BuildingRegistry.Category.RESIDENTIAL)

func _switch_category(cat: int) -> void:
	_current_category = cat
	# Update tab highlights
	for i in range(_category_buttons.size()):
		var btn = _category_buttons[i]
		if CATEGORIES[i]["cat"] == cat:
			btn.modulate = Color(1.0, 0.9, 0.5)
		else:
			btn.modulate = Color.WHITE
	# Clear cards
	for child in _card_container.get_children():
		child.queue_free()
	# Load buildings for this category
	var buildings = BuildingRegistry.get_all_by_category(cat)
	for btype in buildings:
		_create_building_card(btype)

func _create_building_card(building_type: String) -> void:
	var card = PanelContainer.new()
	card.custom_minimum_size = Vector2(140, 120)
	var sb = StyleBoxFlat.new()
	var is_unlocked = ProgressionManager.is_unlocked(building_type)
	if is_unlocked:
		sb.bg_color = Color(0.18, 0.2, 0.28)
	else:
		sb.bg_color = Color(0.12, 0.12, 0.15)
	sb.corner_radius_bottom_left = 8
	sb.corner_radius_bottom_right = 8
	sb.corner_radius_top_left = 8
	sb.corner_radius_top_right = 8
	sb.content_margin_left = 6
	sb.content_margin_right = 6
	sb.content_margin_top = 6
	sb.content_margin_bottom = 6
	card.add_theme_stylebox_override("panel", sb)
	var vbox = VBoxContainer.new()
	vbox.add_theme_constant_override("separation", 3)
	card.add_child(vbox)
	# Building icon (small texture preview)
	var icon_container = CenterContainer.new()
	icon_container.custom_minimum_size = Vector2(0, 45)
	var icon = TextureRect.new()
	icon.texture = BuildingRegistry.get_building_texture(building_type)
	icon.stretch_mode = TextureRect.STRETCH_KEEP_ASPECT_CENTERED
	icon.custom_minimum_size = Vector2(50, 40)
	if not is_unlocked:
		icon.modulate = Color(0.3, 0.3, 0.35)
	icon_container.add_child(icon)
	vbox.add_child(icon_container)
	# Name
	var name_label = Label.new()
	name_label.text = BuildingRegistry.get_building_name(building_type)
	name_label.add_theme_font_size_override("font_size", 11)
	name_label.add_theme_color_override("font_color", Color.WHITE if is_unlocked else Color(0.4, 0.4, 0.45))
	name_label.horizontal_alignment = HORIZONTAL_ALIGNMENT_CENTER
	vbox.add_child(name_label)
	# Cost
	var cost_label = Label.new()
	cost_label.add_theme_font_size_override("font_size", 10)
	if is_unlocked:
		var cost = GameEconomy.get_cost(building_type)
		cost_label.text = "$" + str(int(cost))
		var income = GameEconomy.get_income_display(building_type)
		if income > 0:
			cost_label.text += " | +$" + str(int(income)) + "/m"
		cost_label.add_theme_color_override("font_color", Color(0.5, 0.9, 0.5))
	else:
		cost_label.text = "🔒 " + ProgressionManager.get_unlock_requirement(building_type)
		cost_label.add_theme_color_override("font_color", Color(0.5, 0.5, 0.55))
	cost_label.horizontal_alignment = HORIZONTAL_ALIGNMENT_CENTER
	vbox.add_child(cost_label)
	_card_container.add_child(card)
	# Click handler
	if is_unlocked:
		card.gui_input.connect(func(event):
			if event is InputEventMouseButton and event.pressed and event.button_index == MOUSE_BUTTON_LEFT:
				AudioManager.play_ui_click()
				_select_building(building_type)
		)
		card.mouse_default_cursor_shape = Control.CURSOR_POINTING_HAND

func _select_building(building_type: String) -> void:
	building_selected.emit(building_type)
	hide_menu()

func show_menu() -> void:
	_is_visible = true
	visible = true
	# Refresh cards to update affordability
	_switch_category(_current_category)

func hide_menu() -> void:
	_is_visible = false
	visible = false
	menu_closed.emit()
