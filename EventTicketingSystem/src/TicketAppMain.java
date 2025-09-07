import java.time.LocalDate;
import java.util.List;
public class TicketAppMain {
    public static void main(String[] args) {
        TicketingService service = new TicketingService();
        
        SeatMap concertMap = new SeatMap();
        concertMap.addSeat(new VIPSeat("A1", "Front", 100, 50));
        concertMap.addSeat(new VIPSeat("A2", "Front", 100, 50));
        concertMap.addSeat(new RegularSeat("B1", "Middle", 80, 10));
        concertMap.addSeat(new RegularSeat("B2", "Middle", 80, 10));
        concertMap.addSeat(new RegularSeat("C1", "Back", 60, 5));
        concertMap.addSeat(new RegularSeat("C2", "Back", 60, 5));
        
        Event concert = new Event("E1", "Summer Concert", LocalDate.of(2024, 7, 15), "City Hall", concertMap);
        service.addEvent(concert);
        
        System.out.println("Available seats: " + concert.getAvailableSeats());
        concert.getSeatMap().displaySeatMap();
        
        Booking booking1 = service.holdSeats("E1", 2, "John Doe");
        if (booking1 != null) {
            service.confirmBooking(booking1.getBookingId());
            booking1.printReceipt();
        }
        
        Booking booking2 = service.holdSeats("E1", "Middle", "Regular", 1, "Jane Smith");
        if (booking2 != null) {
            service.confirmBooking(booking2.getBookingId());
            booking2.printReceipt();
        }
        
        System.out.println("After bookings - Available seats: " + concert.getAvailableSeats());
        
        service.cancelBooking(booking2.getBookingId());
        double refund = service.processRefund(booking2.getBookingId());
        System.out.println("Refund processed: $" + refund);
        
        System.out.println("After cancellation - Available seats: " + concert.getAvailableSeats());
        
        service.displaySalesSummary();
        
        List<Event> searchResults = service.searchEvents("concert");
        System.out.println("Search results for 'concert':");
        for (Event event : searchResults) {
            event.displayEventInfo();
        }
    }
}