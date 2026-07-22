public class SwordCultivator extends Character {
    
    // The constructor must match the parent's requirements (name and power)
    public SwordCultivator(String name, int power) {
        // 'super' passes these values up to Character.java to be stored
        super(name, power);
    }

    @Override
    public void performAction() {
        System.out.println(getName() + " summons a spiritual sword array!");
    }
    @Override
    public String getSummary() {
        return "Sword Cultivator: " + getName() + " | Level: " + getLevel() + " | Spiritual Power: " + getPower() + " | Weapon: Flying Sword | HP: " + getHp() + " | SP: " + getSp() + " | XP: " + getXp();
    }
    
}