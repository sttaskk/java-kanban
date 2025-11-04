package tests;

import org.junit.jupiter.api.Test;
import tasks.Epic;
import tasks.Subtask;

import static org.junit.jupiter.api.Assertions.assertThrows;

public class EpicTest {

    @Test
    public void testEpicCannotAddItselfAsSubtask() {
        Epic epic1 = new Epic("Важный эпик 1", "Описание эпика");
        Subtask invalidSubtask = new Subtask("Недопустимая подзадача", "Не может быть подзадачей", epic1);

        assertThrows(IllegalArgumentException.class, () -> {
            epic1.addSubtask(invalidSubtask);
        });
    }

    @Test
    public void testSubtaskCannotBeItsOwnEpic() {
        Epic epic1 = new Epic("Эпик 1", "Описание эпика");
        Subtask invalidSubtask = new Subtask("Недопустимая подзадача", "Не должно быть собственным эпиком", null);

        assertThrows(IllegalArgumentException.class, () -> {
            invalidSubtask.setEpic(epic1);
        });
    }
}

