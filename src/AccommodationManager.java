void main() {
    Scanner scanner = new Scanner(System.in);
    GymArea gym = new GymArea();
    SwimmingArea swimming = new SwimmingArea();
    Area activeArea = gym; // Default to Gym
    boolean running = true;

    while (running) {
        IO.println("\n=== Speke Apartments Accommodation Manager ===");
        IO.println("Active Area: " + activeArea.name);
        IO.println("S – Select active area (G = Gym, P = Swimming)");
        IO.println("W – Add occupants (prompt for n)");
        IO.println("X – Remove occupants (prompt for n)");
        IO.println("Y – Switch ON light (1–3)");
        IO.println("Z – Switch OFF light (1–3)");
        IO.println("R – Report status");
        IO.println("Q – Quit");
        IO.print("Enter command: ");
        String choice = scanner.nextLine().trim().toUpperCase();

        if (choice.isEmpty()) {
            IO.println("Error: No input. Try again.");
            continue;
        }

        switch (choice.charAt(0)) { // Use first char for simplicity
            case 'S':
                IO.print("Enter G for Gym or P for Swimming: ");
                String areaInput = scanner.nextLine().trim().toUpperCase();
                if (areaInput.equals("G")) {
                    activeArea = gym;
                    IO.println("Switched to Gym.");
                } else if (areaInput.equals("P")) {
                    activeArea = swimming;
                    IO.println("Switched to Swimming Pool.");
                } else {
                    IO.println("Error: Invalid area. Use G or P.");
                }
                break;
            case 'W':
                IO.print("Enter positive integer n to add: ");
                try {
                    int n = Integer.parseInt(scanner.nextLine().trim());
                    activeArea.addOccupants(n);
                } catch (NumberFormatException e) {
                    IO.println("Error: Invalid integer. Reprompting...");
                }
                break;
            case 'X':
                IO.print("Enter positive integer n to remove: ");
                try {
                    int n = Integer.parseInt(scanner.nextLine().trim());
                    activeArea.removeOccupants(n);
                } catch (NumberFormatException e) {
                    IO.println("Error: Invalid integer. Reprompting...");
                }
                break;
            case 'Y':
                IO.print("Enter light number (1-3): ");
                try {
                    int light = Integer.parseInt(scanner.nextLine().trim());
                    activeArea.switchLightOn(light);
                } catch (NumberFormatException e) {
                    IO.println("Error: Invalid integer. Reprompting...");
                }
                break;
            case 'Z':
                IO.print("Enter light number (1-3): ");
                try {
                    int light = Integer.parseInt(scanner.nextLine().trim());
                    activeArea.switchLightOff(light);
                } catch (NumberFormatException e) {
                    IO.println("Error: Invalid integer. Reprompting...");
                }
                break;
            case 'R':
                IO.println(activeArea.getStatus());
                break;
            case 'Q':
                running = false;
                IO.println("Exiting program. Goodbye!");
                break;
            default:
                IO.println("Error: Invalid command. Use S, W, X, Y, Z, R, or Q.");
        }
    }
    scanner.close();
}