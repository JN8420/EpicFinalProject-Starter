public class Item {
    private String name;
    private String rarityTier; 

    public Item(String name, String rarityTier) {
        this.name = name;
        this.rarityTier = rarityTier;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getRarityTier() {
        return rarityTier;
    }

    public void setRarityTier(String rarityTier) {
        this.rarityTier = rarityTier;
    }
}