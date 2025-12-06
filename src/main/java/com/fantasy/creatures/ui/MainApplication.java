package com.fantasy.creatures.ui;

import com.fantasy.creatures.manager.CreatureManager;
import com.fantasy.creatures.model.*;
import com.fantasy.creatures.util.FileHandler;

import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

/**
 * MainApplication provides the console-based user interface for the
 * Fantasy Creature Management System.
 *
 * This class implements a menu-driven interface with comprehensive
 * input validation and error handling.
 *
 * @author Fantasy Creature Management System
 * @version 1.0
 */
public class MainApplication {

    private final CreatureManager manager;
    private final FileHandler fileHandler;
    private final Scanner scanner;
    private boolean running;

    /**
     * Constructor initializes the application components.
     */
    public MainApplication() {
        this.manager = new CreatureManager();
        this.fileHandler = new FileHandler();
        this.scanner = new Scanner(System.in);
        this.running = true;
    }

    /**
     * Main entry point for the application.
     *
     * @param args Command line arguments (not used)
     */
    public static void main(String[] args) {
        MainApplication app = new MainApplication();
        app.run();
    }

    /**
     * Runs the main application loop.
     */
    public void run() {
        displayWelcomeBanner();
        loadDataPrompt();

        while (running) {
            try {
                displayMainMenu();
                int choice = getIntInput("Enter your choice: ");
                processMainMenuChoice(choice);
            } catch (Exception e) {
                System.err.println("An error occurred: " + e.getMessage());
                System.out.println("Please try again.");
            }
        }

        cleanup();
    }

    /**
     * Displays the welcome banner.
     */
    private void displayWelcomeBanner() {
        System.out.println("═══════════════════════════════════════════════════════");
        System.out.println("    FANTASY CREATURE MANAGEMENT SYSTEM");
        System.out.println("           Application Design I");
        System.out.println("               Final Project");
        System.out.println("═══════════════════════════════════════════════════════");
        System.out.println();
    }

    /**
     * Prompts user to load existing data.
     */
    private void loadDataPrompt() {
        if (fileHandler.fileExists()) {
            System.out.println("Found existing creature data file.");
            System.out.print("Would you like to load it? (y/n): ");
            String response = scanner.nextLine().trim().toLowerCase();

            if (response.equals("y") || response.equals("yes")) {
                loadCreatures();
            }
        }
        System.out.println();
    }

    /**
     * Displays the main menu options.
     */
    private void displayMainMenu() {
        System.out.println("\n╔═══════════════════════════════════════════════════════╗");
        System.out.println("║                     MAIN MENU                         ║");
        System.out.println("╠═══════════════════════════════════════════════════════╣");
        System.out.println("║  1. Add New Creature                                  ║");
        System.out.println("║  2. View All Creatures                                ║");
        System.out.println("║  3. View Creature Details                             ║");
        System.out.println("║  4. Update Creature                                   ║");
        System.out.println("║  5. Delete Creature                                   ║");
        System.out.println("║  6. Filter Creatures                                  ║");
        System.out.println("║  7. Sort Creatures                                    ║");
        System.out.println("║  8. Execute Creature Abilities                        ║");
        System.out.println("║  9. View Statistics                                   ║");
        System.out.println("║ 10. Save Data                                         ║");
        System.out.println("║ 11. Load Data                                         ║");
        System.out.println("║ 12. Export Text Report                                ║");
        System.out.println("║  0. Exit                                              ║");
        System.out.println("╚═══════════════════════════════════════════════════════╝");
    }

    /**
     * Processes the user's menu choice.
     *
     * @param choice The menu option selected
     */
    private void processMainMenuChoice(int choice) {
        switch (choice) {
            case 1:
                addCreatureMenu();
                break;
            case 2:
                viewAllCreatures();
                break;
            case 3:
                viewCreatureDetails();
                break;
            case 4:
                updateCreature();
                break;
            case 5:
                deleteCreature();
                break;
            case 6:
                filterCreaturesMenu();
                break;
            case 7:
                sortCreaturesMenu();
                break;
            case 8:
                executeAbilities();
                break;
            case 9:
                viewStatistics();
                break;
            case 10:
                saveCreatures();
                break;
            case 11:
                loadCreatures();
                break;
            case 12:
                exportTextReport();
                break;
            case 0:
                exitApplication();
                break;
            default:
                System.out.println("Invalid choice. Please enter a number between 0 and 12.");
        }
    }

    /**
     * Displays the add creature submenu.
     */
    private void addCreatureMenu() {
        System.out.println("\n--- Add New Creature ---");
        System.out.println("1. Dragon");
        System.out.println("2. Unicorn");
        System.out.println("3. Phoenix");
        System.out.println("0. Back to Main Menu");

        int choice = getIntInput("Select creature type: ");

        switch (choice) {
            case 1:
                addDragon();
                break;
            case 2:
                addUnicorn();
                break;
            case 3:
                addPhoenix();
                break;
            case 0:
                return;
            default:
                System.out.println("Invalid choice.");
        }
    }

    /**
     * Adds a new Dragon to the system.
     */
    private void addDragon() {
        try {
            System.out.println("\n--- Create New Dragon ---");
            String name = getStringInput("Enter dragon name: ");
            int age = getIntInput("Enter age: ", 0, 10000);

            System.out.println("Select element type:");
            System.out.println("1. FIRE");
            System.out.println("2. ICE");
            System.out.println("3. LIGHTNING");
            System.out.println("4. POISON");
            System.out.println("5. EARTH");
            int elementChoice = getIntInput("Choice: ", 1, 5);

            Dragon.ElementType elementType = Dragon.ElementType.values()[elementChoice - 1];
            Dragon dragon = new Dragon(name, age, elementType);

            if (manager.addCreature(dragon)) {
                System.out.println("\n✓ Dragon created successfully!");
                System.out.println(dragon.displayInfo());
            } else {
                System.out.println("Failed to add dragon.");
            }

        } catch (Exception e) {
            System.err.println("Error creating dragon: " + e.getMessage());
        }
    }

    /**
     * Adds a new Unicorn to the system.
     */
    private void addUnicorn() {
        try {
            System.out.println("\n--- Create New Unicorn ---");
            String name = getStringInput("Enter unicorn name: ");
            int age = getIntInput("Enter age: ", 0, 10000);
            int purityLevel = getIntInput("Enter purity level (0-100): ", 0, 100);

            Unicorn unicorn = new Unicorn(name, age, purityLevel);

            if (manager.addCreature(unicorn)) {
                System.out.println("\n✓ Unicorn created successfully!");
                System.out.println(unicorn.displayInfo());
            } else {
                System.out.println("Failed to add unicorn.");
            }

        } catch (Exception e) {
            System.err.println("Error creating unicorn: " + e.getMessage());
        }
    }

    /**
     * Adds a new Phoenix to the system.
     */
    private void addPhoenix() {
        try {
            System.out.println("\n--- Create New Phoenix ---");
            String name = getStringInput("Enter phoenix name: ");
            int age = getIntInput("Enter age: ", 0, 10000);
            int maxResurrections = getIntInput("Enter max resurrections (0-10): ", 0, 10);

            Phoenix phoenix = new Phoenix(name, age, maxResurrections);

            if (manager.addCreature(phoenix)) {
                System.out.println("\n✓ Phoenix created successfully!");
                System.out.println(phoenix.displayInfo());
            } else {
                System.out.println("Failed to add phoenix.");
            }

        } catch (Exception e) {
            System.err.println("Error creating phoenix: " + e.getMessage());
        }
    }

    /**
     * Displays all creatures in the system.
     */
    private void viewAllCreatures() {
        List<CreatureObjective> creatures = manager.getAllCreatures();

        if (creatures.isEmpty()) {
            System.out.println("\nNo creatures in the system.");
            return;
        }

        System.out.println("\n--- All Creatures (" + creatures.size() + ") ---");
        System.out.println("───────────────────────────────────────────────────────");

        for (int i = 0; i < creatures.size(); i++) {
            CreatureObjective creature = creatures.get(i);
            System.out.printf("%d. %s\n", i + 1, creature.toString());
            System.out.printf("   ID: %s | Health: %d/%d | Mana: %d/%d\n",
                    creature.getId().substring(0, 8) + "...",
                    creature.getHealth(), CreatureObjective.getMaxHealth(),
                    creature.getMana(), CreatureObjective.getMaxMana());
        }
        System.out.println("───────────────────────────────────────────────────────");
    }

    /**
     * Displays detailed information about a specific creature.
     */
    private void viewCreatureDetails() {
        if (manager.getCreatureCount() == 0) {
            System.out.println("\nNo creatures available.");
            return;
        }

        viewAllCreatures();
        System.out.println();
        String id = getCreatureIdFromUser();

        if (id != null) {
            CreatureObjective creature = manager.getCreature(id);
            if (creature != null) {
                System.out.println("\n" + creature.displayInfo());
            } else {
                System.out.println("Creature not found.");
            }
        }
    }

    /**
     * Updates a creature's attributes.
     */
    private void updateCreature() {
        if (manager.getCreatureCount() == 0) {
            System.out.println("\nNo creatures available.");
            return;
        }

        viewAllCreatures();
        System.out.println();
        String id = getCreatureIdFromUser();

        if (id == null) return;

        CreatureObjective creature = manager.getCreature(id);
        if (creature == null) {
            System.out.println("Creature not found.");
            return;
        }

        System.out.println("\nUpdating: " + creature.getName());
        System.out.println("1. Update Name");
        System.out.println("2. Update Age");
        System.out.println("3. Gain Experience");
        System.out.println("4. Restore Health");
        System.out.println("5. Restore Mana");
        System.out.println("0. Cancel");

        int choice = getIntInput("Choice: ");

        try {
            switch (choice) {
                case 1:
                    String newName = getStringInput("Enter new name: ");
                    creature.setName(newName);
                    System.out.println("✓ Name updated successfully!");
                    break;
                case 2:
                    int newAge = getIntInput("Enter new age: ", 0, 10000);
                    creature.setAge(newAge);
                    System.out.println("✓ Age updated successfully!");
                    break;
                case 3:
                    int exp = getIntInput("Enter experience to add: ", 0, 10000);
                    creature.gainExperience(exp);
                    System.out.println("✓ Experience added! New level: " + creature.getLevel());
                    break;
                case 4:
                    int health = getIntInput("Enter health to restore: ", 0, 100);
                    creature.restoreHealth(health);
                    System.out.println("✓ Health restored!");
                    break;
                case 5:
                    int mana = getIntInput("Enter mana to restore: ", 0, 100);
                    creature.restoreMana(mana);
                    System.out.println("✓ Mana restored!");
                    break;
                case 0:
                    return;
                default:
                    System.out.println("Invalid choice.");
            }
        } catch (Exception e) {
            System.err.println("Error updating creature: " + e.getMessage());
        }
    }

    /**
     * Deletes a creature from the system.
     */
    private void deleteCreature() {
        if (manager.getCreatureCount() == 0) {
            System.out.println("\nNo creatures available.");
            return;
        }

        viewAllCreatures();
        System.out.println();
        String id = getCreatureIdFromUser();

        if (id == null) return;

        CreatureObjective creature = manager.getCreature(id);
        if (creature == null) {
            System.out.println("Creature not found.");
            return;
        }

        System.out.print("Are you sure you want to delete " + creature.getName() + "? (y/n): ");
        String confirm = scanner.nextLine().trim().toLowerCase();

        if (confirm.equals("y") || confirm.equals("yes")) {
            if (manager.removeCreature(id)) {
                System.out.println("✓ Creature deleted successfully!");
            } else {
                System.out.println("Failed to delete creature.");
            }
        } else {
            System.out.println("Delete cancelled.");
        }
    }

    /**
     * Displays the filter menu.
     */
    private void filterCreaturesMenu() {
        if (manager.getCreatureCount() == 0) {
            System.out.println("\nNo creatures available.");
            return;
        }

        System.out.println("\n--- Filter Creatures ---");
        System.out.println("1. By Type");
        System.out.println("2. By Age Range");
        System.out.println("3. By Level Range");
        System.out.println("4. By Name");
        System.out.println("0. Back");

        int choice = getIntInput("Choice: ");

        List<CreatureObjective> filtered = null;

        switch (choice) {
            case 1:
                System.out.println("1. Dragon");
                System.out.println("2. Unicorn");
                System.out.println("3. Phoenix");
                int typeChoice = getIntInput("Select type: ");
                String type = typeChoice == 1 ? "Dragon" : typeChoice == 2 ? "Unicorn" : "Phoenix";
                filtered = manager.filterByType(type);
                break;
            case 2:
                int minAge = getIntInput("Enter minimum age: ", 0, 10000);
                int maxAge = getIntInput("Enter maximum age: ", minAge, 10000);
                filtered = manager.filterByAgeRange(minAge, maxAge);
                break;
            case 3:
                int minLevel = getIntInput("Enter minimum level: ", 1, 100);
                int maxLevel = getIntInput("Enter maximum level: ", minLevel, 100);
                filtered = manager.filterByLevelRange(minLevel, maxLevel);
                break;
            case 4:
                String nameQuery = getStringInput("Enter name to search: ");
                filtered = manager.searchByName(nameQuery);
                break;
            case 0:
                return;
            default:
                System.out.println("Invalid choice.");
                return;
        }

        displayFilteredResults(filtered);
    }

    /**
     * Displays filtered results.
     *
     * @param creatures The filtered list of creatures
     */
    private void displayFilteredResults(List<CreatureObjective> creatures) {
        if (creatures == null || creatures.isEmpty()) {
            System.out.println("\nNo creatures match the filter criteria.");
            return;
        }

        System.out.println("\n--- Filtered Results (" + creatures.size() + ") ---");
        for (int i = 0; i < creatures.size(); i++) {
            System.out.printf("%d. %s\n", i + 1, creatures.get(i).toString());
        }
    }

    /**
     * Displays the sort menu.
     */
    private void sortCreaturesMenu() {
        if (manager.getCreatureCount() == 0) {
            System.out.println("\nNo creatures available.");
            return;
        }

        System.out.println("\n--- Sort Creatures ---");
        System.out.println("1. By Name");
        System.out.println("2. By Age");
        System.out.println("3. By Level");
        System.out.println("4. By Type");
        System.out.println("0. Back");

        int choice = getIntInput("Choice: ");
        if (choice == 0) return;

        System.out.println("1. Ascending");
        System.out.println("2. Descending");
        int orderChoice = getIntInput("Order: ");
        boolean ascending = orderChoice == 1;

        List<CreatureObjective> sorted = null;

        switch (choice) {
            case 1:
                sorted = manager.sortByName(ascending);
                break;
            case 2:
                sorted = manager.sortByAge(ascending);
                break;
            case 3:
                sorted = manager.sortByLevel(ascending);
                break;
            case 4:
                sorted = manager.sortByType(ascending);
                break;
            default:
                System.out.println("Invalid choice.");
                return;
        }

        displayFilteredResults(sorted);
    }

    /**
     * Executes abilities for all creatures using multi-threading.
     */
    private void executeAbilities() {
        if (manager.getCreatureCount() == 0) {
            System.out.println("\nNo creatures available.");
            return;
        }

        System.out.println("\n--- Executing All Creature Abilities (Multi-threaded) ---");
        System.out.println("Processing...\n");

        List<String> results = manager.executeAllAbilitiesInParallel();

        for (String result : results) {
            System.out.println("• " + result);
        }

        System.out.println("\n✓ All abilities executed!");
    }

    /**
     * Displays comprehensive statistics.
     */
    private void viewStatistics() {
        System.out.println();
        System.out.println(manager.getStatistics());
    }

    /**
     * Saves creatures to file.
     */
    private void saveCreatures() {
        List<CreatureObjective> creatures = manager.getAllCreatures();

        if (creatures.isEmpty()) {
            System.out.println("\nNo creatures to save.");
            return;
        }

        System.out.print("Save to default file? (y/n): ");
        String response = scanner.nextLine().trim().toLowerCase();

        if (response.equals("y") || response.equals("yes")) {
            if (fileHandler.saveCreatures(creatures)) {
                System.out.println("✓ Data saved successfully!");
            } else {
                System.out.println("Failed to save data.");
            }
        } else {
            String fileName = getStringInput("Enter file name: ");
            if (fileHandler.saveCreatures(creatures, fileName)) {
                System.out.println("✓ Data saved successfully!");
            } else {
                System.out.println("Failed to save data.");
            }
        }
    }

    /**
     * Loads creatures from file.
     */
    private void loadCreatures() {
        System.out.print("Load from default file? (y/n): ");
        String response = scanner.nextLine().trim().toLowerCase();

        List<CreatureObjective> creatures;

        if (response.equals("y") || response.equals("yes")) {
            creatures = fileHandler.loadCreatures();
        } else {
            String fileName = getStringInput("Enter file name: ");
            creatures = fileHandler.loadCreatures(fileName);
        }

        if (!creatures.isEmpty()) {
            manager.replaceAll(creatures);
            System.out.println("✓ Loaded " + creatures.size() + " creatures!");
        } else {
            System.out.println("No creatures loaded.");
        }
    }

    /**
     * Exports a text report of all creatures.
     */
    private void exportTextReport() {
        List<CreatureObjective> creatures = manager.getAllCreatures();

        if (creatures.isEmpty()) {
            System.out.println("\nNo creatures to export.");
            return;
        }

        String fileName = getStringInput("Enter output file name (e.g., report.txt): ");

        if (fileHandler.exportToTextReport(creatures, fileName)) {
            System.out.println("✓ Report exported successfully!");
        } else {
            System.out.println("Failed to export report.");
        }
    }

    /**
     * Exits the application.
     */
    private void exitApplication() {
        System.out.print("\nSave data before exiting? (y/n): ");
        String response = scanner.nextLine().trim().toLowerCase();

        if (response.equals("y") || response.equals("yes")) {
            saveCreatures();
        }

        System.out.println("\nThank you for using Fantasy Creature Management System!");
        System.out.println("Goodbye!");
        running = false;
    }

    /**
     * Cleanup resources before exit.
     */
    private void cleanup() {
        manager.shutdown();
        scanner.close();
    }

    /**
     * Gets a creature ID from the user.
     *
     * @return The creature ID, or null if cancelled
     */
    private String getCreatureIdFromUser() {
        System.out.print("Enter creature number (or 0 to cancel): ");
        try {
            int index = scanner.nextInt();
            scanner.nextLine(); // Consume newline

            if (index == 0) return null;

            List<CreatureObjective> creatures = manager.getAllCreatures();
            if (index > 0 && index <= creatures.size()) {
                return creatures.get(index - 1).getId();
            } else {
                System.out.println("Invalid number.");
                return null;
            }
        } catch (InputMismatchException e) {
            scanner.nextLine(); // Clear invalid input
            System.out.println("Invalid input.");
            return null;
        }
    }

    /**
     * Gets string input from the user with validation.
     *
     * @param prompt The prompt to display
     * @return The user's input
     */
    private String getStringInput(String prompt) {
        String input;
        do {
            System.out.print(prompt);
            input = scanner.nextLine().trim();
            if (input.isEmpty()) {
                System.out.println("Input cannot be empty. Please try again.");
            }
        } while (input.isEmpty());
        return input;
    }

    /**
     * Gets integer input from the user with validation.
     *
     * @param prompt The prompt to display
     * @return The validated integer
     */
    private int getIntInput(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                int value = scanner.nextInt();
                scanner.nextLine(); // Consume newline
                return value;
            } catch (InputMismatchException e) {
                scanner.nextLine(); // Clear invalid input
                System.out.println("Invalid input. Please enter a valid number.");
            }
        }
    }

    /**
     * Gets integer input with range validation.
     *
     * @param prompt The prompt to display
     * @param min Minimum value (inclusive)
     * @param max Maximum value (inclusive)
     * @return The validated integer
     */
    private int getIntInput(String prompt, int min, int max) {
        while (true) {
            int value = getIntInput(prompt);
            if (value >= min && value <= max) {
                return value;
            }
            System.out.printf("Please enter a number between %d and %d.\n", min, max);
        }
    }
}
