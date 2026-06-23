package br.com.oluizfernando.tasktracker;

import java.io.IOException;

public class Main {
    static void main(String[] args) throws IOException {
        TaskRepository repository = new TaskRepository();

        switch (args[0]) {
            case "add" -> {
                repository.add(args[1]);
                System.out.printf("'%s' was added successfully to your Task Tracker!\n", args[1]);
            }
            case "list" -> {
                String param = "all";
                if (args.length > 1) {
                    param = args[1];
                }

                System.out.println(repository.list(param));
            }
            case "update" -> {
                repository.updateDescription(Integer.parseInt(args[1]), args[2]);
                System.out.printf("Task %s was updated successfully to '%s'!\n", args[1], args[2]);
            }
            case "delete" -> {
                repository.delete(Integer.parseInt(args[1]));
                System.out.printf("Task %s was deleted successfully!\n", args[1]);
            }
            case "mark-in-progress" -> {
                repository.markInProgress(Integer.parseInt(args[1]));
                System.out.printf("Task %s status was updated to 'IN_PROGRESS' successfully!\n", args[1]);
            }
            case "mark-done" -> {
                repository.markDone(Integer.parseInt(args[1]));
                System.out.printf("Task %s status was updated to 'DONE' successfully!\n", args[1]);
            }
        }
    }
}
