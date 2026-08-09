package org.beauzanni.lcr.gráficos;
import org.lwjgl.glfw.GLFWWindowCloseCallback;
import org.lwjgl.glfw.GLFWKeyCallback;
import java.nio.ByteBuffer;
import static org.lwjgl.opengl.GL.createCapabilities;
import static org.lwjgl.stb.STBImage.stbi_load;
import static org.lwjgl.opengl.GL11.*;
import static org.lwjgl.glfw.GLFW.*;

public class Aplicación5 {
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		glfwInit();
		long ventana = glfwCreateWindow(400, 300, "Ventana programada usando lwjgl >:D", 0, 0);
		glfwSetWindowCloseCallback(ventana, new cerrando5());
		glfwSetKeyCallback(ventana, new moviendo5 ());
		glfwMakeContextCurrent(ventana);
		glfwSwapInterval(0);
		
		createCapabilities();
		glOrtho(-200, 200, -150, 150, 100, -100);
		glEnable(GL_DEPTH_TEST);
		glEnable(GL_TEXTURE_2D);
		glMatrixMode(GL_MODELVIEW_MATRIX);
		glClearColor(0, 0, 0, 1);
		
		ByteBuffer[] contenedor = {stbi_load("./src/main/resources/lamp.png", new int[1], new int[1], new int[1], 4),
								   stbi_load("./src/main/resources/bookshelf.png", new int[1], new int[1], new int[1], 4)};
		int[] texturas = new int[2];
		glGenTextures(texturas);
		for (int contador = 0; contador < texturas.length; contador++) {
			glBindTexture(GL_TEXTURE_2D, texturas[contador]);
			glTexParameteri(GL_TEXTURE_2D, GL_TEXTURE_MIN_FILTER, GL_NEAREST);
			glTexParameteri(GL_TEXTURE_2D, GL_TEXTURE_MAG_FILTER, GL_NEAREST);
			glTexParameteri(GL_TEXTURE_2D, GL_TEXTURE_WRAP_S, GL_REPEAT);
			glTexParameteri(GL_TEXTURE_2D, GL_TEXTURE_WRAP_T, GL_REPEAT);
			glTexImage2D(GL_TEXTURE_2D, 0, GL_RGBA, 16, 16, 0, GL_RGBA, GL_UNSIGNED_BYTE, contenedor[contador]);	
		}
		
		while (!(glfwWindowShouldClose(ventana))) {
			glClear(GL_DEPTH_BUFFER_BIT | GL_COLOR_BUFFER_BIT);
			
			glBindTexture(GL_TEXTURE_2D, 1);
			glBegin(GL_QUAD_STRIP);
			
			glTexCoord2f(0, 0);
			glVertex2f(0, 50);
			glTexCoord2f(0, 1);
			glVertex2f(0, 0);
			
			glTexCoord2f(1, 0);
			glVertex2f(50, 50);
			glTexCoord2f(1, 1);
			glVertex2f(50, 0);
			
			glEnd();
			
			glBindTexture(GL_TEXTURE_2D, 2);
			glBegin(GL_QUAD_STRIP);
			
			glTexCoord2f(0, 0);
			glVertex2f(50, 50);
			glTexCoord2f(0, 1);
			glVertex2f(50, 0);
			
			glTexCoord2f(1, 0);
			glVertex2f(100, 50);
			glTexCoord2f(1, 1);
			glVertex2f(100,0);
			
			glEnd();
			
			glfwSwapBuffers(ventana);
			glfwPollEvents();
		
		} 
		
		glfwTerminate(); 
	
	}
}

class cerrando5 extends GLFWWindowCloseCallback {
	public void invoke(long window) {
		glfwSetWindowShouldClose(window, true);
	}
}

class moviendo5 extends GLFWKeyCallback {
	public void invoke(long ventana, int key, int scancode, int action, int mods) {
		switch (key) {
			case GLFW_KEY_UP:
				glTranslatef(0, 20, 0);
				break;
			case GLFW_KEY_DOWN:
				glTranslatef(0, -20, 0);
				break;
			case GLFW_KEY_RIGHT:
				glTranslatef(20, 0, 0);
				break;
			case GLFW_KEY_LEFT:
				glTranslatef(-20, 0, 0);
				break;
		}		
	}
}