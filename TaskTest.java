import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class TaskTest {

    @Test
    void testValidTask() {
        Task task = new Task(
            "T1001", "Inspect Conveyor",
            "Check belts and rollers for wear"
        );

        assertEquals("T1001", task.getTaskId());
        assertEquals("Inspect Conveyor", task.getName());
        assertEquals("Check belts and rollers for wear",
                     task.getDescription());
    }

    @Test
    void testNullTaskId() {
        assertThrows(IllegalArgumentException.class, () ->
            new Task(null, "Inspect Conveyor", "Check belts"));
    }

    @Test
    void testTaskIdTooLong() {
        assertThrows(IllegalArgumentException.class, () ->
            new Task("12345678901", "Inspect Conveyor", "Check belts"));
    }

    @Test
    void testNullName() {
        assertThrows(IllegalArgumentException.class, () ->
            new Task("T1001", null, "Check belts"));
    }

    @Test
    void testNameTooLong() {
        assertThrows(IllegalArgumentException.class, () ->
            new Task("T1001", "Inspect Conveyor System",
                     "Check belts"));
    }

    @Test
    void testNullDescription() {
        assertThrows(IllegalArgumentException.class, () ->
            new Task("T1001", "Inspect Conveyor", null));
    }

    @Test
    void testDescriptionTooLong() {
        assertThrows(IllegalArgumentException.class, () ->
            new Task("T1001", "Inspect Conveyor",
                     "This description is intentionally longer than the fifty character limit"));
    }

    @Test
    void testUpdateName() {
        Task task = new Task(
            "T1001", "Inspect Conveyor", "Check belts"
        );

        task.setName("Replace Belt");

        assertEquals("Replace Belt", task.getName());
        assertEquals("T1001", task.getTaskId());
    }

    @Test
    void testUpdateDescription() {
        Task task = new Task(
            "T1001", "Inspect Conveyor", "Check belts"
        );

        task.setDescription("Replace worn conveyor belt");

        assertEquals("Replace worn conveyor belt",
                     task.getDescription());
        assertEquals("T1001", task.getTaskId());
    }

    @Test
    void testInvalidNameUpdate() {
        Task task = new Task(
            "T1001", "Inspect Conveyor", "Check belts"
        );

        assertThrows(IllegalArgumentException.class, () ->
            task.setName(null));

        assertThrows(IllegalArgumentException.class, () ->
            task.setName("This task name is much too long"));

        assertEquals("Inspect Conveyor", task.getName());
    }

    @Test
    void testInvalidDescriptionUpdate() {
        Task task = new Task(
            "T1001", "Inspect Conveyor", "Check belts"
        );

        assertThrows(IllegalArgumentException.class, () ->
            task.setDescription(null));

        assertThrows(IllegalArgumentException.class, () ->
            task.setDescription(
                "This description is intentionally longer than the fifty character limit"
            ));

        assertEquals("Check belts", task.getDescription());
    }

    @Test
    void testMaximumFieldLengths() {
        Task task = new Task(
            "1234567890",
            "12345678901234567890",
            "12345678901234567890123456789012345678901234567890"
        );

        assertEquals(10, task.getTaskId().length());
        assertEquals(20, task.getName().length());
        assertEquals(50, task.getDescription().length());
    }
}