import java.util.ArrayList;
import java.util.List;
public class SeatMap {
    private List<Seat> seats;
    
    public SeatMap() {
        this.seats = new ArrayList<>();
    }
    
    public void addSeat(Seat seat) {
        seats.add(seat);
    }
    
    public List<Seat> getSeats() {
        return seats;
    }
    
    public int getAvailableSeats() {
        int count = 0;
        for (Seat seat : seats) {
            if (seat.isAvailable()) {
                count++;
            }
        }
        return count;
    }
    
    public double getOccupancyPercent() {
        int total = seats.size();
        int booked = total - getAvailableSeats();
        return (double) booked / total * 100;
    }
    
    public double getTotalRevenue() {
        double total = 0;
        for (Seat seat : seats) {
            if (seat.getStatus().equals("BOOKED")) {
                total += seat.calculatePrice();
            }
        }
        return total;
    }
    
    public List<Seat> findAvailableSeats(int count) {
        List<Seat> available = new ArrayList<>();
        for (Seat seat : seats) {
            if (seat.isAvailable() && available.size() < count) {
                available.add(seat);
            }
        }
        return available.size() == count ? available : new ArrayList<>();
    }
    
    public List<Seat> findAvailableSeats(String section, String type, int count) {
        List<Seat> available = new ArrayList<>();
        for (Seat seat : seats) {
            if (seat.isAvailable() && seat.getSection().equals(section) && 
                seat.getType().equals(type) && available.size() < count) {
                available.add(seat);
            }
        }
        return available.size() == count ? available : new ArrayList<>();
    }
    
    public void displaySeatMap() {
        for (Seat seat : seats) {
            seat.displaySeatInfo();
        }
    }
}