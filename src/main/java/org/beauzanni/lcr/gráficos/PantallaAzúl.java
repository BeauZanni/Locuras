package org.beauzanni.lcr.gráficos;
import static org.lwjgl.opengl.GL.createCapabilities;
import org.lwjgl.glfw.GLFWWindowCloseCallback;
import org.lwjgl.opengl.GL11;
import org.lwjgl.glfw.GLFW;

public class PantallaAzúl {
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		GLFW.glfwInit();
		long window = GLFW.glfwCreateWindow(400, 300, "Ventana programada usando lwjgl >:D", 0, 0);
		
		GLFW.glfwSetWindowCloseCallback(window, new cerrando1());
		GLFW.glfwMakeContextCurrent(window);
		GLFW.glfwSwapInterval(0);
		createCapabilities();
		GL11.glClearColor(0, 0, 1, 0);
		
		while (!(GLFW.glfwWindowShouldClose(window))) {
			GLFW.glfwSwapBuffers(window);
			GLFW.glfwPollEvents();
			GL11.glClear(GL11.GL_COLOR_BUFFER_BIT | GL11.GL_DEPTH_BUFFER_BIT);
			
		}
		
		GLFW.glfwTerminate();
		
	}	
}

class cerrando1 extends GLFWWindowCloseCallback {
	public void invoke(long window) {
		GLFW.glfwSetWindowShouldClose(window, true);
	}
}
