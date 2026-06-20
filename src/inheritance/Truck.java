package inheritance;

class Truck extends Vehicle {
    private final double payloadCapacity;

    Truck(String make, double payloadCapacity) {
        super(make);
        this.payloadCapacity = payloadCapacity;
    }

    @Override
    String describe() {
        return make + " truck (payload: " + payloadCapacity + " tons)";
    }

    void haul(double weight) {
        if (weight > payloadCapacity) {
            System.out.println("Cannot haul " + weight + " tons — exceeds capacity.");
        } else {
            System.out.println(describe() + " hauling " + weight + " tons.");
        }
    }
}
