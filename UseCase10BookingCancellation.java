import java.util.*;

/**
 * Use Case 10: Booking Cancellation & Inventory Rollback
 * Demonstrates cancellation, rollback using Stack (LIFO),
 * and inventory restoration
 *
 * @author Rishi
 * @version 10.0
 */

// Reservation class
class Reservation {
    String guestName;
    String roomType;
    String roomId;

    public Reservation(String guestName, String roomType, String roomId) {
        this.guestName = guestName;
        this.roomType = roomType;
        this.roomId = roomId;
    }
}

// Inventory
class RoomInventory {
    private Map<String, Integer> inventory = new HashMap<>();

    public RoomInventory() {
        inventory.put("Single Room", 1);
        inventory.put("Double Room", 1);
        inventory.put("Suite Room", 1);
    }

    public int getAvailability(String roomType) {
        return inventory.getOrDefault(roomType, 0);
    }

    public void reduceAvailability(String roomType) {
        inventory.put(roomType, inventory.get(roomType) - 1);
    }

    public void increaseAvailability(String roomType) {
        inventory.put(roomType, inventory.get(roomType) + 1);
    }

    public void displayInventory() {
        System.out.println("\nInventory:");
        for (String type : inventory.keySet()) {
            System.out.println(type + " -> " + inventory.get(type));
        }
    }
}

// Booking Service (simulate allocation)
class BookingService {

    private Map<String, Reservation> confirmedBookings = new HashMap<>();

    public Reservation book(String guest, String roomType, RoomInventory inventory) {

        if (inventory.getAvailability(roomType) <= 0) {
            System.out.println("❌ No rooms available for " + roomType);
            return null;
        }

        String roomId = roomType.substring(0, 2).toUpperCase() + (int)(Math.random() * 1000);

        inventory.reduceAvailability(roomType);

        Reservation r = new Reservation(guest, roomType, roomId);
        confirmedBookings.put(roomId, r);

        System.out.println("✅ Booked: " + guest + " | " + roomType + " | ID: " + roomId);
        return r;
    }

    public Map<String, Reservation> getBookings() {
        return confirmedBookings;
    }
}

// Cancellation Service
class CancellationService {

    // Stack for rollback (LIFO)
    private Stack<String> rollbackStack = new Stack<>();

    public void cancel(String roomId,
                       Map<String, Reservation> bookings,
                       RoomInventory inventory) {

        // Validate existence
        if (!bookings.containsKey(roomId)) {
            System.out.println("❌ Invalid cancellation. Booking not found for ID: " + roomId);
            return;
        }

        Reservation r = bookings.get(roomId);

        // Push to stack (for rollback tracking)
        rollbackStack.push(roomId);

        // Restore inventory
        inventory.increaseAvailability(r.roomType);

        // Remove booking
        bookings.remove(roomId);

        System.out.println("🔄 Booking Cancelled: " + roomId + " (" + r.roomType + ")");
    }

    public void showRollbackStack() {
        System.out.println("\nRollback Stack (recent cancellations): " + rollbackStack);
    }
}

// Main class
public class UseCase10BookingCancellation {

    public static void main(String[] args) {

        System.out.println("===== Book My Stay App (v10.0) =====");

        RoomInventory inventory = new RoomInventory();
        BookingService bookingService = new BookingService();
        CancellationService cancelService = new CancellationService();

        // Book rooms
        Reservation r1 = bookingService.book("Rishi", "Single Room", inventory);
        Reservation r2 = bookingService.book("Amit", "Double Room", inventory);

        inventory.displayInventory();

        // Cancel booking
        if (r1 != null) {
            cancelService.cancel(r1.roomId, bookingService.getBookings(), inventory);
        }

        // Invalid cancellation
        cancelService.cancel("INVALID123", bookingService.getBookings(), inventory);

        inventory.displayInventory();

        cancelService.showRollbackStack();
    }
}