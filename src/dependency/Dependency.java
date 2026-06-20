package dependency;

import shared.Car;

public class Dependency {
    public static void main(String[] args) {
        Car sedan = new Car("Toyota Camry", "V6");
        Mechanic mechanic = new Mechanic();

        mechanic.service(sedan);
    }
}
