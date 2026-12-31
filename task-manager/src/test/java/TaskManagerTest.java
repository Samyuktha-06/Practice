import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class TaskManagerTest {
    @BeforeEach
    void setUp() {
        TaskManager.tasklist.clear();
        TaskManager.tasklist.add(new Task(1, "Learn Maven", false));
        TaskManager.nextId = 2;
    }

    @Test
    void findsExistingTask() {
        assertEquals(0, TaskManager.findIndex(1));
    }

    @Test
    void returnsMinusOneForUnknownId() {
        assertEquals(-1, TaskManager.findIndex(99));
    }

    @Test
    void addingIncreasesSize() {
        assertTrue(TaskManager.addTask("Test"));
        assertEquals(2, TaskManager.tasklist.size());
    }

    @Test
    void rejectsBlankTitle() {
        assertFalse(TaskManager.addTask("   "));
        assertEquals(1, TaskManager.tasklist.size());
    }

    @Test
    void newTaskGetsNextIdAndIsNotDone() {
        TaskManager.addTask("Test");
        Task t = TaskManager.tasklist.get(1);
        assertEquals(2, t.id());
        assertFalse(t.done());
    }

    @Test
    void trimsTitle() {
        TaskManager.addTask("  Test  ");
        assertEquals("Test", TaskManager.tasklist.get(1).title());
    }

    @Test
    void completesTask() {
        assertTrue(TaskManager.completeTask(1));
        assertTrue(TaskManager.tasklist.get(0).done());
    }

    @Test
    void cannotCompleteUnknownId() {
        assertFalse(TaskManager.completeTask(99));
    }

    @Test
    void deletesTask() {
        assertTrue(TaskManager.deleteTask(1));
        assertTrue(TaskManager.tasklist.isEmpty());
    }

    @Test
    void deletingUnknownIdChangesNothing() {
        assertFalse(TaskManager.deleteTask(99));
        assertEquals(1, TaskManager.tasklist.size());
    }
}
