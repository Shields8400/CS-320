import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.Date;

public class AppointmentServiceTest {

    private AppointmentService service;

    // Create a fresh service before each test
    @BeforeEach
    void setUp() {
        service = new AppointmentService();
    }

    // Create a valid appointment for testing
    private Appointment createAppointment(String id) {
        Date futureDate = new Date(
            System.currentTimeMillis() + 86400000L
        );

        return new Appointment(
            id, futureDate, "Equipment inspection"
        );
    }

    @Test
    void testAddAppointment() {
        Appointment appointment = createAppointment("A1001");

        service.addAppointment(appointment);

        assertEquals("A1001",
            service.getAppointment("A1001").getAppointmentId());
    }

    @Test
    void testDuplicateAppointmentId() {
        service.addAppointment(createAppointment("A1001"));

        assertThrows(IllegalArgumentException.class, () ->
            service.addAppointment(createAppointment("A1001")));
    }

    @Test
    void testAddNullAppointment() {
        assertThrows(IllegalArgumentException.class, () ->
            service.addAppointment(null));
    }

    @Test
    void testDeleteAppointment() {
        service.addAppointment(createAppointment("A1001"));

        service.deleteAppointment("A1001");

        assertThrows(IllegalArgumentException.class, () ->
            service.getAppointment("A1001"));
    }

    @Test
    void testDeleteNonexistentAppointment() {
        assertThrows(IllegalArgumentException.class, () ->
            service.deleteAppointment("A9999"));
    }

    @Test
    void testRetrieveAppointment() {
        Appointment appointment = createAppointment("A1001");

        service.addAppointment(appointment);

        assertSame(appointment,
            service.getAppointment("A1001"));
    }

    @Test
    void testRetrieveNonexistentAppointment() {
        assertThrows(IllegalArgumentException.class, () ->
            service.getAppointment("A9999"));
    }

    @Test
    void testMultipleAppointments() {
        service.addAppointment(createAppointment("A1001"));
        service.addAppointment(createAppointment("A1002"));

        assertEquals("A1001",
            service.getAppointment("A1001").getAppointmentId());

        assertEquals("A1002",
            service.getAppointment("A1002").getAppointmentId());
    }

    @Test
    void testDeleteOneAppointmentKeepsOthers() {
        service.addAppointment(createAppointment("A1001"));
        service.addAppointment(createAppointment("A1002"));

        service.deleteAppointment("A1001");

        assertThrows(IllegalArgumentException.class, () ->
            service.getAppointment("A1001"));

        assertEquals("A1002",
            service.getAppointment("A1002").getAppointmentId());
    }

    @Test
    void testReuseIdAfterDeletion() {
        service.addAppointment(createAppointment("A1001"));
        service.deleteAppointment("A1001");

        service.addAppointment(createAppointment("A1001"));

        assertEquals("A1001",
            service.getAppointment("A1001").getAppointmentId());
    }
}