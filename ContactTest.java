import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class ContactTest {

    @Test
    void testValidContact() {
        Contact contact = new Contact(
            "12345", "John", "Smith",
            "5551234567", "123 Main Street"
        );

        assertEquals("12345", contact.getContactId());
        assertEquals("John", contact.getFirstName());
        assertEquals("Smith", contact.getLastName());
        assertEquals("5551234567", contact.getPhone());
        assertEquals("123 Main Street", contact.getAddress());
    }

    @Test
    void testInvalidContactId() {
        assertThrows(IllegalArgumentException.class, () ->
            new Contact(null, "John", "Smith",
                "5551234567", "123 Main Street"));

        assertThrows(IllegalArgumentException.class, () ->
            new Contact("12345678901", "John", "Smith",
                "5551234567", "123 Main Street"));
    }

    @Test
    void testInvalidFirstName() {
        assertThrows(IllegalArgumentException.class, () ->
            new Contact("12345", null, "Smith",
                "5551234567", "123 Main Street"));

        assertThrows(IllegalArgumentException.class, () ->
            new Contact("12345", "Christopher", "Smith",
                "5551234567", "123 Main Street"));
    }

    @Test
    void testInvalidLastName() {
        assertThrows(IllegalArgumentException.class, () ->
            new Contact("12345", "John", null,
                "5551234567", "123 Main Street"));

        assertThrows(IllegalArgumentException.class, () ->
            new Contact("12345", "John", "Longlastname",
                "5551234567", "123 Main Street"));
    }

    @Test
    void testInvalidPhone() {
        assertThrows(IllegalArgumentException.class, () ->
            new Contact("12345", "John", "Smith",
                null, "123 Main Street"));

        assertThrows(IllegalArgumentException.class, () ->
            new Contact("12345", "John", "Smith",
                "555123456", "123 Main Street"));

        assertThrows(IllegalArgumentException.class, () ->
            new Contact("12345", "John", "Smith",
                "55512345678", "123 Main Street"));

        assertThrows(IllegalArgumentException.class, () ->
            new Contact("12345", "John", "Smith",
                "555ABC4567", "123 Main Street"));
    }

    @Test
    void testInvalidAddress() {
        assertThrows(IllegalArgumentException.class, () ->
            new Contact("12345", "John", "Smith",
                "5551234567", null));

        assertThrows(IllegalArgumentException.class, () ->
            new Contact("12345", "John", "Smith",
                "5551234567",
                "123 Main Street Apartment Number 12345"));
    }

    @Test
    void testUpdateContactFields() {
        Contact contact = new Contact(
            "12345", "John", "Smith",
            "5551234567", "123 Main Street"
        );

        contact.setFirstName("Jane");
        contact.setLastName("Doe");
        contact.setPhone("5559876543");
        contact.setAddress("456 Oak Street");

        assertEquals("Jane", contact.getFirstName());
        assertEquals("Doe", contact.getLastName());
        assertEquals("5559876543", contact.getPhone());
        assertEquals("456 Oak Street", contact.getAddress());

        // Contact ID must remain unchanged
        assertEquals("12345", contact.getContactId());
    }
}