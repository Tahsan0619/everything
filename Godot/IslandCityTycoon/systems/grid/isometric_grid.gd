extends Node2D
class_name IsometricGrid
## IsometricGrid — Renders the full isometric grid and handles tile visuals.

var _tile_sprites: Dictionary = {}  # Vector2i -> Sprite2D
var _highlight_overlay: Node2D
var _hovered_tile: Vector2i = Vector2i(-1, -1)
var _show_grid_lines: bool = true

# Cached terrain textures (use deterministic variant per tile)
var _terrain_cache: Dictionary = {}

func _ready() -> void:
	_highlight_overlay = Node2D.new()
	_highlight_overlay.z_index = 100
	add_child(_highlight_overlay)
	_build_grid()

func _build_grid() -> void:
	for x in range(GameState.GRID_WIDTH):
		for y in range(GameState.GRID_HEIGHT):
			var pos = Vector2i(x, y)
			var iso_pos = GameState.grid_to_iso(pos)
			var sprite = Sprite2D.new()
			sprite.position = iso_pos
			sprite.z_index = x + y
			var state = GameState.get_tile_state(pos)
			sprite.texture = _get_terrain_for_state(pos, state)
			sprite.centered = true
			sprite.offset.y = (sprite.texture.get_height() / 2.0) - (GameState.TILE_HEIGHT / 2.0)
			if state == GameState.TileState.LOCKED:
				sprite.modulate = Color(0.5, 0.5, 0.55, 0.9)
			elif state == GameState.TileState.WATER:
				sprite.modulate = Color(0.6, 0.75, 1.0, 1.0)
			add_child(sprite)
			_tile_sprites[pos] = sprite
	# Connect signal for tile state changes
	GameState.tile_state_changed.connect(_on_tile_state_changed)
	GameState.land_purchased.connect(_on_land_purchased)

func _get_terrain_for_state(pos: Vector2i, state: int) -> Texture2D:
	if _terrain_cache.has(pos):
		return _terrain_cache[pos]
	var tex: Texture2D
	match state:
		GameState.TileState.WATER:
			tex = BuildingRegistry.get_terrain_texture("water")
		GameState.TileState.LOCKED:
			# Use a deterministic seed for consistent look
			var hash_val = pos.x * 31 + pos.y * 17
			if hash_val % 3 == 0:
				tex = BuildingRegistry.get_terrain_texture("dirt")
			else:
				tex = BuildingRegistry.get_terrain_texture("grass")
		_:
			var hash_val = pos.x * 31 + pos.y * 17
			if hash_val % 5 == 0:
				tex = BuildingRegistry.get_terrain_texture("sand")
			else:
				tex = BuildingRegistry.get_terrain_texture("grass")
	_terrain_cache[pos] = tex
	return tex

func _on_tile_state_changed(grid_pos: Vector2i, new_state: int) -> void:
	if _tile_sprites.has(grid_pos):
		var sprite = _tile_sprites[grid_pos]
		match new_state:
			GameState.TileState.OWNED:
				sprite.modulate = Color(1.0, 1.0, 1.0, 1.0)
				sprite.texture = _get_terrain_for_state(grid_pos, new_state)
			GameState.TileState.LOCKED:
				sprite.modulate = Color(0.5, 0.5, 0.55, 0.9)
			GameState.TileState.BUILT:
				sprite.modulate = Color(1.0, 1.0, 1.0, 1.0)

func _on_land_purchased(grid_pos: Vector2i) -> void:
	if _tile_sprites.has(grid_pos):
		_terrain_cache.erase(grid_pos)
		var sprite = _tile_sprites[grid_pos]
		sprite.texture = _get_terrain_for_state(grid_pos, GameState.TileState.OWNED)
		sprite.modulate = Color(1.0, 1.0, 1.0, 1.0)

func set_hovered_tile(pos: Vector2i) -> void:
	if pos == _hovered_tile:
		return
	_hovered_tile = pos
	_highlight_overlay.queue_redraw()

func _draw_highlight() -> void:
	# Called by highlight overlay's _draw
	pass

func get_tile_screen_pos(grid_pos: Vector2i) -> Vector2:
	return GameState.grid_to_iso(grid_pos)

func set_grid_lines_visible(visible_flag: bool) -> void:
	_show_grid_lines = visible_flag
	queue_redraw()

func _draw() -> void:
	if not _show_grid_lines:
		return
	var tw := float(GameState.TILE_WIDTH) / 2.0
	var th := float(GameState.TILE_HEIGHT) / 2.0
	var color := Color(1.0, 1.0, 1.0, 0.08)
	for x in range(GameState.GRID_WIDTH):
		for y in range(GameState.GRID_HEIGHT):
			var state = GameState.get_tile_state(Vector2i(x, y))
			if state == GameState.TileState.WATER or state == GameState.TileState.LOCKED:
				continue
			var c = GameState.grid_to_iso(Vector2i(x, y))
			var top = c + Vector2(0, -th)
			var right_pt = c + Vector2(tw, 0)
			var bottom = c + Vector2(0, th)
			var left_pt = c + Vector2(-tw, 0)
			draw_line(top, right_pt, color, 1.0, true)
			draw_line(right_pt, bottom, color, 1.0, true)
			draw_line(bottom, left_pt, color, 1.0, true)
			draw_line(left_pt, top, color, 1.0, true)

func refresh_all_tiles() -> void:
	_terrain_cache.clear()
	for x in range(GameState.GRID_WIDTH):
		for y in range(GameState.GRID_HEIGHT):
			var pos = Vector2i(x, y)
			if _tile_sprites.has(pos):
				var sprite = _tile_sprites[pos]
				var state = GameState.get_tile_state(pos)
				sprite.texture = _get_terrain_for_state(pos, state)
				match state:
					GameState.TileState.LOCKED:
						sprite.modulate = Color(0.5, 0.5, 0.55, 0.9)
					GameState.TileState.WATER:
						sprite.modulate = Color(0.6, 0.75, 1.0, 1.0)
					_:
						sprite.modulate = Color(1.0, 1.0, 1.0, 1.0)
