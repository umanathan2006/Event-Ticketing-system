import java.util.ArrayList;
import java.util.List;

public class Booking {
    private static int nextId = 1;
    
    private String bookingId;
    private String eventId;
    private List<Seat> seats;
    private String buyer;
    private double amount;
    private String state;
    
    public Booking(String eventId, List<Seat> seats, String buyer) {
        this.bookingId = "B" + nextId++;
        this.eventId = eventId;
        this.seats = new ArrayList<>(seats);
        this.buyer = buyer;
        this.amount = calculateTotal();
        this.state = "CONFIRMED";
    }
    
    public String getBookingId() {
        return bookingId;
    }
    
    public String getEventId() {
        return eventId;
    }
    
    public List<Seat> getSeats() {
        return seats;
    }
    
    public String getBuyer() {
        return buyer;
    }
    
    public double getAmount() {
        return amount;
    }
    
    public String getState() {
        return state;
    }
    
    public void setState(String state) {
        this.state = state;
    }
    
    private double calculateTotal() {
        double total = 0;
        for (Seat seat : seats) {
            total += seat.calculatePrice();
        }
        return total;
    }
    
    public void cancelBooking() {
        this.state = "CANCELLED";
        for (Seat seat : seats) {
            seat.releaseSeat();
        }
    }
    
    public void printReceipt() {
        System.out.println("=== Booking Receipt ===");
        System.out.println("Booking ID: " + bookingId);
        System.out.println("Event ID: " + eventId);
        System.out.println("Buyer: " + buyer);
        System.out.println("Status: " + state);
        System.out.println("Seats Booked:");
        for (Seat seat : seats) {
            seat.displaySeatInfo();
        }
        System.out.println("Total Amount: $" + amount);
        System.out.println("======================");
    }
    
    public int getSeatCount() {
        return seats.size();
    }
    
    public boolean isConfirmed() {
        return state.equals("CONFIRMED");
    }
    
    public boolean isCancelled() {
        return state.equals("CANCELLED");
    }
}