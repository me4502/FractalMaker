package com.me4502.FractalMaker.wasm;

import org.teavm.extension.Autoregistered;
import org.teavm.extension.spi.reflection.SimpleReflectionPolicy;

@Autoregistered
public final class FractalReflectionPolicy extends SimpleReflectionPolicy {
    @Override
    protected void setup() {
        selectClass("com.me4502.FractalMaker.expression.runtime.Functions")
                .reflectablePublicMethods()
                .foundByName();
        selectClass("com.me4502.FractalMaker.expression.runtime.Operators")
                .reflectablePublicMethods()
                .foundByName();
    }
}
