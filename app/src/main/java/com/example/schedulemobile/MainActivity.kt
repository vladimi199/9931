package com.example.schedulemobile

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.schedulemobile.data.model.Group
import com.example.schedulemobile.data.model.ScheduleItem

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MaterialTheme {
                AppScreen()
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppScreen(vm: MainViewModel = viewModel()) {
    val state by vm.state.collectAsState()

    LaunchedEffect(Unit) {
        vm.loadGroups()
    }

    Column(Modifier.fillMaxSize().padding(16.dp)) {

        Text("Расписание", style = MaterialTheme.typography.headlineSmall)

        Spacer(Modifier.height(12.dp))

        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Button(
                onClick = { vm.loadGroups() },
                modifier = Modifier.weight(1f)
            ) { Text("Группы") }

            Button(
                onClick = { vm.loadSchedule() },
                modifier = Modifier.weight(1f),
                enabled = state.selectedGroup != null
            ) { Text("Расписание") }
        }

        Spacer(Modifier.height(12.dp))

        GroupDropdown(
            groups = state.groups,
            selected = state.selectedGroup,
            onSelect = { vm.selectGroup(it) }
        )

        Spacer(Modifier.height(12.dp))

        if (state.loading) {
            LinearProgressIndicator(Modifier.fillMaxWidth())
            Spacer(Modifier.height(12.dp))
        }

        state.error?.let {
            Text(it, color = MaterialTheme.colorScheme.error)
            Spacer(Modifier.height(12.dp))
        }

        LazyColumn(Modifier.fillMaxSize()) {
            items(state.schedule) { item ->
                ScheduleCard(item)
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GroupDropdown(
    groups: List<Group>,
    selected: Group?,
    onSelect: (Group) -> Unit
) {
    var expanded by remember { mutableStateOf(false) }

    ExposedDropdownMenuBox(
        expanded = expanded,
        onExpandedChange = { expanded = !expanded }
    ) {
        OutlinedTextField(
            value = selected?.name ?: "Выбери группу",
            onValueChange = {},
            readOnly = true,
            modifier = Modifier.menuAnchor().fillMaxWidth(),
            label = { Text("Группа") }
        )

        ExposedDropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false }
        ) {
            groups.forEach { g ->
                DropdownMenuItem(
                    text = { Text(text = g.name) },
                    onClick = {
                        onSelect(g)
                        expanded = false
                    }
                )
            }
        }
    }
}

@Composable
fun ScheduleCard(item: ScheduleItem) {
    Card(Modifier.fillMaxWidth().padding(bottom = 8.dp)) {
        Column(Modifier.padding(12.dp)) {
            Text("${item.weekday?.name ?: ""} • ${item.lessonTime?.number ?: ""} пара")
            Text("Предмет: ${item.subject?.name ?: ""}")
            Text("Преподаватель: ${(item.teacher?.firstName ?: "")} ${(item.teacher?.lastName ?: "")}")
            Text("Аудитория: ${item.classroom?.name ?: ""}")
            Text("Время: ${(item.lessonTime?.startTime ?: "")} - ${(item.lessonTime?.endTime ?: "")}")
        }
    }
}
