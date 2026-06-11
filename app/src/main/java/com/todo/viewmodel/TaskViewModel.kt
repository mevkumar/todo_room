package com.todo.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.todo.data.room_database.TaskDatabase
import com.todo.data.room_database.TaskItem
import com.todo.repository.TaskRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.WhileSubscribed
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class TaskViewModel(application: Application): AndroidViewModel(application) {

    private val dao= TaskDatabase.getDatabase(application).taskDao()
    private  val repository= TaskRepository(dao)

    val alltask: StateFlow<List<TaskItem>> = repository.getAllList()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000),emptyList())


    fun  addtask(item: TaskItem){
        viewModelScope.launch {
            repository.insert(item)
        }
    }

    fun  updatetask(item: TaskItem){
        viewModelScope.launch {
            repository.update(item)
        }
    }

    fun  deletetask(item: TaskItem){
        viewModelScope.launch {
            repository.delete(item)
        }
    }
}