package com.me4502.MAPL.rendering;

public interface FontRenderer {

	public void init();

	public void drawCentredFont(int x, int y, String text, float r, float g, float b, float a);
}