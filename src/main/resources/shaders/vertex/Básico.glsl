#version 330 core

layout(location = 0) in ivec2 inUV;
layout(location = 1) in int inTexture;
layout(location = 2) in ivec3 inPosition;

out vec2 uv;
flat out int textureId;

void main() {
    uv = vec2(inUV);
    textureId = inTexture;

    gl_Position = vec4(
        inPosition.x,
        inPosition.y,
        inPosition.z,
        1.0
    );
}