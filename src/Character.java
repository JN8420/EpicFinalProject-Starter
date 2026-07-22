/**
 * Represents a character in the game.
 * 
 * Programmers will expand this class in later weeks.
 */
public class Character {
    
    private String name;
    private int power;
    private int hp;
    private int sp; // Spirit Power (Qi)
    private int xp;

    public Character(String name, int power) {
        this.name = name;
        this.power = power;
        this.hp = 100;
        this.sp = 50;
        this.xp = 0;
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
    public void setName(String name) {
        this.name = name;
    }

    public void setPower(int power) {
        this.power = power;
    }

    public String getSummary() {
        return "Character: " + name + " | Power: " + power + " | HP: " + hp + " | SP: " + sp + " | XP: " + xp;
    }
    
    public void performAction() {
        System.out.println(name + " circulates basic spiritual energy.");
    }

    public void cultivateQi() {
        if (this.sp >= 10) {
            this.sp -= 10;
            this.xp += 25;
            System.out.println(this.name + " circulates their Qi. SP decreased by 10. XP increased by 25!");
        } else {
            System.out.println(this.name + " does not have enough Spirit Power to cultivate right now.");
        }
    }
}