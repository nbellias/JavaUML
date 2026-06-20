package shared;

public class Car {
    private final String model;
    private final Engine engine;

    public Car(String model, String engineType) {
        this.model = model;
        this.engine = new Engine(engineType);
    }

    public void start() {
        System.out.println("Starting " + model + "...");
        engine.start();
    }

    public void stop() {
        engine.stop();
        System.out.println(model + " is parked.");
    }

    public String getModel() {
        return model;
    }

    public boolean isEngineRunning() {
        return engine.isRunning();
    }
}
