/**
 * Represents a character in the game.
 * 
 * Programmers will expand this class in later weeks.
 */
// Stats for every character
public class Character {
    
    private String name;
    private int power;
    private int hp;
    private int sp; // Spirit Power (Qi)
    private int xp;
    private int level;

    public Character(String name, int power) {
        this.name = name;
        this.power = power;
        this.hp = 100;
        this.sp = 50;
        this.xp = 0;
        this.level = 1;
    }

    public String getName() {
        return name;
        
    }

    public int getPower() {
        return power;
    }
    public int getHp() {
        return hp;
    }

    public int getSp() {
        return sp;
    }

    public int getXp() {
        return xp;
    }
    public int getLevel() {
        return level;
    }
    public void setName(String name) {
        this.name = name;
    }

    public void setPower(int power) {
        this.power = power;
    }

    public String getSummary() {
        return "Character: " + name + " | Level: " + level + " | Power: " + power + " | HP: " + hp + " | SP: " + sp + " | XP: " + xp;
    }
    
    public void performAction() {
        System.out.println(name + " circulates spiritual energy to attck!");
    }
// Training cost
    public void cultivateQi() {
        if (this.sp >= 10 && this.hp > 5) {
            this.sp -= 10; // SP cost to train
            this.hp -= 5; // The new HP hit when training
            this.xp += 50; // Increased to 50 so you can test leveling up faster!
            System.out.println(this.name + " circulates their Qi. SP -10, HP -5, XP +50!");
            
         // Check for Level Up!
            if (this.xp >= 100) {
                this.level++;
                this.xp -= 100; // Keep any leftover XP
                
                // The Breakthrough stat boosts!
                this.power += 10;
                this.hp += 10;
                this.sp += 10;
                
                System.out.println("*** BREAKTHROUGH! " + this.name + " has reached Level " + this.level + "! ***");
                System.out.println("Stats increased! Power +10 | Max HP +10 | Max SP +10");
            }
        } else {
            System.out.println(this.name + " is too exhausted to cultivate. Rest first!");
        }
    }
    // Rest option to full recover all characters
    public void rest() {
        this.hp = 100;
        this.sp = 50;
        System.out.println(this.name + " rested and fully recovered their HP and SP!");
    }
}