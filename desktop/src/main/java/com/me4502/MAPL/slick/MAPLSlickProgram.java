package com.me4502.MAPL.slick;

import org.newdawn.slick.GameContainer;
import org.newdawn.slick.Graphics;

public interface MAPLSlickProgram {

	public String getProgramName();

	public void render(GameContainer arg0, Graphics arg1);

	public void load();

	public boolean close();

	public void init(GameContainer arg0);

	public void update(GameContainer arg0, int arg1);

	public void keyPressed(int arg0, char arg1);
}