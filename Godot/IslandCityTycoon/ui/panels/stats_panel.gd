extends Control
class_name StatsPanel
## StatsPanel — Full stats overview with charts drawn via _draw().

signal panel_closed()

var _panel: PanelContainer
var _close_btn: Button
var _chart_area: Control
var _tab_buttons: Array[Button] = []
var _current_tab: int = 0

# Data tracking
var _income_history: Array[float] = []
var _population_history: Array[int] = []
var _happiness_history: Array[float] = []
var _max_history: int = 60

const TAB_NAMES: Array[String] = ["Overview", "Income", "Population", "Happiness"]

func _ready() -> void:
	set_anchors_preset(Control.PRESET_FULL_RECT)
	mouse_filter = Control.MOUSE_FILTER_IGNORE
	_build_ui()
	visible = false
	# Collect stats periodically
	var timer = Timer.new()
	timer.wait_time = 10.0
	timer.autostart = true
	timer.timeout.connect(_collect_stats)
	add_child(timer)
	_collect_stats()

func _collect_stats() -> void:
	_income_history.append(GameEconomy.get_total_income())
	_population_history.append(GameState.population)
	_happiness_history.append(GameState.happiness)
	if _income_history.size() > _max_history:
		_income_history.pop_front()
	if _population_history.size() > _max_history:
		_population_history.pop_front()
	if _happiness_history.size() > _max_history:
		_happiness_history.pop_front()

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
	_panel.custom_minimum_size = Vector2(500, 380)
	_panel.grow_horizontal = Control.GROW_DIRECTION_BOTH
	_panel.grow_vertical = Control.GROW_DIRECTION_BOTH
	var sb = StyleBoxFlat.new()
	sb.bg_color = Color(0.1, 0.12, 0.18, 0.97)
	sb.corner_radius_bottom_left = 12
	sb.corner_radius_bottom_right = 12
	sb.corner_radius_top_left = 12
	sb.corner_radius_top_right = 12
	sb.content_margin_left = 16
	sb.content_margin_right = 16
	sb.content_margin_top = 12
	sb.content_margin_bottom = 12
	_panel.add_theme_stylebox_override("panel", sb)
	add_child(_panel)

	var vbox = VBoxContainer.new()
	vbox.add_theme_constant_override("separation", 8)
	_panel.add_child(vbox)

	# Header
	var header = HBoxContainer.new()
	var title = Label.new()
	title.text = "📊 City Statistics"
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

	# Tab buttons
	var tab_hbox = HBoxContainer.new()
	tab_hbox.add_theme_constant_override("separation", 4)
	for i in range(TAB_NAMES.size()):
		var btn = Button.new()
		btn.text = TAB_NAMES[i]
		btn.add_theme_font_size_override("font_size", 12)
		btn.custom_minimum_size = Vector2(80, 28)
		var idx = i
		btn.pressed.connect(func(): _switch_tab(idx))
		tab_hbox.add_child(btn)
		_tab_buttons.append(btn)
	vbox.add_child(tab_hbox)

	# Chart/content area
	_chart_area = Control.new()
	_chart_area.size_flags_vertical = Control.SIZE_EXPAND_FILL
	_chart_area.size_flags_horizontal = Control.SIZE_EXPAND_FILL
	_chart_area.custom_minimum_size = Vector2(0, 250)
	_chart_area.draw.connect(_on_chart_draw)
	vbox.add_child(_chart_area)
	_switch_tab(0)

func _switch_tab(idx: int) -> void:
	_current_tab = idx
	for i in range(_tab_buttons.size()):
		_tab_buttons[i].modulate = Color(1.0, 0.9, 0.5) if i == idx else Color.WHITE
	_chart_area.queue_redraw()

func _on_chart_draw() -> void:
	var area = _chart_area
	var rect = Rect2(Vector2.ZERO, area.size)
	# Background
	area.draw_rect(rect, Color(0.08, 0.1, 0.14))
	match _current_tab:
		0: _draw_overview(area, rect)
		1: _draw_line_chart(area, rect, _income_history, Color(0.3, 0.8, 0.3), "$")
		2: _draw_line_chart(area, rect, _population_history.map(func(v): return float(v)), Color(0.3, 0.6, 1.0), "")
		3: _draw_line_chart(area, rect, _happiness_history, Color(1.0, 0.8, 0.2), "%")

func _draw_overview(area: Control, rect: Rect2) -> void:
	var left_margin: float = 16.0
	var y: float = 20.0
	var line_h: float = 26.0
	# Building count by category
	var cat_counts = _count_buildings_by_category()
	area.draw_string(ThemeDB.fallback_font, Vector2(left_margin, y), "Building Summary", HORIZONTAL_ALIGNMENT_LEFT, -1, 15, Color(0.8, 0.85, 1.0))
	y += line_h
	var categories = ["Residential", "Commercial", "Roads", "Decorations"]
	var cat_colors = [Color(0.4, 0.7, 1.0), Color(0.4, 0.9, 0.4), Color(0.7, 0.7, 0.7), Color(0.2, 0.8, 0.5)]
	var total_buildings = 0
	for i in range(categories.size()):
		var count = cat_counts.get(i, 0)
		total_buildings += count
		# Bar
		var bar_x = left_margin + 100
		var bar_width = rect.size.x - bar_x - 60
		var max_bar = max(cat_counts.values().max() if cat_counts.size() > 0 else 1, 1)
		var fill_w = (float(count) / float(max_bar)) * bar_width
		area.draw_string(ThemeDB.fallback_font, Vector2(left_margin, y), categories[i], HORIZONTAL_ALIGNMENT_LEFT, -1, 12, Color(0.7, 0.7, 0.75))
		area.draw_rect(Rect2(bar_x, y - 12, fill_w, 14), cat_colors[i] * Color(1, 1, 1, 0.7))
		area.draw_string(ThemeDB.fallback_font, Vector2(bar_x + fill_w + 4, y), str(count), HORIZONTAL_ALIGNMENT_LEFT, -1, 11, Color.WHITE)
		y += line_h
	y += 10
	area.draw_string(ThemeDB.fallback_font, Vector2(left_margin, y), "Total Buildings: " + str(total_buildings), HORIZONTAL_ALIGNMENT_LEFT, -1, 13, Color.WHITE)
	y += line_h
	# Economy summary
	area.draw_string(ThemeDB.fallback_font, Vector2(left_margin, y), "Economy", HORIZONTAL_ALIGNMENT_LEFT, -1, 15, Color(0.8, 0.85, 1.0))
	y += line_h
	area.draw_string(ThemeDB.fallback_font, Vector2(left_margin, y), "Money: $" + str(int(GameState.money)), HORIZONTAL_ALIGNMENT_LEFT, -1, 12, Color(0.5, 0.9, 0.5))
	y += line_h
	var net = GameEconomy.get_total_income() - GameEconomy.get_total_maintenance()
	var net_color = Color(0.5, 0.9, 0.5) if net >= 0 else Color(0.9, 0.4, 0.4)
	area.draw_string(ThemeDB.fallback_font, Vector2(left_margin, y), "Net Income: $" + str(int(net)) + "/min", HORIZONTAL_ALIGNMENT_LEFT, -1, 12, net_color)
	y += line_h
	# Land ownership
	var owned = _count_owned_tiles()
	var total = GameState.GRID_SIZE * GameState.GRID_SIZE
	area.draw_string(ThemeDB.fallback_font, Vector2(left_margin, y), "Land: " + str(owned) + "/" + str(total) + " tiles owned", HORIZONTAL_ALIGNMENT_LEFT, -1, 12, Color(0.7, 0.7, 0.75))

func _draw_line_chart(area: Control, rect: Rect2, data: Array, color: Color, suffix: String) -> void:
	if data.size() < 2:
		area.draw_string(ThemeDB.fallback_font, Vector2(rect.size.x / 2 - 60, rect.size.y / 2), "Collecting data...", HORIZONTAL_ALIGNMENT_LEFT, -1, 14, Color(0.5, 0.5, 0.55))
		return
	var margin = Vector2(50, 20)
	var chart_rect = Rect2(margin, rect.size - margin * 2)
	# Grid lines
	for i in range(5):
		var y_pos = chart_rect.position.y + chart_rect.size.y * (float(i) / 4.0)
		area.draw_line(Vector2(chart_rect.position.x, y_pos), Vector2(chart_rect.end.x, y_pos), Color(0.2, 0.22, 0.28), 1.0)
	# Find range
	var min_val: float = data.min()
	var max_val: float = data.max()
	if max_val == min_val:
		max_val = min_val + 1.0
	# Y-axis labels
	for i in range(5):
		var val = lerp(min_val, max_val, 1.0 - float(i) / 4.0)
		var y_pos = chart_rect.position.y + chart_rect.size.y * (float(i) / 4.0)
		var text = str(int(val)) + suffix
		area.draw_string(ThemeDB.fallback_font, Vector2(4, y_pos + 4), text, HORIZONTAL_ALIGNMENT_LEFT, -1, 10, Color(0.5, 0.5, 0.55))
	# Line
	var points: PackedVector2Array = []
	for i in range(data.size()):
		var x = chart_rect.position.x + (float(i) / float(data.size() - 1)) * chart_rect.size.x
		var normalized = (data[i] - min_val) / (max_val - min_val)
		var y = chart_rect.end.y - normalized * chart_rect.size.y
		points.append(Vector2(x, y))
	if points.size() >= 2:
		area.draw_polyline(points, color, 2.0, true)
		# Fill under the line
		var fill_points: PackedVector2Array = points.duplicate()
		fill_points.append(Vector2(points[-1].x, chart_rect.end.y))
		fill_points.append(Vector2(points[0].x, chart_rect.end.y))
		area.draw_colored_polygon(fill_points, color * Color(1, 1, 1, 0.15))
	# Latest value label
	if data.size() > 0:
		var latest = str(int(data[-1])) + suffix
		area.draw_string(ThemeDB.fallback_font, Vector2(chart_rect.end.x + 4, points[-1].y + 4), latest, HORIZONTAL_ALIGNMENT_LEFT, -1, 11, color)

func _count_buildings_by_category() -> Dictionary:
	var counts: Dictionary = {}
	for x in range(GameState.GRID_SIZE):
		for y in range(GameState.GRID_SIZE):
			var pos = Vector2i(x, y)
			var building_id = GameState.get_building_at(pos)
			if building_id.is_empty():
				continue
			var building_info = GameState.get_building_info(building_id)
			var btype = building_info.get("type", "")
			var cat = BuildingRegistry.get_category(btype)
			counts[cat] = counts.get(cat, 0) + 1
	return counts

func _count_owned_tiles() -> int:
	var count = 0
	for x in range(GameState.GRID_SIZE):
		for y in range(GameState.GRID_SIZE):
			if GameState.tile_states[x][y] == GameState.TileState.OWNED or GameState.tile_states[x][y] == GameState.TileState.BUILT:
				count += 1
	return count

func show_panel() -> void:
	visible = true
	_switch_tab(0)

func hide_panel() -> void:
	visible = false
	panel_closed.emit()
