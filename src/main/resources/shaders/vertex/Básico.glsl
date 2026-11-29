#version 330 core

layout(location = 0) in ivec2 inUV;
layout(location = 1) in ivec3 inPosition;

out vec2 uv;

void main() {
    uv = vec2(inUV);

    gl_Position = vec4(
        float(inPosition.x) / 200.0,
        float(inPosition.y) / 150.0,
        float(inPosition.z) / 100.0,
        1.0
    );
}