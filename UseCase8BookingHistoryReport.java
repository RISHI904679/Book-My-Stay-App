import java.util.*;

/**
 * Use Case 8: Booking History & Reporting
 * Demonstrates storing confirmed bookings and generating reports
 *
 * @author Rishi
 * @version 8.0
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

    public void display() {
        System.out.println("Guest: " + guestName +
                " | Room Type: " + roomType +
                " | Room ID: " + roomId);
    }
}

// Booking History (List → ordered storage)
class BookingHistory {

    private List<Reservation> history = new ArrayList<>();

    // Add booking
    public void addBooking(Reservation r) {
        history.add(r);
    }

    // Get all bookings
    public List<Reservation> getAllBookings() {
        return history;
    }
}

// Report Service
class BookingReportService {

    // Display all bookings
    public void showAllBookings(List<Reservation> history) {
        System.out.println("\n--- Booking History ---");

        if (history.isEmpty()) {
            System.out.println("No bookings found.");
            return;
        }

        for (Reservation r : history) {
            r.display();
        }
    }

    // Summary report
    public void generateSummary(List<Reservation> history) {
        System.out.println("\n--- Booking Summary ---");

        Map<String, Integer> countMap = new HashMap<>();

        for (Reservation r : history) {
            countMap.put(r.roomType,
                    countMap.getOrDefault(r.roomType, 0) + 1);
        }

        for (String type : countMap.keySet()) {
            System.out.println(type + " booked: " + countMap.get(type));
        }
    }
}

// Main class
public class UseCase8BookingHistoryReport {

    public static void main(String[] args) {

        System.out.println("===== Book My Stay App (v8.0) =====");

        BookingHistory history = new BookingHistory();
        BookingReportService report = new BookingReportService();

        // Simulated confirmed bookings (from UC6)
        history.addBooking(new Reservation("Rishi", "Single Room", "SR101"));
        history.addBooking(new Reservation("Amit", "Double Room", "DR201"));
        history.addBooking(new Reservation("Priya", "Suite Room", "SU301"));
        history.addBooking(new Reservation("John", "Single Room", "SR102"));

        // Show history
        report.showAllBookings(history.getAllBookings());

        // Generate summary
        report.generateSummary(history.getAllBookings());
    }
}