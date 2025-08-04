import java.util.*;
class FuelRecord {
    String mode;
    double distance;
    double fuelConsumed;
    LocalDateTime timestamp;

    FuelRecord(String mode, double distance, double fuelConsumed, LocalDateTime timestamp) {
        this.mode = mode;
        this.distance = distance;
        this.fuelConsumed = fuelConsumed;
        this.timestamp = timestamp;
    }

    public String toString() {
        return "Mode: " + mode + ", Distance: " + distance + " km, Fuel Consumed: " + String.format("%.2f", fuelConsumed) + " L, Time: " + timestamp;
    }
}

public class VehicleFuelCalculator {
    static Scanner sc = new Scanner(System.in);
    static List<String> modes = Arrays.asList("Eco", "Sport", "City");
    static Map<String, Double> modeEfficiencies = new HashMap<>();
    static Map<String, Set<String>> modeParameters = new HashMap<>();
    static LinkedList<FuelRecord> history = new LinkedList<>();
    static String currentMode = "City";

    public static void main(String[] args) {
        modeEfficiencies.put("Eco", 20.0);
        modeEfficiencies.put("Sport", 10.0);
        modeEfficiencies.put("City", 15.0);

        modeParameters.put("Eco", new HashSet<>(Arrays.asList("High Fuel Efficiency", "Low Acceleration")));
        modeParameters.put("Sport", new HashSet<>(Arrays.asList("High Acceleration", "Low Fuel Efficiency")));
        modeParameters.put("City", new HashSet<>(Arrays.asList("Balanced Performance", "Moderate Fuel Efficiency")));

        while (true) {
            System.out.println(" Vehicle Fuel Calculator ");
            System.out.println(" Select Driving Mode");
            System.out.println("Calculate Fuel Consumption");
            System.out.println("View Historical Fuel Records");
            System.out.println(" Exit");
            System.out.print("Enter choice: ");
            String choice = sc.nextLine();

            switch (choice) {
                case "1": selectMode(); break;
                case "2": calculateFuel(); break;
                case "3": viewHistory(); break;
                case "4": return;
                default: System.out.println("Invalid choice.");
            }
        }
    }

    static void selectMode() {
        System.out.println("Available Modes: " + modes);
        System.out.print("Select mode: ");
        String mode = sc.nextLine();
        if (modes.contains(mode)) {
            currentMode = mode;
            System.out.println("Mode set to: " + currentMode);
            System.out.println("Mode Parameters: " + modeParameters.get(currentMode));
        } else {
            System.out.println("Invalid mode.");
        }
    }

    static void calculateFuel() {
        System.out.print("Enter distance traveled (in km): ");
        String input = sc.nextLine();
        try {
            double distance = Double.parseDouble(input);
            double efficiency = modeEfficiencies.get(currentMode);
            double fuel = distance / efficiency;
            fuel = Math.round(fuel * 100.0) / 100.0;
            System.out.println("Fuel Consumed: " + fuel + " L");

            history.add(new FuelRecord(currentMode, distance, fuel, LocalDateTime.now()));
        } catch (NumberFormatException e) {
            System.out.println("Invalid input. Please enter a number.");
        }
    }

    static void viewHistory() {
        if (history.isEmpty()) {
            System.out.println("No records found.");
        } else {
            System.out.println("--- Fuel Consumption History ---");
            for (FuelRecord record : history) {
                System.out.println(record);
            }
        }
    }
}
