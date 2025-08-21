package com.example.demo.service;

import com.example.demo.model.Todo;
import com.example.demo.repository.TodoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Service layer for Todo business logic and caching.
 * Handles CRUD operations and interacts with the repository.
 */
@Service
@RequiredArgsConstructor
public class TodoService {

    /**
     * Repository for Todo persistence operations.
     */
    private final TodoRepository todoRepository;

    /**
     * Retrieves all Todo items, using cache if available.
     * @return list of all todos
     */
    @Cacheable("todos")
    public List<Todo> getAllTodos() {
        return todoRepository.findAll();
    }

    /**
     * Adds a new Todo item and clears the todos cache.
     * @param todo the todo to add
     * @return the created todo
     */
    @CacheEvict(value = "todos", allEntries = true)
    public Todo addTodo(Todo todo) {
        return todoRepository.save(todo);
    }

    /**
     * Updates an existing Todo item by id and clears the todos cache.
     * @param id the id of the todo to update
     * @param updated the updated todo data
     * @return the updated todo, or null if not found
     */
    @CacheEvict(value = "todos", allEntries = true)
    public Todo updateTodo(Long id, Todo updated) {
        return todoRepository.findById(id).map(todo -> {
            // Update fields
            todo.setTitle(updated.getTitle());
            todo.setCompleted(updated.isCompleted());
            return todoRepository.save(todo);
        }).orElse(null);
    }

    /**
     * Deletes a Todo item by id and clears the todos cache.
     * @param id the id of the todo to delete
     */
    @CacheEvict(value = "todos", allEntries = true)
    public void deleteTodo(Long id) {
        todoRepository.deleteById(id);
    }
}
