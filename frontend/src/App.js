// App.js - Main React component for managing and displaying todos.
import React, { useEffect, useState } from "react";
import { getTodos, createTodo, updateTodo, deleteTodo } from "./api";

/**
 * App component - Handles todo CRUD operations and renders the UI.
 */
function App() {
  // State for the list of todos
  const [todos, setTodos] = useState([]);
  // State for new todo input
  const [newTodo, setNewTodo] = useState("");
  // State for editing mode
  const [editing, setEditing] = useState(null);
  // State for edit input
  const [editText, setEditText] = useState("");

  // Fetch todos on component mount
  useEffect(() => {
    fetchTodos();
  }, []);

  /**
   * Fetch all todos from the backend and update state.
   */
  const fetchTodos = async () => {
    const res = await getTodos();
    setTodos(res.data);
  };

  /**
   * Add a new todo using the API.
   */
  const handleAdd = async () => {
    if (!newTodo.trim()) return;
    await createTodo({ title: newTodo });
    setNewTodo("");
    fetchTodos();
  };

  /**
   * Delete a todo by ID using the API.
   * @param {string|number} id
   */
  const handleDelete = async (id) => {
    await deleteTodo(id);
    fetchTodos();
  };

  /**
   * Enter edit mode for a todo.
   * @param {Object} todo
   */
  const handleEdit = (todo) => {
    setEditing(todo.id);
    setEditText(todo.title);
  };

  /**
   * Update a todo by ID using the API.
   * @param {string|number} id
   */
  const handleUpdate = async (id) => {
    if (!editText.trim()) return;
    await updateTodo(id, { title: editText });
    setEditing(null);
    setEditText("");
    fetchTodos();
  };

  return (
    <div className="container">
      <h1>Todo Manager</h1>
      {/* Input section for adding new todos */}
      <div className="input-section">
        <input
          type="text"
          value={newTodo}
          onChange={(e) => setNewTodo(e.target.value)}
          placeholder="Enter new todo"
        />
        <button onClick={handleAdd}>Add Todo</button>
      </div>

      {/* List of todos */}
      <ul className="todo-list">
        {todos.map((todo) => (
          <li key={todo.id} className="todo-item">
            {editing === todo.id ? (
              <>
                <input
                  type="text"
                  value={editText}
                  onChange={(e) => setEditText(e.target.value)}
                />
                <button onClick={() => handleUpdate(todo.id)}>Save</button>
                <button onClick={() => setEditing(null)}>Cancel</button>
              </>
            ) : (
              <>
                <span>{todo.title}</span>
                <button onClick={() => handleEdit(todo)}>Edit</button>
                <button onClick={() => handleDelete(todo.id)}>Delete</button>
              </>
            )}
          </li>
        ))}
      </ul>
    </div>
  );
}

export default App;
