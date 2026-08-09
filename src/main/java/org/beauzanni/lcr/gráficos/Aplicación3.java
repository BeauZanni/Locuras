package org.beauzanni.lcr.gráficos;
import org.lwjgl.glfw.GLFWWindowCloseCallback;
import org.lwjgl.glfw.GLFWKeyCallback;
import java.nio.ByteBuffer;
import static org.lwjgl.opengl.GL.createCapabilities;
import static org.lwjgl.stb.STBImage.stbi_load;
import static org.lwjgl.opengl.GL11.*;
import static org.lwjgl.glfw.GLFW.*;

public class Aplicación3 {
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		glfwInit();
		long ventana = glfwCreateWindow(400, 300, "Ventana programada usando lwjgl >:D", 0, 0);
		glfwSetWindowCloseCallback(ventana, new cerrando3());
		glfwSetKeyCallback(ventana, new moviendo3());
		glfwMakeContextCurrent(ventana);
		glfwSwapInterval(0);
		createCapabilities();
		glOrtho(-200, 200, -150, 150, 100, -100);
		glMatrixMode(GL_MODELVIEW_MATRIX);
		glClearColor(0, 0, 0, 1);
		ByteBuffer textura = stbi_load("./src/main/resources/lamp.png", new int[1], new int[1], new int[1], 4);
		glRasterPos2d(-200, -150);
		glPixelZoom(10, 10);
		
		while (!(glfwWindowShouldClose(ventana))) {
			glClear(GL_COLOR_BUFFER_BIT);
			
			glDrawPixels(16, 16, GL_RGBA, GL_UNSIGNED_BYTE, textura);
			
			glfwSwapBuffers(ventana);
			glfwPollEvents();
		
		} 
		glfwTerminate(); 
	}	
}

class cerrando3 extends GLFWWindowCloseCallback {
	public void invoke(long window) {
		glfwSetWindowShouldClose(window, true);
	}
}

class moviendo3 extends GLFWKeyCallback {
	public void invoke(long ventana, int key, int scancode, int action, int mods) {
		switch (key) {
			case GLFW_KEY_UP:
				glRotatef(20, 0, 1, 0);
				break;
			case GLFW_KEY_DOWN:
				glRotatef(20, 0, -1, 0);
				break;
			case GLFW_KEY_LEFT:
				glRotatef(20, 0, 0, -1);
				break;
			case GLFW_KEY_RIGHT:
				glRotatef(20, 0, 0, 1);
				break;
		}		
	}
}