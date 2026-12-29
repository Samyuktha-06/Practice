import java.util.*;

public class TaskManager {
    static ArrayList<Task> tasklist = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);
    static int nextId = 1;

    public static void main(String[] args) {
        boolean running = true;
        while (running) {
            System.out.println("\n1. Add\n2. List\n3. Quit");
            System.out.print("Enter choice: ");
            switch (sc.nextLine().trim()) {
                case "1" -> add();
                case "2" -> list();
                case "3" -> running = false;
                default -> System.out.println("Invalid choice");
            }
        }
    }

    static void add() {
    System.out.print("Title: ");
    String title = sc.nextLine().trim();
    if (title.isEmpty()) {
        System.out.println("Title cannot be empty");
        return;
    }
    tasklist.add(new Task(nextId++, title, false));
    System.out.println("Added!");
}

static void list() {
    if (tasklist.isEmpty()) {
        System.out.println("No tasks yet");
        return;
    }
    System.out.println("\nTASK LIST");
    for (Task t : tasklist) {
        System.out.println(t.id() + ": " + t.title());
    }
}
    
}
record Task(int id, String title, boolean done) {}
