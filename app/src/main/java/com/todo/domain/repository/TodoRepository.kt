package com.todo.domain.repository

import com.todo.data.TodoItem
import kotlinx.coroutines.flow.StateFlow

interface TodoRepository {
    val todos: StateFlow<List<TodoItem>>
    suspend fun addTodo(text: String)
    suspend fun toggleTodo(id: Long, isDone: Boolean)
    suspend fun deleteTodo(id: Long)
}
