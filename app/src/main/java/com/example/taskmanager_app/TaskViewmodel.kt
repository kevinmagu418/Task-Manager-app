package com.example.taskmanager_app


import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

class TaskViewModel(private val db: TaskDatabase) : ViewModel() {

    private val _tasks = MutableStateFlow<List<Task>>(emptyList())
    val tasks = _tasks.asStateFlow()

    fun loadTasks() {
        viewModelScope.launch {
            _tasks.value = db.taskDao().getAllTasks()
        }
    }

    fun addTask(title: String, desc: String) {
        viewModelScope.launch {
            db.taskDao().insertTask(Task(title = title, description = desc))
            loadTasks()
        }
    }

    fun deleteTask(task: Task) {
        viewModelScope.launch {
            db.taskDao().deleteTask(task)
            loadTasks()
        }
    }
}
