extends CanvasLayer
class_name HUD
## HUD — Main game UI layer containing all panels and overlays.

var top_bar: TopBar
var bottom_bar: BottomBar
var build_menu: BuildMenu
var building_info_panel: BuildingInfoPanel
var stats_panel: StatsPanel
var settings_panel: SettingsPanel
var event_banner: EventBanner
var toast_notification: ToastNotification
var minimap: Minimap

var _building_placer: BuildingPlacer
var _road_network: RoadNetwork

func setup(placer: BuildingPlacer, road_net: RoadNetwork) -> void:
	_building_placer = placer
	_road_network = road_net
	_build_hud()

func _build_hud() -> void:
	# --- Top Bar ---
	top_bar = TopBar.new()
	top_bar.name = "TopBar"
	add_child(top_bar)
	# --- Bottom Bar ---
	bottom_bar = BottomBar.new()
	bottom_bar.name = "BottomBar"
	add_child(bottom_bar)
	bottom_bar.build_pressed.connect(_on_build_pressed)
	bottom_bar.bulldoze_pressed.connect(_on_bulldoze_pressed)
	bottom_bar.stats_pressed.connect(_on_stats_pressed)
	bottom_bar.speed_changed.connect(_on_speed_changed)
	# --- Build Menu ---
	build_menu = BuildMenu.new()
	build_menu.name = "BuildMenu"
	build_menu.visible = false
	add_child(build_menu)
	build_menu.building_selected.connect(_on_building_selected)
	build_menu.menu_closed.connect(_on_build_menu_closed)
	# --- Building Info Panel ---
	building_info_panel = BuildingInfoPanel.new()
	building_info_panel.name = "BuildingInfoPanel"
	building_info_panel.visible = false
	add_child(building_info_panel)
	# --- Stats Panel ---
	stats_panel = StatsPanel.new()
	stats_panel.name = "StatsPanel"
	stats_panel.visible = false
	add_child(stats_panel)
	# --- Settings Panel ---
	settings_panel = SettingsPanel.new()
	settings_panel.name = "SettingsPanel"
	settings_panel.visible = false
	add_child(settings_panel)
	# --- Event Banner ---
	event_banner = EventBanner.new()
	event_banner.name = "EventBanner"
	add_child(event_banner)
	# --- Toast Notification ---
	toast_notification = ToastNotification.new()
	toast_notification.name = "ToastNotification"
	add_child(toast_notification)
	# --- Minimap ---
	minimap = Minimap.new()
	minimap.name = "Minimap"
	add_child(minimap)
	# Connect signals
	top_bar.settings_pressed.connect(_on_settings_pressed)
	InputManager.cancel_pressed.connect(_on_cancel)
	EventManager.event_started.connect(_on_event_started)
	EventManager.event_ended.connect(_on_event_ended)

func _on_build_pressed() -> void:
	AudioManager.play_ui_click()
	if build_menu.visible:
		build_menu.hide_menu()
	else:
		_close_all_panels()
		build_menu.show_menu()
		GameState.current_mode = GameState.GameMode.BUILD

func _on_bulldoze_pressed() -> void:
	AudioManager.play_ui_click()
	_close_all_panels()
	if GameState.current_mode == GameState.GameMode.BULLDOZE:
		GameState.current_mode = GameState.GameMode.NORMAL
	else:
		GameState.current_mode = GameState.GameMode.BULLDOZE

func _on_stats_pressed() -> void:
	AudioManager.play_ui_click()
	if stats_panel.visible:
		stats_panel.hide_panel()
	else:
		_close_all_panels()
		stats_panel.show_panel()

func _on_speed_changed(speed: float) -> void:
	GameState.game_speed = speed

func _on_settings_pressed() -> void:
	AudioManager.play_ui_click()
	if settings_panel.visible:
		settings_panel.hide_panel()
	else:
		_close_all_panels()
		settings_panel.show_panel()

func _on_building_selected(building_type: String) -> void:
	GameState.selected_building_type = building_type
	GameState.current_mode = GameState.GameMode.BUILD

func _on_build_menu_closed() -> void:
	if GameState.current_mode == GameState.GameMode.BUILD and GameState.selected_building_type == "":
		GameState.current_mode = GameState.GameMode.NORMAL

func _on_cancel() -> void:
	if build_menu.visible:
		build_menu.hide_menu()
		GameState.current_mode = GameState.GameMode.NORMAL
		GameState.selected_building_type = ""
	elif stats_panel.visible:
		stats_panel.hide_panel()
	elif settings_panel.visible:
		settings_panel.hide_panel()
	elif building_info_panel.visible:
		building_info_panel.hide_panel()
	else:
		GameState.current_mode = GameState.GameMode.NORMAL
		GameState.selected_building_type = ""

func _close_all_panels() -> void:
	build_menu.hide_menu()
	stats_panel.hide_panel()
	settings_panel.hide_panel()
	building_info_panel.hide_panel()

func show_building_info(building_id: String) -> void:
	_close_all_panels()
	building_info_panel.show_for_building(building_id)

func _on_event_started(_event_data: Dictionary) -> void:
	pass  # EventBanner auto-connects to EventManager signals

func _on_event_ended(_event_data: Dictionary) -> void:
	pass  # EventBanner auto-connects to EventManager signals
