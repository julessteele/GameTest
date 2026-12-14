package engine.render

import org.joml.Matrix4f
import org.joml.Vector3f
import org.joml.Vector4f

class RenderCommand(
    val mesh: Mesh,
    val shader: Shader,
    val model: Matrix4f,
    val color: Vector3f,
    val tex: Texture? = null,
    val uv: Vector4f = Vector4f(0f, 0f, 1f, 1f)
)