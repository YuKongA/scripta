package top.yukonga.scripta.sandbox

import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application
import androidx.compose.ui.window.rememberWindowState
import kotlinx.coroutines.CompletableDeferred

fun main() = application {
    Window(
        onCloseRequest = ::exitApplication,
        state = rememberWindowState(width = 900.dp, height = 700.dp),
        title = "scripta",
    ) {
        val modifier = if (System.getProperty("compose.aot.training-run") == "true") {
            val firstDraw = remember { CompletableDeferred<Unit>() }
            LaunchedEffect(firstDraw) {
                firstDraw.await()
                exitApplication()
            }
            Modifier.drawWithContent {
                drawContent()
                firstDraw.complete(Unit)
            }
        } else {
            Modifier
        }
        SampleScreen(modifier)
    }
}
