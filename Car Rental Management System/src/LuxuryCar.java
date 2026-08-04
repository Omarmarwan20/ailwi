public class LuxuryCar extends Car {
    private double insuranceFee;
    public static final int MIN_RENTAL_DAYS = 3;

    public LuxuryCar(int id, String brand, String model, int year, double pricePerDay, double insuranceFee) {
        super(id, brand, model, year, pricePerDay);
        this.insuranceFee = insuranceFee;
    }

    public double getInsuranceFee() { return this.insuranceFee; }
    public void setInsuranceFee(double insuranceFee) { this.insuranceFee = insuranceFee; }


    @Override
    public double calculateRentalCost(int days) {
        double subtotal = (days * getPricePerDay()) + this.insuranceFee;
        return subtotal * (1 + TAX_RATE);
    }

    @Override
    public String toString() {
        return super.toString() + " [Luxury - Insurance: $" + insuranceFee + ", Min Days: " + MIN_RENTAL_DAYS + "]";
    }
}