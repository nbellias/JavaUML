package dependency;

import shared.Car;

class Mechanic {
    void service(Car car) {
        System.out.println("Servicing " + car.getModel() + "...");
        car.start();
        car.stop();
        System.out.println("Service complete for " + car.getModel() + ".");
    }
}
