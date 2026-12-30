package com.niraj.dynamicdeeplinking

import android.content.Intent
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
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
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

    override fun onNewIntent(intent: Intent) {
        super.onNewIntent(intent)
        setIntent(intent)
        deepLink = intent.data
    }
}

@Composable
private fun DeepLinkScreen(
    deepLink: Uri?,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Text(
            text = if (deepLink == null) "No deep link received" else "Deep link received",
            style = MaterialTheme.typography.headlineSmall
        )
        Text(
            text = deepLink?.toString() ?: "Open a configured HTTPS link to test this app.",
            style = MaterialTheme.typography.bodyLarge
        )
        if (deepLink != null) {
            val isSupported = DeepLinkValidator.isSupported(deepLink.toString())
            Text(
                text = if (isSupported) {
                    "This link matches the configured deep-link routes."
                } else {
                    "This link does not match the configured hosts and routes."
                },
                style = MaterialTheme.typography.bodyMedium,
                color = if (isSupported) {
                    MaterialTheme.colorScheme.primary
                } else {
                    MaterialTheme.colorScheme.error
                }
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun DeepLinkScreenPreview() {
    DynamicDeepLinkingTheme {
        DeepLinkScreen(deepLink = Uri.parse("https://www.xyz.in/en/home"))
    }
}
