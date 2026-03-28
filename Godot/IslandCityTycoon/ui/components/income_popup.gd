extends Node2D
class_name IncomePopup
## IncomePopup — "+$50" floating text that rises and fades. Object pooled.

const POOL_SIZE: int = 20
const FLOAT_SPEED: float = 40.0
const DURATION: float = 1.5

var _pool: Array[Label] = []
var _active: Array[Dictionary] = []

func _ready() -> void:
	# Pre-create pool of labels
	for i in range(POOL_SIZE):
		var label = Label.new()
		label.add_theme_font_size_override("font_size", 14)
		label.horizontal_alignment = HORIZONTAL_ALIGNMENT_CENTER
		label.visible = false
		label.z_index = 100
		add_child(label)
		_pool.append(label)

func spawn_popup(world_pos: Vector2, amount: float) -> void:
	var label = _get_from_pool()
	if label == null:
		return
	# Format text
	if amount >= 0:
		label.text = "+$" + str(int(amount))
		label.add_theme_color_override("font_color", Color(0.3, 0.9, 0.3))
	else:
		label.text = "-$" + str(int(abs(amount)))
		label.add_theme_color_override("font_color", Color(0.9, 0.3, 0.3))
	label.position = world_pos + Vector2(-20, -30)
	label.modulate.a = 1.0
	label.visible = true
	# Compensate for camera zoom so text stays readable
	var cam = get_viewport().get_camera_2d()
	if cam:
		label.scale = Vector2.ONE / cam.zoom
	_active.append({
		"label": label,
		"time": 0.0,
		"start_y": label.position.y,
	})

func _process(delta: float) -> void:
	var to_remove: Array[int] = []
	for i in range(_active.size()):
		var data = _active[i]
		data["time"] += delta
		var t = data["time"] / DURATION
		if t >= 1.0:
			to_remove.append(i)
			continue
		var label: Label = data["label"]
		label.position.y = data["start_y"] - FLOAT_SPEED * t
		label.modulate.a = 1.0 - t * t  # Quadratic fade
	# Remove finished (reverse order)
	for i in range(to_remove.size() - 1, -1, -1):
		var idx = to_remove[i]
		var label = _active[idx]["label"]
		label.visible = false
		_pool.append(label)
		_active.remove_at(idx)

func _get_from_pool() -> Label:
	if _pool.is_empty():
		# Recycle oldest active
		if _active.is_empty():
			return null
		var oldest = _active.pop_front()
		oldest["label"].visible = false
		return oldest["label"]
	return _pool.pop_back()
