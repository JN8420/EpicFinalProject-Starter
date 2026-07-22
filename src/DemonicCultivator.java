public class DemonicCultivator extends Character {

	// The constructor must match the parent's requirements (name and power)
    public DemonicCultivator(String name, int power) {
        // 'super' passes these values up to Character.java to be stored
    	super(name, power);
    }
// Final Attack
    @Override
    public void performAction() {
        System.out.println(getName() + " readys a demonic fireball!");
    }
    //NPC Stats
    @Override
    public String getSummary() {
        return "Demonic Cultivator: " + getName() + " | Level: " + getLevel() + " | Spiritual Power: " + getPower() + " | Weapon: Demon Staff | HP: " + getHp() + " | SP: " + getSp() + " | XP: " + getXp();
    }
}