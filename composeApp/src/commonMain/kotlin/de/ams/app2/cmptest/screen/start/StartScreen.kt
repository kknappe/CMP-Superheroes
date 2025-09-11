package de.ams.app2.cmptest.screen.start

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.compose.LifecycleEventEffect
import androidx.lifecycle.compose.LifecycleResumeEffect
import composemultiplatform.composeapp.generated.resources.Res
import composemultiplatform.composeapp.generated.resources.compose_multiplatform
import de.ams.app2.cmptest.Greeting
import de.ams.app2.cmptest.tracking.TrackingStub
import org.jetbrains.compose.resources.painterResource
import org.koin.compose.koinInject
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun StartScreen(viewModel: StartViewModel = koinViewModel()) {
    val uiState: StartUiState by viewModel.uiState.collectAsState()
    val tracking: TrackingStub = koinInject()

    LifecycleResumeEffect(tracking) {
        println("LifecycleTest: StartScreen - LifecycleResumeEffect")
        onPauseOrDispose { }
    }

    LifecycleEventEffect(Lifecycle.Event.ON_RESUME) {
        println("LifecycleTest: StartScreen - LifecycleEventEffect")
    }

    StartScreenContent(
        text = uiState.text,
    )
}

@Composable
fun StartScreenContent(text: String) {
    var showContent by rememberSaveable { mutableStateOf(false) }
    Column(
        modifier =
            Modifier
                .background(MaterialTheme.colorScheme.primaryContainer)
                .safeContentPadding()
                .fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Button(onClick = { showContent = !showContent }) {
            Text("Click me!")
        }
        AnimatedVisibility(showContent) {
            val greeting = remember { Greeting().greet() }
            Column(
                modifier = Modifier.fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                Image(painterResource(Res.drawable.compose_multiplatform), null)
                Text("Compose: $greeting")
                Text(text)
            }
        }
    }
}
