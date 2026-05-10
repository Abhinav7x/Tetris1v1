package com.tetris1v1.assets

import com.badlogic.gdx.graphics.Texture
import com.badlogic.gdx.graphics.g2d.TextureRegion
import com.tetris1v1.utils.Constants

class SkinManager {
    private val skins = mutableMapOf<String, Texture>()
    var currentSkinId = Constants.SKIN_DEFAULT

    fun addSkin(id: String, texture: Texture) {
        skins[id] = texture
    }

    fun getBlockTexture(): TextureRegion {
        val tex = skins[currentSkinId] ?: skins[Constants.SKIN_DEFAULT]!!
        // Assuming 32x32 blocks in a strip. Returning first block for placeholder.
        return TextureRegion(tex, 0, 0, 32, 32)
    }
}
