package managers;

public class Managers {
    public static TaskManager getDefault() {
        return new InMemoryTaskManager(); // Вернем стандартный менеджер задач
    }

    public static HistoryManager getDefaultHistory() {
        return new InMemoryHistoryManager(); // Вернем стандартный менеджер истории
    }
}