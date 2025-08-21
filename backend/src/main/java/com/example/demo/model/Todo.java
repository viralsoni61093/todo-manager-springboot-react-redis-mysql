package com.example.demo.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import java.io.Serializable;

/**
 * Entity representing a Todo item.
 * Implements Serializable for caching and session storage.
 */
@Entity
public class Todo implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * Unique identifier for the Todo item (primary key).
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * Title or description of the Todo item.
     */
    private String title;

    /**
     * Completion status of the Todo item.
     */
    private boolean completed;

    // Getters and setters

    /**
     * Gets the unique identifier of the Todo item.
     * @return the id
     */
    public Long getId() {
        return id;
    }

    /**
     * Sets the unique identifier of the Todo item.
     * @param id the id to set
     */
    public void setId(Long id) {
        this.id = id;
    }

    /**
     * Gets the title of the Todo item.
     * @return the title
     */
    public String getTitle() {
        return title;
    }

    /**
     * Sets the title of the Todo item.
     * @param title the title to set
     */
    public void setTitle(String title) {
        this.title = title;
    }

    /**
     * Checks if the Todo item is completed.
     * @return true if completed, false otherwise
     */
    public boolean isCompleted() {
        return completed;
    }

    /**
     * Sets the completion status of the Todo item.
     * @param completed the completion status to set
     */
    public void setCompleted(boolean completed) {
        this.completed = completed;
    }
}
