extends Camera2D
class_name GameCamera
## GameCamera — Pan (drag/middle-mouse), zoom (pinch/scroll), smooth lerp, map bounds, double-tap center.

const MIN_ZOOM: float = 0.4
const MAX_ZOOM: float = 2.5
const ZOOM_STEP: float = 0.1
const PAN_SMOOTHING: float = 8.0
const ZOOM_SMOOTHING: float = 8.0
const KEYBOARD_PAN_SPEED: float = 400.0

var _target_position: Vector2
var _target_zoom: float = 1.0
var _is_dragging: bool = false
var _drag_start_camera: Vector2
var _drag_start_mouse: Vector2
var _map_bounds: Rect2

func _ready() -> void:
	# Calculate map bounds from grid size
	var half_w = GameState.GRID_SIZE * GameState.TILE_WIDTH * 0.5
	var total_h = GameState.GRID_SIZE * GameState.TILE_HEIGHT
	_map_bounds = Rect2(-half_w - 200, -200, half_w * 2 + 400, total_h + 400)
	# Start centered on the island
	var center_iso = GameState.grid_to_iso(Vector2i(GameState.GRID_SIZE / 2, GameState.GRID_SIZE / 2))
	position = center_iso
	_target_position = center_iso
	zoom = Vector2(_target_zoom, _target_zoom)
	# Connect input signals
	InputManager.drag_start.connect(_on_drag_start)
	InputManager.drag_move.connect(_on_drag_move)
	InputManager.drag_end.connect(_on_drag_end)
	InputManager.zoom_change.connect(_on_zoom_change)
	InputManager.double_tap.connect(_on_double_tap)

func _process(delta: float) -> void:
	# Keyboard panning
	var pan_input = Vector2.ZERO
	if Input.is_action_pressed("ui_left"):
		pan_input.x -= 1
	if Input.is_action_pressed("ui_right"):
		pan_input.x += 1
	if Input.is_action_pressed("ui_up"):
		pan_input.y -= 1
	if Input.is_action_pressed("ui_down"):
		pan_input.y += 1
	if pan_input != Vector2.ZERO:
		_target_position += pan_input.normalized() * KEYBOARD_PAN_SPEED * delta / _target_zoom
	# Smooth interpolation
	_target_position = _clamp_to_bounds(_target_position)
	position = position.lerp(_target_position, PAN_SMOOTHING * delta)
	var current_zoom = zoom.x
	current_zoom = lerpf(current_zoom, _target_zoom, ZOOM_SMOOTHING * delta)
	zoom = Vector2(current_zoom, current_zoom)

func _unhandled_input(event: InputEvent) -> void:
	# Middle mouse drag (handled separately from InputManager for camera-specific control)
	if event is InputEventMouseButton:
		if event.button_index == MOUSE_BUTTON_MIDDLE:
			if event.pressed:
				_is_dragging = true
			else:
				_is_dragging = false

func _on_drag_start(_screen_pos: Vector2) -> void:
	_is_dragging = true

func _on_drag_move(delta: Vector2) -> void:
	if _is_dragging:
		_target_position -= delta / zoom

func _on_drag_end() -> void:
	_is_dragging = false

func _on_zoom_change(factor: float) -> void:
	_target_zoom = clampf(_target_zoom * factor, MIN_ZOOM, MAX_ZOOM)

func _on_double_tap(screen_pos: Vector2) -> void:
	# Center on the island
	var center_iso = GameState.grid_to_iso(Vector2i(GameState.GRID_SIZE / 2, GameState.GRID_SIZE / 2))
	_target_position = center_iso
	_target_zoom = 1.0

func _set_zoom_at_point(new_zoom: float, world_point: Vector2) -> void:
	var old_zoom = _target_zoom
	new_zoom = clampf(new_zoom, MIN_ZOOM, MAX_ZOOM)
	# Adjust position so the zoom focuses on the mouse point
	_target_position += (world_point - _target_position) * (1.0 - old_zoom / new_zoom)
	_target_zoom = new_zoom

func _clamp_to_bounds(pos: Vector2) -> Vector2:
	return pos.clamp(_map_bounds.position, _map_bounds.end)

func focus_on_grid(grid_pos: Vector2i) -> void:
	_target_position = GameState.grid_to_iso(grid_pos)
