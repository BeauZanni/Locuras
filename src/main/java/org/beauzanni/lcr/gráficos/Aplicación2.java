package org.beauzanni.lcr.gráficos;
import org.lwjgl.glfw.GLFWWindowCloseCallback;
import org.lwjgl.glfw.GLFWKeyCallback;
import java.nio.ByteBuffer;
import static org.lwjgl.opengl.GL.createCapabilities;
import static org.lwjgl.opengl.GL11.*;
import static org.lwjgl.glfw.GLFW.*;

public class Aplicación2 {
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		glfwInit();
		long ventana = glfwCreateWindow(400, 300, "Ventana programada usando lwjgl >:D", 0, 0);
		glfwSetWindowCloseCallback(ventana, new cerrando2());
		glfwSetKeyCallback(ventana, new moviendo2 ());
		glfwMakeContextCurrent(ventana);
		glfwSwapInterval(0);
		createCapabilities();
		glOrtho(-200, 200, -150, 150, 100, -100);
		glMatrixMode(GL_MODELVIEW_MATRIX);
		glClearColor(0, 0, 0, 1);
		glEnable(GL_DEPTH_TEST);
		glEnable(GL_LIGHTING);
		glEnable(GL_COLOR_MATERIAL);
		glEnable(GL_POLYGON_STIPPLE);
		float fuente[] = {1f, 1f, 1f, 1f};
		glLightModelfv(GL_LIGHT_MODEL_AMBIENT, fuente);
		glColorMaterial(GL_FRONT_AND_BACK, GL_AMBIENT);
		byte[] patrón = new byte[] { 
						15, 15, 15, 15, 15, 15, 15, 15, 
						15, 15, 15, 15, 15, 15, 15, 15,
						15, 15, 15, 15, 15, 15, 15, 15,
						15, 15, 15, 15, 15, 15, 15, 15,
						15, 15, 15, 15, 15, 15, 15, 15,
						15, 15, 15, 15, 15, 15, 15, 15,
						15, 15, 15, 15, 15, 15, 15, 15,
						 0,  0,  0,  0,  0,  0,  0,  0,
						15, 15, 15, 15, 15, 15, 15, 15,
						15, 15, 15, 15, 15, 15, 15, 15,
						15, 15, 15, 15, 15, 15, 15, 15,
						15, 15, 15, 15, 15, 15, 15, 15,
						15, 15, 15, 15, 15, 15, 15, 15,
						15, 15, 15, 15, 15, 15, 15, 15,
						15, 15, 15, 15, 15, 15, 15, 15,
						15, 15, 15, 15, 15, 15, 15, 15};
		glPolygonStipple((ByteBuffer)ByteBuffer.allocateDirect(1024+128).put(patrón).flip());
		
		while (!(glfwWindowShouldClose(ventana))) {
			glClear(GL_DEPTH_BUFFER_BIT | GL_COLOR_BUFFER_BIT);
			glFrontFace(GL_CCW);
			
			glBegin(GL_TRIANGLES);
			
			glColor3f(0.5f, 0, 0);
			glVertex3f(50, 50, 0);
			
			glColor3f(0, 0.5f, 0);
			glVertex3f(50, -50, 0);
			
			glColor3f(0, 0, 0.5f);
			glVertex3f(-50, -50, 0);
			glEnd();
			
			glFrontFace(GL_CW);
			glBegin(GL_TRIANGLE_FAN);
			glColor3f(1, 1, 1);
			glVertex3f(0, 0, 100);
			
			glColor3f(1, 0, 0);
			glVertex3f(50, 50, 0);
			
			glColor3f(0, 1, 0);
			glVertex3f(50, -50, 0);
			
			glColor3f(0, 0, 1);
			glVertex3f(-50, -50, 0);
			
			glColor3f(1, 0, 0);
			glVertex3f(50, 50, 0);
			glEnd();
						
			glfwSwapBuffers(ventana);
			glfwPollEvents();
		
		}
		glfwTerminate();
	}	
}

class cerrando2 extends GLFWWindowCloseCallback {
	public void invoke(long window) {
		glfwSetWindowShouldClose(window, true);
	}
}

class moviendo2 extends GLFWKeyCallback {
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