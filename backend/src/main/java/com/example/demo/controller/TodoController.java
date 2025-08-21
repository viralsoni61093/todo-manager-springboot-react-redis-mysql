package com.example.demo.controller;


import com.example.demo.model.Todo;
import com.example.demo.service.TodoService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * REST controller for managing Todo items.
 * Handles CRUD operations for Todo resources.
 *
 * Endpoints:
 *  - GET    /api/todos         : Get all todos
 *  - POST   /api/todos         : Add a new todo
 *  - PUT    /api/todos/{id}    : Update an existing todo
 *  - DELETE /api/todos/{id}    : Delete a todo by id
 *
 * Cross-origin requests are allowed from http://localhost:3000.
 */
@RestController
@RequestMapping("/api/todos")
@CrossOrigin(origins = "http://localhost:3000")
@RequiredArgsConstructor
public class TodoController {

    /**
     * Service layer for Todo business logic.
     */
    private final TodoService todoService;

    /**
     * Get all Todo items.
     * @return list of all todos
     */
    @GetMapping
    public List<Todo> getAll() {
        // Delegate to service to fetch all todos
        return todoService.getAllTodos();
    }

    /**
     * Add a new Todo item.
     * @param todo the todo to add (from request body)
     * @return the created todo
     */
    @PostMapping
    public Todo add(@RequestBody Todo todo) {
        // Delegate to service to add a new todo
        return todoService.addTodo(todo);
    }

    /**
     * Update an existing Todo item by id.
     * @param id the id of the todo to update (from path)
     * @param todo the updated todo data (from request body)
     * @return the updated todo
     */
    @PutMapping("/{id}")
    public Todo update(@PathVariable Long id, @RequestBody Todo todo) {
        // Delegate to service to update the todo
        return todoService.updateTodo(id, todo);
    }

    /**
     * Delete a Todo item by id.
     * @param id the id of the todo to delete (from path)
     */
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        // Delegate to service to delete the todo
        todoService.deleteTodo(id);
    }
}
