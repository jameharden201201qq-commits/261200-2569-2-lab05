public class BasicAmulet implements Amulet {
    private String itemName;
    private int enhanceLevel;
    private double bonusStat;

    public BasicAmulet(String itemName, double bonusStat) {
        this.itemName = itemName;
        this.bonusStat = bonusStat;
        this.enhanceLevel = 0;
    }

    @Override
    public String getItemName() {
        return itemName;
    }

    @Override
    public int getEnhanceLevel() {
        return enhanceLevel;
    }

    @Override
    public void enhance() {
        enhanceLevel++;
        bonusStat += 5.0;
        System.out.println(itemName + " enhanced to +" + enhanceLevel + "!");
    }

    @Override
    public boolean canEquip(RPGCharacter wearer) {
        return wearer != null;
    }

    @Override
    public double getBonusStat() {
        return bonusStat;
    }
}