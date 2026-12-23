public abstract class Vehicle {
    protected String brand;
    protected int year;
    Driver driver;

    public Vehicle(String brand, int year) {
        this.brand = brand;
        this.year = year;
    }

    public abstract void startEngine();

    public abstract void stopEngine();

    public void displayInfo() {
        System.out.println(brand + " " + year);
    }
}