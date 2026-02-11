package com.todo.ui.screens

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.todo.data.TodoItem
import com.todo.domain.repository.TodoRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class TodoViewModel @Inject constructor(
    private val repository: TodoRepository
) : ViewModel() {

    val todoList: StateFlow<List<TodoItem>> = repository.todos

    fun addTodo(text: String) {
        viewModelScope.launch {
            repository.addTodo(text)
        }
    }

    fun toggleTodo(id: Long, isDone: Boolean) {
        viewModelScope.launch {
            repository.toggleTodo(id, isDone)
        }
    }

    fun deleteTodo(todo: TodoItem) {
        viewModelScope.launch {
            repository.deleteTodo(todo.id)
        }
    }
}
