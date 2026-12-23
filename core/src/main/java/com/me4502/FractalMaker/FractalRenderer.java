package com.me4502.FractalMaker;

import java.util.Random;

import com.me4502.FractalMaker.expression.Expression;
import com.me4502.FractalMaker.expression.ExpressionException;
import com.me4502.FractalMaker.expression.runtime.EvaluationException;

public final class FractalRenderer {
    private static final int MAX_PIXELS = 16_777_216;

    private FractalRenderer() {
    }

    /**
     * Evaluates the expression once per pixel and returns row-major opaque ARGB pixels.
     * Available variables are x, y, w, h, c, ri, and rf.
     */
    public static int[] render(String formula, int width, int height, long seed)
            throws ExpressionException, EvaluationException {
        if (width <= 0 || height <= 0 || (long) width * height > MAX_PIXELS) {
            throw new IllegalArgumentException("Dimensions must be positive and contain at most "
                    + MAX_PIXELS + " pixels");
        }

        Expression expression = Expression.compile(formula, "x", "y", "w", "h", "c", "ri", "rf");
        expression.optimize();

        int[] pixels = new int[width * height];
        Random random = new Random(seed);
        int c = 0;
        for (int x = 0; x < width; x++) {
            for (int y = 0; y < height; y++) {
                double value = expression.evaluate(
                        x, y, width, height, c++, random.nextInt(), random.nextFloat());
                pixels[y * width + x] = value == 1.0 ? 0xFFFFFFFF : 0xFF000000;
            }
        }
        return pixels;
    }
}
