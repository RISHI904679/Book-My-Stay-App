import java.util.*;

/**
 * Use Case 11: Concurrent Booking Simulation (Thread Safety)
 * Demonstrates thread safety using synchronized methods
 *
 * @author Rishi
 * @version 11.0
 */

// Reservation
class Reservation {
    String guestName;
    String roomType;

    public Reservation(String guestName, String roomType) {
        this.guestName = guestName;
        this.roomType = roomType;
    }
}

// Shared Inventory (CRITICAL RESOURCE)
class RoomInventory {

    private Map<String, Integer> inventory = new HashMap<>();

    public RoomInventory() {
        inventory.put("Single Room", 2);
        inventory.put("Double Room", 1);
    }

    // synchronized → only one thread at a time
    public synchronized boolean bookRoom(String roomType, String guestName) {

        int available = inventory.getOrDefault(roomType, 0);

        if (available <= 0) {
            System.out.println("❌ No room available for " + guestName + " (" + roomType + ")");
            return false;
        }

        // simulate delay (race condition situation)
        try {
            Thread.sleep(100);
        } catch (InterruptedException e) {}

        // allocate
        inventory.put(roomType, available - 1);

        String roomId = roomType.substring(0, 2).toUpperCase() + (int)(Math.random() * 1000);

        System.out.println("✅ Booked: " + guestName + " | " + roomType + " | ID: " + roomId);

        return true;
    }

    public void displayInventory() {
        System.out.println("\nFinal Inventory:");
        for (String type : inventory.keySet()) {
            System.out.println(type + " -> " + inventory.get(type));
        }
    }
}

// Thread class (each guest = thread)
class BookingThread extends Thread {

    private RoomInventory inventory;
    private Reservation reservation;

    public BookingThread(RoomInventory inventory, Reservation reservation) {
        this.inventory = inventory;
        this.reservation = reservation;
    }

    public void run() {
        inventory.bookRoom(reservation.roomType, reservation.guestName);
    }
}

// Main class
public class UseCase11ConcurrentBookingSimulation {

    public static void main(String[] args) {

        System.out.println("===== Book My Stay App (v11.0) =====");

        RoomInventory inventory = new RoomInventory();

        // Multiple users (threads)
        Thread t1 = new BookingThread(inventory, new Reservation("Rishi", "Single Room"));
        Thread t2 = new BookingThread(inventory, new Reservation("Amit", "Single Room"));
        Thread t3 = new BookingThread(inventory, new Reservation("Priya", "Single Room")); // should fail
        Thread t4 = new BookingThread(inventory, new Reservation("John", "Double Room"));

        // Start threads (simultaneously)
        t1.start();
        t2.start();
        t3.start();
        t4.start();

        // Wait for all threads
        try {
            t1.join();
            t2.join();
            t3.join();
            t4.join();
        } catch (InterruptedException e) {}

        // Final state
        inventory.displayInventory();
    }
}