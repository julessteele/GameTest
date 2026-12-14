plugins {
    kotlin("jvm") version "2.4.20"
    kotlin("plugin.serialization") version "2.4.20"
}

group = "io.github.julessteele"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {

    // LWJGL
    implementation(platform("org.lwjgl:lwjgl-bom:3.4.3"))

    implementation("org.lwjgl:lwjgl")
    implementation("org.lwjgl:lwjgl-assimp")
    implementation("org.lwjgl:lwjgl-bgfx")
    implementation("org.lwjgl:lwjgl-egl")
    implementation("org.lwjgl:lwjgl-fmod")
    implementation("org.lwjgl:lwjgl-freetype")
    implementation("org.lwjgl:lwjgl-glfw")
    implementation("org.lwjgl:lwjgl-harfbuzz")
    implementation("org.lwjgl:lwjgl-hwloc")
    implementation("org.lwjgl:lwjgl-jawt")
    implementation("org.lwjgl:lwjgl-jemalloc")
    implementation("org.lwjgl:lwjgl-ktx")
    implementation("org.lwjgl:lwjgl-llvm")
    implementation("org.lwjgl:lwjgl-lmdb")
    implementation("org.lwjgl:lwjgl-lz4")
    implementation("org.lwjgl:lwjgl-meshoptimizer")
    implementation("org.lwjgl:lwjgl-mimalloc")
    implementation("org.lwjgl:lwjgl-msdfgen")
    implementation("org.lwjgl:lwjgl-nanovg")
    implementation("org.lwjgl:lwjgl-nfd")
    implementation("org.lwjgl:lwjgl-nuklear")
    implementation("org.lwjgl:lwjgl-odbc")
    implementation("org.lwjgl:lwjgl-openal")
    implementation("org.lwjgl:lwjgl-opencl")
    implementation("org.lwjgl:lwjgl-opengl")
    implementation("org.lwjgl:lwjgl-opengles")
    implementation("org.lwjgl:lwjgl-opus")
    implementation("org.lwjgl:lwjgl-par")
    implementation("org.lwjgl:lwjgl-remotery")
    implementation("org.lwjgl:lwjgl-renderdoc")
    implementation("org.lwjgl:lwjgl-rpmalloc")
    implementation("org.lwjgl:lwjgl-sdl")
    implementation("org.lwjgl:lwjgl-shaderc")
    implementation("org.lwjgl:lwjgl-spng")
    implementation("org.lwjgl:lwjgl-spvc")
    implementation("org.lwjgl:lwjgl-stb")
    implementation("org.lwjgl:lwjgl-tinyexr")
    implementation("org.lwjgl:lwjgl-tinyfd")
    implementation("org.lwjgl:lwjgl-vma")
    implementation("org.lwjgl:lwjgl-vulkan")
    implementation("org.lwjgl:lwjgl-xxhash")
    implementation("org.lwjgl:lwjgl-yoga")
    implementation("org.lwjgl:lwjgl-zstd")
    implementation("org.lwjgl:lwjgl::natives-macos-arm64")
    implementation("org.lwjgl:lwjgl-assimp::natives-macos-arm64")
    implementation("org.lwjgl:lwjgl-bgfx::natives-macos-arm64")
    implementation("org.lwjgl:lwjgl-freetype::natives-macos-arm64")
    implementation("org.lwjgl:lwjgl-glfw::natives-macos-arm64")
    implementation("org.lwjgl:lwjgl-harfbuzz::natives-macos-arm64")
    implementation("org.lwjgl:lwjgl-hwloc::natives-macos-arm64")
    implementation("org.lwjgl:lwjgl-jemalloc::natives-macos-arm64")
    implementation("org.lwjgl:lwjgl-ktx::natives-macos-arm64")
    implementation("org.lwjgl:lwjgl-llvm::natives-macos-arm64")
    implementation("org.lwjgl:lwjgl-lmdb::natives-macos-arm64")
    implementation("org.lwjgl:lwjgl-lz4::natives-macos-arm64")
    implementation("org.lwjgl:lwjgl-meshoptimizer::natives-macos-arm64")
    implementation("org.lwjgl:lwjgl-mimalloc::natives-macos-arm64")
    implementation("org.lwjgl:lwjgl-msdfgen::natives-macos-arm64")
    implementation("org.lwjgl:lwjgl-nanovg::natives-macos-arm64")
    implementation("org.lwjgl:lwjgl-nfd::natives-macos-arm64")
    implementation("org.lwjgl:lwjgl-nuklear::natives-macos-arm64")
    implementation("org.lwjgl:lwjgl-openal::natives-macos-arm64")
    implementation("org.lwjgl:lwjgl-opengl::natives-macos-arm64")
    implementation("org.lwjgl:lwjgl-opengles::natives-macos-arm64")
    implementation("org.lwjgl:lwjgl-opus::natives-macos-arm64")
    implementation("org.lwjgl:lwjgl-par::natives-macos-arm64")
    implementation("org.lwjgl:lwjgl-remotery::natives-macos-arm64")
    implementation("org.lwjgl:lwjgl-rpmalloc::natives-macos-arm64")
    implementation("org.lwjgl:lwjgl-sdl::natives-macos-arm64")
    implementation("org.lwjgl:lwjgl-shaderc::natives-macos-arm64")
    implementation("org.lwjgl:lwjgl-spng::natives-macos-arm64")
    implementation("org.lwjgl:lwjgl-spvc::natives-macos-arm64")
    implementation("org.lwjgl:lwjgl-stb::natives-macos-arm64")
    implementation("org.lwjgl:lwjgl-tinyexr::natives-macos-arm64")
    implementation("org.lwjgl:lwjgl-tinyfd::natives-macos-arm64")
    implementation("org.lwjgl:lwjgl-vma::natives-macos-arm64")
    implementation("org.lwjgl:lwjgl-vulkan::natives-macos-arm64")
    implementation("org.lwjgl:lwjgl-xxhash::natives-macos-arm64")
    implementation("org.lwjgl:lwjgl-yoga::natives-macos-arm64")
    implementation("org.lwjgl:lwjgl-zstd::natives-macos-arm64")
    implementation("com.code-disaster.steamworks4j:steamworks4j-server:1.10.0")
    implementation("com.code-disaster.steamworks4j:steamworks4j:1.10.0")
    implementation("org.lwjglx:lwjgl3-awt:0.2.3") {
        exclude(group = "org.lwjgl")
    }
    implementation("org.joml:joml-primitives:1.10.0")
    implementation("org.joml:joml:1.10.9")

    // JSON + Serialization + Coroutines
    implementation("org.jetbrains.kotlinx:kotlinx-serialization-json:1.12.0")
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-core:1.11.0")
}

kotlin {
    jvmToolchain(25)
}

tasks.test {
    useJUnitPlatform()
}