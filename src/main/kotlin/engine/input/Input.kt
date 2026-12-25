package engine.input

import org.lwjgl.glfw.GLFW.GLFW_PRESS
import org.lwjgl.glfw.GLFW.GLFW_RELEASE

object Input {

    private val held = mutableSetOf<Int>()
    private val pressed = mutableSetOf<Int>()   // went down this frame
    private val released = mutableSetOf<Int>()  // went up this frame

    /** True every frame the key is held. */
    fun isKeyDown(key: Int): Boolean = key in held

    /** True only on the frame the key was pressed. */
    fun keyDown(key: Int): Boolean = key in pressed

    /** True only on the frame the key was released. */
    fun keyUp(key: Int): Boolean = key in released

    /** Call from the GLFW key callback. */
    fun onKey(key: Int, action: Int) {
        if (action == GLFW_PRESS) {
            held.add(key)
            pressed.add(key)
        }
        if (action == GLFW_RELEASE) {
            held.remove(key)
            released.add(key)
        }
    }

    /** Call once per frame, BEFORE glfwPollEvents(). */
    fun newFrame() {
        pressed.clear()
        released.clear()
    }
}
