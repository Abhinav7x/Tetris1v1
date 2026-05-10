#ifdef GL_ES
precision mediump float;
#endif

uniform sampler2D u_texture;
uniform float u_time;
varying vec2 v_texCoord;

void main() {
    vec4 color = texture2D(u_texture, v_texCoord);

    // Scanlines
    float scanline = sin(v_texCoord.y * 800.0) * 0.04;
    color.rgb -= scanline;

    // Vignette
    vec2 uv = v_texCoord - 0.5;
    float vignette = 1.0 - dot(uv * 1.4, uv * 1.4);
    color.rgb *= vignette;

    // Slight RGB shift
    vec2 offset = vec2(0.001, 0.0);
    float r = texture2D(u_texture, v_texCoord + offset).r;
    float b = texture2D(u_texture, v_texCoord - offset).b;
    color.r = r;
    color.b = b;

    gl_FragColor = color;
}
