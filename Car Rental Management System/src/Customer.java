public class Customer {
    private int id;
    private String name;
    private String phone;
    private int rentedCarId;
    private int rentedDays;
    private double totalPaid;

    public static int customerCount = 0;

    public Customer(int id, String name, String phone) {
        this.id = id;
        this.name = name;
        this.phone = phone;
        this.rentedCarId = -1;
        this.rentedDays = 0;
        this.totalPaid = 0.0;
        customerCount++;
    }

    public int getId() { return this.id; }
    public String getName() { return this.name; }
    public String getPhone() { return this.phone; }
    public int getRentedCarId() { return this.rentedCarId; }
    public int getRentedDays() { return this.rentedDays; }
    public double getTotalPaid() { return this.totalPaid; }

    public void setRentedCarId(int rentedCarId) { this.rentedCarId = rentedCarId; }
    public void setRentedDays(int rentedDays) { this.rentedDays = rentedDays; }

    public void addPayment(double amount) {
        this.totalPaid += amount;
    }

    @Override
    public String toString() {
        String carInfo = (rentedCarId == -1) ? "None" : "Car ID: " + rentedCarId + " (" + rentedDays + " days)";
        return "Customer ID: " + id + " | Name: " + name + " | Phone: " + phone + " | Rented Car: " + carInfo + " | Total Spent: $" + String.format("%.2f", totalPaid);
    }
}