import java.util.Scanner;
import java.util.ArrayList;
import java.util.HashMap;
import java.time.ZoneId;

public class Main {

    private static final String[] CITY_NAMES = {
        "Seoul", "Hanoi", "Hong Kong", "Sydney",
        "Los Angeles", "New York", "London", "Tokyo"
    };

    private static final HashMap<String, ZoneId> CITY_ZONES = new HashMap<>();
    private static final ArrayList<String> selectedCities = new ArrayList<>();

    static {
        CITY_ZONES.put("Seoul", ZoneId.of("Asia/Seoul"));
        CITY_ZONES.put("Hanoi", ZoneId.of("Asia/Ho_Chi_Minh"));
        CITY_ZONES.put("Hong Kong", ZoneId.of("Asia/Hong_Kong"));
        CITY_ZONES.put("Sydney", ZoneId.of("Australia/Sydney"));
        CITY_ZONES.put("Los Angeles", ZoneId.of("America/Los_Angeles"));
        CITY_ZONES.put("New York", ZoneId.of("America/New_York"));
        CITY_ZONES.put("London", ZoneId.of("Europe/London"));
        CITY_ZONES.put("Tokyo", ZoneId.of("Asia/Tokyo"));
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        while (running) {
            System.out.println("\n===== WORLD TIME CONVERTER =====");
            System.out.println("1. Add / Remove Cities");
            System.out.println("2. Compare Current Times");
            System.out.println("3. Convert City Time to My Time");
            System.out.println("4. Convert My Time to City Time");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    manageCities(scanner);
                    break;

                case "2":
                    System.out.println("Current time comparison");
                    break;

                case "3":
                    System.out.println("City to local time conversion");
                    break;

                case "4":
                    System.out.println("Local to city time conversion");
                    break;

                case "5":
                    System.out.println("Goodbye!");
                    running = false;
                    break;

                default:
                    System.out.println("Invalid option. Try again.");
            }
        }

        scanner.close();
    }

    private static void manageCities(Scanner scanner) {
        while (true) {
            System.out.println("\n===== CITY MANAGEMENT =====");
            System.out.println("Selected Cities: " + selectedCities);

            System.out.println("\nAvailable Cities:");

            for (int i = 0; i < CITY_NAMES.length; i++) {
                System.out.println((i + 1) + ". " + CITY_NAMES[i]);
            }

            System.out.println("\nA = Add, R = Remove, B = Back");
            System.out.print("Enter your choice: ");

            String action = scanner.nextLine().trim().toUpperCase();

            if (action.equals("^[")) {
                return;
            }

            if (!action.equals("A") && !action.equals("R")) {
                System.out.println("Invalid option.");
                continue;
            }

            System.out.print("Enter city number: ");

            int index;

            try {
                index = Integer.parseInt(scanner.nextLine()) - 1;
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
                continue;
            }

            if (index < 0 || index >= CITY_NAMES.length) {
                System.out.println("Invalid city number.");
                continue;
            }

            String city = CITY_NAMES[index];

            if (action.equals("A")) {
                if (!selectedCities.contains(city)) {
                    selectedCities.add(city);
                    System.out.println(city + " added!");
                } else {
                    System.out.println("City already selected.");
                }
            } else {
                if (selectedCities.remove(city)) {
                    System.out.println(city + " removed!");
                } else {
                    System.out.println("City is not selected.");
                }
            }
        }
    }
}
