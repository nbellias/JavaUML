package inheritance;

class Vehicle {
    protected final String make;

    Vehicle(String make) {
        this.make = make;
    }

    String describe() {
        return make + " vehicle";
    }
}
