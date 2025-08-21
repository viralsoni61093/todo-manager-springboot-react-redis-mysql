# Dockerfile for building and serving the React frontend application

# Use official Node.js image as the build environment
FROM node:18

# Set working directory inside the container
WORKDIR /app

# Copy package.json and install dependencies
COPY package.json ./
RUN npm install

# Copy the rest of the source code
COPY . .

# Build the React app for production
RUN npm run build

# Install a simple static server to serve the build output
RUN npm install -g serve

# Default command to serve the app
CMD ["serve", "-s", "build"]

# Expose port 3000 for the app
EXPOSE 3000
