public class BasicHelmet implements Helmet {
    private String itemName;
    private int enhanceLevel;
    private double bonusCritRate;

    public BasicHelmet(String itemName, double bonusCritRate) {
        this.itemName = itemName;
        this.bonusCritRate = bonusCritRate;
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
        bonusCritRate = Math.min(1.0, bonusCritRate + 0.01);
        System.out.println(itemName + " enhanced to +" + enhanceLevel + "!");
    }

    @Override
    public boolean canEquip(RPGCharacter wearer) {
        return wearer != null;
    }

    @Override
    public double getBonusCritRate() {
        return bonusCritRate;
    }
}