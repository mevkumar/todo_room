package com.todo.app.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.ExtendedFloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.todo.data.room_database.TaskItem
import com.todo.viewmodel.TaskViewModel

@Composable
fun TaskScreen(viewModel: TaskViewModel) {

    val task by viewModel.alltask.collectAsState()
    var tasktoEdit by remember { mutableStateOf<TaskItem?>(null) }
    var showDialog by remember { mutableStateOf(false) }

    if (showDialog) {
        TaskEditorDialog(
            taskItem = tasktoEdit,
            onDismiss = {
                showDialog = false
                tasktoEdit = null
            },
            onSave = { title ->
                if (tasktoEdit == null) {
                    viewModel.addtask(TaskItem(taskName = title))
                } else {
                    viewModel.updatetask(tasktoEdit!!.copy(taskName = title))
                }
                showDialog = false
                tasktoEdit = null
            }
        )
    }

    Scaffold(
        floatingActionButton = {
            ExtendedFloatingActionButton(
                onClick = {
                    tasktoEdit = null
                    showDialog = true
                },
                icon = {
                    Icon(
                        imageVector = Icons.Default.Add,
                        contentDescription = "Add"
                    )
                },
                text = {
                    Text(
                        text = "New Task",
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold
                    )
                },
            )
        }
    ) { padding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(horizontal = 12.dp, vertical = 30.dp),
        ) {
            Text(
                text = "My Task",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = "${task.filter { !it.isDone }.size} remaining today",
                fontSize = 15.sp,
                fontWeight = FontWeight.Normal
            )

            Spacer(modifier = Modifier.height(20.dp))
            if (task.isEmpty()) {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "No Task Found",
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Normal
                    )
                }
            } else {
                LazyColumn(
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                    contentPadding = PaddingValues(bottom = 80.dp)
                ) {
                    items(
                        items = task,
                        key = { it.id }
                    ) { taskItem ->
                        TodoItems(
                            taskItem,
                            onEditClick = {
                                tasktoEdit = taskItem
                                showDialog = true
                            },
                            onDeleteClick = { viewModel.deletetask(taskItem) },
                            onChangeCheck = { checked ->
                                viewModel.updatetask(taskItem.copy(isDone = checked))
                            }
                        )
                    }
                }
            }
        }
    }
}
