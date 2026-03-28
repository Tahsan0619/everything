extends Node2D
class_name TileHighlight
## TileHighlight — Draws highlight overlays on hovered/selected tiles.

var hovered_tile: Vector2i = Vector2i(-1, -1)
var _ghost_building: String = ""
var _ghost_valid: bool = false

func set_hover(pos: Vector2i) -> void:
	hovered_tile = pos
	queue_redraw()

func set_ghost(building_type: String, valid: bool) -> void:
	_ghost_building = building_type
	_ghost_valid = valid
	queue_redraw()

func clear_ghost() -> void:
	_ghost_building = ""
	queue_redraw()

func _draw() -> void:
	if hovered_tile == Vector2i(-1, -1):
		return
	if not GameState.is_valid_grid_pos(hovered_tile):
		return
	var iso_pos = GameState.grid_to_iso(hovered_tile)
	var hw = GameState.TILE_WIDTH / 2.0
	var hh = GameState.TILE_HEIGHT / 2.0
	# Diamond points
	var points = PackedVector2Array([
		iso_pos + Vector2(0, -hh),
		iso_pos + Vector2(hw, 0),
		iso_pos + Vector2(0, hh),
		iso_pos + Vector2(-hw, 0),
	])
	# Choose color based on context
	var color: Color
	var state = GameState.get_tile_state(hovered_tile)
	if _ghost_building != "":
		color = Color(0, 1, 0, 0.3) if _ghost_valid else Color(1, 0, 0, 0.3)
	elif state == GameState.TileState.LOCKED:
		color = Color(1, 0, 0, 0.2)
	elif state == GameState.TileState.OWNED:
		color = Color(0, 1, 0, 0.2)
	elif state == GameState.TileState.WATER:
		color = Color(0, 0, 0, 0)
	else:
		color = Color(1, 1, 0, 0.2)
	if color.a > 0:
		draw_colored_polygon(points, color)
		draw_polyline(points + PackedVector2Array([points[0]]), Color(1, 1, 1, 0.5), 1.0)
	# Draw ghost building sprite
	if _ghost_building != "" and _ghost_valid:
		var tex = BuildingRegistry.get_building_texture(_ghost_building)
		if tex:
			draw_texture(tex, iso_pos - Vector2(tex.get_width() / 2.0, tex.get_height() / 2.0), Color(1, 1, 1, 0.6))
