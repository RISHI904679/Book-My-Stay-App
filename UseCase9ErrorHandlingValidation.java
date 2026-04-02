import java.util.*;

/**
 * Use Case 9: Error Handling & Validation
 * Demonstrates validation, custom exceptions, and safe system behavior
 *
 * @author Rishi
 * @version 9.0
 */

// Custom Exception
class InvalidBookingException extends Exception {
    public InvalidBookingException(String message) {
        super(message);
    }
}

// Reservation class
class Reservation {
    String guestName;
    String roomType;

    public Reservation(String guestName, String roomType) {
        this.guestName = guestName;
        this.roomType = roomType;
    }
}

// Inventory
class RoomInventory {
    private Map<String, Integer> inventory = new HashMap<>();

    public RoomInventory() {
        inventory.put("Single Room", 2);
        inventory.put("Double Room", 1);
        inventory.put("Suite Room", 0);
    }

    public int getAvailability(String roomType) {
        return inventory.getOrDefault(roomType, -1);
    }

    public void reduceAvailability(String roomType) {
        inventory.put(roomType, inventory.get(roomType) - 1);
    }
}

// Validator class
class BookingValidator {

    public static void validate(Reservation r, RoomInventory inventory) throws InvalidBookingException {

        // Check valid room type
        if (inventory.getAvailability(r.roomType) == -1) {
            throw new InvalidBookingException("Invalid room type: " + r.roomType);
        }

        // Check availability
        if (inventory.getAvailability(r.roomType) <= 0) {
            throw new InvalidBookingException("No rooms available for: " + r.roomType);
        }
    }
}

// Booking Service
class BookingService {

    public void processBooking(Reservation r, RoomInventory inventory) {
        try {
            // Validate first (FAIL FAST)
            BookingValidator.validate(r, inventory);

            // If valid → allocate
            String roomId = r.roomType.substring(0, 2).toUpperCase() + (int)(Math.random() * 1000);

            inventory.reduceAvailability(r.roomType);

            System.out.println("✅ Booking Confirmed!");
            System.out.println("Guest: " + r.guestName);
            System.out.println("Room Type: " + r.roomType);
            System.out.println("Room ID: " + roomId);
            System.out.println("------------------------");

        } catch (InvalidBookingException e) {
            // Graceful error handling
            System.out.println("❌ Booking Failed: " + e.getMessage());
            System.out.println("------------------------");
        }
    }
}

// Main class
public class UseCase9ErrorHandlingValidation {

    public static void main(String[] args) {

        System.out.println("===== Book My Stay App (v9.0) =====");

        RoomInventory inventory = new RoomInventory();
        BookingService service = new BookingService();

        // Valid booking
        service.processBooking(new Reservation("Rishi", "Single Room"), inventory);

        // Invalid room type
        service.processBooking(new Reservation("Amit", "Luxury Room"), inventory);

        // No availability
        service.processBooking(new Reservation("Priya", "Suite Room"), inventory);

        // Valid again
        service.processBooking(new Reservation("John", "Double Room"), inventory);
    }
}

