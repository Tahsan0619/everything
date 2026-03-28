extends Control
class_name EventBanner
## EventBanner — Full-width banner at top showing active events with icon, description, countdown.

var _banner_panel: PanelContainer
var _icon_label: Label
var _desc_label: Label
var _timer_label: Label
var _active_tween: Tween

func _ready() -> void:
	set_anchors_preset(Control.PRESET_FULL_RECT)
	mouse_filter = Control.MOUSE_FILTER_IGNORE
	_build_ui()
	visible = false
	EventManager.event_started.connect(_on_event_started)
	EventManager.event_ended.connect(_on_event_ended)

func _build_ui() -> void:
	_banner_panel = PanelContainer.new()
	_banner_panel.set_anchors_preset(Control.PRESET_TOP_WIDE)
	_banner_panel.offset_top = 48
	_banner_panel.offset_bottom = 88
	_banner_panel.offset_left = 20
	_banner_panel.offset_right = -20
	var sb = StyleBoxFlat.new()
	sb.bg_color = Color(0.15, 0.12, 0.25, 0.92)
	sb.corner_radius_bottom_left = 10
	sb.corner_radius_bottom_right = 10
	sb.corner_radius_top_left = 10
	sb.corner_radius_top_right = 10
	sb.border_color = Color(0.5, 0.4, 0.8, 0.7)
	sb.border_width_left = 2
	sb.border_width_right = 2
	sb.border_width_top = 2
	sb.border_width_bottom = 2
	sb.content_margin_left = 16
	sb.content_margin_right = 16
	sb.content_margin_top = 6
	sb.content_margin_bottom = 6
	_banner_panel.add_theme_stylebox_override("panel", sb)
	add_child(_banner_panel)

	var hbox = HBoxContainer.new()
	hbox.add_theme_constant_override("separation", 10)
	_banner_panel.add_child(hbox)

	_icon_label = Label.new()
	_icon_label.add_theme_font_size_override("font_size", 22)
	hbox.add_child(_icon_label)

	_desc_label = Label.new()
	_desc_label.add_theme_font_size_override("font_size", 13)
	_desc_label.add_theme_color_override("font_color", Color.WHITE)
	_desc_label.size_flags_horizontal = Control.SIZE_EXPAND_FILL
	hbox.add_child(_desc_label)

	_timer_label = Label.new()
	_timer_label.add_theme_font_size_override("font_size", 12)
	_timer_label.add_theme_color_override("font_color", Color(0.7, 0.7, 0.8))
	hbox.add_child(_timer_label)

	# Tap to dismiss
	_banner_panel.gui_input.connect(func(event):
		if event is InputEventMouseButton and event.pressed:
			_dismiss()
	)

func _on_event_started(event_data: Dictionary) -> void:
	var event_icons = {
		"tax_bonus": "💰",
		"tourism_boom": "🏖",
		"storm": "⛈",
		"building_fire": "🔥",
		"festival": "🎉",
		"recession": "📉",
	}
	var event_id = event_data.get("id", "")
	_icon_label.text = event_icons.get(event_id, "⚡")
	_desc_label.text = event_data.get("name", "Event") + " — " + event_data.get("description", "")
	# Set banner color based on event type
	var panel_sb = _banner_panel.get_theme_stylebox("panel") as StyleBoxFlat
	if event_data.get("type", "positive") == "positive":
		panel_sb.bg_color = Color(0.1, 0.2, 0.12, 0.92)
		panel_sb.border_color = Color(0.3, 0.7, 0.3, 0.7)
	else:
		panel_sb.bg_color = Color(0.25, 0.1, 0.1, 0.92)
		panel_sb.border_color = Color(0.7, 0.3, 0.3, 0.7)
	# Slide in animation
	visible = true
	_banner_panel.modulate.a = 0.0
	_banner_panel.position.y = -40
	if _active_tween:
		_active_tween.kill()
	_active_tween = create_tween().set_parallel(true)
	_active_tween.tween_property(_banner_panel, "modulate:a", 1.0, 0.3)
	_active_tween.tween_property(_banner_panel, "position:y", 0.0, 0.3).set_ease(Tween.EASE_OUT)
	AudioManager.play_sfx(AudioManager.SFX.EVENT_NOTIFICATION)

func _on_event_ended(_event_data: Dictionary) -> void:
	_dismiss()

func _process(delta: float) -> void:
	if not visible:
		return
	# Update countdown timer
	var remaining = EventManager.get_active_event_remaining()
	if remaining > 0:
		var minutes = int(remaining) / 60
		var seconds = int(remaining) % 60
		_timer_label.text = "%d:%02d" % [minutes, seconds]
	else:
		_timer_label.text = ""

func _dismiss() -> void:
	if _active_tween:
		_active_tween.kill()
	_active_tween = create_tween().set_parallel(true)
	_active_tween.tween_property(_banner_panel, "modulate:a", 0.0, 0.2)
	_active_tween.tween_property(_banner_panel, "position:y", -40.0, 0.2)
	_active_tween.chain().tween_callback(func(): visible = false)
