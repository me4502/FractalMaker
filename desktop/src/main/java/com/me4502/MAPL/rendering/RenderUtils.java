package com.me4502.MAPL.rendering;

public interface RenderUtils {
	void setTextureState(boolean enabled);

	Pixels pixels();

	interface Pixels {
		void startPixels();

		void drawPixel(int x, int y, float r, float g, float b, float a);

		void endPixels();
	}
}
