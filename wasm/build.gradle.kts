plugins {
    java
    id("org.teavm") version "0.17.1"
}

dependencies {
    implementation(project(":core"))
    implementation(teavm.libs.jso)
}

java {
    sourceCompatibility = JavaVersion.VERSION_17
    targetCompatibility = JavaVersion.VERSION_17
}

teavm {
    wasmGC {
        mainClass = "com.me4502.FractalMaker.wasm.FractalModule"
        targetFileName = "maths-equation-visualiser.wasm"
    }
}

tasks.register<Copy>("copyDemo") {
    from("src/main/web")
    into(layout.buildDirectory.dir("generated/teavm"))
}

tasks.named("buildWasmGC") {
    finalizedBy("copyDemo")
}
