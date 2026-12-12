#version 120
attribute vec2 iuv;
attribute vec3 posicion;
vec4 editado;
varying vec2 uv;

void main() {
    uv = vec2(iuv);
    editado = gl_ModelViewProjectionMatrix * vec4(posicion, 1.0);
    gl_Position = vec4(editado.x, editado.y, editado.z, 1);
}