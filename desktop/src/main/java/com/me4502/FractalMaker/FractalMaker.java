package com.me4502.FractalMaker;

import java.awt.Font;

import org.newdawn.slick.GameContainer;
import org.newdawn.slick.Graphics;
import org.newdawn.slick.opengl.renderer.Renderer;

import com.me4502.FractalMaker.GUI.FractalScreen;
import com.me4502.MAPL.MAPL;
import com.me4502.MAPL.rendering.FontRenderer;
import com.me4502.MAPL.slick.MAPLSlickProgram;
import com.me4502.MAPL.slick.SlickMAPL;
import com.me4502.MAPL.slick.rendering.SlickFontRenderer;

public class FractalMaker implements MAPLSlickProgram {

	public static FractalMaker instance;

	public FractalMaker() {

		instance = this;
	}

	public static final int startX = 600, startY = 650;
	private static float scaleX, scaleY;
	private static int displayWidth, displayHeight;

	public GameContainer container;
	private FractalScreen currentScreen;

	public FontRenderer mainFont;

	public static void main(String[] args) {

		Renderer.setRenderer(Renderer.VERTEX_ARRAY_RENDERER);
		new SlickMAPL().setup(new FractalMaker(), "Mathematical Equation Visualizer", startX, startY);
		scaleX = 1f;
		scaleY = 1f;
	}

	@Override
	public String getProgramName() {
		return "Mathematical Equation Visualizer";
	}

	public int getWindowWidth() {
		return displayWidth;
	}

	public int getWindowHeight() {
		return displayHeight;
	}

	public float getWindowScaleX() {
		return scaleX;
	}

	public float getWindowScaleY() {
		return scaleY;
	}

	@Override
	public void load() {
		MAPL.inst().setProgram(this);
	}

	@Override
	public boolean close() {
		return true;
	}

	@Override
	public void init(GameContainer arg0) {

		displayWidth = arg0.getWidth();
		displayHeight = arg0.getHeight();
		container = arg0;
		arg0.getInput().enableKeyRepeat();
		mainFont = new SlickFontRenderer("Arial",Font.PLAIN,16);
		mainFont.init();
		SlickFontRenderer.setAntiAliasing(true);

		currentScreen = new FractalScreen();
		currentScreen.init();
	}

	@Override
	public void update(GameContainer arg0, int arg1) {
		if(displayWidth != arg0.getWidth() || displayHeight != arg0.getHeight()) {
			displayWidth = arg0.getWidth();
			displayHeight = arg0.getHeight();
			currentScreen.init();
		}
		if(!arg0.isPaused())
			currentScreen.update();
	}

	@Override
	public void render(GameContainer arg0, Graphics arg1) {
		scaleX = (float) arg0.getWidth() / startX;
		scaleY = (float) arg0.getHeight() / startY;
		currentScreen.render(arg0.getInput().getMouseX(), arg0.getInput().getMouseY());
	}

	@Override
	public void keyPressed(int arg0, char arg1) {
		currentScreen.onKeyPress(arg0, arg1);
	}
}