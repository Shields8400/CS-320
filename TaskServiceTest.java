import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class TaskServiceTest {

    private TaskService service;

    @BeforeEach
    void setUp() {
        service = new TaskService();
    }

    @Test
    void testAddTask() {
        Task task = new Task(
            "T1001", "Inspect Conveyor", "Check belts"
        );

        service.addTask(task);

        assertEquals("Inspect Conveyor",
            service.getTask("T1001").getName());
    }

    @Test
    void testDuplicateTaskId() {
        Task task1 = new Task(
            "T1001", "Inspect Conveyor", "Check belts"
        );

        Task task2 = new Task(
            "T1001", "Replace Motor", "Install new motor"
        );

        service.addTask(task1);

        assertThrows(IllegalArgumentException.class, () ->
            service.addTask(task2));
    }

    @Test
    void testAddNullTask() {
        assertThrows(IllegalArgumentException.class, () ->
            service.addTask(null));
    }

    @Test
    void testDeleteTask() {
        service.addTask(new Task(
            "T1001", "Inspect Conveyor", "Check belts"
        ));

        service.deleteTask("T1001");

        assertThrows(IllegalArgumentException.class, () ->
            service.getTask("T1001"));
    }

    @Test
    void testDeleteNonexistentTask() {
        assertThrows(IllegalArgumentException.class, () ->
            service.deleteTask("T9999"));
    }

    @Test
    void testUpdateName() {
        service.addTask(new Task(
            "T1001", "Inspect Conveyor", "Check belts"
        ));

        service.updateName("T1001", "Replace Belt");

        assertEquals("Replace Belt",
            service.getTask("T1001").getName());
    }

    @Test
    void testUpdateDescription() {
        service.addTask(new Task(
            "T1001", "Inspect Conveyor", "Check belts"
        ));

        service.updateDescription(
            "T1001", "Replace worn conveyor belt"
        );

        assertEquals("Replace worn conveyor belt",
            service.getTask("T1001").getDescription());
    }

    @Test
    void testUpdateNonexistentTask() {
        assertThrows(IllegalArgumentException.class, () ->
            service.updateName("T9999", "Replace Belt"));

        assertThrows(IllegalArgumentException.class, () ->
            service.updateDescription("T9999", "New description"));
    }

    @Test
    void testInvalidNameUpdate() {
        service.addTask(new Task(
            "T1001", "Inspect Conveyor", "Check belts"
        ));

        assertThrows(IllegalArgumentException.class, () ->
            service.updateName("T1001", null));

        assertThrows(IllegalArgumentException.class, () ->
            service.updateName(
                "T1001", "This task name is much too long"
            ));

        assertEquals("Inspect Conveyor",
            service.getTask("T1001").getName());
    }

    @Test
    void testInvalidDescriptionUpdate() {
        service.addTask(new Task(
            "T1001", "Inspect Conveyor", "Check belts"
        ));

        assertThrows(IllegalArgumentException.class, () ->
            service.updateDescription("T1001", null));

        assertThrows(IllegalArgumentException.class, () ->
            service.updateDescription(
                "T1001",
                "This description is intentionally longer than the fifty character limit"
            ));

        assertEquals("Check belts",
            service.getTask("T1001").getDescription());
    }

    @Test
    void testMultipleTasks() {
        service.addTask(new Task(
            "T1001", "Inspect Conveyor", "Check belts"
        ));

        service.addTask(new Task(
            "T1002", "Replace Motor", "Install new motor"
        ));

        assertEquals("Inspect Conveyor",
            service.getTask("T1001").getName());

        assertEquals("Replace Motor",
            service.getTask("T1002").getName());
    }

    @Test
    void testDeleteOneTaskKeepsOthers() {
        service.addTask(new Task(
            "T1001", "Inspect Conveyor", "Check belts"
        ));

        service.addTask(new Task(
            "T1002", "Replace Motor", "Install new motor"
        ));

        service.deleteTask("T1001");

        assertThrows(IllegalArgumentException.class, () ->
            service.getTask("T1001"));

        assertEquals("Replace Motor",
            service.getTask("T1002").getName());
    }
}