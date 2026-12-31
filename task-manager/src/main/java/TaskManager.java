import java.util.*;
import java.io.IOException;
import java.nio.file.*;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

public class TaskManager {
    static ArrayList<Task> tasklist = new ArrayList<>();
    static final Path FILE = Path.of("tasks.json");
    static final ObjectMapper MAPPER = new ObjectMapper();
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

static boolean addTask(String title) {
    if (title.isBlank()) return false;
    tasklist.add(new Task(nextId++, title.trim(), false));
    return true;
}

static boolean completeTask(int id) {
    int i = findIndex(id);
    if (i == -1) return false;
    Task t = tasklist.get(i);
    tasklist.set(i, new Task(id, t.title(), true));
    return true;
}

static boolean deleteTask(int id) {
    int i = findIndex(id);
    if (i == -1) return false;
    tasklist.remove(i);
    return true;
}

static void add() {
    System.out.print("Title: ");
    if (addTask(sc.nextLine())) {
        save();
        System.out.println("Added!");
    } else {
        System.out.println("Title cannot be empty");
    }
}

static void complete() {
    list();
    System.out.print("Enter ID: ");
    try {
        if (completeTask(Integer.parseInt(sc.nextLine().trim()))) {
            save();
            System.out.println("Completed!");
        } else {
            System.out.println("No task with that ID");
        }
    } catch (NumberFormatException e) {
        System.out.println("Please enter a number");
    }
}

static void delete() {
    list();
    System.out.print("Enter ID: ");
    try {
        if (deleteTask(Integer.parseInt(sc.nextLine().trim()))) {
            save();
            System.out.println("Deleted!");
        } else {
            System.out.println("No task with that ID");
        }
    } catch (NumberFormatException e) {
        System.out.println("Please enter a number");
    }
}
static void save() {
    try {
        MAPPER.writerWithDefaultPrettyPrinter().writeValue(FILE.toFile(), tasklist);
    } catch (IOException e) {
        System.out.println("Could not save: " + e.getMessage());
    }
}

static void load() {
    if (!Files.exists(FILE)) return;
    try {
        List<Task> saved = MAPPER.readValue(FILE.toFile(), new TypeReference<List<Task>>() {});
        for (Task t : saved) {
            tasklist.add(t);
            nextId = Math.max(nextId, t.id() + 1);
        }
    } catch (IOException e) {
        System.out.println("Could not load: " + e.getMessage());
    }
}
    
}
record Task(int id, String title, boolean done) {}
