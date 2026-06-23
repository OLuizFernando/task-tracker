package br.com.oluizfernando.tasktracker;

import com.google.gson.*;
import com.google.gson.reflect.TypeToken;

import java.io.IOException;
import java.lang.reflect.Type;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class TaskRepository {
    private static final String FILE_PATH = "tasks.json";
    private final Gson gson = new GsonBuilder()
            .registerTypeAdapter(LocalDateTime.class, (JsonSerializer<LocalDateTime>)
                    (src, typeOfSrc, context) -> new JsonPrimitive(src.toString()))
            .registerTypeAdapter(LocalDateTime.class, (JsonDeserializer<LocalDateTime>)
                    (json, typeOfT, context) -> LocalDateTime.parse(json.getAsString()))
            .create();

    private List<Task> loadTasks() throws IOException {
        Path path = Path.of(FILE_PATH);

        if (!Files.exists(path)) {
            return new ArrayList<>();
        } else {
            String fileContent = Files.readString(path);

            Type taskListType = new TypeToken<List<Task>>(){}.getType();
            return gson.fromJson(fileContent, taskListType);
        }
    }

    private void saveTasks(List<Task> tasks) throws IOException {
        Path path = Path.of(FILE_PATH);

        String jsonString = gson.toJson(tasks);
        Files.writeString(path, jsonString);
    }

    public void add(String description) throws IOException {
        List<Task> tasks = loadTasks();

        int newTaskId;
        if (tasks.isEmpty()) {
            newTaskId = 1;
        } else {
            newTaskId = tasks.getLast().getId() + 1;
        }

        Task newTask = new Task(newTaskId, description, TaskStatus.TODO);
        tasks.add(newTask);
        saveTasks(tasks);
    }

    public String list(String param) throws IOException {
        List<Task> tasks = loadTasks();

        if (tasks == null || tasks.isEmpty()) {
            return "Empty.";
        }

        List<Task> filteredTasks;
        switch (param) {
            case "todo" -> filteredTasks = tasks.stream()
                    .filter(task -> task.getStatus() == TaskStatus.TODO)
                    .toList();
            case "in-progress" -> filteredTasks = tasks.stream()
                    .filter(task -> task.getStatus() == TaskStatus.IN_PROGRESS)
                    .toList();
            case "done" -> filteredTasks = tasks.stream()
                    .filter(task -> task.getStatus() == TaskStatus.DONE)
                    .toList();
            default -> filteredTasks = tasks;
        }

        List<String> taskStrings = new ArrayList<>();

        for (Task task : filteredTasks) {
            taskStrings.add(task.toString());
        }

        return String.join("\n\n", taskStrings);
    }

    public void updateDescription(int id, String description) throws IOException {
        List<Task> tasks = loadTasks();

        List<Task> updatedTasks = tasks.stream()
                .map(task -> {
                    if (task.getId() == id) {
                        task.setDescription(description);
                    }
                    return task;
                })
                .toList();

        saveTasks(updatedTasks);
    }

    public void delete(int id) throws IOException {
        List<Task> tasks = loadTasks();

        List<Task> updatedTasks = tasks.stream()
                .filter(task -> task.getId() != id)
                .toList();

        saveTasks(updatedTasks);
    }

    private void updateStatus(int id, TaskStatus status) throws IOException {
        List<Task> tasks = loadTasks();
        List<Task> updatedTasks = tasks.stream()
                .map(task -> {
                    if (task.getId() == id) task.setStatus(status);
                    return task;
                })
                .toList();
        saveTasks(updatedTasks);
    }

    public void markInProgress(int id) throws IOException { updateStatus(id, TaskStatus.IN_PROGRESS); }

    public void markDone(int id) throws IOException { updateStatus(id, TaskStatus.DONE); }
}
