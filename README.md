# Task Tracker CLI

A command-line task management application built with Spring Boot that allows you to track your tasks with different statuses.

**Project URL:** https://roadmap.sh/projects/task-tracker  
**Repository:** https://github.com/LakhanJasuja/TaskTrackerService/

## Features

- Add new tasks
- Update existing tasks
- Delete tasks
- Mark tasks as in-progress or done
- List all tasks or filter by status
- Persistent storage using JSON file

## Prerequisites

- Java 21 or higher
- Maven (included via Maven Wrapper)

## Installation

Clone the repository and navigate to the project directory:

```bash
git clone <repository-url>
cd TaskTrackerService
```

## Usage

The application uses Spring Boot's CommandLineRunner to execute commands. Use the Maven wrapper to run commands:

### Basic Command Structure

```bash
./mvnw spring-boot:run -Dspring-boot.run.arguments="<app-name> <command> [arguments]"
```

### Available Commands

#### Add a Task
```bash
./mvnw spring-boot:run -Dspring-boot.run.arguments="task-cli add 'Buy groceries'"
./mvnw spring-boot:run -Dspring-boot.run.arguments="task-cli add 'Running at gym'"
```

#### Update a Task
```bash
./mvnw spring-boot:run -Dspring-boot.run.arguments="task-cli update 1 'Updated task description'"
```

#### Delete a Task
```bash
./mvnw spring-boot:run -Dspring-boot.run.arguments="task-cli delete 1"
```

#### Mark Task as In Progress
```bash
./mvnw spring-boot:run -Dspring-boot.run.arguments="task-cli mark-in-progress 1"
```

#### Mark Task as Done
```bash
./mvnw spring-boot:run -Dspring-boot.run.arguments="task-cli mark-done 1"
```

#### List All Tasks
```bash
./mvnw spring-boot:run -Dspring-boot.run.arguments="task-cli list"
```

#### List Tasks by Status
```bash
./mvnw spring-boot:run -Dspring-boot.run.arguments="task-cli list TODO"
./mvnw spring-boot:run -Dspring-boot.run.arguments="task-cli list IN_PROGRESS"
./mvnw spring-boot:run -Dspring-boot.run.arguments="task-cli list DONE"
```

## Task Statuses

- `TODO` - Task is pending
- `IN_PROGRESS` - Task is currently being worked on
- `DONE` - Task is completed

## Data Storage

Tasks are stored in a `tasks.json` file in the project root directory. The file is automatically created when you add your first task.

## Project Structure

```
src/
├── main/
│   ├── java/
│   │   └── com/example/TaskTrackerService/
│   │       ├── cli/              # Command-line interface components
│   │       ├── model/            # Task and TaskStatus models
│   │       ├── repository/       # Data persistence layer
│   │       └── service/          # Business logic
│   └── resources/
│       └── application.properties
└── test/
```

## Building the Project

To build the project without running it:

```bash
./mvnw clean install
```

## Running Tests

```bash
./mvnw test
```

## Technologies Used

- Java 21
- Spring Boot 4.0.2
- Jackson (for JSON serialization)
- Lombok (for reducing boilerplate code)
- Maven


