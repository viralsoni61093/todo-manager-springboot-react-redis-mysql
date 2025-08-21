// api.js - Provides functions for interacting with the backend Todo API using axios.

import axios from "axios";

const API_URL = "http://localhost:8080/api/todos"; // backend endpoint

/**
 * Fetch all todos from the backend.
 * @returns {Promise<AxiosResponse<any>>}
 */
export const getTodos = () => axios.get(API_URL);

/**
 * Create a new todo item.
 * @param {Object} todo - The todo object to create.
 * @returns {Promise<AxiosResponse<any>>}
 */
export const createTodo = (todo) => axios.post(API_URL, todo);

/**
 * Update an existing todo item by ID.
 * @param {string|number} id - The ID of the todo to update.
 * @param {Object} todo - The updated todo object.
 * @returns {Promise<AxiosResponse<any>>}
 */
export const updateTodo = (id, todo) => axios.put(`${API_URL}/${id}`, todo);

/**
 * Delete a todo item by ID.
 * @param {string|number} id - The ID of the todo to delete.
 * @returns {Promise<AxiosResponse<any>>}
 */
export const deleteTodo = (id) => axios.delete(`${API_URL}/${id}`);
