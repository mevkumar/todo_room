package com.todo.repository

import com.todo.data.room_database.TaskDao
import com.todo.data.room_database.TaskItem
import kotlinx.coroutines.flow.Flow

class TaskRepository(private val dao: TaskDao) {

      fun getAllList(): Flow<List<TaskItem>>{
        return  dao.getAllTasks()
    }

    suspend fun insert(taskItem: TaskItem){
        dao.insert(taskItem)
    }

    suspend fun update(taskItem: TaskItem){
        dao.update(taskItem)
    }


    suspend fun delete(taskItem: TaskItem){
        dao.delete(taskItem)
    }
}