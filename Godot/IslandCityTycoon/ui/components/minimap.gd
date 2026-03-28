extends Control
class_name Minimap
## Minimap — Corner minimap showing the full island with color-coded zones.

var _minimap_rect: Rect2
var _minimap_size: Vector2 = Vector2(140, 140)
var _margin: float = 10.0
var _update_timer: float = 0.0
var _update_interval: float = 2.0
var _cached_image: Image
var _texture: ImageTexture
var _texture_rect: TextureRect

func _ready() -> void:
	set_anchors_preset(Control.PRESET_FULL_RECT)
	mouse_filter = Control.MOUSE_FILTER_IGNORE
	_build_ui()
	_generate_minimap()

func _build_ui() -> void:
	# Position in bottom-left corner
	set_anchors_preset(Control.PRESET_BOTTOM_LEFT)
	offset_left = _margin
	offset_bottom = -58 - _margin
	offset_right = _margin + _minimap_size.x + 8
	offset_top = offset_bottom - _minimap_size.y - 8

	# Background panel
	var panel = PanelContainer.new()
	panel.set_anchors_preset(Control.PRESET_FULL_RECT)
	var sb = StyleBoxFlat.new()
	sb.bg_color = Color(0.05, 0.07, 0.1, 0.85)
	sb.corner_radius_bottom_left = 6
	sb.corner_radius_bottom_right = 6
	sb.corner_radius_top_left = 6
	sb.corner_radius_top_right = 6
	sb.border_color = Color(0.3, 0.35, 0.5, 0.5)
	sb.border_width_left = 1
	sb.border_width_right = 1
	sb.border_width_top = 1
	sb.border_width_bottom = 1
	sb.content_margin_left = 4
	sb.content_margin_right = 4
	sb.content_margin_top = 4
	sb.content_margin_bottom = 4
	panel.add_theme_stylebox_override("panel", sb)
	add_child(panel)

	_texture_rect = TextureRect.new()
	_texture_rect.stretch_mode = TextureRect.STRETCH_KEEP_ASPECT_CENTERED
	_texture_rect.size_flags_horizontal = Control.SIZE_EXPAND_FILL
	_texture_rect.size_flags_vertical = Control.SIZE_EXPAND_FILL
	panel.add_child(_texture_rect)

func _process(delta: float) -> void:
	_update_timer -= delta
	if _update_timer <= 0:
		_update_timer = _update_interval
		_generate_minimap()

func _generate_minimap() -> void:
	var grid_size = GameState.GRID_SIZE
	if _cached_image == null:
		_cached_image = Image.create(grid_size, grid_size, false, Image.FORMAT_RGBA8)
	for x in range(grid_size):
		for y in range(grid_size):
			var color = _get_tile_color(x, y)
			_cached_image.set_pixel(x, y, color)
	if _texture == null:
		_texture = ImageTexture.create_from_image(_cached_image)
	else:
		_texture.update(_cached_image)
	_texture_rect.texture = _texture

func _get_tile_color(x: int, y: int) -> Color:
	var state = GameState.tile_states[x][y]
	match state:
		GameState.TileState.WATER:
			return Color(0.15, 0.3, 0.6)
		GameState.TileState.LOCKED:
			return Color(0.2, 0.22, 0.18)
		GameState.TileState.EMPTY:
			return Color(0.15, 0.15, 0.12)
		GameState.TileState.OWNED:
			return Color(0.3, 0.5, 0.25)
		GameState.TileState.BUILT:
			var building_id = GameState.get_building_at(Vector2i(x, y))
			if building_id.is_empty():
				return Color(0.3, 0.5, 0.25)
			var building_info = GameState.get_building_info(building_id)
			var btype = building_info.get("type", "")
			var cat = BuildingRegistry.get_category(btype)
			match cat:
				BuildingRegistry.Category.RESIDENTIAL:
					return Color(0.3, 0.5, 0.9)
				BuildingRegistry.Category.COMMERCIAL:
					return Color(0.2, 0.7, 0.3)
				BuildingRegistry.Category.ROAD:
					return Color(0.5, 0.5, 0.5)
				BuildingRegistry.Category.DECORATION:
					return Color(0.2, 0.7, 0.4)
			return Color(0.6, 0.6, 0.6)
	return Color(0.1, 0.1, 0.1)
