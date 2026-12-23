plugins {
    application
}

val nativeClassifier = when {
    System.getProperty("os.name").lowercase().contains("win") -> "natives-windows"
    System.getProperty("os.name").lowercase().contains("mac") -> "natives-osx"
    System.getProperty("os.name").lowercase().contains("linux") -> "natives-linux"
    else -> throw GradleException("LWJGL 2 does not provide natives for this OS")
}

java {
    sourceCompatibility = JavaVersion.VERSION_1_8
    targetCompatibility = JavaVersion.VERSION_1_8
}

dependencies {
    implementation(project(":core"))
    implementation("org.slick2d:slick2d-core:1.0.2")
    implementation("org.lwjgl.lwjgl:lwjgl:2.9.3")
    runtimeOnly("org.lwjgl.lwjgl:lwjgl-platform:2.9.3:$nativeClassifier")
    runtimeOnly("net.java.jinput:jinput-platform:2.0.5:$nativeClassifier")
}

val nativeDirectory = layout.buildDirectory.dir("natives")
val runtimeClasspath = configurations.getByName("runtimeClasspath")
val nativeArchives = runtimeClasspath.filter {
    it.name.endsWith("-$nativeClassifier.jar")
}
val extractNatives = tasks.register("extractNatives") {
    inputs.files(nativeArchives)
    outputs.dir(nativeDirectory)
    doLast {
        project.sync {
            from(nativeArchives.files.map { zipTree(it) })
            include("**/*.so", "**/*.dll", "**/*.dylib", "**/*.jnilib")
            eachFile { path = name }
            includeEmptyDirs = false
            into(nativeDirectory)
        }
    }
}

application {
    mainClass.set("com.me4502.FractalMaker.FractalMaker")
}

tasks.named<JavaExec>("run") {
    dependsOn(extractNatives)
    jvmArgs("-Djava.library.path=${nativeDirectory.get().asFile.absolutePath}")
}
