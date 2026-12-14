import java.util.HashMap;
import java.util.Map;

public class AppointmentService {

    // Store appointments in memory using unique IDs
    private final Map<String, Appointment> appointments = new HashMap<>();

    // Add a new appointment
    public void addAppointment(Appointment appointment) {
        if (appointment == null) {
            throw new IllegalArgumentException("Appointment cannot be null");
        }

        if (appointments.containsKey(appointment.getAppointmentId())) {
            throw new IllegalArgumentException("Appointment ID already exists");
        }

        appointments.put(appointment.getAppointmentId(), appointment);
    }

    // Delete an appointment using its ID
    public void deleteAppointment(String appointmentId) {
        if (appointments.remove(appointmentId) == null) {
            throw new IllegalArgumentException("Appointment ID not found");
        }
    }

    // Retrieve an appointment using its ID
    public Appointment getAppointment(String appointmentId) {
        Appointment appointment = appointments.get(appointmentId);

        if (appointment == null) {
            throw new IllegalArgumentException("Appointment ID not found");
        }

        return appointment;
    }
}