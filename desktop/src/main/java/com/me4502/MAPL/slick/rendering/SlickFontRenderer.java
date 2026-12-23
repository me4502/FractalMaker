package com.me4502.MAPL.slick.rendering;

import java.awt.Font;
import java.awt.Graphics2D;
import java.awt.RenderingHints;

import org.newdawn.slick.Color;
import org.newdawn.slick.UnicodeFont;
import org.newdawn.slick.font.GlyphPage;
import org.newdawn.slick.font.effects.ColorEffect;

import com.me4502.MAPL.rendering.FontRenderer;

public class SlickFontRenderer implements FontRenderer {

	private final UnicodeFont font;

	public SlickFontRenderer(String fontName, int fontType, int fontSize) {
		font = new UnicodeFont(new Font(fontName, fontType, fontSize));
	}

	public static void setAntiAliasing(boolean antiAlias) {
		java.awt.Graphics g = GlyphPage.getScratchGraphics();
		if (g != null && g instanceof Graphics2D) {
			Graphics2D g2d = (Graphics2D) g;
			g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, antiAlias ? RenderingHints.VALUE_ANTIALIAS_ON : RenderingHints.VALUE_ANTIALIAS_OFF);
			g2d.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, antiAlias ? RenderingHints.VALUE_TEXT_ANTIALIAS_ON : RenderingHints.VALUE_TEXT_ANTIALIAS_OFF);
		}
	}

	@Override
	@SuppressWarnings("unchecked")
	public void init() {
		try {
			font.addAsciiGlyphs();
			font.getEffects().add(new ColorEffect());
			font.loadGlyphs();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	@Override
	public void drawCentredFont(int x, int y, String text, float r, float g, float b, float a) {
		Color c = new Color(r, g, b, a);
		font.drawString(x - font.getWidth(text) / 2, y - font.getHeight(text) / 2, text, c);
	}
}