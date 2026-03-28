extends Control
class_name TopBar
## TopBar — Shows money, population, happiness, time, and settings button.

signal settings_pressed()

var _money_label: Label
var _population_label: Label
var _happiness_label: Label
var _time_label: Label
var _income_label: Label
var _settings_btn: Button
var _displayed_money: float = 0.0

func _ready() -> void:
	set_anchors_preset(Control.PRESET_FULL_RECT)
	mouse_filter = Control.MOUSE_FILTER_IGNORE
	_build_ui()
	GameState.money_changed.connect(_on_money_changed)
	GameState.population_changed.connect(_on_population_changed)
	GameState.happiness_changed.connect(_on_happiness_changed)
	TimeManager.time_updated.connect(_on_time_updated)
	_displayed_money = GameState.money

func _build_ui() -> void:
	# Background panel
	var panel = PanelContainer.new()
	panel.set_anchors_preset(Control.PRESET_TOP_WIDE)
	panel.size = Vector2(0, 44)
	var sb = StyleBoxFlat.new()
	sb.bg_color = Color(0.1, 0.12, 0.18, 0.85)
	sb.content_margin_left = 10
	sb.content_margin_right = 10
	sb.content_margin_top = 4
	sb.content_margin_bottom = 4
	panel.add_theme_stylebox_override("panel", sb)
	add_child(panel)
	var hbox = HBoxContainer.new()
	hbox.add_theme_constant_override("separation", 20)
	panel.add_child(hbox)
	# Money
	var money_box = HBoxContainer.new()
	money_box.add_theme_constant_override("separation", 4)
	var money_icon = Label.new()
	money_icon.text = "💰"
	money_icon.add_theme_font_size_override("font_size", 18)
	money_box.add_child(money_icon)
	_money_label = Label.new()
	_money_label.text = "$10,000"
	_money_label.add_theme_color_override("font_color", Color(0.3, 1.0, 0.4))
	_money_label.add_theme_font_size_override("font_size", 16)
	money_box.add_child(_money_label)
	hbox.add_child(money_box)
	# Income
	_income_label = Label.new()
	_income_label.text = "(+$0/min)"
	_income_label.add_theme_color_override("font_color", Color(0.6, 0.9, 0.6))
	_income_label.add_theme_font_size_override("font_size", 12)
	hbox.add_child(_income_label)
	# Population
	var pop_box = HBoxContainer.new()
	pop_box.add_theme_constant_override("separation", 4)
	var pop_icon = Label.new()
	pop_icon.text = "👥"
	pop_icon.add_theme_font_size_override("font_size", 18)
	pop_box.add_child(pop_icon)
	_population_label = Label.new()
	_population_label.text = "0"
	_population_label.add_theme_color_override("font_color", Color.WHITE)
	_population_label.add_theme_font_size_override("font_size", 16)
	pop_box.add_child(_population_label)
	hbox.add_child(pop_box)
	# Happiness
	_happiness_label = Label.new()
	_happiness_label.text = "😊"
	_happiness_label.add_theme_font_size_override("font_size", 20)
	hbox.add_child(_happiness_label)
	# Spacer
	var spacer = Control.new()
	spacer.size_flags_horizontal = Control.SIZE_EXPAND_FILL
	hbox.add_child(spacer)
	# Time / Day
	var time_box = HBoxContainer.new()
	time_box.add_theme_constant_override("separation", 8)
	_time_label = Label.new()
	_time_label.text = "Day 1 | 06:00"
	_time_label.add_theme_color_override("font_color", Color(0.8, 0.85, 1.0))
	_time_label.add_theme_font_size_override("font_size", 14)
	time_box.add_child(_time_label)
	hbox.add_child(time_box)
	# Settings button
	_settings_btn = Button.new()
	_settings_btn.text = "⚙"
	_settings_btn.add_theme_font_size_override("font_size", 18)
	_settings_btn.custom_minimum_size = Vector2(36, 36)
	_settings_btn.pressed.connect(func(): settings_pressed.emit())
	hbox.add_child(_settings_btn)

func _process(delta: float) -> void:
	# Smooth money counter
	if abs(_displayed_money - GameState.money) > 0.5:
		_displayed_money = lerpf(_displayed_money, GameState.money, delta * 5.0)
		_money_label.text = "$" + _format_number(int(_displayed_money))
	# Update net income display
	var net = GameState.get_net_income()
	var sign_str = "+" if net >= 0 else ""
	_income_label.text = "(%s$%d/min)" % [sign_str, int(net)]
	_income_label.add_theme_color_override("font_color", Color(0.6, 0.9, 0.6) if net >= 0 else Color(1.0, 0.5, 0.5))

func _on_money_changed(_new_amount: float) -> void:
	pass  # Handled in _process for smooth animation

func _on_population_changed(new_pop: int) -> void:
	_population_label.text = str(new_pop)

func _on_happiness_changed(new_avg: float) -> void:
	if new_avg > 0.7:
		_happiness_label.text = "😊"
	elif new_avg > 0.4:
		_happiness_label.text = "😐"
	else:
		_happiness_label.text = "😟"

func _on_time_updated(_game_time: float) -> void:
	_time_label.text = "Day %d | %s" % [GameState.game_day, TimeManager.get_time_string()]

func _format_number(num: int) -> String:
	var s = str(abs(num))
	var result = ""
	var count = 0
	for i in range(s.length() - 1, -1, -1):
		if count > 0 and count % 3 == 0:
			result = "," + result
		result = s[i] + result
		count += 1
	if num < 0:
		result = "-" + result
	return result
