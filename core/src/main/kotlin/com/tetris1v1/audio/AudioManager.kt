package com.tetris1v1.audio

import com.badlogic.gdx.assets.AssetManager
import com.badlogic.gdx.audio.Music
import com.badlogic.gdx.audio.Sound

object AudioManager {
    private var bgm: Music? = null
    private val sounds = mutableMapOf<SFX, Sound>()
    var volume = 1.0f

    enum class SFX {
        MOVE, ROTATE, LOCK, CLEAR_SINGLE, CLEAR_TETRIS, GARBAGE_IN, GARBAGE_OUT
    }

    fun init(assetManager: AssetManager) {
        bgm = assetManager.get("audio/bgm_main.ogg", Music::class.java)
        bgm?.isLooping = true
        
        sounds[SFX.MOVE] = assetManager.get("audio/sfx_move.ogg", Sound::class.java)
        sounds[SFX.ROTATE] = assetManager.get("audio/sfx_rotate.ogg", Sound::class.java)
        sounds[SFX.LOCK] = assetManager.get("audio/sfx_lock.ogg", Sound::class.java)
        sounds[SFX.CLEAR_SINGLE] = assetManager.get("audio/sfx_clear_single.ogg", Sound::class.java)
        sounds[SFX.CLEAR_TETRIS] = assetManager.get("audio/sfx_clear_tetris.ogg", Sound::class.java)
        sounds[SFX.GARBAGE_IN] = assetManager.get("audio/sfx_garbage.ogg", Sound::class.java)
    }

    fun playBGM() {
        bgm?.volume = volume * 0.5f
        bgm?.play()
    }

    fun stopBGM() {
        bgm?.stop()
    }

    fun play(sfx: SFX) {
        sounds[sfx]?.play(volume)
    }
}
