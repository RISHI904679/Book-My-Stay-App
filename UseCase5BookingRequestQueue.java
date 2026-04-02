import java.util.LinkedList;
import java.util.Queue;

/**
 * Use Case 5: Booking Request Queue (FIFO)
 * Demonstrates fair request handling using Queue
 *
 * @author Rishi
 * @version 5.0
 */

// Reservation class (represents booking request)
class Reservation {
    String guestName;
    String roomType;

    public Reservation(String guestName, String roomType) {
        this.guestName = guestName;
        this.roomType = roomType;
    }

    public void display() {
        System.out.println("Guest: " + guestName + " | Room: " + roomType);
    }
}

// Booking Queue Manager
class BookingRequestQueue {

    private Queue<Reservation> queue;

    public BookingRequestQueue() {
        queue = new LinkedList<>();
    }

    // Add booking request (enqueue)
    public void addRequest(Reservation reservation) {
        queue.add(reservation);
        System.out.println("Request added:");
        reservation.display();
    }

    // Display all requests
    public void showQueue() {
        System.out.println("\n--- Booking Request Queue ---");

        if (queue.isEmpty()) {
            System.out.println("No requests in queue.");
            return;
        }

        for (Reservation r : queue) {
            r.display();
        }
    }
}

// Main Class
public class UseCase5BookingRequestQueue {

    public static void main(String[] args) {

        System.out.println("===== Book My Stay App (v5.0) =====");

        BookingRequestQueue bookingQueue = new BookingRequestQueue();

        // Add booking requests (FIFO order)
        bookingQueue.addRequest(new Reservation("Rishi", "Single Room"));
        bookingQueue.addRequest(new Reservation("Amit", "Double Room"));
        bookingQueue.addRequest(new Reservation("Priya", "Suite Room"));

        // Show queue
        bookingQueue.showQueue();
    }
}