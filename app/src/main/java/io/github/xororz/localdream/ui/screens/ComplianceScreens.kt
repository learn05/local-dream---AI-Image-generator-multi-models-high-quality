package io.github.xororz.localdream.ui.screens

import android.content.Intent
import android.net.Uri
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.text.ClickableText
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import io.github.xororz.localdream.R
import java.text.SimpleDateFormat
import java.util.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TermsAcceptanceScreen(
    onAccepted: () -> Unit,
    onDeclined: () -> Unit
) {
    val context = LocalContext.current
    val listState = rememberLazyListState()
    var isScrolledToBottom by remember { mutableStateOf(false) }

    // Block back button
    BackHandler(enabled = true) {
        // Do nothing - prevent dismissal
    }

    // Monitor scroll position
    LaunchedEffect(listState) {
        snapshotFlow { listState.layoutInfo }
            .collect { layoutInfo ->
                val lastVisibleItem = layoutInfo.visibleItemsInfo.lastOrNull()
                if (lastVisibleItem != null) {
                    val totalItems = layoutInfo.totalItemsCount
                    val lastItemIndex = lastVisibleItem.index
                    // Enable button when user scrolls to 80% or reaches last item
                    isScrolledToBottom = lastItemIndex >= totalItems - 1 ||
                                        (lastItemIndex.toFloat() / totalItems.toFloat() >= 0.8f)
                }
            }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(stringResource(R.string.terms_title)) }
            )
        },
        bottomBar = {
            Surface(
                shadowElevation = 8.dp,
                tonalElevation = 3.dp
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    TextButton(
                        onClick = onDeclined,
                        modifier = Modifier.weight(1f)
                    ) {
                        Text(stringResource(R.string.terms_decline))
                    }

                    Button(
                        onClick = onAccepted,
                        enabled = isScrolledToBottom,
                        modifier = Modifier.weight(2f)
                    ) {
                        Text(stringResource(R.string.terms_accept))
                    }
                }
            }
        }
    ) { paddingValues ->
        LazyColumn(
            state = listState,
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item {
                Spacer(modifier = Modifier.height(8.dp))
            }

            item {
                Text(
                    text = "TERMS OF SERVICE & PRIVACY POLICY",
                    style = MaterialTheme.typography.headlineSmall,
                    color = MaterialTheme.colorScheme.primary
                )
            }

            item {
                val dateFormat = SimpleDateFormat("MMMM dd, yyyy", Locale.getDefault())
                Text(
                    text = "Last Updated: ${dateFormat.format(Date())}",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            // Section 1: Age Requirement
            item {
                Text(
                    text = "1. AGE REQUIREMENT",
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.primary
                )
            }
            item {
                Text(
                    text = "You must be 18 years of age or older to use VisiGen - offline AI. By accepting these terms, you confirm that you are at least 18 years old.",
                    style = MaterialTheme.typography.bodyMedium
                )
            }

            // Section 2: Content Safety
            item {
                Text(
                    text = "2. CONTENT SAFETY & FILTERING",
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.primary
                )
            }
            item {
                Text(
                    text = "VisiGen - offline AI employs AI content filtering to prevent the generation of harmful, illegal, or inappropriate content. However, no filtering system is perfect. Users are responsible for their use of the application.",
                    style = MaterialTheme.typography.bodyMedium
                )
            }

            // Section 3: Acceptable Use
            item {
                Text(
                    text = "3. ACCEPTABLE USE",
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.primary
                )
            }
            item {
                Text(
                    text = "You agree NOT to use this application to:",
                    style = MaterialTheme.typography.bodyMedium
                )
            }
            item {
                Column(modifier = Modifier.padding(start = 16.dp)) {
                    Text("• Generate illegal content", style = MaterialTheme.typography.bodyMedium)
                    Spacer(modifier = Modifier.height(4.dp))
                    Text("• Create non-consensual deepfakes or manipulated media", style = MaterialTheme.typography.bodyMedium)
                    Spacer(modifier = Modifier.height(4.dp))
                    Text("• Generate content depicting minors in any inappropriate context", style = MaterialTheme.typography.bodyMedium)
                    Spacer(modifier = Modifier.height(4.dp))
                    Text("• Violate intellectual property rights", style = MaterialTheme.typography.bodyMedium)
                    Spacer(modifier = Modifier.height(4.dp))
                    Text("• Harass, threaten, or harm others", style = MaterialTheme.typography.bodyMedium)
                }
            }

            // Section 4: Content Reporting
            item {
                Text(
                    text = "4. CONTENT REPORTING",
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.primary
                )
            }
            item {
                Text(
                    text = "If you encounter inappropriate content, use the in-app Report button to notify our moderation team.",
                    style = MaterialTheme.typography.bodyMedium
                )
            }

            // Section 5: Privacy & Data Collection
            item {
                Text(
                    text = "5. PRIVACY & DATA COLLECTION",
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.primary
                )
            }
            item {
                Text(
                    text = "We collect minimal data necessary for app functionality:",
                    style = MaterialTheme.typography.bodyMedium
                )
            }
            item {
                Column(modifier = Modifier.padding(start = 16.dp)) {
                    Text("• Generation prompts and parameters (for optional reporting)", style = MaterialTheme.typography.bodyMedium)
                    Spacer(modifier = Modifier.height(4.dp))
                    Text("• Device information (for model compatibility)", style = MaterialTheme.typography.bodyMedium)
                    Spacer(modifier = Modifier.height(4.dp))
                    Text("• Crash reports (for app stability)", style = MaterialTheme.typography.bodyMedium)
                }
            }
            item {
                // Privacy policy clickable link
                val privacyUrl = "https://genvision.top/privacypolicy.html"
                val annotatedString = buildAnnotatedString {
                    append("Full Privacy Policy: ")
                    pushStringAnnotation(tag = "URL", annotation = privacyUrl)
                    withStyle(
                        style = SpanStyle(
                            color = MaterialTheme.colorScheme.primary,
                            textDecoration = TextDecoration.Underline
                        )
                    ) {
                        append(privacyUrl)
                    }
                    pop()
                }

                ClickableText(
                    text = annotatedString,
                    style = TextStyle(
                        fontSize = MaterialTheme.typography.bodyMedium.fontSize,
                        color = MaterialTheme.colorScheme.onSurface
                    ),
                    onClick = { offset ->
                        annotatedString.getStringAnnotations(
                            tag = "URL",
                            start = offset,
                            end = offset
                        ).firstOrNull()?.let { annotation ->
                            val intent = Intent(Intent.ACTION_VIEW, Uri.parse(annotation.item))
                            context.startActivity(intent)
                        }
                    }
                )
            }

            // Section 6: Disclaimer
            item {
                Text(
                    text = "6. DISCLAIMER",
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.primary
                )
            }
            item {
                Text(
                    text = "Generated images are created by AI and may not reflect reality. VisiGen - offline AI is not responsible for how users choose to use generated content.",
                    style = MaterialTheme.typography.bodyMedium
                )
            }

            // Section 7: Termination
            item {
                Text(
                    text = "7. TERMINATION",
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.primary
                )
            }
            item {
                Text(
                    text = "We reserve the right to terminate access for violations of these terms.",
                    style = MaterialTheme.typography.bodyMedium
                )
            }

            // Final acceptance statement
            item {
                Card(
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.secondaryContainer
                    ),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = "By clicking \"Accept & Continue,\" you acknowledge that you have read, understood, and agree to be bound by these Terms of Service and our Privacy Policy.",
                        style = MaterialTheme.typography.bodyMedium,
                        modifier = Modifier.padding(16.dp)
                    )
                }
            }

            item {
                if (!isScrolledToBottom) {
                    Text(
                        text = stringResource(R.string.terms_scroll_to_accept),
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(vertical = 8.dp)
                    )
                }
            }

            item {
                Spacer(modifier = Modifier.height(16.dp))
            }
        }
    }
}
