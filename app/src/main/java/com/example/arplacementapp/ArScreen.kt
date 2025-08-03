package com.example.arplacementapp

import android.graphics.Color as AndroidColor // Alias Android Color to avoid conflict
import android.view.MotionEvent
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color // Jetpack Compose Color
import androidx.compose.ui.platform.LocalLifecycleOwner
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.privacysandbox.tools.core.generator.build
import com.google.ar.core.Anchor
import com.google.ar.core.Config
import com.google.ar.core.HitResult
import com.google.ar.core.Plane // Import ARCore Plane
import com.google.ar.core.Session
import com.google.ar.sceneform.AnchorNode
import com.google.ar.sceneform.rendering.Material
import com.google.ar.sceneform.rendering.ModelRenderable
import com.google.ar.sceneform.rendering.ShapeFactory
import com.google.ar.sceneform.ux.ArFragment
import com.google.ar.sceneform.ux.BaseArFragment.OnTapArPlaneListener // Correct import
import com.google.ar.sceneform.ux.TransformableNode
import com.google.ar.sceneform.math.Vector3
import com.google.ar.sceneform.rendering.Color as ArColor // Sceneform Color
import java.util.function.Consumer // For exceptionally
import java.util.function.Function // For exceptionally
import androidx.core.graphics.toColorInt

// Assuming Drill data class exists elsewhere
// data class Drill(val id: String, val name: String, /* other properties */)

@Composable
fun ArScreen(drill: Drill) {
    val (objectPlaced, setObjectPlaced) = remember { mutableStateOf<Anchor?>(null) }
    val arFragment = remember { ArFragment() } // Remember ArFragment instance

    Box(modifier = Modifier.fillMaxSize()) {
        AndroidView(
            modifier = Modifier.fillMaxSize(),
            factory = { context ->
                arFragment.apply {
                    setOnSessionInitializationListener { session: Session, config: Config ->
                        config.planeFindingMode = Config.PlaneFindingMode.HORIZONTAL
                        config.updateMode = Config.UpdateMode.LATEST_CAMERA_IMAGE
                        session.configure(config)
                    } as ((Session) -> Unit)? as ((Session) -> Unit)?

                    // Corrected setOnTapArPlaneListener
                    setOnTapArPlaneListener(
                        object : OnTapArPlaneListener {
                            override fun onTapPlane(
                                hitResult: HitResult,
                                plane: Plane, // ARCore Plane
                                motionEvent: MotionEvent
                            ) {
                                if (objectPlaced == null && plane.type == Plane.Type.HORIZONTAL_UPWARD_FACING) {
                                    // Create anchor only if no object is placed and the plane is horizontal
                                    val anchor = hitResult.createAnchor()
                                    setObjectPlaced(anchor)
                                    placeObject(this@apply, anchor, drill) // Pass the ArFragment instance
                                }
                            }
                        }
                    )
                }.view!! // Make sure view is not null
            },
            update = {
                // You can update ArFragment here if needed, though often not necessary for this setup
            }
        )

        Text(
            text = if (objectPlaced == null) "Tap on a horizontal surface to place the drill marker" else "Drill marker placed!",
            style = MaterialTheme.typography.bodyLarge,
            color = Color.White, // Jetpack Compose Color
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(24.dp)
        )
    }

    // Optional: Manage ArFragment's lifecycle
    val lifecycleOwner = LocalLifecycleOwner.current
    DisposableEffect(lifecycleOwner) {
        onDispose {
            // Consider cleanup if arFragment is not automatically handled by AndroidView
            // For example, if you were managing the session manually:
            // arFragment.arSceneView.session?.close()
            // arFragment.onDestroy() // This might be too aggressive depending on AndroidView's handling
        }
    }
}

private fun placeObject(arFragment: ArFragment, anchor: Anchor, drill: Drill) {
    ModelRenderable.builder()
        .setSource(
            arFragment.context, ShapeFactory.makeCube(
                Vector3(0.1f, 0.1f, 0.1f), // Size of the cube
                Vector3(0.0f, 0.05f, 0.0f),    // Center of the cube
                Material.builder()
                    .setAmbient(ArColor("#FFC107".toColorInt())) // Amber color for Sceneform
                    .setDiffuse(ArColor(AndroidColor.parseColor("#FFC107"))) //
                    .setRoughness(0.2f)
                    .setSource(ArColor("#FFC107".toColorInt())) // Amber color for Sceneform
                    .build()
            )
        )
        .build()
        .thenAccept { modelRenderable: ModelRenderable ->
            val anchorNode = AnchorNode(anchor)
            val transformableNode = TransformableNode(arFragment.transformationSystem)
            transformableNode.setParent(anchorNode)
            transformableNode.renderable = modelRenderable
            arFragment.arSceneView.scene.addChild(anchorNode)
            transformableNode.select()
        }
        .exceptionally { throwable ->
            // Log the error or show a user-friendly message
            android.util.Log.e("ArScreen", "Error loading model: ${throwable.message}", throwable)
            // Return null as expected by exceptionally
            null
        }
}
