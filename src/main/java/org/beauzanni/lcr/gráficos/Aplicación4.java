package org.beauzanni.lcr.gráficos;
import org.lwjgl.glfw.GLFWWindowCloseCallback;
import org.lwjgl.glfw.GLFWKeyCallback;
import java.nio.ByteBuffer;
import static org.lwjgl.opengl.GL.createCapabilities;
import static org.lwjgl.stb.STBImage.stbi_load;
import static org.lwjgl.opengl.GL11.*;
import static org.lwjgl.glfw.GLFW.*;

public class Aplicación4 {
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		glfwInit();
		long ventana = glfwCreateWindow(400, 300, "Ventana programada usando lwjgl >:D", 0, 0);
		glfwSetWindowCloseCallback(ventana, new cerrando4());
		glfwSetKeyCallback(ventana, new moviendo4 ());
		glfwMakeContextCurrent(ventana);
		glfwSwapInterval(0);
		createCapabilities();
		glOrtho(-200, 200, -150, 150, 100, -100);
		glEnable(GL_DEPTH_TEST);
		glEnable(GL_TEXTURE_2D);
		glMatrixMode(GL_MODELVIEW_MATRIX);
		glClearColor(0, 0, 0, 1);
		ByteBuffer textura = stbi_load("./src/main/resources/lamp.png", new int[1], new int[1], new int[1], 4);
		int idtextura = glGenTextures();
		glBindTexture(GL_TEXTURE_2D, idtextura);
		glTexParameteri(GL_TEXTURE_2D, GL_TEXTURE_MIN_FILTER, GL_NEAREST);
		glTexParameteri(GL_TEXTURE_2D, GL_TEXTURE_MAG_FILTER, GL_NEAREST);
		glTexParameteri(GL_TEXTURE_2D, GL_TEXTURE_WRAP_S, GL_REPEAT);
		glTexParameteri(GL_TEXTURE_2D, GL_TEXTURE_WRAP_T, GL_REPEAT);
		glTexImage2D(GL_TEXTURE_2D, 0, GL_RGBA, 16, 16, 0, GL_RGBA, GL_UNSIGNED_BYTE, textura);
		
		while (!(glfwWindowShouldClose(ventana))) {
			glClear(GL_DEPTH_BUFFER_BIT | GL_COLOR_BUFFER_BIT);
			
			glBegin(GL_QUAD_STRIP);
			
			glTexCoord2d(1, 1);
			glVertex3f(50, 50, 0);
			glTexCoord2d(1, 0);
			glVertex3f(50, 0, 0);
			
			glTexCoord2d(2, 1);
			glVertex3f(50, 50, 50);
			glTexCoord2d(2, 0);
			glVertex3f(50, 0, 50);
			
			glTexCoord2d(3, 1);
			glVertex3f(0, 50, 50);
			glTexCoord2d(3, 0);
			glVertex3f(0, 0, 50);
			
			glTexCoord2d(4, 1);
			glVertex3f(0, 50, 0);
			glTexCoord2d(4, 0);
			glVertex3f(0, 0, 0);
			
			glEnd();
			
			glBegin(GL_QUAD_STRIP);
			
			glTexCoord2d(1, 0);
			glVertex3f(50, 50, 50);
			glTexCoord2d(1, 1);
			glVertex3f(0, 50, 50);
			
			glTexCoord2d(0, 0);
			glVertex3f(50, 50, 0);
			glTexCoord2d(0, 1);
			glVertex3f(0, 50, 0);
			
			glTexCoord2d(-1, 0);
			glVertex3f(50, 0, 0);
			glTexCoord2d(-1, 1);
			glVertex3f(0, 0, 0);
			
			glTexCoord2d(-2, 0);
			glVertex3f(50, 0, 50);
			glTexCoord2d(-2, 1);
			glVertex3f(0, 0, 50);
			
			glEnd();
			
			
			glfwSwapBuffers(ventana);
			glfwPollEvents();
		
		} 
		glfwTerminate(); 
	}	
}

class cerrando4 extends GLFWWindowCloseCallback {
	public void invoke(long window) {
		glfwSetWindowShouldClose(window, true);
	}
}

class moviendo4 extends GLFWKeyCallback {
	public void invoke(long ventana, int key, int scancode, int action, int mods) {
		switch (key) {
			case GLFW_KEY_UP:				glRotatef(20, 0, 0, 1);
				break;
			case GLFW_KEY_DOWN:
				glRotatef(20, 0, 0, -1);
				break;
			case GLFW_KEY_RIGHT:
				glRotatef(20, 0, 1, 0);
				break;
			case GLFW_KEY_LEFT:
				glRotatef(20, 0, -1, 0);
				break;
		}		
	}
}