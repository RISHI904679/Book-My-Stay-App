import java.util.*;

/**
 * Use Case 6: Reservation Confirmation & Room Allocation
 * Demonstrates queue processing, unique room allocation using Set,
 * and inventory synchronization
 *
 * @author Rishi
 * @version 6.0
 */

// Reservation class
class Reservation {
    String guestName;
    String roomType;

    public Reservation(String guestName, String roomType) {
        this.guestName = guestName;
        this.roomType = roomType;
    }
}

// Booking Queue
class BookingRequestQueue {
    private Queue<Reservation> queue = new LinkedList<>();

    public void addRequest(Reservation r) {
        queue.add(r);
    }

    public Reservation getNextRequest() {
        return queue.poll(); // FIFO
    }

    public boolean isEmpty() {
        return queue.isEmpty();
    }
}

// Inventory Service
class RoomInventory {
    private HashMap<String, Integer> inventory = new HashMap<>();

    public RoomInventory() {
        inventory.put("Single Room", 2);
        inventory.put("Double Room", 1);
        inventory.put("Suite Room", 1);
    }

    public int getAvailability(String roomType) {
        return inventory.getOrDefault(roomType, 0);
    }

    public void reduceAvailability(String roomType) {
        inventory.put(roomType, inventory.get(roomType) - 1);
    }
}

// Booking Service (MAIN LOGIC)
class BookingService {

    // Track allocated room IDs
    private Set<String> allocatedRooms = new HashSet<>();

    // Map roomType -> allocated room IDs
    private HashMap<String, Set<String>> roomAllocations = new HashMap<>();

    // Process booking
    public void processBooking(Reservation r, RoomInventory inventory) {

        String roomType = r.roomType;

        // Check availability
        if (inventory.getAvailability(roomType) <= 0) {
            System.out.println("❌ No rooms available for " + roomType + " (Guest: " + r.guestName + ")");
            return;
        }

        // Generate unique room ID
        String roomId;
        do {
            roomId = roomType.substring(0, 2).toUpperCase() + (int)(Math.random() * 1000);
        } while (allocatedRooms.contains(roomId));

        // Add to set (ensures uniqueness)
        allocatedRooms.add(roomId);

        // Map room type to IDs
        roomAllocations.putIfAbsent(roomType, new HashSet<>());
        roomAllocations.get(roomType).add(roomId);

        // Reduce inventory
        inventory.reduceAvailability(roomType);

        // Confirm booking
        System.out.println("✅ Booking Confirmed!");
        System.out.println("Guest: " + r.guestName);
        System.out.println("Room Type: " + roomType);
        System.out.println("Room ID: " + roomId);
        System.out.println("-------------------------");
    }
}

// Main Class
public class UseCase6RoomAllocationService {

    public static void main(String[] args) {

        System.out.println("===== Book My Stay App (v6.0) =====");

        // Initialize components
        BookingRequestQueue queue = new BookingRequestQueue();
        RoomInventory inventory = new RoomInventory();
        BookingService service = new BookingService();

        // Add booking requests (FIFO)
        queue.addRequest(new Reservation("Rishi", "Single Room"));
        queue.addRequest(new Reservation("Amit", "Single Room"));
        queue.addRequest(new Reservation("Priya", "Single Room")); // should fail
        queue.addRequest(new Reservation("John", "Suite Room"));

        // Process queue
        while (!queue.isEmpty()) {
            Reservation r = queue.getNextRequest();
            service.processBooking(r, inventory);
        }
    }
}