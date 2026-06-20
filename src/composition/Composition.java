package composition;

import shared.Car;

public class Composition {
    public static void main(String[] args) {
        Car sedan = new Car("Toyota Camry", "V6");
        sedan.start();
        System.out.println(sedan.getModel() + " engine running: " + sedan.isEngineRunning());
        sedan.stop();

        Car electric = new Car("Tesla Model 3", "Electric");
        electric.start();
        electric.stop();
    }
}
