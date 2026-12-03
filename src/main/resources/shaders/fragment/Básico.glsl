#version 120 core

variying vec2 uv;
uniform sampler2D textura;

void main() {
    gl_FragColor = texture(textura, uv);
}