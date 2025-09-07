
import java.time.LocalDate;
public class Event {
	private String eventId;
    private String name;
    private LocalDate date;
    private String venue;
    private SeatMap seatMap;
    
    public Event(String eventId, String name, LocalDate date, String venue, SeatMap seatMap) {
        this.eventId = eventId;
        this.name = name;
        this.date = date;
        this.venue = venue;
        this.seatMap = seatMap;
    }
    
    public String getEventId() {
        return eventId;
    }
    
    public String getName() {
        return name;
    }
    
    public LocalDate getDate() {
        return date;
    }
    
    public String getVenue() {
        return venue;
    }
    
    public SeatMap getSeatMap() {
        return seatMap;
    }
    
    public void setEventId(String eventId) {
        this.eventId = eventId;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public void setDate(LocalDate date) {
        this.date = date;
    }
    
    public void setVenue(String venue) {
        this.venue = venue;
    }
    
    public void setSeatMap(SeatMap seatMap) {
        this.seatMap = seatMap;
    }
    
    public int getAvailableSeats() {
        return seatMap.getAvailableSeats();
    }
    
    public double getOccupancyPercent() {
        return seatMap.getOccupancyPercent();
    }
    
    public double getTotalRevenue() {
        return seatMap.getTotalRevenue();
    }
    
    public void displayEventInfo() {
        System.out.println("Event: " + name + " | Date: " + date + " | Venue: " + venue);
        System.out.println("Available Seats: " + getAvailableSeats() + 
                          " | Occupancy: " + String.format("%.1f", getOccupancyPercent()) + "%");
    }
}
