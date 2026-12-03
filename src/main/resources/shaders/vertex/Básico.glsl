#version 120 core

attribute vec2 inUV;
attribute vec3 inPosition;
variying vec2 uv;

void main() {
    uv = vec2(inUV);
    gl_Position = vec4(
        float(inPosition.x) / 200.0,
        float(inPosition.y) / 150.0,
        float(inPosition.z) / 100.0,
        1.0);
}