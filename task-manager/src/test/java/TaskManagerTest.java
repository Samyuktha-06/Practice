import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class TaskManagerTest {
    @BeforeEach
    void setUp() {
        TaskManager.tasklist.clear();
        TaskManager.tasklist.add(new Task(1, "Learn Maven", false));
    }

    @Test
    void findsExistingTask() {
        assertEquals(0, TaskManager.findIndex(1));
    }

    @Test
    void returnsMinusOneForUnknownId() {
        assertEquals(-1, TaskManager.findIndex(99));
    }
}
