import java.util.ArrayList;
import java.util.Scanner;

class Task {
    private String description;
    private boolean isComplete;

    public Task(String description) {
        this.description = description;
        this.isComplete = false;
    }

    public String getDescription() {
        return description;
    }

    public boolean isComplete() {
        return isComplete;
    }

    public void markAsComplete() {
        this.isComplete = true;
    }

    @Override
    public String toString() {
        String status = isComplete ? "[X]" : "[ ]";
        return status + " " + description;
    }
}

public class TodoListApp {
    private ArrayList<Task> tasks;
    private Scanner scanner;

    public TodoListApp() {
        tasks = new ArrayList<>();
        scanner = new Scanner(System.in);
    }

    public void run() {
        boolean exit = false;
        while (!exit) {
            printMenu();
            String choice = scanner.nextLine();
            switch (choice) {
                case "1":
                    addTask();
                    break;
                case "2":
                    viewTasks();
                    break;
                case "3":
                    markTaskAsComplete();
                    break;
                case "4":
                    deleteTask();
                    break;
                case "5":
                    exit = true;
                    System.out.println("Exiting application. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice. Please enter a number from 1 to 5.");
            }
        }
    }

    private void printMenu() {
        System.out.println("\n--- To-Do List Application ---");
        System.out.println("1. Add a task");
        System.out.println("2. View all tasks");
        System.out.println("3. Mark a task as complete");
        System.out.println("4. Delete a task");
        System.out.println("5. Exit");
        System.out.print("Enter your choice: ");
    }

    private void addTask() {
        System.out.print("Enter task description: ");
        String description = scanner.nextLine();
        if (description.trim().isEmpty()) {
            System.out.println("Task description cannot be empty.");
        } else {
            Task newTask = new Task(description);
            tasks.add(newTask);
            System.out.println("Task added successfully.");
        }
    }

    private void viewTasks() {
        if (tasks.isEmpty()) {
            System.out.println("No tasks to display. The list is empty.");
        } else {
            System.out.println("\n--- Your Tasks ---");
            for (int i = 0; i < tasks.size(); i++) {
                System.out.println((i + 1) + ". " + tasks.get(i));
            }
        }
    }

    private void markTaskAsComplete() {
        viewTasks();
        if (tasks.isEmpty()) {
            return;
        }
        System.out.print("Enter the number of the task to mark as complete: ");
        try {
            int taskNumber = Integer.parseInt(scanner.nextLine());
            if (taskNumber > 0 && taskNumber <= tasks.size()) {
                Task taskToMark = tasks.get(taskNumber - 1);
                if (taskToMark.isComplete()) {
                    System.out.println("This task is already complete.");
                } else {
                    taskToMark.markAsComplete();
                    System.out.println("Task marked as complete.");
                }
            } else {
                System.out.println("Invalid task number.");
            }
        } catch (NumberFormatException e) {
            System.out.println("Invalid input. Please enter a number.");
        }
    }

    private void deleteTask() {
        viewTasks();
        if (tasks.isEmpty()) {
            return;
        }
        System.out.print("Enter the number of the task to delete: ");
        try {
            int taskNumber = Integer.parseInt(scanner.nextLine());
            if (taskNumber > 0 && taskNumber <= tasks.size()) {
                tasks.remove(taskNumber - 1);
                System.out.println("Task deleted successfully.");
            } else {
                System.out.println("Invalid task number.");
            }
        } catch (NumberFormatException e) {
            System.out.println("Invalid input. Please enter a number.");
        }
    }

    public static void main(String[] args) {
        TodoListApp app = new TodoListApp();
        app.run();
    }
}