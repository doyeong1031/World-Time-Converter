import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;

public class Main {
    // Available cities and their time zones (same array order).
    static String[] cities = {
        "Seoul", "Hanoi", "Hong Kong", "Sydney",
        "Los Angeles", "New York", "London", "Tokyo"
    };

    static String[] timeZones = {
        "Asia/Seoul", "Asia/Ho_Chi_Minh", "Asia/Hong_Kong", "Australia/Sydney",
        "America/Los_Angeles", "America/New_York", "Europe/London", "Asia/Tokyo"
    };

    static boolean[] selected = new boolean[cities.length];
    static int myCity = 0; // Seoul is the default city.

    // Show the main menu until the user enters 5.
    public static void main(String[] args) {
        while (true) {
            IO.println("===== WORLD TIME CONVERTER =====");
            IO.println("My City: " + cities[myCity]);
            IO.println("1. City Management");
            IO.println("2. Compare Current Times");
            IO.println("3. Convert City Time to My Time");
            IO.println("4. Convert My Time to City Time");
            IO.println("5. Exit");

            String choice = IO.readln("Enter your choice: ");
            switch (choice) {
                case "1": manageCities(); break;
                case "2": compareCurrentTimes(); break;
                case "3": convertCityToMyTime(); break;
                case "4": convertMyTimeToCities(); break;
                case "5": IO.println("Goodbye!"); return;
                default: IO.println("Invalid option.");
            }
        }
    }

    // Add/remove cities, or choose the user's home city.
    static void manageCities() {
        while (true) {
            IO.println("===== CITY MANAGEMENT =====");
            IO.println("My City: " + cities[myCity]);
            IO.print("Selected: ");
            boolean found = false;
            for (int i = 0; i < cities.length; i++) {
                if (selected[i]) {
                    IO.print(cities[i] + "  ");
                    found = true;
                }
            }
            if (!found) IO.print("(none)");
            IO.println();
            IO.println("A. Add   R. Remove   S. Set My City   E. Exit");

            String action = IO.readln("Choose A, R, S, or E: ").trim().toUpperCase();
            switch (action) {
                case "A": {
                    int city = chooseCity();
                    if (city == -1) break;
                    if (selected[city]) {
                        IO.println(cities[city] + " is already added.");
                    } else {
                        selected[city] = true;
                        IO.println(cities[city] + " added!");
                    }
                    return; // Go back to the main menu.
                }
                case "R": {
                    int city = chooseCity();
                    if (city == -1) break;
                    if (selected[city]) {
                        selected[city] = false;
                        IO.println(cities[city] + " removed!");
                    } else {
                        IO.println(cities[city] + " is not selected.");
                    }
                    return; // Go back to the main menu.
                }
                case "S": {
                    int city = chooseCity();
                    if (city != -1) {
                        myCity = city;
                        IO.println("My City is now " + cities[myCity] + ".");
                    }
                    break;
                }
                case "E": return;
                default: IO.println("Invalid option.");
            }
        }
    }

    // Show the city list and return the chosen index.
    static int chooseCity() {
        IO.println("===== CITY LIST =====");
        for (int i = 0; i < cities.length; i++) {
            IO.println((i + 1) + ". " + cities[i]);
        }
        while (true) {
            try {
                int number = Integer.parseInt(IO.readln("City number (0 = Back): ").trim());
                if (number == 0) return -1;
                if (number >= 1 && number <= cities.length) return number - 1;
            } catch (NumberFormatException e) {
                // Ask again if the input is not a number.
            }
            IO.println("Please enter a number from 1 to 8, or 0.");
        }
    }

    // Compare the current time in all eight cities.
    static void compareCurrentTimes() {
        ZonedDateTime myTime = ZonedDateTime.now(ZoneId.of(timeZones[myCity]));
        int myOffset = myTime.getOffset().getTotalSeconds();
        IO.println("===== CURRENT TIMES =====");
        for (int i = 0; i < cities.length; i++) {
            ZonedDateTime cityTime = myTime.withZoneSameInstant(ZoneId.of(timeZones[i]));
            int difference = cityTime.getOffset().getTotalSeconds() - myOffset;
            int minutes = Math.abs(difference) / 60;
            String sign = difference >= 0 ? "+" : "-";
            String offset = sign + (minutes / 60) + "h";
            if (minutes % 60 != 0) offset += " " + (minutes % 60) + "m";
            IO.println(cities[i] + ": " + showTime(cityTime) + " (" + offset + ")");
        }
    }

    // Convert a city's date/time into the user's home time.
    static void convertCityToMyTime() {
        IO.println("===== CITY TIME TO MY TIME =====");
        int city = chooseCity();
        if (city == -1) return;
        ZonedDateTime cityTime = inputTime(city);
        ZonedDateTime myTime = cityTime.withZoneSameInstant(ZoneId.of(timeZones[myCity]));
        IO.println(cities[city] + ": " + showTime(cityTime));
        IO.println(cities[myCity] + " (My City): " + showTime(myTime));
    }

    // Convert the user's date/time to all selected cities.
    static void convertMyTimeToCities() {
        boolean found = false;
        for (boolean city : selected) {
            if (city) found = true;
        }
        if (!found) {
            IO.println("Add cities in City Management first.");
            return;
        }

        IO.println("===== MY TIME TO CITY TIME =====");
        IO.println("My City: " + cities[myCity]);
        ZonedDateTime myTime = inputTime(myCity);
        IO.println(cities[myCity] + " (My City): " + showTime(myTime));
        for (int i = 0; i < cities.length; i++) {
            if (selected[i] && i != myCity) {
                ZonedDateTime cityTime = myTime.withZoneSameInstant(ZoneId.of(timeZones[i]));
                IO.println(cities[i] + ": " + showTime(cityTime));
            }
        }
    }

    // Read YYYY-MM-DD HH:MM without DateTimeFormatter.
    static ZonedDateTime inputTime(int city) {
        while (true) {
            String input = IO.readln("Enter " + cities[city] + " time (YYYY-MM-DD HH:MM): ").trim();
            try {
                if (input.length() != 16 || input.charAt(4) != '-' || input.charAt(7) != '-'
                        || input.charAt(10) != ' ' || input.charAt(13) != ':') {
                    throw new IllegalArgumentException();
                }
                int year = Integer.parseInt(input.substring(0, 4));
                int month = Integer.parseInt(input.substring(5, 7));
                int day = Integer.parseInt(input.substring(8, 10));
                int hour = Integer.parseInt(input.substring(11, 13));
                int minute = Integer.parseInt(input.substring(14, 16));

                LocalDateTime dateTime = LocalDateTime.of(year, month, day, hour, minute);
                ZoneId zone = ZoneId.of(timeZones[city]);
                ZonedDateTime result = dateTime.atZone(zone);

                // Reject times skipped when daylight saving time starts.
                if (!result.toLocalDateTime().equals(dateTime)) {
                    IO.println("This local time does not exist due to daylight saving time.");
                    continue;
                }

                // If clocks repeat an hour, let the user choose which one.
                if (zone.getRules().getValidOffsets(dateTime).size() == 2) {
                    String choice = IO.readln("Time occurs twice (DST). Choose first (1) or second (2): ");
                    if (choice.equals("2")) result = result.withLaterOffsetAtOverlap();
                    else if (!choice.equals("1")) {
                        IO.println("Invalid option. Try again.");
                        continue;
                    }
                }
                return result;
            } catch (Exception e) {
                IO.println("Invalid date or time. Example: 2026-11-27 15:30");
            }
        }
    }

    // Show dates and times without DateTimeFormatter.
    static String showTime(ZonedDateTime time) {
        int hour = time.getHour();
        String amPm = hour < 12 ? "AM" : "PM";
        int hour12 = hour % 12;
        if (hour12 == 0) hour12 = 12;
        String minute = "" + time.getMinute();
        if (time.getMinute() < 10) minute = "0" + minute;
        return time.getYear() + " " + time.getMonthValue() + " " + time.getDayOfMonth()
                + " " + amPm + " " + hour12 + ":" + minute;
    }
}
