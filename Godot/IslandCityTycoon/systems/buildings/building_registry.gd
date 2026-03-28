class_name BuildingRegistry
## BuildingRegistry — Static registry of all building types with asset paths and metadata.

# Tile indices from Kenney Isometric City pack (cityTiles_XXX.png)
# These map to the actual isometric tile PNGs
const TILE_ASSETS_PATH: String = "res://assets/isometric/"

# Building category enumeration
enum Category { RESIDENTIAL, COMMERCIAL, ROAD, DECORATION }

# All building definitions
const BUILDINGS: Dictionary = {
	# --- Residential ---
	"small_house": {
		"name": "Small House",
		"category": Category.RESIDENTIAL,
		"tiles": ["cityTiles_027.png"],  # small building tile
		"tiles_l2": ["cityTiles_042.png"],
		"tiles_l3": ["cityTiles_045.png"],
		"size": Vector2i(1, 1),
		"capacity": 2,
		"has_levels": true,
	},
	"medium_house": {
		"name": "Medium House",
		"category": Category.RESIDENTIAL,
		"tiles": ["cityTiles_035.png"],
		"tiles_l2": ["cityTiles_037.png"],
		"tiles_l3": ["cityTiles_038.png"],
		"size": Vector2i(1, 1),
		"capacity": 4,
		"has_levels": true,
	},
	"large_house": {
		"name": "Large House",
		"category": Category.RESIDENTIAL,
		"tiles": ["cityTiles_004.png"],  # tall building
		"tiles_l2": ["cityTiles_011.png"],
		"tiles_l3": ["cityTiles_023.png"],
		"size": Vector2i(1, 1),
		"capacity": 8,
		"has_levels": true,
	},
	"apartment": {
		"name": "Apartment",
		"category": Category.RESIDENTIAL,
		"tiles": ["cityTiles_024.png"],  # tall structure
		"tiles_l2": ["cityTiles_031.png"],
		"tiles_l3": ["cityTiles_026.png"],
		"size": Vector2i(1, 1),
		"capacity": 20,
		"has_levels": true,
	},
	# --- Commercial ---
	"shop": {
		"name": "Shop",
		"category": Category.COMMERCIAL,
		"tiles": ["cityTiles_000.png"],  # building with AC unit
		"tiles_l2": ["cityTiles_001.png"],
		"tiles_l3": ["cityTiles_002.png"],
		"size": Vector2i(1, 1),
		"capacity": 0,
		"has_levels": true,
	},
	"office": {
		"name": "Office",
		"category": Category.COMMERCIAL,
		"tiles": ["cityTiles_013.png"],  # courtyard building
		"tiles_l2": ["cityTiles_018.png"],
		"tiles_l3": ["cityTiles_033.png"],
		"size": Vector2i(1, 1),
		"capacity": 0,
		"has_levels": true,
	},
	"hospital": {
		"name": "Hospital",
		"category": Category.COMMERCIAL,
		"tiles": ["cityTiles_036.png"],
		"tiles_l2": ["cityTiles_044.png"],
		"tiles_l3": ["cityTiles_057.png"],
		"size": Vector2i(1, 1),
		"capacity": 0,
		"has_levels": true,
	},
	"school": {
		"name": "School",
		"category": Category.COMMERCIAL,
		"tiles": ["cityTiles_034.png"],
		"tiles_l2": ["cityTiles_060.png"],
		"tiles_l3": ["cityTiles_077.png"],
		"size": Vector2i(1, 1),
		"capacity": 0,
		"has_levels": true,
	},
	# --- Roads ---
	"road_straight": {
		"name": "Road",
		"category": Category.ROAD,
		"tiles": ["cityTiles_108.png"],
		"size": Vector2i(1, 1),
		"capacity": 0,
		"has_levels": false,
	},
	"road_curve": {
		"name": "Road Curve",
		"category": Category.ROAD,
		"tiles": ["cityTiles_070.png"],
		"size": Vector2i(1, 1),
		"capacity": 0,
		"has_levels": false,
	},
	"road_intersection": {
		"name": "Intersection",
		"category": Category.ROAD,
		"tiles": ["cityTiles_084.png"],
		"size": Vector2i(1, 1),
		"capacity": 0,
		"has_levels": false,
	},
	"road_tjunction": {
		"name": "T-Junction",
		"category": Category.ROAD,
		"tiles": ["cityTiles_085.png"],
		"size": Vector2i(1, 1),
		"capacity": 0,
		"has_levels": false,
	},
	"road_deadend": {
		"name": "Dead End",
		"category": Category.ROAD,
		"tiles": ["cityTiles_086.png"],
		"size": Vector2i(1, 1),
		"capacity": 0,
		"has_levels": false,
	},
	# --- Decorations ---
	"park": {
		"name": "Park",
		"category": Category.DECORATION,
		"tiles": ["cityTiles_067.png"],  # tree on sidewalk
		"size": Vector2i(1, 1),
		"capacity": 0,
		"has_levels": false,
	},
	"tree": {
		"name": "Tree",
		"category": Category.DECORATION,
		"tiles": ["cityTiles_075.png"],  # tree with grass
		"size": Vector2i(1, 1),
		"capacity": 0,
		"has_levels": false,
	},
	"lamp": {
		"name": "Street Lamp",
		"category": Category.DECORATION,
		"tiles": ["cityTiles_058.png"],  # lamp post
		"size": Vector2i(1, 1),
		"capacity": 0,
		"has_levels": false,
	},
}

# Terrain tile indices
const TERRAIN_TILES: Dictionary = {
	"grass": ["cityTiles_097.png", "cityTiles_105.png"],
	"water": ["cityTiles_119.png"],  # darker tile for water representation
	"dirt": ["cityTiles_094.png"],
	"sand": ["cityTiles_087.png"],
	"locked": ["cityTiles_121.png"],  # dimmer variant for locked
}

# Load and cache textures
static var _texture_cache: Dictionary = {}

static func get_texture(tile_name: String) -> Texture2D:
	var path = TILE_ASSETS_PATH + tile_name
	if _texture_cache.has(path):
		return _texture_cache[path]
	if ResourceLoader.exists(path):
		var tex = load(path)
		_texture_cache[path] = tex
		return tex
	# Return placeholder
	return _create_placeholder_texture(tile_name)

static func _create_placeholder_texture(tile_name: String) -> Texture2D:
	var img = Image.create(132, 101, false, Image.FORMAT_RGBA8)
	# Determine color from name
	var color = Color.GRAY
	if "road" in tile_name.to_lower():
		color = Color(0.35, 0.35, 0.4)
	elif "grass" in tile_name.to_lower() or "067" in tile_name or "075" in tile_name or "083" in tile_name:
		color = Color(0.45, 0.65, 0.35)
	elif "water" in tile_name.to_lower() or "119" in tile_name:
		color = Color(0.25, 0.45, 0.75)
	# Draw isometric diamond shape
	var cx = 66
	var cy = 50
	var hw = 66  # half width
	var hh = 50  # half height
	for y in range(img.get_height()):
		for x in range(img.get_width()):
			var dx = abs(x - cx) / float(hw)
			var dy = abs(y - cy) / float(hh)
			if dx + dy <= 1.0:
				var shade = 1.0 - (dx + dy) * 0.2
				img.set_pixel(x, y, color * shade)
			else:
				img.set_pixel(x, y, Color(0, 0, 0, 0))
	var tex = ImageTexture.create_from_image(img)
	_texture_cache["placeholder_" + tile_name] = tex
	return tex

static func get_building_texture(building_type: String, level: int = 1) -> Texture2D:
	if not BUILDINGS.has(building_type):
		return _create_placeholder_texture(building_type)
	var bdata = BUILDINGS[building_type]
	var tile_key = "tiles"
	if level == 2 and bdata.has("tiles_l2"):
		tile_key = "tiles_l2"
	elif level == 3 and bdata.has("tiles_l3"):
		tile_key = "tiles_l3"
	var tiles = bdata[tile_key]
	if tiles.size() > 0:
		return get_texture(tiles[0])
	return _create_placeholder_texture(building_type)

static func get_building_data(building_type: String) -> Dictionary:
	if BUILDINGS.has(building_type):
		return BUILDINGS[building_type]
	return {}

static func get_building_name(building_type: String) -> String:
	if BUILDINGS.has(building_type):
		return BUILDINGS[building_type]["name"]
	return building_type

static func get_category(building_type: String) -> int:
	if BUILDINGS.has(building_type):
		return BUILDINGS[building_type]["category"]
	return Category.DECORATION

static func get_capacity(building_type: String) -> int:
	if BUILDINGS.has(building_type):
		return BUILDINGS[building_type]["capacity"]
	return 0

static func get_size(building_type: String) -> Vector2i:
	if BUILDINGS.has(building_type):
		return BUILDINGS[building_type]["size"]
	return Vector2i(1, 1)

static func is_road(building_type: String) -> bool:
	return get_category(building_type) == Category.ROAD

static func get_terrain_texture(terrain_type: String) -> Texture2D:
	if TERRAIN_TILES.has(terrain_type):
		var variants = TERRAIN_TILES[terrain_type]
		var tile_name = variants[randi() % variants.size()]
		return get_texture(tile_name)
	return _create_placeholder_texture(terrain_type)

static func get_all_by_category(cat: int) -> Array[String]:
	var result: Array[String] = []
	for key in BUILDINGS:
		if BUILDINGS[key]["category"] == cat:
			result.append(key)
	return result
