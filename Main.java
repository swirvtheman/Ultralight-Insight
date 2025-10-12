import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        GearList gearList = new GearList();

        boolean running = true;
        while (running) {
            printMenu();
            int choice = readIntInRange(scanner, "Choose: ", 1, 5);

            switch (choice) {
                case 1:
                    handleAddItem(scanner, gearList);
                    break;
                case 2:
                    handleShowItems(gearList);
                    break;
                case 3:
                    handleTotalWeight(gearList);
                    break;
                case 4:
                    handleSort(gearList);
                    break;
                case 5:
                    running = false;
                    System.out.println("Goodbye!");
                    break;
                default:
                    System.out.println("Invalid option.");
            }
        }

        scanner.close();

    }

    // Menu

    private static void printMenu() {
        System.out.println();
        System.out.println("--- Gear Manager ---");
        System.out.println("1. Add Gear Item");
        System.out.println("2. Show All Items");
        System.out.println("3. Show Total Weight");
        System.out.println("4. Sort Items by Weight");
        System.out.println("5. Exit");
    }

    private static void handleAddItem(Scanner scanner, GearList gearList) {
        System.out.println("Type:");
        System.out.println("  1) Wearable");
        System.out.println("  2) Shelter");
        System.out.println("  3) Consumable");
        System.out.println("  4) General");
        int type = readIntInRange(scanner, "Choose type (1-4): ", 1, 4);

        String name = readNonEmptyLine(scanner, "Item name: ");
        int weight = readPositiveInt(scanner, "Weight (grams): ");

        GearItem item;
        switch (type) {
            case 1:
                item = new Wearable(name, weight);
                break;
            case 2:
                item = new Shelter(name, weight);
                break;
            case 3:
                item = new Consumable(name, weight);
                break;
            default:
                item = new GearItem(name, weight); // General
        }

        gearList.add(item);
        System.out.println("Added: " + item.format());
    }

    private static void handleShowItems(GearList gearList) {
        System.out.println();
        System.out.println("--- Items ---");
        System.out.println(gearList.formatAll());
    }

    private static void handleTotalWeight(GearList gearList) {
        int total = gearList.totalWeight();
        System.out.println("Total weight: " + total + " g");
    }

    private static void handleSort(GearList gearList) {
        gearList.sortByWeightAscending();
        System.out.println("Items sorted by weight(lightest first).");
    }

    private static int readInt(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine().trim();
            try {
                return Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a whole number.");
            }
        }
    }

    private static int readIntInRange(Scanner scanner, String prompt, int min, int max) {
        while (true) {
            int n = readInt(scanner, prompt);
            if (n < min || n > max) {
                System.out.println("Please enter a number between " + min + " and " + max + ".");
            } else {
                return n;
            }
        }
    }

    private static int readPositiveInt(Scanner scanner, String prompt) {
        while (true) {
            int n = readInt(scanner, prompt);
            if (n <= 0) {
                System.out.println("Please enter a number greater than 0.");
            } else {
                return n;
            }
        }
    }

    private static String readNonEmptyLine(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine().trim();
            if (line.isEmpty()) {
                System.out.println("Input cannot be empty.");
            } else {
                return line;
            }
        }
    }
}
