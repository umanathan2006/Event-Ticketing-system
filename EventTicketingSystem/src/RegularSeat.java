
public class RegularSeat extends Seat {
	 private double discount;
	    
	    public RegularSeat(String seatNo, String section, double basePrice, double discount) {
	        super(seatNo, section, "Regular", basePrice);
	        this.discount = discount;
	    }
	    
	    @Override
	    public double calculatePrice() {
	        double basePrice = super.calculatePrice();
	        return Math.max(0, basePrice - discount);
	    }
	    
	    @Override
	    public void displaySeatInfo() {
	        System.out.println(getSeatNo() + " - " + getSection() + " - Regular - $" + 
	                          calculatePrice() + " - " + getStatus() + " (Includes $" + discount + " discount)");
	    }
}
