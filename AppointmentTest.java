import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import java.util.Date;

public class AppointmentTest {

    // Create a date safely in the future
    private Date futureDate() {
        return new Date(System.currentTimeMillis() + 86400000L);
    }

    @Test
    void testValidAppointment() {
        Date date = futureDate();
        Appointment appointment = new Appointment(
            "A1001", date, "Equipment inspection"
        );

        assertEquals("A1001", appointment.getAppointmentId());
        assertEquals(date, appointment.getAppointmentDate());
        assertEquals("Equipment inspection",
                     appointment.getDescription());
    }

    @Test
    void testNullAppointmentId() {
        assertThrows(IllegalArgumentException.class, () ->
            new Appointment(null, futureDate(), "Inspection"));
    }

    @Test
    void testAppointmentIdTooLong() {
        assertThrows(IllegalArgumentException.class, () ->
            new Appointment("12345678901", futureDate(), "Inspection"));
    }

    @Test
    void testNullAppointmentDate() {
        assertThrows(IllegalArgumentException.class, () ->
            new Appointment("A1001", null, "Inspection"));
    }

    @Test
    void testPastAppointmentDate() {
        Date pastDate = new Date(
            System.currentTimeMillis() - 86400000L
        );

        assertThrows(IllegalArgumentException.class, () ->
            new Appointment("A1001", pastDate, "Inspection"));
    }

    @Test
    void testNullDescription() {
        assertThrows(IllegalArgumentException.class, () ->
            new Appointment("A1001", futureDate(), null));
    }

    @Test
    void testDescriptionTooLong() {
        assertThrows(IllegalArgumentException.class, () ->
            new Appointment(
                "A1001",
                futureDate(),
                "This description is intentionally longer than the fifty character limit"
            ));
    }

    @Test
    void testMaximumFieldLengths() {
        Appointment appointment = new Appointment(
            "1234567890",
            futureDate(),
            "12345678901234567890123456789012345678901234567890"
        );

        assertEquals(10, appointment.getAppointmentId().length());
        assertEquals(50, appointment.getDescription().length());
    }

    @Test
    void testDateDefensiveCopy() {
        Date originalDate = futureDate();

        Appointment appointment = new Appointment(
            "A1001", originalDate, "Inspection"
        );

        Date storedDate = appointment.getAppointmentDate();

        // Changing the original date should not affect the appointment
        originalDate.setTime(0L);

        assertNotEquals(originalDate, appointment.getAppointmentDate());

        // Changing a retrieved date should not affect the appointment
        storedDate.setTime(0L);

        assertTrue(appointment.getAppointmentDate().after(new Date()));
    }

    @Test
    void testAppointmentIdRemainsUnchanged() {
        Appointment appointment = new Appointment(
            "A1001", futureDate(), "Inspection"
        );

        assertEquals("A1001", appointment.getAppointmentId());
    }
}