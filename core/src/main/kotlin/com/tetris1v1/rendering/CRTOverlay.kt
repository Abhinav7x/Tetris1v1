package com.tetris1v1.rendering

import com.badlogic.gdx.Gdx
import com.badlogic.gdx.graphics.Pixmap
import com.badlogic.gdx.graphics.glutils.FrameBuffer
import com.badlogic.gdx.graphics.glutils.ShaderProgram
import com.badlogic.gdx.graphics.g2d.SpriteBatch

class CRTOverlay(private val batch: SpriteBatch) {
    private lateinit var fbo: FrameBuffer
    private lateinit var shader: ShaderProgram
    private var time = 0f

    fun init() {
        fbo = FrameBuffer(Pixmap.Format.RGBA8888, Gdx.graphics.width, Gdx.graphics.height, false)
        shader = ShaderProgram(Gdx.files.internal("shaders/crt.vert"), Gdx.files.internal("shaders/crt.frag"))
        if (!shader.isCompiled) {
            Gdx.app.error("Shader", shader.log)
        }
    }

    fun begin() {
        fbo.begin()
    }

    fun end() {
        fbo.end()
        time += Gdx.graphics.deltaTime
        
        batch.begin()
        batch.shader = shader
        shader.setUniformf("u_time", time)
        // Texture is flipped from FBO
        batch.draw(fbo.colorBufferTexture, 0f, 0f, Gdx.graphics.width.toFloat(), Gdx.graphics.height.toFloat(), 0f, 0f, 1f, 1f)
        batch.end()
        batch.shader = null
    }

    fun dispose() {
        fbo.dispose()
        shader.dispose()
    }
}
