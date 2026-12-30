package org.beauzanni.lcr.gráficos;
import java.nio.ByteBuffer;
import static org.lwjgl.opengl.GL.createCapabilities;
import static org.lwjgl.stb.STBImage.stbi_load;
import static org.lwjgl.opengl.GL20.*;
import static org.lwjgl.glfw.GLFW.*;

public class CTM_VBO {
	public static void main(String[] args) {
		glfwInit();
		long ventana = glfwCreateWindow(400, 300, "Ventana programada usando lwjgl >:D", 0, 0);
		glfwSetWindowCloseCallback(ventana, new cerrando1());
		glfwSetKeyCallback(ventana, new moviendo1());
		glfwMakeContextCurrent(ventana);
		glfwSwapInterval(0);
		createCapabilities();
		glOrtho(-200, 200, -150, 150, 100, -100);
		glEnable(GL_DEPTH_TEST);
		glEnable(GL_TEXTURE_2D);
		glMatrixMode(GL_MODELVIEW_MATRIX);
		glClearColor(0, 0, 0, 1);
		ByteBuffer textura = stbi_load("./src/main/resources/texturas/Lámpara.png", new int[1], new int[1], new int[1], 4);
		int idtextura = glGenTextures();
		glBindTexture(GL_TEXTURE_2D, idtextura);
		glTexParameteri(GL_TEXTURE_2D, GL_TEXTURE_MIN_FILTER, GL_NEAREST);
		glTexParameteri(GL_TEXTURE_2D, GL_TEXTURE_MAG_FILTER, GL_NEAREST);
		glTexParameteri(GL_TEXTURE_2D, GL_TEXTURE_WRAP_S, GL_REPEAT);
		glTexParameteri(GL_TEXTURE_2D, GL_TEXTURE_WRAP_T, GL_REPEAT);
		glTexImage2D(GL_TEXTURE_2D, 0, GL_RGBA, 16, 16, 0, GL_RGBA, GL_UNSIGNED_BYTE, textura);
		glBufferData(GL_ARRAY_BUFFER, new int[] {1, 0, 50, 50, 50, 1, 1, 0, 50, 50, 0, 0, 50, 50, 0, 0, 1, 0, 50, 0, -1, 0, 50, 0, 0, -1, 1, 0, 0, 0, -2, 0, 50, 0, 50, -2, 1, 0, 0, 50}, GL_STATIC_DRAW);
		glBufferData(GL_ARRAY_BUFFER, new int[] {1, 1, 50, 50, 0, 1, 0, 50, 0, 0, 2, 1, 50, 50, 50, 2, 0, 50, 0, 50, 3, 1, 0, 50, 50, 3, 0, 0, 0, 50, 4, 1, 0, 50, 0, 4, 0, 0, 0, 0}, GL_STATIC_DRAW);
		
		while (!(glfwWindowShouldClose(ventana))) {
			glClear(GL_DEPTH_BUFFER_BIT | GL_COLOR_BUFFER_BIT);
			glDrawArrays();
			glDrawArrays();
			glfwSwapBuffers(ventana);
			glfwPollEvents();
		} 
		glfwTerminate(); 
	}	
}