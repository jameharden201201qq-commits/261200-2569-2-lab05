public class BasicWeapon implements MainWeapon {
    private String itemName;
    private int enhanceLevel;
    private double bonusPhysicalAttack;
    private double bonusHealPower;

    public BasicWeapon(String itemName, double bonusPhysicalAttack, double bonusHealPower) {
        this.itemName = itemName;
        this.bonusPhysicalAttack = bonusPhysicalAttack;
        this.bonusHealPower = bonusHealPower;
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
        bonusPhysicalAttack += 10.0;
        bonusHealPower += 10.0;
        System.out.println(itemName + " enhanced to +" + enhanceLevel + "!");
    }

    @Override
    public boolean canEquip(RPGCharacter wearer) {
        return wearer != null;
    }

    @Override
    public double getBonusPhysicalAttack() {
        return bonusPhysicalAttack;
    }

    @Override
    public double getBonusHealPower() {
        return bonusHealPower;
    }

    @Override
    public void onAttackEffect(RPGCharacter attacker, RPGCharacter target) {
        if (enhanceLevel >= 3) {
            System.out.println(itemName + " emits a sharp aura!");
        }
    }
}