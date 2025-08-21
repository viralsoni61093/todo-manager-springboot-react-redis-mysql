package com.example.demo.repository;

import com.example.demo.model.Todo;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Repository interface for Todo entities.
 * Extends JpaRepository to provide CRUD operations and query methods.
 */
public interface TodoRepository extends JpaRepository<Todo, Long> {
    // No additional methods required; JpaRepository provides all basic CRUD operations.
}
