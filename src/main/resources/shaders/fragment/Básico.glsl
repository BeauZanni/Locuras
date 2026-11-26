#version 330 core

in vec2 uv;

uniform sampler2D textura;

out vec4 FragColor;

void main() {
    FragColor = texture(textura, uv);
}