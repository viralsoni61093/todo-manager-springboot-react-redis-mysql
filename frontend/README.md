# React Frontend Project

## Overview
This is a React frontend application designed to provide a modern web interface. The project includes a sample Todo List component and is set up for containerization and CI/CD automation.

## Features
- React-based UI
- Todo List functionality
- API integration (see `src/api.js`)
- Docker support
- CI/CD pipelines for Jenkins and Azure DevOps

## Getting Started

### Prerequisites
- Node.js (v18.x recommended)
- npm

### Installation
1. Clone the repository:
   ```sh
   git clone <your-repo-url>
   cd frontend
   ```
2. Install dependencies:
   ```sh
   npm install
   ```

### Running the App
```sh
npm start
```
The app will be available at `http://localhost:3000` by default.

### Running Tests
```sh
npm test
```

### Building for Production
```sh
npm run build
```

## Docker
To build and run the app in a Docker container:
```sh
docker build -t frontend-app .
docker run -p 3000:3000 frontend-app
```

## CI/CD
- Jenkins pipeline: `cicd/Jenkinsfile`
- Azure DevOps pipeline: `cicd/azure-pipelines.yml`

## Project Structure
```
frontend/
├── Dockerfile
├── package.json
├── public/
├── src/
│   ├── api.js
│   ├── App.js
│   ├── index.js
│   └── components/
│       └── TodoList.js
├── cicd/
│   ├── Jenkinsfile
│   └── azure-pipelines.yml
```

## License
This project is licensed under the MIT License.
