extends Control
class_name SettingsPanel
## SettingsPanel — Music/SFX volumes, toggles (grid, citizens, income popups), reset with confirmation.

signal panel_closed()
signal grid_toggled(show: bool)
signal citizens_toggled(show: bool)
signal income_popups_toggled(show: bool)

var _panel: PanelContainer
var _close_btn: Button
var _music_slider: HSlider
var _sfx_slider: HSlider
var _grid_toggle: CheckButton
var _citizens_toggle: CheckButton
var _income_toggle: CheckButton
var _reset_btn: Button
var _confirm_dialog: Control

var show_grid: bool = true
var show_citizens: bool = true
var show_income_popups: bool = true

func _ready() -> void:
	set_anchors_preset(Control.PRESET_FULL_RECT)
	mouse_filter = Control.MOUSE_FILTER_IGNORE
	_build_ui()
	visible = false

func _build_ui() -> void:
	# Overlay
	var overlay = ColorRect.new()
	overlay.color = Color(0, 0, 0, 0.4)
	overlay.set_anchors_preset(Control.PRESET_FULL_RECT)
	overlay.mouse_filter = Control.MOUSE_FILTER_STOP
	overlay.gui_input.connect(func(event):
		if event is InputEventMouseButton and event.pressed:
			hide_panel()
	)
	add_child(overlay)

	_panel = PanelContainer.new()
	_panel.set_anchors_preset(Control.PRESET_CENTER)
	_panel.custom_minimum_size = Vector2(360, 0)
	_panel.grow_horizontal = Control.GROW_DIRECTION_BOTH
	_panel.grow_vertical = Control.GROW_DIRECTION_BOTH
	var sb = StyleBoxFlat.new()
	sb.bg_color = Color(0.1, 0.12, 0.18, 0.97)
	sb.corner_radius_bottom_left = 12
	sb.corner_radius_bottom_right = 12
	sb.corner_radius_top_left = 12
	sb.corner_radius_top_right = 12
	sb.content_margin_left = 20
	sb.content_margin_right = 20
	sb.content_margin_top = 14
	sb.content_margin_bottom = 14
	_panel.add_theme_stylebox_override("panel", sb)
	add_child(_panel)

	var vbox = VBoxContainer.new()
	vbox.add_theme_constant_override("separation", 12)
	_panel.add_child(vbox)

	# Header
	var header = HBoxContainer.new()
	var title = Label.new()
	title.text = "⚙ Settings"
	title.add_theme_font_size_override("font_size", 18)
	title.add_theme_color_override("font_color", Color.WHITE)
	title.size_flags_horizontal = Control.SIZE_EXPAND_FILL
	header.add_child(title)
	_close_btn = Button.new()
	_close_btn.text = "✕"
	_close_btn.custom_minimum_size = Vector2(28, 28)
	_close_btn.pressed.connect(func(): hide_panel())
	header.add_child(_close_btn)
	vbox.add_child(header)

	# Audio section
	var audio_label = Label.new()
	audio_label.text = "Audio"
	audio_label.add_theme_font_size_override("font_size", 14)
	audio_label.add_theme_color_override("font_color", Color(0.7, 0.75, 0.9))
	vbox.add_child(audio_label)

	# Music volume
	_music_slider = _add_slider_row(vbox, "🎵 Music", AudioManager.music_volume)
	_music_slider.value_changed.connect(func(val): AudioManager.set_music_volume(val))

	# SFX volume
	_sfx_slider = _add_slider_row(vbox, "🔊 Sound FX", AudioManager.sfx_volume)
	_sfx_slider.value_changed.connect(func(val): AudioManager.set_sfx_volume(val))

	# Display section
	var sep = HSeparator.new()
	vbox.add_child(sep)
	var display_label = Label.new()
	display_label.text = "Display"
	display_label.add_theme_font_size_override("font_size", 14)
	display_label.add_theme_color_override("font_color", Color(0.7, 0.75, 0.9))
	vbox.add_child(display_label)

	# Toggles
	_grid_toggle = _add_toggle_row(vbox, "Show Grid Lines", show_grid)
	_grid_toggle.toggled.connect(func(val):
		show_grid = val
		grid_toggled.emit(val)
	)
	_citizens_toggle = _add_toggle_row(vbox, "Show Citizens", show_citizens)
	_citizens_toggle.toggled.connect(func(val):
		show_citizens = val
		citizens_toggled.emit(val)
	)
	_income_toggle = _add_toggle_row(vbox, "Income Popups", show_income_popups)
	_income_toggle.toggled.connect(func(val):
		show_income_popups = val
		income_popups_toggled.emit(val)
	)

	# Danger zone
	var sep2 = HSeparator.new()
	vbox.add_child(sep2)
	_reset_btn = Button.new()
	_reset_btn.text = "🗑 Reset Game"
	_reset_btn.custom_minimum_size = Vector2(0, 38)
	var reset_sb = StyleBoxFlat.new()
	reset_sb.bg_color = Color(0.5, 0.15, 0.15)
	reset_sb.corner_radius_bottom_left = 6
	reset_sb.corner_radius_bottom_right = 6
	reset_sb.corner_radius_top_left = 6
	reset_sb.corner_radius_top_right = 6
	_reset_btn.add_theme_stylebox_override("normal", reset_sb)
	_reset_btn.pressed.connect(_show_confirm_dialog)
	vbox.add_child(_reset_btn)

	# Confirmation dialog (hidden by default)
	_build_confirm_dialog()

func _add_slider_row(parent: VBoxContainer, label_text: String, initial_value: float) -> HSlider:
	var hbox = HBoxContainer.new()
	hbox.add_theme_constant_override("separation", 10)
	var lbl = Label.new()
	lbl.text = label_text
	lbl.add_theme_font_size_override("font_size", 13)
	lbl.add_theme_color_override("font_color", Color(0.8, 0.8, 0.85))
	lbl.custom_minimum_size = Vector2(120, 0)
	hbox.add_child(lbl)
	var slider = HSlider.new()
	slider.min_value = 0.0
	slider.max_value = 1.0
	slider.step = 0.05
	slider.value = initial_value
	slider.size_flags_horizontal = Control.SIZE_EXPAND_FILL
	slider.custom_minimum_size = Vector2(140, 0)
	hbox.add_child(slider)
	var val_lbl = Label.new()
	val_lbl.text = str(int(initial_value * 100)) + "%"
	val_lbl.add_theme_font_size_override("font_size", 12)
	val_lbl.add_theme_color_override("font_color", Color(0.6, 0.6, 0.65))
	val_lbl.custom_minimum_size = Vector2(40, 0)
	slider.value_changed.connect(func(v): val_lbl.text = str(int(v * 100)) + "%")
	hbox.add_child(val_lbl)
	parent.add_child(hbox)
	return slider

func _add_toggle_row(parent: VBoxContainer, label_text: String, initial_value: bool) -> CheckButton:
	var hbox = HBoxContainer.new()
	var lbl = Label.new()
	lbl.text = label_text
	lbl.add_theme_font_size_override("font_size", 13)
	lbl.add_theme_color_override("font_color", Color(0.8, 0.8, 0.85))
	lbl.size_flags_horizontal = Control.SIZE_EXPAND_FILL
	hbox.add_child(lbl)
	var toggle = CheckButton.new()
	toggle.button_pressed = initial_value
	hbox.add_child(toggle)
	parent.add_child(hbox)
	return toggle

func _build_confirm_dialog() -> void:
	_confirm_dialog = Control.new()
	_confirm_dialog.set_anchors_preset(Control.PRESET_FULL_RECT)
	_confirm_dialog.visible = false
	add_child(_confirm_dialog)
	var bg = ColorRect.new()
	bg.color = Color(0, 0, 0, 0.6)
	bg.set_anchors_preset(Control.PRESET_FULL_RECT)
	bg.mouse_filter = Control.MOUSE_FILTER_STOP
	_confirm_dialog.add_child(bg)
	var dialog_panel = PanelContainer.new()
	dialog_panel.set_anchors_preset(Control.PRESET_CENTER)
	dialog_panel.custom_minimum_size = Vector2(280, 0)
	dialog_panel.grow_horizontal = Control.GROW_DIRECTION_BOTH
	dialog_panel.grow_vertical = Control.GROW_DIRECTION_BOTH
	var dsb = StyleBoxFlat.new()
	dsb.bg_color = Color(0.15, 0.15, 0.2)
	dsb.corner_radius_bottom_left = 10
	dsb.corner_radius_bottom_right = 10
	dsb.corner_radius_top_left = 10
	dsb.corner_radius_top_right = 10
	dsb.content_margin_left = 20
	dsb.content_margin_right = 20
	dsb.content_margin_top = 20
	dsb.content_margin_bottom = 20
	dialog_panel.add_theme_stylebox_override("panel", dsb)
	_confirm_dialog.add_child(dialog_panel)
	var dvbox = VBoxContainer.new()
	dvbox.add_theme_constant_override("separation", 16)
	dialog_panel.add_child(dvbox)
	var warn = Label.new()
	warn.text = "Are you sure you want to\nreset your entire game?\nThis cannot be undone!"
	warn.add_theme_font_size_override("font_size", 14)
	warn.add_theme_color_override("font_color", Color(0.9, 0.4, 0.4))
	warn.horizontal_alignment = HORIZONTAL_ALIGNMENT_CENTER
	dvbox.add_child(warn)
	var btn_hbox = HBoxContainer.new()
	btn_hbox.add_theme_constant_override("separation", 12)
	dvbox.add_child(btn_hbox)
	var cancel_btn = Button.new()
	cancel_btn.text = "Cancel"
	cancel_btn.size_flags_horizontal = Control.SIZE_EXPAND_FILL
	cancel_btn.custom_minimum_size = Vector2(0, 34)
	cancel_btn.pressed.connect(func(): _confirm_dialog.visible = false)
	btn_hbox.add_child(cancel_btn)
	var confirm_btn = Button.new()
	confirm_btn.text = "Reset"
	confirm_btn.size_flags_horizontal = Control.SIZE_EXPAND_FILL
	confirm_btn.custom_minimum_size = Vector2(0, 34)
	var confirm_sb = StyleBoxFlat.new()
	confirm_sb.bg_color = Color(0.6, 0.15, 0.15)
	confirm_sb.corner_radius_bottom_left = 4
	confirm_sb.corner_radius_bottom_right = 4
	confirm_sb.corner_radius_top_left = 4
	confirm_sb.corner_radius_top_right = 4
	confirm_btn.add_theme_stylebox_override("normal", confirm_sb)
	confirm_btn.pressed.connect(_on_reset_confirmed)
	btn_hbox.add_child(confirm_btn)

func _show_confirm_dialog() -> void:
	_confirm_dialog.visible = true

func _on_reset_confirmed() -> void:
	_confirm_dialog.visible = false
	SaveManager.delete_save(SaveManager.current_slot)
	GameState.reset_game()
	hide_panel()

func show_panel() -> void:
	visible = true
	_music_slider.value = AudioManager.music_volume
	_sfx_slider.value = AudioManager.sfx_volume

func hide_panel() -> void:
	visible = false
	panel_closed.emit()
