public class Main {
    public static void main(String[] args) {

        Driver d1 = new Driver("Ali", "12345");
        Driver d2 = new Driver("Amir", "67890");

        Car car = new Car("Toyota", 2020, 4, "Petrol");
        Motorcycle moto = new Motorcycle("Honda", 2022, false);
        Truck truck = new Truck("Volvo", 2019, 10, 3);

        car.driver = d1;
        moto.driver = d2;
        truck.driver = d1;

        Vehicle[] vehicles = {car, moto, truck};

        for (int i = 0; i < vehicles.length; i++) {
            vehicles[i].startEngine();
            vehicles[i].displayInfo();
            vehicles[i].stopEngine();

            if (vehicles[i].driver != null) {
                vehicles[i].driver.displayDriverInfo();
            }

            System.out.println();
        }
    }
}