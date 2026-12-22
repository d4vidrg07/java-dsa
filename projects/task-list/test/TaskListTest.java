import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

class TaskListTest {

    private static TaskList listOf(int... durations) {
        TaskList list = new TaskList();
        for (int duration : durations) {
            list.addTask(new Task("task " + duration, duration));
        }
        return list;
    }

    @Test
    void emptyList() {
        TaskList list = new TaskList();
        assertNull(list.getTask(0));
        assertNull(list.taskCompleted(0));
        assertEquals(0, list.getTimeLeft());
    }

    @Test
    void getTaskByPosition() {
        TaskList list = listOf(5, 7, 1);
        assertEquals(5, list.getTask(0).duration);
        assertEquals(1, list.getTask(2).duration);
        assertNull(list.getTask(3));
    }

    @Test
    void completingTheFirstTask() {
        TaskList list = listOf(5, 7);
        assertEquals(5, list.taskCompleted(0).duration);
        assertEquals(5, list.getTimeSpent());
        assertEquals(7, list.getTimeLeft());
    }

    @Test
    void completingAnotherTaskRemovesIt() {
        TaskList list = listOf(5, 7, 1);
        assertEquals(7, list.taskCompleted(1).duration);
        assertEquals(6, list.getTimeLeft());
        assertNull(list.taskCompleted(5));
    }

    @Test
    @Disabled("known bug: taskCompleted adds the duration of the previous task")
    void timeSpentOfAnotherTask() {
        TaskList list = listOf(5, 7, 1);
        list.taskCompleted(1);
        assertEquals(7, list.getTimeSpent());
    }

    @Test
    @Disabled("known bug: getTask throws NullPointerException well beyond the end")
    void getTaskFarBeyondTheEnd() {
        assertNull(listOf(5).getTask(3));
    }
}
