package tests;

import managers.*;
import tasks.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class HistoryManagerTest {
    private HistoryManager historyManager;
    private Task task1;

    @BeforeEach
    public void setUp() {
        historyManager = Managers.getDefaultHistory();
        task1 = new Task("Задача 1", "Описание задачи 1");
        historyManager.add(task1);
    }

    @Test
    public void testHistoryContainsPreviouslyAddedTask() {
        assertEquals(1, historyManager.getHistory().size());
        assertEquals(task1, historyManager.getHistory().get(0));
    }

    @Test
    public void testHistoryMaintainsLimitedNumberOfTasks() {
        for (int i = 2; i <= 11; i++) {
            historyManager.add(new Task("Задача " + i, "Описание задачи " + i));
        }
        assertEquals(10, historyManager.getHistory().size());
    }
}