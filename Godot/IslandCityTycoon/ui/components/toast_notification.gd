extends Control
class_name ToastNotification
## ToastNotification — Slide-in notification from top. Used for milestone/building unlocks.

var _queue: Array[Dictionary] = []
var _is_showing: bool = false
var _panel: PanelContainer
var _icon_label: Label
var _text_label: Label
var _sub_label: Label

func _ready() -> void:
	set_anchors_preset(Control.PRESET_FULL_RECT)
	mouse_filter = Control.MOUSE_FILTER_IGNORE
	_build_ui()
	visible = false
	ProgressionManager.building_unlocked.connect(_on_building_unlocked)
	ProgressionManager.milestone_reached.connect(_on_milestone_reached)

func _build_ui() -> void:
	_panel = PanelContainer.new()
	_panel.set_anchors_preset(Control.PRESET_CENTER_TOP)
	_panel.custom_minimum_size = Vector2(280, 0)
	_panel.grow_horizontal = Control.GROW_DIRECTION_BOTH
	_panel.offset_top = 6
	var sb = StyleBoxFlat.new()
	sb.bg_color = Color(0.15, 0.18, 0.08, 0.95)
	sb.corner_radius_bottom_left = 10
	sb.corner_radius_bottom_right = 10
	sb.corner_radius_top_left = 10
	sb.corner_radius_top_right = 10
	sb.border_color = Color(0.85, 0.75, 0.2, 0.8)
	sb.border_width_left = 2
	sb.border_width_right = 2
	sb.border_width_top = 2
	sb.border_width_bottom = 2
	sb.content_margin_left = 16
	sb.content_margin_right = 16
	sb.content_margin_top = 10
	sb.content_margin_bottom = 10
	_panel.add_theme_stylebox_override("panel", sb)
	add_child(_panel)

	var hbox = HBoxContainer.new()
	hbox.add_theme_constant_override("separation", 12)
	_panel.add_child(hbox)

	_icon_label = Label.new()
	_icon_label.add_theme_font_size_override("font_size", 28)
	hbox.add_child(_icon_label)

	var text_vbox = VBoxContainer.new()
	text_vbox.add_theme_constant_override("separation", 2)
	hbox.add_child(text_vbox)

	_text_label = Label.new()
	_text_label.add_theme_font_size_override("font_size", 15)
	_text_label.add_theme_color_override("font_color", Color(1.0, 0.95, 0.6))
	text_vbox.add_child(_text_label)

	_sub_label = Label.new()
	_sub_label.add_theme_font_size_override("font_size", 11)
	_sub_label.add_theme_color_override("font_color", Color(0.7, 0.7, 0.75))
	text_vbox.add_child(_sub_label)

func _on_building_unlocked(building_type: String) -> void:
	var building_name = BuildingRegistry.get_building_name(building_type)
	_enqueue({
		"icon": "🔓",
		"text": "UNLOCKED!",
		"sub": building_name + " is now available to build",
	})

func _on_milestone_reached(milestone_id: String) -> void:
	_enqueue({
		"icon": "🏆",
		"text": "Milestone!",
		"sub": milestone_id.replace("_", " ").capitalize(),
	})

func show_toast(icon: String, text: String, sub_text: String = "") -> void:
	_enqueue({"icon": icon, "text": text, "sub": sub_text})

func _enqueue(data: Dictionary) -> void:
	_queue.append(data)
	if not _is_showing:
		_show_next()

func _show_next() -> void:
	if _queue.is_empty():
		_is_showing = false
		return
	_is_showing = true
	var data = _queue.pop_front()
	_icon_label.text = data.get("icon", "⭐")
	_text_label.text = data.get("text", "")
	_sub_label.text = data.get("sub", "")
	_sub_label.visible = not data.get("sub", "").is_empty()
	# Slide in from top
	visible = true
	_panel.modulate.a = 0.0
	_panel.position.y = -60
	var tween = create_tween()
	tween.set_parallel(true)
	tween.tween_property(_panel, "modulate:a", 1.0, 0.25)
	tween.tween_property(_panel, "position:y", 0.0, 0.25).set_ease(Tween.EASE_OUT)
	# Hold for 3 seconds
	tween.chain().tween_interval(3.0)
	# Slide out
	tween.chain().set_parallel(true)
	tween.tween_property(_panel, "modulate:a", 0.0, 0.3)
	tween.tween_property(_panel, "position:y", -60.0, 0.3)
	tween.chain().tween_callback(func():
		visible = false
		_show_next()
	)
	AudioManager.play_sfx(AudioManager.SFX.UNLOCK)
