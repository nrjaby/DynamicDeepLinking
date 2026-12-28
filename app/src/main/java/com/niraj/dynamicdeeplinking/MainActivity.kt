package com.niraj.dynamicdeeplinking

import android.net.Uri
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.niraj.dynamicdeeplinking.ui.theme.DynamicDeepLinkingTheme

class MainActivity : ComponentActivity() {
    private var deepLink by mutableStateOf<Uri?>(null)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        deepLink = intent?.data
        enableEdgeToEdge()

        setContent {
            DynamicDeepLinkingTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    DeepLinkScreen(
                        deepLink = deepLink,
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(innerPadding)
                    )
                }
            }
        }
    }

    override fun onNewIntent(intent: android.content.Intent) {
        super.onNewIntent(intent)
        setIntent(intent)
        deepLink = intent.data
    }
}

@androidx.compose.runtime.Composable
private fun DeepLinkScreen(
    deepLink: Uri?,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.padding(MaterialTheme.spacing.medium),
        verticalArrangement = Arrangement.spacedBy(MaterialTheme.spacing.small)
    ) {
        Text(
            text = if (deepLink == null) "No deep link received" else "Deep link received",
            style = MaterialTheme.typography.headlineSmall
        )
        Text(
            text = deepLink?.toString() ?: "Open a configured HTTPS link to test this app.",
            style = MaterialTheme.typography.bodyLarge
        )
    }
}

@Preview(showBackground = true)
@androidx.compose.runtime.Composable
private fun DeepLinkScreenPreview() {
    DynamicDeepLinkingTheme {
        DeepLinkScreen(deepLink = Uri.parse("https://www.xyz.in/en/home"))
    }
}
