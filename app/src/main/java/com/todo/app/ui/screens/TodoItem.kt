package com.todo.app.ui.screens


import android.graphics.drawable.Icon
import android.graphics.fonts.FontFamily
import androidx.compose.animation.core.spring
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Circle
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.RadioButtonUnchecked
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon

import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.todo.app.ui.theme.DarkGrey
import com.todo.app.ui.theme.Grey
import com.todo.app.ui.theme.LightGrey
import com.todo.data.room_database.TaskItem

@Composable
 fun TodoItems(
    task: TaskItem,
    onEditClick: () -> Unit,
    onDeleteClick: () -> Unit,
    onChangeCheck: (Boolean) -> Unit,

    ) {


    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(
            if (task.isDone){
                LightGrey
            }else{
                Color.White
            }
        )
    ) {
        Row(
            modifier = Modifier.fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically

        ) {

            IconButton(onClick ={
                onChangeCheck(!task.isDone)
            } ) {

                Icon(
                    imageVector = if (task.isDone) Icons.Filled.Circle else Icons.Default.RadioButtonUnchecked,
                    contentDescription = "check",
                    tint = if (task.isDone) Color.Green else Grey
                )
            }
            Spacer(modifier = Modifier.width(5.dp))
            Text(
                text = task.taskName,
                fontSize = 15.sp,
                fontWeight = FontWeight.Bold,
            )

            Spacer(modifier = Modifier.weight(1f))
            IconButton(onClick = onEditClick ) {

                Icon(
                    imageVector = Icons.Default.Edit,
                    contentDescription = "edit",

                )
            }


            IconButton(onClick = onDeleteClick ) {

                Icon(
                    imageVector = Icons.Default.Delete,
                    contentDescription = "delete",

                )
            }
        }
    }




}