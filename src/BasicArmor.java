public class BasicArmor implements Armor {
    private String itemName;
    private int enhanceLevel;
    private double bonusHp;
    private double bonusDef;
    private double bonusCritResistance;

    public BasicArmor(String itemName, double bonusHp, double bonusDef, double bonusCritResistance) {
        this.itemName = itemName;
        this.bonusHp = bonusHp;
        this.bonusDef = bonusDef;
        this.bonusCritResistance = bonusCritResistance;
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
        bonusHp += 50.0;
        bonusDef += 5.0;
        System.out.println(itemName + " enhanced to +" + enhanceLevel + "!");
    }

    @Override
    public boolean canEquip(RPGCharacter wearer) {
        return wearer != null;
    }

    @Override
    public double getBonusHp() {
        return bonusHp;
    }

    @Override
    public double getBonusDef() {
        return bonusDef;
    }

    @Override
    public double getBonusCritResistance() {
        return bonusCritResistance;
    }

    @Override
    public double mitigateDamage(double incomingDamage) {
        double reduction = enhanceLevel * 2.0;
        if (incomingDamage > reduction) {
            return incomingDamage - reduction;
        } else {
            return 0.0;
        }
    }
}