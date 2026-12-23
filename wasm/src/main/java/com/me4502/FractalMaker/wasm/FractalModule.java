package com.me4502.FractalMaker.wasm;

import org.teavm.jso.JSExport;

import com.me4502.FractalMaker.FractalRenderer;
import com.me4502.FractalMaker.expression.ExpressionException;

public final class FractalModule {
    private FractalModule() {
    }

    @JSExport
    public static int[] render(String formula, int width, int height, int seed) {
        try {
            return FractalRenderer.render(formula, width, height, seed);
        } catch (ExpressionException e) {
            throw new IllegalArgumentException(e.getMessage(), e);
        }
    }
}
