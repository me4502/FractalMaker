package com.me4502.MAPL.slick.rendering;

import org.lwjgl.opengl.GL11;

import com.me4502.MAPL.rendering.RenderUtils;

public final class SlickRenderUtils implements RenderUtils {
	private final Pixels pixels = new Pixels();

	@Override
	public void setTextureState(boolean enabled) {
		if (enabled) {
			GL11.glEnable(GL11.GL_TEXTURE_2D);
		} else {
			GL11.glDisable(GL11.GL_TEXTURE_2D);
		}
	}

	@Override
	public Pixels pixels() {
		return pixels;
	}

	private static final class Pixels implements RenderUtils.Pixels {
		private boolean drawing;

		@Override
		public void startPixels() {
			if (drawing) {
				throw new IllegalStateException("Pixel batch already started");
			}
			drawing = true;
			GL11.glBegin(GL11.GL_POINTS);
		}

		@Override
		public void drawPixel(int x, int y, float r, float g, float b, float a) {
			if (!drawing) {
				throw new IllegalStateException("Pixel batch has not started");
			}
			GL11.glColor4f(r, g, b, a);
			GL11.glVertex2f(x, y);
		}

		@Override
		public void endPixels() {
			if (!drawing) {
				throw new IllegalStateException("Pixel batch has not started");
			}
			drawing = false;
			GL11.glEnd();
		}
	}
}
