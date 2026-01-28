# Task Queue System - Clojure + Ring

A distributed task queue system built with Clojure and Ring framework.

## Features

- Task creation and management
- Worker registration
- Task assignment and processing
- Priority-based task queue
- RESTful API endpoints

## Installation

```bash
lein deps
```

## Configuration

Set environment variables:

```bash
export DB_NAME=task_queue
export DB_USER=postgres
export DB_PASSWORD=postgres
export DB_HOST=localhost
export DB_PORT=5432
export PORT=3000
```

## Running

```bash
# Development
lein ring server

# Production
lein run
```

## API Endpoints

- GET /api/tasks - Get all tasks
- POST /api/tasks - Create task
- GET /api/tasks/:id - Get task by ID
- PUT /api/tasks/:id - Update task
- DELETE /api/tasks/:id - Delete task
- GET /api/workers - Get all workers
- POST /api/workers - Register worker
- POST /api/queue/process - Get next pending task
- POST /api/queue/assign - Assign task to worker

## Tech Stack

- Clojure
- Ring Framework
- Compojure
- PostgreSQL
- Migratus
