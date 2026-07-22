import java.util.Scanner;
import java.util.ArrayList;

/**
 * Controls the main game flow and menu system.
 *
 * Student Notes:
 * - This class handles the main menu and user choices.
 * - You will expand this class throughout the project.
 * - Keep major game flow here, and move detailed logic into other classes later.
 */
public class Game {

    private Scanner input;
    private Player player;
    private boolean running;
    private ArrayList<Item> inventory;
    private ArrayList<Character> party;

    /**
     * Constructs the game and prepares required resources.
     */
    public Game() {
        input = new Scanner(System.in);
        running = true;
        inventory = new ArrayList<>();
        party = new ArrayList<>();
    }

    /**
     * Starts the game loop.
     */
    public void start() {
        Utils.printHeader("Welcome to the Java EPIC Final Project");

        while (running) {
            displayMenu();
            int choice = Utils.readInt(input, "Enter your choice: ");

            switch (choice) {
            case 1:
                createPlayer();
                break;
            case 2:
                chooseGameMode();
                break;
            case 3:
                viewPlayer();
                break;
            case 4:
                createItem();
                break;
            case 5:
                viewInventory();
                break;
            case 6:
                addCharacter();
                break;
            case 7:
                viewCharacters();
                break;
            case 8:
                performCharacterAction();
                break;
            case 9:
                startTrainingMission();
                break;
            case 10:
                exitGame();
                break;
            default:
                System.out.println("Invalid choice. Please select a valid menu option.");
        }
        }

        input.close();
    }

    /**
     * Displays the main menu.
     */
    private void displayMenu() {
        System.out.println();
        System.out.println("========== MAIN MENU ==========");
        System.out.println("1. Create Player");
        System.out.println("2. Choose Game Theme");
        System.out.println("3. View Player");
        System.out.println("4. Create Item");
        System.out.println("5. View Inventory");
        System.out.println("6. Add Character");
        System.out.println("7. View Characters");
        System.out.println("8. Perform Character Action");
        System.out.println("9. Start Sect Training");
        System.out.println("10. Exit");
        System.out.println("===============================");
    }

    /**
     * Creates a player if one does not already exist.
     */
    private void createPlayer() {
        if (player != null) {
            System.out.println("A player has already been created.");
            return;
        }

        String name = Utils.readNonEmptyString(input, "Enter your player name: ");
        player = new Player(name);

        System.out.println("Player created successfully.");
        System.out.println("Welcome, " + player.getName() + "!");
    }

    /**
     * Allows the user to choose a theme for the project.
     */
    private void chooseGameMode() {
        if (player == null) {
            System.out.println("Create a player first before choosing a theme.");
            return;
        }

        System.out.println();
        System.out.println("Choose your theme:");
        System.out.println("1. Fantasy Dungeon");
        System.out.println("2. Cyber Hacker");
        System.out.println("3. Space Explorer");

        int choice = Utils.readInt(input, "Enter your theme choice: ");

        switch (choice) {
            case 1:
                player.setGameMode(GameMode.FANTASY_DUNGEON);
                break;
            case 2:
                player.setGameMode(GameMode.CYBER_HACKER);
                break;
            case 3:
                player.setGameMode(GameMode.SPACE_EXPLORER);
                break;
            default:
                System.out.println("Invalid theme choice.");
                return;
        }

        System.out.println("Theme selected: " + player.getGameMode().getDisplayName());
    }

    /**
     * Displays current player information.
     */
    private void viewPlayer() {
        if (player == null) {
            System.out.println("No player has been created yet.");
            return;
        }

        Utils.printHeader("PLAYER INFO");
        System.out.println("Name: " + player.getName());
        System.out.println("Level: " + player.getLevel());
        System.out.println("Theme: " + (player.getGameMode() == null
                ? "Not selected"
                : player.getGameMode().getDisplayName()));
    }

/**
     * Creates a new item and adds it to the inventory.
     */
    private void createItem() {
        String itemName = Utils.readNonEmptyString(input, "Enter item name: ");
        String itemTier = Utils.readNonEmptyString(input, "Enter item tier (e.g., Common, Divine): ");
        
        Item newItem = new Item(itemName, itemTier);
        inventory.add(newItem);
        
        System.out.println();
        System.out.println("Successfully forged: " + itemName);
    }
    /**
     * Displays all items currently stored in the inventory ArrayList.
     */
    private void viewInventory() {
        Utils.printHeader("INVENTORY");
        if (inventory.isEmpty()) {
            System.out.println("Your inventory is currently empty.");
        } else {
            for (Item item : inventory) {
                System.out.println("- " + item.getName() + " [" + item.getRarityTier() + " Tier]");
            }
        }
    }
    /**
     * Ends the game loop.
     */
    private void exitGame() {
        System.out.println("Exiting program. Thanks for playing.");
        running = false;
    }
    private void addCharacter() {
        // This simulates recruiting members to your sect
        party.add(new SwordCultivator("Jian", 9000));
        party.add(new DemonicCultivator("Mo", 8500));
        party.add(new Character("Villager", 10));
        System.out.println("Cultivators have been added to your party!");
    }

    private void viewCharacters() {
        System.out.println("\n--- PARTY ROSTER ---");
        if (party == null || party.isEmpty()) {
            System.out.println("Your party is empty. Add characters first!");
        } else {
            for (Character c : party) {
                System.out.println(c.getSummary()); // Uses the overridden summary
            }
        }
    }

    private void performCharacterAction() {
        System.out.println("\n--- COMBAT PHASE ---");
        if (party == null || party.isEmpty()) {
            System.out.println("No one is here to fight!");
        } else {
            for (Character c : party) {
                c.performAction(); // Triggers the polymorphic combat action!
            }
        }
    }
    private void startTrainingMission() {
        System.out.println("\n--- SECT TRAINING GROUNDS ---");
        
        if (party == null || party.isEmpty()) {
            System.out.println("You have no cultivators in your sect. Add characters first!");
            return;
        }

        System.out.println("Select a cultivator to train:");
        for (int i = 0; i < party.size(); i++) {
            System.out.println((i + 1) + ". " + party.get(i).getName());
        }

        // We use a try-catch block here to handle invalid input safely, meeting a Week 4 goal.
        try {
            int choice = Utils.readInt(input, "Enter the number of the cultivator: ");
            
            if (choice > 0 && choice <= party.size()) {
                Character selectedChar = party.get(choice - 1);
                System.out.println("\n" + selectedChar.getName() + " enters seclusion to train...");
                
                // Trigger the state change
                selectedChar.cultivateQi();
            } else {
                System.out.println("Invalid selection. Training canceled.");
            }
        } catch (Exception e) {
            System.out.println("Invalid input detected. Please enter a valid number.");
            input.nextLine(); // clear the scanner buffer
        }
    }
}
