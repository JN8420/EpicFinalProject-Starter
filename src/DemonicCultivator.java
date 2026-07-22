public class DemonicCultivator extends Character {

	// The constructor must match the parent's requirements (name and power)
    public DemonicCultivator(String name, int power) {
        // 'super' passes these values up to Character.java to be stored
    	super(name, power);
    }

    @Override
    public void performAction() {
        System.out.println(getName() + " absorbs ambient spiritual energy using forbidden arts!");
    }
    @Override
    public String getSummary() {
        return "Demonic Cultivator: " + getName() + " | Forbidden Power: " + getPower() + " | Weapon: Demon Staff | HP: " + getHp() + " | SP: " + getSp() + " | XP: " + getXp();
    }
}