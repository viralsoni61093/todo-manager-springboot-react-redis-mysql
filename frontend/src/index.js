// index.js - Entry point for the React application.
import React from "react";
import ReactDOM from "react-dom/client";
import App from "./App.js";   // Main App component
import "./App.css";

// Create a root and render the App component into the DOM
const root = ReactDOM.createRoot(document.getElementById("root"));
root.render(<App />);
