public class BasicBoots implements Boots {
    private String itemName;
    private int enhanceLevel;
    private double speedBonus;

    public BasicBoots(String itemName, double speedBonus) {
        this.itemName = itemName;
        this.speedBonus = speedBonus;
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
        speedBonus += 3.0;
        System.out.println(itemName + " enhanced to +" + enhanceLevel + "!");
    }

    @Override
    public boolean canEquip(RPGCharacter wearer) {
        return wearer != null;
    }

    @Override
    public double getSpeedBonus() {
        return speedBonus;
    }
}