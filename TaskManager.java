import java.util.ArrayList;
import java.util.Scanner;

public class TaskManager {
    static Scanner input = new Scanner(System.in);
    static ArrayList<Task> tasks = new ArrayList<>();
    static int nextId = 1;

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n1. Add  2. List  3. Complete  4. Delete  5. Quit");
            String choice = input.nextLine().trim();

            switch (choice) {
                case "1" -> addTask();
                case "2" -> listTasks();
                case "3" -> completeTask();
                case "4" -> deleteTask();
                case "5" -> { return; }
                default -> System.out.println("Invalid choice");
            }
        }
    }

    static void addTask() {
        System.out.print("Title: ");
        String title = input.nextLine().trim();
        if (title.isEmpty()) {
            System.out.println("Title cannot be empty");
            return;
        }
        tasks.add(new Task(nextId++, title));
        System.out.println("Added");
    }

    static void listTasks() {
        if (tasks.isEmpty()) {
            System.out.println("No tasks yet");
        }
        for (Task t : tasks) {
            System.out.println(t.id + ". " + t.title + (t.done ? " [done]" : ""));
        }
    }

    static void completeTask() {
        Task task = findTask();
        if (task != null) {
            task.done = true;
            System.out.println("Completed");
        }
    }

    static void deleteTask() {
        Task task = findTask();
        if (task != null) {
            tasks.remove(task);
            System.out.println("Deleted");
        }
    }

    static Task findTask() {
        System.out.print("Task id: ");
        try {
            int id = Integer.parseInt(input.nextLine().trim());
            for (Task t : tasks) {
                if (t.id == id) {
                    return t;
                }
            }
            System.out.println("No task with that id");
        } catch (NumberFormatException e) {
            System.out.println("Please enter a number");
        }
        return null;
    }
}

class Task {
    int id;
    String title;
    boolean done;

    Task(int id, String title) {
        this.id = id;
        this.title = title;
    }
}
