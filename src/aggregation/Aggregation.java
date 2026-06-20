package aggregation;

import shared.Car;

public class Aggregation {
    public static void main(String[] args) {
        Car sedan = new Car("Toyota Camry", "V6");
        Car electric = new Car("Tesla Model 3", "Electric");

        Fleet rentalFleet = new Fleet("City Rentals");
        rentalFleet.addCar(sedan);
        rentalFleet.addCar(electric);

        System.out.println("Fleet size: " + rentalFleet.size());
        rentalFleet.deployAll();
    }
}
