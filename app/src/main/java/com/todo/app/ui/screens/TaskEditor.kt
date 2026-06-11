package com.todo.app.ui.screens

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import com.todo.data.room_database.TaskItem

@Composable
fun TaskEditorDialog(
    taskItem: TaskItem?,
    onDismiss: () -> Unit,
    onSave: (String) -> Unit
) {
    val isEditing = taskItem != null
    var title by remember { mutableStateOf(taskItem?.taskName ?: "") }

    AlertDialog(
        onDismissRequest = onDismiss,

        title = {
            Text(if (isEditing) "Edit Task" else "Add New Task")
        },

        text = {
            OutlinedTextField(
                value = title,
                onValueChange = { title = it },
                label = { Text("Task Title") },
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )
        },

        confirmButton = {
            TextButton(
                onClick = {
                    if (title.isNotBlank()) {
                        onSave(title)
                    }
                }
            ) {
                Text(if (isEditing) "Update" else "Save")
            }
        },

        dismissButton = {
            TextButton(
                onClick = onDismiss
            ) {
                Text("Cancel")
            }
        }
    )
}
