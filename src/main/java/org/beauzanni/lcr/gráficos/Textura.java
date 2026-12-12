package org.beauzanni.lcr.gráficos;
import java.nio.ByteBuffer;
import static org.lwjgl.opengl.GL.createCapabilities;
import static org.lwjgl.stb.STBImage.stbi_load;
import static org.lwjgl.opengl.GL11.*;
import static org.lwjgl.glfw.GLFW.*;

public class Textura {
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		glfwInit();
		long ventana = glfwCreateWindow(400, 300, "Ventana programada usando lwjgl >:D", 0, 0);
		glfwSetWindowCloseCallback(ventana, new cerrando1());
		glfwSetKeyCallback(ventana, new moviendo1());
		glfwMakeContextCurrent(ventana);
		glfwSwapInterval(0);
		createCapabilities();
		glOrtho(-200, 200, -150, 150, 100, -100);
		glMatrixMode(GL_MODELVIEW_MATRIX);
		glClearColor(0, 0, 0, 1);
		ByteBuffer textura = stbi_load("./src/main/resources/texturas/Lámpara.png", new int[1], new int[1], new int[1], 4);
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