package id.antasari.p6minda_230104040209.ui

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.platform.LocalContext
import id.antasari.p6minda_230104040209.data.*
import id.antasari.p6minda_230104040209.util.formatTimestamp
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    onOpenEntry: (Int) -> Unit
) {
    val context = LocalContext.current
    val repo = remember { DiaryRepository(MindaDatabase.getInstance(context).diaryDao()) }

    var entries by remember { mutableStateOf<List<DiaryEntry>>(emptyList()) }
    val scope = rememberCoroutineScope()

    // Load semua data dari DB ketika HomeScreen tampil
    LaunchedEffect(Unit) {
        scope.launch(Dispatchers.IO) {
            entries = repo.allEntries()
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text(
                            text = "Minda",
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "Store your mind, in one place.",
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.surfaceVariant
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors()
            )
        }
    ) { innerPadding ->

        LazyColumn(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize()
        ) {
            items(entries) { entry ->
                Column(
                    modifier = Modifier
                        .clickable { onOpenEntry(entry.id) }
                        .padding(horizontal = 16.dp, vertical = 12.dp)
                ) {
                    // Judul + Mood
                    Text(
                        text = "${entry.mood} ${entry.title}",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.SemiBold
                    )

                    Spacer(modifier = Modifier.height(4.dp))

                    // Preview isi catatan
                    Text(
                        text = entry.content.take(100),
                        style = MaterialTheme.typography.bodyMedium,
                        maxLines = 2
                    )

                    Spacer(modifier = Modifier.height(4.dp))

                    // Timestamp
                    Text(
                        text = formatTimestamp(entry.timestamp),
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.surfaceVariant
                    )

                    HorizontalDivider(modifier = Modifier.padding(top = 4.dp))
                }
            }
        }
    }
}
