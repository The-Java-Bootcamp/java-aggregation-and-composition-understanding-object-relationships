class Engine {
    private final String type;
    private final int horsepower;

    Engine(String type, int horsepower) {
        this.type = type;
        this.horsepower = horsepower;
    }

    @Override
    public String toString() {
        return type + " (" + horsepower + " HP)";
    }
}

class Transmission {
    private final String type;
    private final int gears;

    Transmission(String type, int gears) {
        this.type = type;
        this.gears = gears;
    }

    @Override
    public String toString() {
        return type + ", " + gears + " gears";
    }
}

class Car {
    private final String model;
    private final Engine engine;
    private final Transmission transmission;

    Car(String model, String engineType, int horsepower,
        String transmissionType, int gears) {
        this.model = model;
        // Parts created internally — no outside reference exists
        this.engine = new Engine(engineType, horsepower);
        this.transmission = new Transmission(transmissionType, gears);
    }

    void displaySpecs() {
        System.out.println("Model: " + model);
        System.out.println("Engine: " + engine);
        System.out.println("Transmission: " + transmission);
    }
}

public class CompositionDemo {
    public static void main(String[] args) {
        Car sedan = new Car("Sedan XL", "V6", 280, "Automatic", 8);
        Car coupe = new Car("Sport Coupe", "V8", 450, "Manual", 6);

        System.out.println("--- Sedan ---");
        sedan.displaySpecs();

        System.out.println("\n--- Coupe ---");
        coupe.displaySpecs();

        // Engine and Transmission objects are accessible only through their Car
        // No way to get a reference to sedan's engine from outside the class
    }
}