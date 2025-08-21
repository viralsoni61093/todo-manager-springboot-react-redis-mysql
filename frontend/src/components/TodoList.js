// TodoList.js - Presentational component for displaying a list of todos.
import React from "react";

/**
 * TodoList component
 * @param {Object} props
 * @param {Array} props.todos - Array of todo objects to display
 * @returns {JSX.Element}
 */
function TodoList({ todos }) {
  return (
    <ul>
      {/* Render each todo item as a list element */}
      {todos.map((todo) => (
        <li key={todo.id}>{todo.task}</li>
      ))}
    </ul>
  );
}

export default TodoList;
