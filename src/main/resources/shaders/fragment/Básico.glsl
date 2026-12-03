#version 120

varying vec2 uv;
uniform sampler2D textura;

void main() {
    gl_FragColor = texture2D(textura, uv);
}