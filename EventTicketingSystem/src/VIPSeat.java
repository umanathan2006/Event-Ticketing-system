public class VIPSeat extends Seat{
private double vipSurcharge;
    
    public VIPSeat(String seatNo, String section, double basePrice, double vipSurcharge) {
        super(seatNo, section, "VIP", basePrice);
        this.vipSurcharge = vipSurcharge;
    }
    
    @Override
    public double calculatePrice() {
        return super.calculatePrice() + vipSurcharge;
    }
    
    @Override
    public void displaySeatInfo() {
        System.out.println(getSeatNo() + " - " + getSection() + " - VIP - $" + 
                          calculatePrice() + " - " + getStatus() + " (Includes $" + vipSurcharge + " surcharge)");
    }
}
