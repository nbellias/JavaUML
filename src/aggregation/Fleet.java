package aggregation;

import java.util.ArrayList;
import java.util.List;
import shared.Car;

class Fleet {
    private final String name;
    private final List<Car> cars = new ArrayList<>();

    Fleet(String name) {
        this.name = name;
    }

    void addCar(Car car) {
        cars.add(car);
    }

    void deployAll() {
        System.out.println("Deploying fleet: " + name);
        for (Car car : cars) {
            car.start();
        }
    }

    int size() {
        return cars.size();
    }
}
