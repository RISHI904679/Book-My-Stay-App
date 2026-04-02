import java.io.*;
import java.util.*;

/**
 * Use Case 12: Data Persistence & System Recovery
 * Demonstrates saving and loading system state using serialization
 *
 * @author Rishi
 * @version 12.0
 */

// Reservation (must implement Serializable)
class Reservation implements Serializable {
    String guestName;
    String roomType;
    String roomId;

    public Reservation(String guestName, String roomType, String roomId) {
        this.guestName = guestName;
        this.roomType = roomType;
        this.roomId = roomId;
    }

    public void display() {
        System.out.println(guestName + " | " + roomType + " | " + roomId);
    }
}

// Inventory (Serializable)
class RoomInventory implements Serializable {
    Map<String, Integer> inventory = new HashMap<>();

    public RoomInventory() {
        inventory.put("Single Room", 2);
        inventory.put("Double Room", 1);
    }

    public void display() {
        System.out.println("\nInventory:");
        for (String type : inventory.keySet()) {
            System.out.println(type + " -> " + inventory.get(type));
        }
    }
}

// Wrapper class to store whole system state
class SystemState implements Serializable {
    List<Reservation> bookings;
    RoomInventory inventory;

    public SystemState(List<Reservation> bookings, RoomInventory inventory) {
        this.bookings = bookings;
        this.inventory = inventory;
    }
}

// Persistence Service
class PersistenceService {

    private static final String FILE_NAME = "system_state.ser";

    // SAVE DATA
    public static void save(SystemState state) {
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {
            out.writeObject(state);
            System.out.println("✅ System state saved successfully.");
        } catch (IOException e) {
            System.out.println("❌ Error saving data: " + e.getMessage());
        }
    }

    // LOAD DATA
    public static SystemState load() {
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(FILE_NAME))) {
            System.out.println("✅ System state loaded successfully.");
            return (SystemState) in.readObject();
        } catch (FileNotFoundException e) {
            System.out.println("⚠ No saved data found. Starting fresh.");
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("❌ Error loading data: " + e.getMessage());
        }
        return null;
    }
}

// Main class
public class UseCase12DataPersistenceRecovery {

    public static void main(String[] args) {

        System.out.println("===== Book My Stay App (v12.0) =====");

        // Try loading previous state
        SystemState state = PersistenceService.load();

        List<Reservation> bookings;
        RoomInventory inventory;

        if (state == null) {
            // Fresh start
            bookings = new ArrayList<>();
            inventory = new RoomInventory();

            System.out.println("🚀 Starting new system...");
        } else {
            // Restore previous state
            bookings = state.bookings;
            inventory = state.inventory;

            System.out.println("🔄 System restored from file.");
        }

        // Simulate booking
        Reservation r1 = new Reservation("Rishi", "Single Room", "SR101");
        bookings.add(r1);

        // Display data
        System.out.println("\n--- Bookings ---");
        for (Reservation r : bookings) {
            r.display();
        }

        inventory.display();

        // Save state before exit
        PersistenceService.save(new SystemState(bookings, inventory));
    }
}