import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class ContactServiceTest {

    private ContactService service;

    @BeforeEach
    void setUp() {
        service = new ContactService();
    }

    @Test
    void testAddContact() {
        Contact contact = new Contact(
            "12345", "John", "Smith",
            "5551234567", "123 Main Street"
        );

        service.addContact(contact);

        assertEquals("John",
            service.getContact("12345").getFirstName());
    }

    @Test
    void testDuplicateContactId() {
        Contact contact1 = new Contact(
            "12345", "John", "Smith",
            "5551234567", "123 Main Street"
        );

        Contact contact2 = new Contact(
            "12345", "Jane", "Doe",
            "5559876543", "456 Oak Street"
        );

        service.addContact(contact1);

        assertThrows(IllegalArgumentException.class, () ->
            service.addContact(contact2));
    }

    @Test
    void testDeleteContact() {
        Contact contact = new Contact(
            "12345", "John", "Smith",
            "5551234567", "123 Main Street"
        );

        service.addContact(contact);
        service.deleteContact("12345");

        assertThrows(IllegalArgumentException.class, () ->
            service.getContact("12345"));
    }

    @Test
    void testDeleteNonexistentContact() {
        assertThrows(IllegalArgumentException.class, () ->
            service.deleteContact("99999"));
    }

    @Test
    void testUpdateFirstName() {
        service.addContact(new Contact(
            "12345", "John", "Smith",
            "5551234567", "123 Main Street"
        ));

        service.updateFirstName("12345", "Jane");

        assertEquals("Jane",
            service.getContact("12345").getFirstName());
    }

    @Test
    void testUpdateLastName() {
        service.addContact(new Contact(
            "12345", "John", "Smith",
            "5551234567", "123 Main Street"
        ));

        service.updateLastName("12345", "Doe");

        assertEquals("Doe",
            service.getContact("12345").getLastName());
    }

    @Test
    void testUpdatePhone() {
        service.addContact(new Contact(
            "12345", "John", "Smith",
            "5551234567", "123 Main Street"
        ));

        service.updatePhone("12345", "5559876543");

        assertEquals("5559876543",
            service.getContact("12345").getPhone());
    }

    @Test
    void testUpdateAddress() {
        service.addContact(new Contact(
            "12345", "John", "Smith",
            "5551234567", "123 Main Street"
        ));

        service.updateAddress("12345", "456 Oak Street");

        assertEquals("456 Oak Street",
            service.getContact("12345").getAddress());
    }

    @Test
    void testUpdateNonexistentContact() {
        assertThrows(IllegalArgumentException.class, () ->
            service.updateFirstName("99999", "Jane"));
    }

    @Test
    void testInvalidUpdate() {
        service.addContact(new Contact(
            "12345", "John", "Smith",
            "5551234567", "123 Main Street"
        ));

        assertThrows(IllegalArgumentException.class, () ->
            service.updatePhone("12345", "123"));

        // Invalid update must not change the existing phone
        assertEquals("5551234567",
            service.getContact("12345").getPhone());
    }
}