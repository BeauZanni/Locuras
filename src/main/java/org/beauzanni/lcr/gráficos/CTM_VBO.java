package org.beauzanni.lcr.gráficos;
import java.io.IOException;
import java.nio.ByteBuffer;

import static org.lwjgl.opengl.GL.createCapabilities;
import static org.lwjgl.stb.STBImage.stbi_load;
import static org.lwjgl.opengl.GL30.*;
import static org.lwjgl.glfw.GLFW.*;

public class CTM_VBO {
	public static void main(String[] args) throws IOException {
		glfwInit();
		long ventana = glfwCreateWindow(400, 300, "Ventana programada usando lwjgl >:D", 0, 0);
		glfwSetWindowCloseCallback(ventana, new cerrando());
		glfwSetKeyCallback(ventana, new moviendo());
		glfwMakeContextCurrent(ventana);
		glfwSwapInterval(0);
		createCapabilities();
		glOrtho(-200, 200, -150, 150, 100, -100);
		glEnable(GL_DEPTH_TEST);
		glEnable(GL_TEXTURE_2D);
		glMatrixMode(GL_MODELVIEW_MATRIX);
		glClearColor(0, 0, 0, 1);
		int idtextura = glGenTextures();
		glBindTexture(GL_TEXTURE_2D, idtextura);
		glTexParameteri(GL_TEXTURE_2D, GL_TEXTURE_MIN_FILTER, GL_NEAREST);
		glTexParameteri(GL_TEXTURE_2D, GL_TEXTURE_MAG_FILTER, GL_NEAREST);
		glTexParameteri(GL_TEXTURE_2D, GL_TEXTURE_WRAP_S, GL_REPEAT);
		glTexParameteri(GL_TEXTURE_2D, GL_TEXTURE_WRAP_T, GL_REPEAT);
		ByteBuffer textura = stbi_load("./src/main/resources/texturas/Lámpara.png", new int[1], new int[1], new int[1], 4);
		glTexImage2D(GL_TEXTURE_2D, 0, GL_RGBA, 16, 16, 0, GL_RGBA, GL_UNSIGNED_BYTE, textura);
		glGenBuffers();
		glGenBuffers();
		glBindBuffer(GL_ARRAY_BUFFER, 1);
		glBufferData(GL_ARRAY_BUFFER, new int[]{1, 1, 50, 50, 0, 1, 0, 50, 0, 0, 2, 1, 50, 50, 50, 2, 0, 50, 0, 50, 3, 1, 0, 50, 50, 3, 0, 0, 0, 50, 4, 1, 0, 50, 0, 4, 0, 0, 0, 0}, 1);
		glBindBuffer(GL_ARRAY_BUFFER, 2);
		glBufferData(GL_ARRAY_BUFFER, new int[]{1, 0, 50, 50, 50, 1, 1, 0, 50, 50, 0, 0, 50, 50, 0, 0, 1, 0, 50, 0, -1, 0, 50, 0, 0, -1, 1, 0, 0, 0, -2, 0, 50, 0, 50, -2, 1, 0, 0, 50}, 2);
		glGenVertexArrays();
		glBindVertexArray(1);
		glEnableVertexAttribArray(1);
		glEnableVertexAttribArray(2);
		glVertexAttribPointer(1, 2, GL_INT, false, Integer.BYTES * 5, Integer.BYTES* 2);
		glVertexAttribPointer(2, 3, GL_INT, false, Integer.BYTES * 5, 0);
		String vertexShader = new String(
			    CTM_VBO.class
			        .getResourceAsStream("/shaders/vertex/Básico.glsl")
			        .readAllBytes()
			);

			String fragmentShader = new String(
			    CTM_VBO.class
			        .getResourceAsStream("/shaders/fragment/Básico.glsl")
			        .readAllBytes()
			);	
		int vs = glCreateShader(GL_VERTEX_SHADER);
		int fs = glCreateShader(GL_FRAGMENT_SHADER);
		glShaderSource(vs, vertexShader);
		glShaderSource(fs, fragmentShader);
		glCompileShader(vs);
		glCompileShader(fs);
		int programa = glCreateProgram();
		glAttachShader(programa, vs);
		glAttachShader(programa, fs);
		glLinkProgram(programa);
		glUseProgram(programa);
		
		while (!(glfwWindowShouldClose(ventana))) {
			glClear(GL_DEPTH_BUFFER_BIT | GL_COLOR_BUFFER_BIT);
			glDrawArrays(GL_QUAD_STRIP, 0, 1);		
			glDrawArrays(GL_QUAD_STRIP, 0, 2);
			glfwSwapBuffers(ventana);
			glfwPollEvents();
		} 
		glfwTerminate(); 
	}	
}