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
    private boolean itemCreated = false;
    private boolean charactersAdded = false;
    private ArrayList<Mission> missions;

    /**
     * Constructs the game and prepares required resources.
     */
    public Game() {
        input = new Scanner(System.in);
        running = true;
        inventory = new ArrayList<>();
        party = new ArrayList<>();
        missions = new ArrayList<>();
        // Automatically add your ultimate mission when the game starts!
        missions.add(new Mission("Defeat the Enemy Sect"));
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
                viewPlayer();
                break;
            case 3:
                createItem();
                break;
            case 4:
                viewInventory();
                break;
            case 5: // Adds 2 pre-made NPCs to the Party
                addCharacter();
                break;
            case 6:
                viewCharacters();
                break;
            case 7:
                viewMissions(); // <-- Handles viewing the mission!
                break;
            case 8:	// This is a option that only shows up when you level up the character.
                if (isVillagerReady()) {
                    monsterCombat();
                } else {
                    startTrainingMission();
                }
                break;
            case 9:	// Resting restores all HP and SP values
                restParty();
                break;
            case 10: // Exit can end the program before it reaches the Game Over feature
                exitGame();
                break;
            default:
                System.out.println("Invalid choice. Please select a valid menu option.");
            }
        }
    } // <-- Closed the while loop and the start() method properly here!

    /**
     * Displays the main menu.
     */
    private void displayMenu() {
        System.out.println("\n========== MAIN MENU ==========");
        System.out.println("1. Create New Player");
        System.out.println("2. View Player Info");
        
        if (!itemCreated) {
            System.out.println("3. Create (1) Item");
        } else {
            System.out.println("3. --- Artifact Forged ---");
        }
        
        System.out.println("4. View Inventory");
        
        if (!charactersAdded) {
            System.out.println("5. Recruit Party Members");
        } else {
            System.out.println("5. --- Party Recruited ---");
        }
        
        System.out.println("6. View Party");
        System.out.println("7. View Missions");
        // The change in Menu once you do a certain action.
        if (isVillagerReady()) {
            System.out.println("8. Start Monster Combat");
        } else {
            System.out.println("8. Start Combat Training");
        }
        
        System.out.println("9. Rest and Recover");
        System.out.println("10. Exit");
        System.out.println("===============================");
    }

    /**
     * Creates a player if one does not already exist.
     */ //Player must be created before anything is available to the user.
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
     * Displays current player information.
     */ // This display is only for your created character
    private void viewPlayer() {
        if (player == null) {
            System.out.println("No player has been created yet.");
            return;
        }

        Utils.printHeader("PLAYER INFO");
        System.out.println("Name: " + player.getName());
        System.out.println("Level: " + player.getLevel());
        // Weapon/Item you create is added to your Character
        if (inventory.isEmpty()) {
            System.out.println("Weapon: None");
        } else {
            Item weapon = inventory.get(0);
            System.out.println("Weapon: " + weapon.getName() + " [+" + weapon.getPower() + " Power]");
        }
    }

    /**
     * Creates a new item and adds it to the inventory.
     */ // This is a power bonus you can add to your character
    private void createItem() {
        if (itemCreated) {
            System.out.println("You have already forged your artifact!");
            return;
        }

        String itemName = Utils.readNonEmptyString(input, "Enter item name: ");
        int itemPower = (int)(Math.random() * 91) + 10;
        
        Item newItem = new Item(itemName, itemPower);
        inventory.add(newItem);
        
        if (player != null) {
            player.setPower(player.getPower() + itemPower);
        }
        
        if (charactersAdded) {
            String mainName = (player != null) ? player.getName() : "Villager";
            for (Character c : party) {
                if (c.getName().equals(mainName)) {
                    c.setPower(c.getPower() + itemPower);
                }
            }
        }
        
        itemCreated = true;
        System.out.println("\nSuccessfully forged: " + itemName + " (Power Bonus: +" + itemPower + ")");
    }
    
    /**
     * Displays all items currently stored in the inventory ArrayList.
     */ //Shows the item you created with it's power value
    private void viewInventory() {
        Utils.printHeader("INVENTORY");
        if (inventory.isEmpty()) {
            System.out.println("Your inventory is currently empty.");
        } else {
            for (Item item : inventory) {
                System.out.println("- " + item.getName() + " [+" + item.getPower() + " Power]");
            }
        }
    }
    
    /**
     * Ends the game loop.
     */ // Ends the game before you reach the end.
    private void exitGame() {
        System.out.println("Exiting program. Thanks for playing.");
        running = false;
    }
    
    private void addCharacter() {
        if (charactersAdded) {
            System.out.println("You have already recruited your party!");
            return;
        }

        // Force the user to create a player first so the name is never "Villager" by accident!
        if (player == null) {
            System.out.println("You must create a player (Option 1) before recruiting your party!");
            return;
        }

        int startingPower = 10 + player.getPower();

        party.add(new SwordCultivator("Jian", 90));
        party.add(new DemonicCultivator("Mo", 85));
        party.add(new Character(player.getName(), startingPower)); // Uses the player's name directly!
        
        charactersAdded = true;
        System.out.println("Cultivators have been added to your party!");
    }
// view the whole party and their stats
    private void viewCharacters() {
        System.out.println("\n--- PARTY ROSTER ---");
        if (party == null || party.isEmpty()) {
            System.out.println("Your party is empty. Add characters first!");
        } else {
            for (Character c : party) {
                System.out.println(c.getSummary());
            }
        }
    }
// This was meant for an action, but moved to the ending to fit better.
    private void performCharacterAction() {
        System.out.println("\n--- COMBAT PHASE ---");
        if (party == null || party.isEmpty()) {
            System.out.println("No one is here to fight!");
        } else {
            for (Character c : party) {
                c.performAction();
            }
        }
    }
    // This is the quest line that will lead to the ending, ONLY if you train your character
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

        try {
            int choice = Utils.readInt(input, "Enter the number of the cultivator: ");
            
            if (choice > 0 && choice <= party.size()) {
                Character selectedChar = party.get(choice - 1);
                System.out.println("\n" + selectedChar.getName() + " enters seclusion to train...");
                
                selectedChar.cultivateQi();
            } else {
                System.out.println("Invalid selection. Training canceled.");
            }
        } catch (Exception e) {
            System.out.println("Invalid input detected. Please enter a valid number.");
            input.nextLine();
        }
    }
    // Mission is only for visuals
    private void viewMissions() {
        Utils.printHeader("ACTIVE MISSIONS");
        if (missions.isEmpty()) {
            System.out.println("No active missions.");
        } else {
            for (Mission m : missions) {
                System.out.println("- " + m.getTitle() + " [Status: In Progress]");
            }
        }
    }
    // Villager is a placeholder for Player made Character
    private boolean isVillagerReady() {
        String mainName = (player != null) ? player.getName() : "Villager";
        
        if (party != null) {
            for (Character c : party) {
                if (c.getName().equals(mainName) && c.getLevel() >= 2) {
                    return true;
                }
            }
        }
        return false;
    }
    // This is the ending of the game.
    private void monsterCombat() {
        System.out.println("\n--- MONSTER COMBAT ---");
        System.out.println("Your sect prepares for battle!");
        
        performCharacterAction();
        
        System.out.println("\nSuddenly, an ancient beast from the Divine Realm descends...");
        System.out.println("The enemy was too strong! Your entire sect has been wiped out.");
        System.out.println("\n========== GAME OVER ==========");
        
        running = false; 
    }
// Recovery feature so you can train as much as you want, until you trigger the ending.
    private void restParty() {
        System.out.println("\n--- SECT RECOVERY ---");
        if (party == null || party.isEmpty()) {
            System.out.println("There is no one here to rest.");
        } else {
            for (Character c : party) {
                c.rest();
            }
        }
    }
}