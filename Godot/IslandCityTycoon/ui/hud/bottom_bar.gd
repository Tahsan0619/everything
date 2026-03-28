extends Control
class_name BottomBar
## BottomBar — Build, Bulldoze, Stats, Speed buttons.

signal build_pressed()
signal bulldoze_pressed()
signal stats_pressed()
signal speed_changed(speed: float)

var _build_btn: Button
var _bulldoze_btn: Button
var _stats_btn: Button
var _speed_btn: Button
var _current_speed_idx: int = 0
const SPEEDS: Array[float] = [1.0, 2.0, 3.0]
const SPEED_LABELS: Array[String] = ["1x", "2x", "3x"]

func _ready() -> void:
	set_anchors_preset(Control.PRESET_FULL_RECT)
	mouse_filter = Control.MOUSE_FILTER_IGNORE
	_build_ui()
	set_process_input(true)
	GameState.mode_changed.connect(_on_mode_changed)

func _build_ui() -> void:
	# Background
	var panel = PanelContainer.new()
	panel.set_anchors_preset(Control.PRESET_BOTTOM_WIDE)
	panel.position.y = -54
	panel.size = Vector2(0, 54)
	panel.anchor_top = 1.0
	panel.anchor_bottom = 1.0
	panel.offset_top = -54
	panel.offset_bottom = 0
	var sb = StyleBoxFlat.new()
	sb.bg_color = Color(0.1, 0.12, 0.18, 0.85)
	sb.content_margin_left = 10
	sb.content_margin_right = 10
	sb.content_margin_top = 6
	sb.content_margin_bottom = 6
	panel.add_theme_stylebox_override("panel", sb)
	add_child(panel)
	var hbox = HBoxContainer.new()
	hbox.add_theme_constant_override("separation", 15)
	hbox.alignment = BoxContainer.ALIGNMENT_CENTER
	panel.add_child(hbox)
	# Spacer left
	var spacer_l = Control.new()
	spacer_l.size_flags_horizontal = Control.SIZE_EXPAND_FILL
	hbox.add_child(spacer_l)
	# Build button
	_build_btn = _create_button("🏗 Build", Color(0.2, 0.5, 0.8))
	_build_btn.pressed.connect(func(): build_pressed.emit())
	hbox.add_child(_build_btn)
	# Bulldoze button
	_bulldoze_btn = _create_button("🔨 Demolish", Color(0.8, 0.3, 0.2))
	_bulldoze_btn.pressed.connect(func(): bulldoze_pressed.emit())
	hbox.add_child(_bulldoze_btn)
	# Stats button
	_stats_btn = _create_button("📊 Stats", Color(0.5, 0.5, 0.7))
	_stats_btn.pressed.connect(func(): stats_pressed.emit())
	hbox.add_child(_stats_btn)
	# Speed button
	_speed_btn = _create_button("⏩ 1x", Color(0.55, 0.55, 0.4))
	_speed_btn.pressed.connect(_on_speed_pressed)
	hbox.add_child(_speed_btn)
	# Spacer right
	var spacer_r = Control.new()
	spacer_r.size_flags_horizontal = Control.SIZE_EXPAND_FILL
	hbox.add_child(spacer_r)

func _create_button(text: String, color: Color) -> Button:
	var btn = Button.new()
	btn.text = text
	btn.custom_minimum_size = Vector2(100, 38)
	btn.add_theme_font_size_override("font_size", 14)
	var sb_normal = StyleBoxFlat.new()
	sb_normal.bg_color = color
	sb_normal.corner_radius_bottom_left = 6
	sb_normal.corner_radius_bottom_right = 6
	sb_normal.corner_radius_top_left = 6
	sb_normal.corner_radius_top_right = 6
	sb_normal.content_margin_left = 10
	sb_normal.content_margin_right = 10
	btn.add_theme_stylebox_override("normal", sb_normal)
	var sb_hover = sb_normal.duplicate()
	sb_hover.bg_color = color.lightened(0.2)
	btn.add_theme_stylebox_override("hover", sb_hover)
	var sb_pressed = sb_normal.duplicate()
	sb_pressed.bg_color = color.darkened(0.2)
	btn.add_theme_stylebox_override("pressed", sb_pressed)
	return btn

func _on_speed_pressed() -> void:
	AudioManager.play_ui_click()
	_current_speed_idx = (_current_speed_idx + 1) % SPEEDS.size()
	_speed_btn.text = "⏩ " + SPEED_LABELS[_current_speed_idx]
	speed_changed.emit(SPEEDS[_current_speed_idx])

func _input(event: InputEvent) -> void:
	if event is InputEventKey and event.pressed and not event.echo:
		match event.keycode:
			KEY_B:
				if not event.ctrl_pressed:
					build_pressed.emit()
					get_viewport().set_input_as_handled()
			KEY_X:
				if not event.ctrl_pressed:
					bulldoze_pressed.emit()
					get_viewport().set_input_as_handled()
			KEY_SPACE:
				GameState.is_paused = not GameState.is_paused
				get_viewport().set_input_as_handled()
			KEY_1:
				_current_speed_idx = 0
				_speed_btn.text = "⏩ 1x"
				speed_changed.emit(1.0)
			KEY_2:
				_current_speed_idx = 1
				_speed_btn.text = "⏩ 2x"
				speed_changed.emit(2.0)
			KEY_3:
				_current_speed_idx = 2
				_speed_btn.text = "⏩ 3x"
				speed_changed.emit(3.0)

func _on_mode_changed(new_mode: int) -> void:
	if new_mode == GameState.GameMode.BULLDOZE:
		_bulldoze_btn.text = "🔨 [ACTIVE]"
	else:
		_bulldoze_btn.text = "🔨 Demolish"
