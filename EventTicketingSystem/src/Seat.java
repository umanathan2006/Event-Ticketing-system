
public class Seat {
	    private String seatNo;
	    private String section;
	    private String type;
	    private double price;
	    private String status;
	    
	    public Seat(String seatNo, String section, String type, double price) {
	        this.seatNo = seatNo;
	        this.section = section;
	        this.type = type;
	        this.price = price;
	        this.status = "AVAILABLE";
	    }
	    
	    public String getSeatNo() {
	        return seatNo;
	    }
	    
	    public String getSection() {
	        return section;
	    }
	    
	    public String getType() {
	        return type;
	    }
	    
	    public double getPrice() {
	        return price;
	    }
	    
	    public String getStatus() {
	        return status;
	    }
	    
	    public void setSeatNo(String seatNo) {
	        this.seatNo = seatNo;
	    }
	    
	    public void setSection(String section) {
	        this.section = section;
	    }
	    
	    public void setType(String type) {
	        this.type = type;
	    }
	    
	    public void setPrice(double price) {
	        this.price = price;
	    }
	    
	    public void setStatus(String status) {
	        if (isValidStatus(status)) {
	            this.status = status;
	        }
	    }
	    
	    private boolean isValidStatus(String status) {
	        return status.equals("AVAILABLE") || status.equals("HOLD") || status.equals("BOOKED");
	    }
	    
	    public double calculatePrice() {
	        return price;
	    }
	    
	    public void displaySeatInfo() {
	        System.out.println(seatNo + " - " + section + " - " + type + " - $" + price + " - " + status);
	    }
	    
	    public boolean isAvailable() {
	        return status.equals("AVAILABLE");
	    }
	    
	    public void holdSeat() {
	        if (isAvailable()) {
	            status = "HOLD";
	        }
	    }
	    
	    public void bookSeat() {
	        if (status.equals("HOLD") || isAvailable()) {
	            status = "BOOKED";
	        }
	    }
	    
	    public void releaseSeat() {
	        if (status.equals("HOLD")) {
	            status = "AVAILABLE";
	        }
	    }
}
