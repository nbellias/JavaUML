package inheritance;

public class Inheritance {
    public static void main(String[] args) {
        Truck ford = new Truck("Ford", 12.5);
        System.out.println(ford.describe());
        ford.haul(8.0);
        ford.haul(15.0);
    }
}
