extends Node
## InputManager — Abstracts input for Android and PC.
## All game input goes through this singleton.

signal tap(world_pos: Vector2, screen_pos: Vector2)
signal drag_start(screen_pos: Vector2)
signal drag_move(delta: Vector2)
signal drag_end()
signal zoom_change(factor: float)
signal double_tap(world_pos: Vector2)
signal right_click(world_pos: Vector2)
signal cancel_pressed()

const DRAG_THRESHOLD: float = 10.0
const DOUBLE_TAP_TIME: float = 0.3

var _touch_start_pos: Vector2 = Vector2.ZERO
var _is_dragging: bool = false
var _touch_active: bool = false
var _last_tap_time: float = 0.0
var _last_tap_pos: Vector2 = Vector2.ZERO
var _middle_mouse_dragging: bool = false
var _pinch_distance: float = 0.0
var _touch_points: Dictionary = {}
var _camera: Camera2D = null

func set_camera(cam: Camera2D) -> void:
	_camera = cam

func get_world_position(screen_pos: Vector2) -> Vector2:
	if _camera:
		return _camera.get_canvas_transform().affine_inverse() * screen_pos
	var viewport = get_viewport()
	if viewport:
		var cam = viewport.get_camera_2d()
		if cam:
			_camera = cam
			return cam.get_canvas_transform().affine_inverse() * screen_pos
	return screen_pos

func _unhandled_input(event: InputEvent) -> void:
	# --- Touch / Mouse input ---
	if event is InputEventScreenTouch:
		_handle_screen_touch(event)
	elif event is InputEventScreenDrag:
		_handle_screen_drag(event)
	elif event is InputEventMouseButton:
		_handle_mouse_button(event)
	elif event is InputEventMouseMotion:
		_handle_mouse_motion(event)
	elif event is InputEventMagnifyGesture:
		zoom_change.emit(event.factor)
	# --- Keyboard shortcuts ---
	elif event is InputEventKey and event.pressed:
		_handle_key(event)

func _handle_screen_touch(event: InputEventScreenTouch) -> void:
	if event.index == 0:
		if event.pressed:
			_touch_active = true
			_touch_start_pos = event.position
			_is_dragging = false
			_touch_points[event.index] = event.position
		else:
			_touch_points.erase(event.index)
			if _is_dragging:
				_is_dragging = false
				drag_end.emit()
			else:
				var world_pos = get_world_position(event.position)
				var now = Time.get_ticks_msec() / 1000.0
				if now - _last_tap_time < DOUBLE_TAP_TIME and event.position.distance_to(_last_tap_pos) < 50.0:
					double_tap.emit(world_pos)
				else:
					tap.emit(world_pos, event.position)
				_last_tap_time = now
				_last_tap_pos = event.position
			_touch_active = false
	elif event.index == 1:
		if event.pressed:
			_touch_points[event.index] = event.position
			if _touch_points.has(0):
				_pinch_distance = _touch_points[0].distance_to(_touch_points[1])
		else:
			_touch_points.erase(event.index)

func _handle_screen_drag(event: InputEventScreenDrag) -> void:
	_touch_points[event.index] = event.position
	# Pinch zoom with two fingers
	if _touch_points.size() == 2:
		var keys = _touch_points.keys()
		var new_dist = _touch_points[keys[0]].distance_to(_touch_points[keys[1]])
		if _pinch_distance > 0:
			var factor = new_dist / _pinch_distance
			zoom_change.emit(factor)
		_pinch_distance = new_dist
		return
	# Single finger drag
	if event.index == 0:
		if not _is_dragging and event.position.distance_to(_touch_start_pos) > DRAG_THRESHOLD:
			_is_dragging = true
			drag_start.emit(event.position)
		if _is_dragging:
			drag_move.emit(event.relative)

func _handle_mouse_button(event: InputEventMouseButton) -> void:
	if event.button_index == MOUSE_BUTTON_LEFT:
		if event.pressed:
			_touch_start_pos = event.position
			_is_dragging = false
			_touch_active = true
		else:
			if _is_dragging:
				_is_dragging = false
				drag_end.emit()
			elif _touch_active:
				var world_pos = get_world_position(event.position)
				var now = Time.get_ticks_msec() / 1000.0
				if now - _last_tap_time < DOUBLE_TAP_TIME and event.position.distance_to(_last_tap_pos) < 50.0:
					double_tap.emit(world_pos)
				else:
					tap.emit(world_pos, event.position)
				_last_tap_time = now
				_last_tap_pos = event.position
			_touch_active = false
	elif event.button_index == MOUSE_BUTTON_RIGHT and event.pressed:
		var world_pos = get_world_position(event.position)
		right_click.emit(world_pos)
		cancel_pressed.emit()
	elif event.button_index == MOUSE_BUTTON_MIDDLE:
		_middle_mouse_dragging = event.pressed
		if not event.pressed:
			drag_end.emit()
	elif event.button_index == MOUSE_BUTTON_WHEEL_UP and event.pressed:
		zoom_change.emit(1.1)
	elif event.button_index == MOUSE_BUTTON_WHEEL_DOWN and event.pressed:
		zoom_change.emit(0.9)

func _handle_mouse_motion(event: InputEventMouseMotion) -> void:
	if _middle_mouse_dragging:
		drag_move.emit(event.relative)
	elif _touch_active and not _is_dragging:
		if event.position.distance_to(_touch_start_pos) > DRAG_THRESHOLD:
			_is_dragging = true
			drag_start.emit(event.position)
	if _is_dragging and _touch_active:
		drag_move.emit(event.relative)

func _handle_key(event: InputEventKey) -> void:
	match event.keycode:
		KEY_ESCAPE:
			cancel_pressed.emit()
		KEY_SPACE:
			Input.action_press("pause_game")
		KEY_1:
			GameState.game_speed = 1.0
		KEY_2:
			GameState.game_speed = 2.0
		KEY_3:
			GameState.game_speed = 3.0
		KEY_F11:
			_toggle_fullscreen()

func _toggle_fullscreen() -> void:
	if DisplayServer.window_get_mode() == DisplayServer.WINDOW_MODE_FULLSCREEN:
		DisplayServer.window_set_mode(DisplayServer.WINDOW_MODE_WINDOWED)
	else:
		DisplayServer.window_set_mode(DisplayServer.WINDOW_MODE_FULLSCREEN)
