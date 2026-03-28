extends Node
## AudioManager — Handles all game audio: music and SFX.

signal music_volume_changed(vol: float)
signal sfx_volume_changed(vol: float)

var music_volume: float = 0.8:
	set(val):
		music_volume = clampf(val, 0.0, 1.0)
		if _music_player:
			_music_player.volume_db = linear_to_db(music_volume)
		music_volume_changed.emit(music_volume)

var sfx_volume: float = 1.0:
	set(val):
		sfx_volume = clampf(val, 0.0, 1.0)
		sfx_volume_changed.emit(sfx_volume)

var _music_player: AudioStreamPlayer
var _sfx_players: Array[AudioStreamPlayer] = []
const MAX_SFX_PLAYERS: int = 8

# SFX identifiers
enum SFX {
	COIN,
	BUILD,
	BULLDOZE,
	UI_CLICK,
	UNLOCK,
	EVENT_NOTIFICATION,
}

# Procedurally generated audio samples (since no audio files provided)
var _sfx_samples: Dictionary = {}

func _ready() -> void:
	# Create music player
	_music_player = AudioStreamPlayer.new()
	_music_player.bus = "Master"
	_music_player.volume_db = linear_to_db(music_volume)
	add_child(_music_player)
	# Create SFX player pool
	for i in range(MAX_SFX_PLAYERS):
		var player = AudioStreamPlayer.new()
		player.bus = "Master"
		add_child(player)
		_sfx_players.append(player)
	# Generate procedural SFX
	_generate_sfx()
	# Start ambient music
	call_deferred("_start_music")

func _generate_sfx() -> void:
	_sfx_samples[SFX.COIN] = _generate_tone(880.0, 0.15, 0.3)
	_sfx_samples[SFX.BUILD] = _generate_tone(440.0, 0.25, 0.4)
	_sfx_samples[SFX.BULLDOZE] = _generate_tone(220.0, 0.3, 0.5)
	_sfx_samples[SFX.UI_CLICK] = _generate_tone(660.0, 0.08, 0.2)
	_sfx_samples[SFX.UNLOCK] = _generate_tone(1100.0, 0.4, 0.5)
	_sfx_samples[SFX.EVENT_NOTIFICATION] = _generate_tone(550.0, 0.3, 0.4)

func _generate_tone(frequency: float, duration: float, volume: float) -> AudioStreamWAV:
	var sample_rate: int = 22050
	var num_samples: int = int(sample_rate * duration)
	var audio = AudioStreamWAV.new()
	audio.format = AudioStreamWAV.FORMAT_8_BITS
	audio.mix_rate = sample_rate
	audio.stereo = false
	var data = PackedByteArray()
	data.resize(num_samples)
	for i in range(num_samples):
		var t = float(i) / sample_rate
		var envelope = clampf(1.0 - t / duration, 0.0, 1.0)
		var sample_val = sin(t * frequency * TAU) * envelope * volume
		data[i] = int(clampf(sample_val * 127.0 + 128.0, 0, 255))
	audio.data = data
	return audio

func _start_music() -> void:
	# Generate a simple ambient loop
	var sample_rate: int = 22050
	var duration: float = 8.0
	var num_samples: int = int(sample_rate * duration)
	var audio = AudioStreamWAV.new()
	audio.format = AudioStreamWAV.FORMAT_8_BITS
	audio.mix_rate = sample_rate
	audio.stereo = false
	audio.loop_mode = AudioStreamWAV.LOOP_FORWARD
	audio.loop_end = num_samples
	var data = PackedByteArray()
	data.resize(num_samples)
	for i in range(num_samples):
		var t = float(i) / sample_rate
		var sample_val = (
			sin(t * 220.0 * TAU) * 0.1 +
			sin(t * 330.0 * TAU) * 0.05 +
			sin(t * 165.0 * TAU) * 0.08
		)
		# Slow modulation for ambience
		sample_val *= (0.5 + 0.5 * sin(t * 0.5 * TAU))
		data[i] = int(clampf(sample_val * 127.0 + 128.0, 0, 255))
	audio.data = data
	_music_player.stream = audio
	_music_player.play()

func play_sfx(sfx_type: SFX) -> void:
	if sfx_volume <= 0.01:
		return
	if not _sfx_samples.has(sfx_type):
		return
	for player in _sfx_players:
		if not player.playing:
			player.stream = _sfx_samples[sfx_type]
			player.volume_db = linear_to_db(sfx_volume)
			player.play()
			return
	# All busy — skip this SFX

func play_ui_click() -> void:
	play_sfx(SFX.UI_CLICK)

func play_build() -> void:
	play_sfx(SFX.BUILD)

func play_bulldoze() -> void:
	play_sfx(SFX.BULLDOZE)

func play_coin() -> void:
	play_sfx(SFX.COIN)

func play_unlock() -> void:
	play_sfx(SFX.UNLOCK)

func play_event() -> void:
	play_sfx(SFX.EVENT_NOTIFICATION)

func set_music_volume(vol: float) -> void:
	music_volume = vol

func set_sfx_volume(vol: float) -> void:
	sfx_volume = vol

func set_music_enabled(enabled: bool) -> void:
	if enabled and not _music_player.playing:
		_music_player.play()
	elif not enabled and _music_player.playing:
		_music_player.stop()
