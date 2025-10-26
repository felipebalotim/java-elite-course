package streams;

public class Vehicle {
    private String brand;
    private String model;
    private String color;
    private double price;
    private int year;
    private int kilometer;
    private int maxVelocity;

    public Vehicle(String brand, String model, String color, double price, int year, int kilometer, int maxVelocity) {
        this.brand = brand;
        this.model = model;
        this.color = color;
        this.price = price;
        this.year = year;
        this.kilometer = kilometer;
        this.maxVelocity = maxVelocity;
    }

    public String getBrand() { return brand; }

    public void setBrand(String brand) { this.brand = brand; }

    public String getModel() { return model; }

    public void setModel(String model) { this.model = model; }

    public String getColor() { return color; }

    public void setColor(String color) { this.color = color; }

    public double getPrice() { return price; }

    public void setPrice(int price) { this.price = price; }

    public int getYear() { return year; }

    public void setYear(int year) { this.year = year; }

    public int getKilometer() { return kilometer; }

    public void setKilometer(int kilometer) { this.kilometer = kilometer; }

    public int getMaxVelocity() {  return maxVelocity; }

    public void setMaxVelocity(int maxVelocity) {  this.maxVelocity = maxVelocity; }

    @Override
    public String toString() {
        return "Vehicle{" +
                "brand='" + brand + '\'' +
                ", model='" + model + '\'' +
                ", color='" + color + '\'' +
                ", price=" + price +
                ", year=" + year +
                ", kilometer=" + kilometer +
                ", maxVelocity=" + maxVelocity +
                '}';
    }
}
