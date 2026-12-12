package org.beauzanni.lcr.gráficos;
import static org.lwjgl.glfw.GLFW.GLFW_KEY_DOWN;
import static org.lwjgl.glfw.GLFW.GLFW_KEY_LEFT;
import static org.lwjgl.glfw.GLFW.GLFW_KEY_RIGHT;
import static org.lwjgl.glfw.GLFW.GLFW_KEY_UP;
import static org.lwjgl.glfw.GLFW.glfwSetWindowShouldClose;
import org.lwjgl.glfw.*;

public class IO2 {
}

class cerrando2 extends GLFWWindowCloseCallback {
	public void invoke(long window) {
		glfwSetWindowShouldClose(window, true);
	}
}

class moviendo2 extends GLFWKeyCallback {

    @Override
    public void invoke(long ventana, int key, int scancode, int action, int mods) {
        switch (key) {
            case GLFW_KEY_UP:
            	anguloY += paso;
            	break;
            	
            case GLFW_KEY_DOWN:
            	anguloY -= paso; 
            	break;
            	
            case GLFW_KEY_LEFT:
            	anguloZ -= paso; 
            	break;
            	
            case GLFW_KEY_RIGHT:
            	anguloZ += paso; 
            	break;
        }
    }
}