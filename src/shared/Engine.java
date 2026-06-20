package shared;

class Engine {
    private final String type;
    private boolean running;

    Engine(String type) {
        this.type = type;
    }

    void start() {
        running = true;
        System.out.println(type + " engine started.");
    }

    void stop() {
        running = false;
        System.out.println(type + " engine stopped.");
    }

    boolean isRunning() {
        return running;
    }
}
