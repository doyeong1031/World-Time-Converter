import java.util.Scanner;

public class Main {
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
                    System.out.println("City management");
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
}