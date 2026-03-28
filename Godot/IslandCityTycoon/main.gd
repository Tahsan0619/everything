extends Node2D
## Main — Root scene script. Builds the entire game tree via code.

# Scene layers
var world: Node2D
var terrain_layer: Node2D
var road_layer: Node2D
var buildings_layer: Node2D
var citizens_layer: Node2D
var effects_layer: Node2D
var canvas_modulate: CanvasModulate
var camera: GameCamera

# Systems
var isometric_grid: IsometricGrid
var tile_highlight: TileHighlight
var building_placer: BuildingPlacer
var road_network: RoadNetwork
var citizen_manager: CitizenManager
var happiness_system: HappinessSystem
var income_popup: IncomePopup

# UI
var hud: HUD

func _ready() -> void:
	_build_scene_tree()
	_connect_systems()
	_connect_input()
	# Try to auto-load last save
	if SaveManager.has_save(SaveManager.current_slot):
		SaveManager.load_game(SaveManager.current_slot)
		_rebuild_from_save()

func _build_scene_tree() -> void:
	# --- CanvasModulate for day/night ---
	canvas_modulate = CanvasModulate.new()
	canvas_modulate.color = Color.WHITE
	add_child(canvas_modulate)
	TimeManager.setup(canvas_modulate)

	# --- World container ---
	world = Node2D.new()
	world.name = "World"
	add_child(world)

	# --- Terrain layer (isometric grid) ---
	terrain_layer = Node2D.new()
	terrain_layer.name = "TerrainLayer"
	world.add_child(terrain_layer)

	isometric_grid = IsometricGrid.new()
	isometric_grid.name = "IsometricGrid"
	terrain_layer.add_child(isometric_grid)

	# --- Road layer ---
	road_layer = Node2D.new()
	road_layer.name = "RoadLayer"
	world.add_child(road_layer)

	# --- Buildings layer ---
	buildings_layer = Node2D.new()
	buildings_layer.name = "BuildingsLayer"
	world.add_child(buildings_layer)

	# --- Citizens layer ---
	citizens_layer = Node2D.new()
	citizens_layer.name = "CitizensLayer"
	world.add_child(citizens_layer)

	# --- Effects layer ---
	effects_layer = Node2D.new()
	effects_layer.name = "EffectsLayer"
	world.add_child(effects_layer)

	# --- Tile highlight overlay ---
	tile_highlight = TileHighlight.new()
	tile_highlight.name = "TileHighlight"
	tile_highlight.z_index = 200
	world.add_child(tile_highlight)

	# --- Systems ---
	road_network = RoadNetwork.new()
	road_network.name = "RoadNetwork"
	add_child(road_network)

	building_placer = BuildingPlacer.new()
	building_placer.name = "BuildingPlacer"
	building_placer.setup(buildings_layer, tile_highlight)
	add_child(building_placer)

	citizen_manager = CitizenManager.new()
	citizen_manager.name = "CitizenManager"
	citizen_manager.setup(road_network)
	citizens_layer.add_child(citizen_manager)

	happiness_system = HappinessSystem.new()
	happiness_system.name = "HappinessSystem"
	happiness_system.setup(road_network)
	add_child(happiness_system)

	# --- Income popups ---
	income_popup = IncomePopup.new()
	income_popup.name = "IncomePopup"
	effects_layer.add_child(income_popup)

	# --- Camera ---
	camera = GameCamera.new()
	camera.name = "GameCamera"
	add_child(camera)
	InputManager.set_camera(camera)

	# --- HUD (CanvasLayer) ---
	hud = HUD.new()
	hud.name = "HUD"
	hud.layer = 10
	hud.setup(building_placer, road_network)
	add_child(hud)

func _connect_systems() -> void:
	# Income popups when income is collected
	GameEconomy.income_collected.connect(_on_income_collected)

	# Settings panel toggles
	if hud.settings_panel:
		hud.settings_panel.grid_toggled.connect(func(show):
			isometric_grid.set_grid_lines_visible(show)
		)
		hud.settings_panel.citizens_toggled.connect(func(show):
			citizen_manager.set_citizens_enabled(show)
		)
		hud.settings_panel.income_popups_toggled.connect(func(show):
			income_popup.visible = show
		)

	# Building info panel upgrades
	if hud.building_info_panel:
		hud.building_info_panel.upgrade_requested.connect(_on_upgrade_requested)
		hud.building_info_panel.demolish_requested.connect(_on_demolish_requested)

func _connect_input() -> void:
	InputManager.tap.connect(_on_tap)
	InputManager.right_click.connect(_on_right_click)

func _on_tap(world_pos: Vector2, _screen_pos: Vector2) -> void:
	var grid_pos = GameState.iso_to_grid(world_pos)
	if not GameState.is_valid_grid_pos(grid_pos):
		return

	match GameState.current_mode:
		GameState.GameMode.BUILD:
			if GameState.selected_building_type != "":
				if building_placer.place_building(GameState.selected_building_type, grid_pos):
					# Show income popup at build location
					var iso = GameState.grid_to_iso(grid_pos)
					var cost = GameEconomy.get_cost(GameState.selected_building_type)
					income_popup.spawn_popup(iso, -cost)
		GameState.GameMode.BULLDOZE:
			if building_placer.demolish_building(grid_pos):
				var bid_info = GameState.get_building_at(grid_pos)
				# Building already removed, popup shows refund
				var iso = GameState.grid_to_iso(grid_pos)
				income_popup.spawn_popup(iso, 0)  # Refund already applied
		GameState.GameMode.NORMAL:
			# Check if tapped a building
			var bid = GameState.get_building_at(grid_pos)
			if bid != "":
				hud.show_building_info(bid)
			else:
				# Check if tapped a locked tile to buy land
				var state = GameState.get_tile_state(grid_pos)
				if state == GameState.TileState.LOCKED:
					GameState.purchase_land(grid_pos)
		GameState.GameMode.BUY_LAND:
			GameState.purchase_land(grid_pos)

func _on_right_click(_world_pos: Vector2) -> void:
	GameState.current_mode = GameState.GameMode.NORMAL
	GameState.selected_building_type = ""
	tile_highlight.clear_ghost()

func _process(_delta: float) -> void:
	# Update tile highlight based on mouse position
	var mouse_world = camera.get_global_mouse_position()
	var grid_pos = GameState.iso_to_grid(mouse_world)
	tile_highlight.set_hover(grid_pos)

	# Update ghost preview
	if GameState.current_mode == GameState.GameMode.BUILD and GameState.selected_building_type != "":
		var valid = building_placer.can_place_building(GameState.selected_building_type, grid_pos)
		tile_highlight.set_ghost(GameState.selected_building_type, valid)
	else:
		tile_highlight.clear_ghost()

func _on_income_collected(building_id: String, amount: float) -> void:
	if not GameState.buildings.has(building_id):
		return
	var info = GameState.buildings[building_id]
	var gp = info.get("grid_pos", Vector2i.ZERO)
	if gp is Dictionary:
		gp = Vector2i(int(gp.get("x", 0)), int(gp.get("y", 0)))
	var iso_pos = GameState.grid_to_iso(gp)
	income_popup.spawn_popup(iso_pos, amount)

func _on_upgrade_requested(grid_pos: Vector2i) -> void:
	var bid = GameState.get_building_at(grid_pos)
	if bid == "":
		return
	if GameEconomy.upgrade_building(bid):
		building_placer.update_building_visual(bid)
		AudioManager.play_sfx(AudioManager.SFX.BUILD)

func _on_demolish_requested(grid_pos: Vector2i) -> void:
	building_placer.demolish_building(grid_pos)

func _rebuild_from_save() -> void:
	# Rebuild visuals after loading save
	isometric_grid.refresh_all_tiles()
	building_placer.rebuild_all_visuals()
	road_network.rebuild_network()
	GameState.recalculate_economy()
	GameState.recalculate_population()

func _notification(what: int) -> void:
	if what == NOTIFICATION_WM_CLOSE_REQUEST:
		SaveManager.save_game(SaveManager.current_slot)
		get_tree().quit()
