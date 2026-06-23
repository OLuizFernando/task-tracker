# Task Tracker

A command-line task tracker built in Java as a practice project from [roadmap.sh](https://roadmap.sh/projects/task-tracker).

## Requirements

- Java 26+
- Maven 3.6+

## Build

```bash
mvn package
```

## Run

```bash
java -cp target/classes:target/dependency/* br.com.oluizfernando.tasktracker.Main <command> [arguments]
```

## Commands

| Command | Description |
|---|---|
| `add "<description>"` | Add a new task |
| `list` | List all tasks |
| `list todo` | List tasks with status `TODO` |
| `list in-progress` | List tasks with status `IN_PROGRESS` |
| `list done` | List tasks with status `DONE` |
| `update <id> "<description>"` | Update a task's description |
| `delete <id>` | Delete a task |
| `mark-in-progress <id>` | Mark a task as in progress |
| `mark-done <id>` | Mark a task as done |

## Examples

```bash
# Add tasks
java ... Main add "Buy groceries"
java ... Main add "Read a book"

# List all tasks
java ... Main list

# Update and mark
java ... Main update 1 "Buy groceries and cook dinner"
java ... Main mark-in-progress 1
java ... Main mark-done 1

# Delete
java ... Main delete 2
```

Tasks are stored locally in a `tasks.json` file created in the current directory.
