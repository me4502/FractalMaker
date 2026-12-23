package com.me4502.MAPL.slick;

import org.newdawn.slick.BasicGame;
import org.newdawn.slick.GameContainer;
import org.newdawn.slick.Graphics;
import org.newdawn.slick.SlickException;

import com.me4502.MAPL.MAPL;

public class SlickGame extends BasicGame {

	protected SlickGame(String title) {
		super(title);
	}

	@Override
	public void render(GameContainer arg0, Graphics arg1) throws SlickException {

		if (!((SlickMAPL)MAPL.inst()).hasInitialized)
			return;
		((SlickMAPL)MAPL.inst()).game.render(arg0, arg1);
	}

	@Override
	public void init(GameContainer arg0) throws SlickException {

		System.out.println("Initialization!");
		((SlickMAPL)MAPL.inst()).game.init(arg0);
		((SlickMAPL)MAPL.inst()).hasInitialized = true;
	}

	@Override
	public void update(GameContainer arg0, int arg1) throws SlickException {

		if (!((SlickMAPL)MAPL.inst()).hasInitialized)
			return;
		((SlickMAPL)MAPL.inst()).game.update(arg0, arg1);
	}

	@Override
	public boolean closeRequested() {
		return ((SlickMAPL)MAPL.inst()).game.close();
	}

	@Override
	public void keyPressed(int arg0, char arg1) {
		((SlickMAPL)MAPL.inst()).game.keyPressed(arg0, arg1);
	}

}