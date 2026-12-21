package org.beauzanni.lcr.gráficos;
import static org.lwjgl.glfw.GLFW.GLFW_KEY_DOWN;
import static org.lwjgl.glfw.GLFW.GLFW_KEY_LEFT;
import static org.lwjgl.glfw.GLFW.GLFW_KEY_RIGHT;
import static org.lwjgl.glfw.GLFW.GLFW_KEY_UP;
import static org.lwjgl.glfw.GLFW.glfwSetWindowShouldClose;
import static org.lwjgl.opengl.GL11.glRotatef;
import org.lwjgl.glfw.*;

public class IO1 {
}

class cerrando1 extends GLFWWindowCloseCallback {
	public void invoke(long window) {
		glfwSetWindowShouldClose(window, true);
	}
}

class moviendo1 extends GLFWKeyCallback {
    @Override
    public void invoke(long ventana, int key, int scancode, int action, int mods) {
        switch (key) {
            case GLFW_KEY_UP:
            	glRotatef(20f, 0f, 1f, 0f);
            	break;
            	
            case GLFW_KEY_DOWN:
            	glRotatef(-20f, 0f, 1f, 0f); 
            	break;
            	
            case GLFW_KEY_LEFT:
            	glRotatef(20f, 0f, 0f, 1f); 
            	break;
            	
            case GLFW_KEY_RIGHT:
            	glRotatef(-20f, 0f, 0f, 1f); 
            	break;
        }
    }
}