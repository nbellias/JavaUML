package realization;

public class Realization {
    public static void main(String[] args) {
        Notifier notifier = new EmailNotifier();
        notifier.send("driver@example.com", "Your car service is complete.");
    }
}
