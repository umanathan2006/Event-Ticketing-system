import java.util.ArrayList;
import java.util.List;

public class TicketingService {
    private List<Event> events;
    private List<Booking> bookings;
    
    public TicketingService() {
        this.events = new ArrayList<>();
        this.bookings = new ArrayList<>();
    }
    
    public void addEvent(Event event) {
        events.add(event);
    }
    
    public List<Event> searchEvents(String keyword) {
        List<Event> results = new ArrayList<>();
        for (Event event : events) {
            if (event.getName().toLowerCase().contains(keyword.toLowerCase()) ||
                event.getVenue().toLowerCase().contains(keyword.toLowerCase())) {
                results.add(event);
            }
        }
        return results;
    }
    
    public Booking holdSeats(String eventId, int seatCount, String buyer) {
        Event event = findEventById(eventId);
        if (event == null) return null;
        
        List<Seat> availableSeats = event.getSeatMap().findAvailableSeats(seatCount);
        if (availableSeats.isEmpty()) return null;
        
        for (Seat seat : availableSeats) {
            seat.holdSeat();
        }
        
        Booking booking = new Booking(eventId, availableSeats, buyer);
        bookings.add(booking);
        return booking;
    }
    
    public Booking holdSeats(String eventId, String section, String type, int seatCount, String buyer) {
        Event event = findEventById(eventId);
        if (event == null) return null;
        
        List<Seat> availableSeats = event.getSeatMap().findAvailableSeats(section, type, seatCount);
        if (availableSeats.isEmpty()) return null;
        
        for (Seat seat : availableSeats) {
            seat.holdSeat();
        }
        
        Booking booking = new Booking(eventId, availableSeats, buyer);
        bookings.add(booking);
        return booking;
    }
    
    public boolean confirmBooking(String bookingId) {
        Booking booking = findBookingById(bookingId);
        if (booking == null || !booking.isConfirmed()) return false;
        
        for (Seat seat : booking.getSeats()) {
            seat.bookSeat();
        }
        return true;
    }
    
    public boolean cancelBooking(String bookingId) {
        Booking booking = findBookingById(bookingId);
        if (booking == null || booking.isCancelled()) return false;
        
        booking.cancelBooking();
        return true;
    }
    
    public double processRefund(String bookingId) {
        Booking booking = findBookingById(bookingId);
        if (booking == null || !booking.isCancelled()) return 0;
        
        return booking.getAmount();
    }
    
    private Event findEventById(String eventId) {
        for (Event event : events) {
            if (event.getEventId().equals(eventId)) {
                return event;
            }
        }
        return null;
    }
    
    private Booking findBookingById(String bookingId) {
        for (Booking booking : bookings) {
            if (booking.getBookingId().equals(bookingId)) {
                return booking;
            }
        }
        return null;
    }
    
    public void displaySalesSummary() {
        System.out.println("=== Sales Summary ===");
        for (Event event : events) {
            System.out.println("Event: " + event.getName() + 
                              " | Revenue: $" + event.getTotalRevenue() +
                              " | Occupancy: " + String.format("%.1f", event.getOccupancyPercent()) + "%");
        }
        System.out.println("====================");
    }
    
    public List<Booking> getBookings() {
        return bookings;
    }
}