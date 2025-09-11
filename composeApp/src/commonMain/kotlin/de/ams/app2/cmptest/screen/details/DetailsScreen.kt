package de.ams.app2.cmptest.screen.details

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.compose.LifecycleEventEffect
import androidx.lifecycle.compose.LifecycleResumeEffect
import de.ams.app2.cmptest.tracking.TrackingStub
import org.koin.compose.koinInject
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun DetailsScreen(viewModel: DetailsViewModel = koinViewModel()) {
    val uiState: DetailsUiState by viewModel.uiState.collectAsState()
    val tracking: TrackingStub = koinInject()

    LifecycleResumeEffect(tracking) {
        println("LifecycleTest: DetailsScreen - LifecycleResumeEffect")
        onPauseOrDispose { }
    }

    LifecycleEventEffect(Lifecycle.Event.ON_RESUME) {
        println("LifecycleTest: DetailsScreen - LifecycleEventEffect")
    }

    DetailsScreenContent(
        text = uiState.text,
    )
}

@Composable
fun DetailsScreenContent(text: String) {
    Column(
        modifier =
            Modifier
                .background(MaterialTheme.colorScheme.primaryContainer)
                .safeContentPadding()
                .fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Text(text)
    }
}
