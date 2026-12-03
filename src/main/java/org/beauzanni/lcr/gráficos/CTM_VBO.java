package org.beauzanni.lcr.gráficos;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.FloatBuffer;
import java.nio.IntBuffer;

import org.lwjgl.BufferUtils;
import org.lwjgl.stb.STBImage;
import org.lwjgl.system.MemoryStack;

import static org.lwjgl.opengl.GL.createCapabilities;
import static org.lwjgl.opengl.GL11.*;
import static org.lwjgl.opengl.GL13.GL_TEXTURE0;
import static org.lwjgl.opengl.GL13.glActiveTexture;
import static org.lwjgl.opengl.GL15.*;
import static org.lwjgl.opengl.GL20.*;
import static org.lwjgl.glfw.GLFW.*;

public class CTM_VBO {

    // Cada vértice: UV(2 floats) + posición(3 floats) = 5 floats
    private static final float[] VERTICES = {
        // u,  v,   x,    y,   z
        0f, 0f,   50f,  50f, 0f,
        1f, 0f,  -50f,  50f, 0f,
        0f, 1f,   50f, -50f, 0f,
        1f, 1f,  -50f, -50f, 0f
    };

    public static void main(String[] args) throws IOException {
        glfwSetErrorCallback((code, desc) ->
                System.err.println("GLFW error [" + code + "]: " + desc));

        if (!glfwInit()) {
            throw new IllegalStateException("No se pudo inicializar GLFW");
        }

        // Contexto OpenGL 2.0 (compatibilidad). Sin perfil ni forward-compat.
        glfwWindowHint(GLFW_CONTEXT_VERSION_MAJOR, 2);
        glfwWindowHint(GLFW_CONTEXT_VERSION_MINOR, 0);

        long ventana = glfwCreateWindow(400, 300,
                "Ventana programada usando lwjgl >:D", 0, 0);
        if (ventana == 0) {
            glfwTerminate();
            throw new IllegalStateException("No se pudo crear la ventana");
        }

        glfwSetWindowCloseCallback(ventana, new cerrando());
        glfwSetKeyCallback(ventana, new moviendo());
        glfwMakeContextCurrent(ventana);
        glfwSwapInterval(1);
        createCapabilities();

        glClearColor(0f, 0f, 0f, 1f);
        glEnable(GL_DEPTH_TEST);

        // ---------- Proyección (matriz fija, válida en 2.0) ----------
        glMatrixMode(GL_PROJECTION);
        glLoadIdentity();
        glOrtho(-200, 200, -150, 150, -100, 100);
        glMatrixMode(GL_MODELVIEW);
        glLoadIdentity();

        // ---------- VBO (sin VAO: no existe en 2.0) ----------
        int vbo = glGenBuffers();
        glBindBuffer(GL_ARRAY_BUFFER, vbo);
        FloatBuffer buffer = BufferUtils.createFloatBuffer(VERTICES.length);
        buffer.put(VERTICES).flip();
        glBufferData(GL_ARRAY_BUFFER, buffer, GL_STATIC_DRAW);

        // ---------- Textura ----------
        int idTextura = glGenTextures();
        glBindTexture(GL_TEXTURE_2D, idTextura);
        glTexParameteri(GL_TEXTURE_2D, GL_TEXTURE_MIN_FILTER, GL_NEAREST);
        glTexParameteri(GL_TEXTURE_2D, GL_TEXTURE_MAG_FILTER, GL_NEAREST);
        glTexParameteri(GL_TEXTURE_2D, GL_TEXTURE_WRAP_S, GL_REPEAT);
        glTexParameteri(GL_TEXTURE_2D, GL_TEXTURE_WRAP_T, GL_REPEAT);

        ByteBuffer textura;
        int ancho, alto;
        try (MemoryStack stack = MemoryStack.stackPush()) {
            IntBuffer w = stack.mallocInt(1);
            IntBuffer h = stack.mallocInt(1);
            IntBuffer canales = stack.mallocInt(1);

            byte[] bytes = leerRecursoBytes("/texturas/Lámpara.png");
            ByteBuffer raw = BufferUtils.createByteBuffer(bytes.length);
            raw.put(bytes).flip();

            textura = STBImage.stbi_load_from_memory(raw, w, h, canales, 4);
            if (textura == null) {
                throw new IOException("STB no pudo cargar la textura: "
                        + STBImage.stbi_failure_reason());
            }
            ancho = w.get(0);
            alto  = h.get(0);
        }

        glTexImage2D(GL_TEXTURE_2D, 0, GL_RGBA, ancho, alto, 0,
                GL_RGBA, GL_UNSIGNED_BYTE, textura);
        STBImage.stbi_image_free(textura);

        // ---------- Shaders (GLSL 1.10) ----------
        String vertexSrc   = leerRecursoTexto("/shaders/vertex/Básico.glsl");
        String fragmentSrc = leerRecursoTexto("/shaders/fragment/Básico.glsl");

        int vs = compilarShader(GL_VERTEX_SHADER, vertexSrc, "vertex");
        int fs = compilarShader(GL_FRAGMENT_SHADER, fragmentSrc, "fragment");

        int programa = glCreateProgram();
        glAttachShader(programa, vs);
        glAttachShader(programa, fs);
        glLinkProgram(programa);
        if (glGetProgrami(programa, GL_LINK_STATUS) == GL_FALSE) {
            String log = glGetProgramInfoLog(programa);
            throw new IllegalStateException("Error al linkar programa:\n" + log);
        }
        glDeleteShader(vs);
        glDeleteShader(fs);
        glUseProgram(programa);

        // Ubicaciones de atributos: se consultan DESPUÉS del link
        int locUV  = glGetAttribLocation(programa, "inUV");
        int locPos = glGetAttribLocation(programa, "inPosition");
        if (locUV < 0 || locPos < 0) {
            throw new IllegalStateException(
                    "No se encontraron los atributos en el shader "
                    + "(inUV=" + locUV + ", inPosition=" + locPos + ")");
        }

        glBindBuffer(GL_ARRAY_BUFFER, vbo);
        int stride = 5 * Float.BYTES;
        glVertexAttribPointer(locUV,  2, GL_FLOAT, false, stride, 0);
        glVertexAttribPointer(locPos, 3, GL_FLOAT, false, stride, 2 * Float.BYTES);
        glEnableVertexAttribArray(locUV);
        glEnableVertexAttribArray(locPos);

        // Uniform del sampler
        int locTextura = glGetUniformLocation(programa, "uTextura");
        glUniform1i(locTextura, 0);

        // ---------- Loop ----------
        while (!glfwWindowShouldClose(ventana)) {
            glClear(GL_COLOR_BUFFER_BIT | GL_DEPTH_BUFFER_BIT);

            glActiveTexture(GL_TEXTURE0);
            glBindTexture(GL_TEXTURE_2D, idTextura);
            glBindBuffer(GL_ARRAY_BUFFER, vbo);
            glDrawArrays(GL_TRIANGLE_STRIP, 0, 4);

            glfwSwapBuffers(ventana);
            glfwPollEvents();
        }

        glDeleteProgram(programa);
        glDeleteBuffers(vbo);
        glDeleteTextures(idTextura);
        glfwTerminate();
    }

    private static byte[] leerRecursoBytes(String ruta) throws IOException {
        try (InputStream is = CTM_VBO.class.getResourceAsStream(ruta)) {
            if (is == null) {
                throw new IOException("Recurso no encontrado: " + ruta);
            }
            return is.readAllBytes();
        }
    }

    private static String leerRecursoTexto(String ruta) throws IOException {
        return new String(leerRecursoBytes(ruta));
    }

    private static int compilarShader(int tipo, String fuente, String nombre) {
        int shader = glCreateShader(tipo);
        glShaderSource(shader, fuente);
        glCompileShader(shader);
        if (glGetShaderi(shader, GL_COMPILE_STATUS) == GL_FALSE) {
            String log = glGetShaderInfoLog(shader);
            throw new IllegalStateException(
                    "Error compilando shader " + nombre + ":\n" + log);
        }
        return shader;
    }
}