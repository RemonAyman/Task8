package com.example.myapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import java.text.SimpleDateFormat
import java.util.*

// بيانات نموذجية
data class Issue(
    val title: String,
    val status: String = "NONE",
    val createdAt: Date
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                IssuesScreen(issues = sampleIssues())
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun IssuesScreen(issues: List<Issue>) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "Issues",
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold
                    )
                },
                navigationIcon = {
                    IconButton(onClick = { /* هنا ممكن تعمل finish() */ }) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back"
                        )
                    }
                }
            )
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .background(Color(0xFFF4F4F6)),
            contentPadding = PaddingValues(12.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            items(issues) { issue ->
                IssueCard(issue = issue)
            }
        }
    }
}

@Composable
fun IssueCard(issue: Issue) {
    Card(
        shape = RoundedCornerShape(12.dp),
        modifier = Modifier
            .fillMaxWidth()
            .clickable { /* OnClick */ },
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Row(
            modifier = Modifier
                .padding(12.dp)
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(44.dp)
                    .clip(CircleShape)
                    .border(2.dp, Color.Black, CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Box(
                    modifier = Modifier
                        .size(14.dp)
                        .clip(CircleShape)
                        .background(Color.Black)
                )
            }

            Spacer(modifier = Modifier.width(12.dp))

            Column(
                modifier = Modifier.weight(1f)
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        text = issue.title,
                        fontWeight = FontWeight.Bold,
                        fontSize = 16.sp,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                        modifier = Modifier.weight(1f)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "Open",
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Medium,
                        color = Color(0xFF2E7D32)
                    )
                }

                Spacer(modifier = Modifier.height(6.dp))

                Text(
                    text = issue.status,
                    fontSize = 12.sp,
                    color = Color.Gray
                )

                Spacer(modifier = Modifier.height(6.dp))

                Text(
                    text = "Created At: ${formatDate(issue.createdAt)}",
                    fontSize = 12.sp,
                    color = Color.DarkGray
                )
            }
        }
    }
}

fun formatDate(date: Date): String {
    val fmt = SimpleDateFormat("yyyy-MM-dd, hh:mm a", Locale.getDefault())
    return fmt.format(date)
}

fun sampleIssues(): List<Issue> {
    return listOf(
        Issue("Bump pyarrow from 7...", createdAt = dateOf(2023, 11, 9, 23, 0)),
        Issue("Français", createdAt = dateOf(2023, 11, 2, 9, 38)),
        Issue("Bump werkzeug from ...", createdAt = dateOf(2023, 10, 25, 18, 52)),
        Issue("Bump urllib3 from 1.2...", createdAt = dateOf(2023, 10, 17, 22, 59)),
        Issue("ORQA fine tuning with...", createdAt = dateOf(2023, 10, 9, 15, 3)),
        Issue("Bump pillow from 9.2...", createdAt = dateOf(2023, 10, 4, 0, 35)),
        Issue("Another example issue long title that should ellipsize", createdAt = dateOf(2023, 9, 12, 11, 10))
    )
}

fun dateOf(year: Int, month: Int, day: Int, hour: Int, minute: Int): Date {
    val cal = Calendar.getInstance()
    cal.set(year, month - 1, day, hour, minute, 0)
    cal.set(Calendar.MILLISECOND, 0)
    return cal.time
}

@Preview(showBackground = true)
@Composable
fun PreviewIssues() {
    MaterialTheme {
        IssuesScreen(issues = sampleIssues())
    }
}
