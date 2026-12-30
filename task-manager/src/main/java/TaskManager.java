import java.util.*;
import java.io.IOException;
import java.nio.file.*;

public class TaskManager {
    static ArrayList<Task> tasklist = new ArrayList<>();
    static final Path FILE = Path.of("tasks.txt");
    static Scanner sc = new Scanner(System.in);
    static int nextId = 1;

    public static void main(String[] args) {
        load();
        boolean running = true;
        while (running) {
            System.out.println("\n1. Add\n2. List\n3. Complete\n4. Delete \n5. Quit");
            System.out.print("Enter choice: ");
            switch (sc.nextLine().trim()) {
                case "1" : add(); break;
                case "2" : list(); break;
                case "5" : running = false; break;
                case "3" : complete(); break;
                case "4" : delete(); break;
                default: System.out.println("Invalid choice");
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
    save();
    System.out.println("Added!");
}

static void list() {
    if (tasklist.isEmpty()) {
        System.out.println("No tasks yet");
        return;
    }
    System.out.println("\nTASK LIST");
    for (Task t : tasklist) {
        if(t.done())
        System.out.println(t.id() + ": " + t.title()+"  [/]");
        else
        System.out.println(t.id() + ": " + t.title()+"  [ ]");

    }
}
static int findIndex(int id) {
    for (int i = 0; i < tasklist.size(); i++) {
        if (tasklist.get(i).id() == id) {
            return i;
        }
    }
    return -1;
}
static void complete() {
    list();
    System.out.print("Enter ID: ");
    try {
        int id = Integer.parseInt(sc.nextLine().trim());
        for (int i = 0; i < tasklist.size(); i++) {
            Task t = tasklist.get(i);
            if (t.id() == id) {
                tasklist.set(i, new Task(id, t.title(), true));
                save();
                System.out.println("Completed!");
                return;
            }
        }
        System.out.println("No task with that ID");
    } catch (NumberFormatException e) {
        System.out.println("Please enter a number");
    }
}
static void delete() {
    list();
    System.out.print("Enter ID: ");
    try {
        int id = Integer.parseInt(sc.nextLine().trim());
        for (int i = 0; i < tasklist.size(); i++) {
            Task t = tasklist.get(i);
            if (t.id() == id) {
                tasklist.remove(t);
                save();
                System.out.println("Deleted!");
                return;
            }
        }
        System.out.println("No task with that ID");
    } catch (NumberFormatException e) {
        System.out.println("Please enter a number");
    }
}
static void save() {
    List<String> lines = tasklist.stream()
        .map(t -> t.id() + "\t" + t.done() + "\t" + t.title())
        .toList();
    try {
        Files.write(FILE, lines);
    } catch (IOException e) {
        System.out.println("Could not save: " + e.getMessage());
    }
}
static void load() {
    if (!Files.exists(FILE)) return;
    try {
        for (String line : Files.readAllLines(FILE)) {
            String[] p = line.split("\t", 3);
            int id = Integer.parseInt(p[0]);
            tasklist.add(new Task(id, p[2], Boolean.parseBoolean(p[1])));
            nextId = Math.max(nextId, id + 1);
        }
    } catch (IOException e) {
        System.out.println("Could not load: " + e.getMessage());
    }
}
    
}
record Task(int id, String title, boolean done) {}
