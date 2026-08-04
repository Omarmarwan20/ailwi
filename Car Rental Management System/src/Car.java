public class Car {
    private int id;
    private String brand;
    private String model;
    private int year;
    private double pricePerDay;
    private boolean available;

    public static int carCount = 0;
    public static final double TAX_RATE = 0.14;


    public Car(int id, String brand, String model, int year, double pricePerDay) {
        this.id = id;
        this.brand = brand;
        this.model = model;
        this.year = year;
        this.pricePerDay = pricePerDay;
        this.available = true;
        carCount++;
    }

    // Getters
    public int getId() { return this.id; }
    public String getBrand() { return this.brand; }
    public String getModel() { return this.model; }
    public int getYear() { return this.year; }
    public double getPricePerDay() { return this.pricePerDay; }
    public boolean isAvailable() { return this.available; }


    public void setPricePerDay(double pricePerDay) { this.pricePerDay = pricePerDay; }
    public void setAvailable(boolean available) { this.available = available; }


    public double calculateRentalCost(int days) {
        double subtotal = days * this.pricePerDay;
        return subtotal * (1 + TAX_RATE);
    }

    @Override
    public String toString() {
        return "ID: " + id + " | " + brand + " " + model + " (" + year + ") | $" + pricePerDay + "/day | Status: " + (available ? "Available" : "Rented");
    }
}