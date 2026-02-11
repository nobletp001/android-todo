package com.todo.data.repository

import com.todo.data.TodoItem
import com.todo.domain.repository.TodoRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class TodoRepositoryImpl @Inject constructor() : TodoRepository {

    private val _todos = MutableStateFlow<List<TodoItem>>(emptyList())
    override val todos: StateFlow<List<TodoItem>> = _todos.asStateFlow()

    override suspend fun addTodo(text: String) {
        val newItem = TodoItem(
            id = System.currentTimeMillis(),
            text = text
        )
        _todos.update { it + newItem }
    }

    override suspend fun toggleTodo(id: Long, isDone: Boolean) {
        _todos.update { list ->
            list.map {
                if (it.id == id) it.copy(isDone = isDone) else it
            }
        }
    }

    override suspend fun deleteTodo(id: Long) {
        _todos.update { list ->
            list.filter { it.id != id }
        }
    }
}
