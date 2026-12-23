package com.me4502.MAPL;

import java.io.File;

import com.me4502.MAPL.rendering.RenderUtils;
import com.me4502.MAPL.slick.MAPLSlickProgram;

/**
 * MAPL - Me4502's All-Purpose Programming Library.
 * 
 * @author Me4502
 * 
 */
public abstract class MAPL {

	private static MAPL instance;

	private MAPLSlickProgram program;

	public MAPL() {
		instance = this;
	}

	public static MAPL inst() {

		return instance;
	}

	public MAPLSlickProgram getProgram() {

		return program;
	}

	public void setProgram(MAPLSlickProgram program) {

		this.program = program;
	}

	public abstract File getApplicationDirectory();

	public abstract RenderUtils getRenderer();
}