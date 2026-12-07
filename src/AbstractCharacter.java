public abstract class AbstractCharacter implements RPGCharacter {
    protected String name;
    protected int level;
    protected double maxHp;
    protected double currentHp;
    protected double maxDef;
    protected double currentDef;
    protected double criticalRate;
    protected double criticalResistance;
    protected double speed;
    protected boolean frontRow;

    protected MainWeapon weapon;
    protected Armor armor;
    protected Boots boots;
    protected Helmet helmet;
    protected Amulet amulet;

    public AbstractCharacter(String name, double maxHp, double maxDef, double criticalRate, double criticalResistance, double speed, boolean frontRow) {
        this.name = name;
        this.maxHp = maxHp;
        this.currentHp = maxHp;
        this.maxDef = maxDef;
        this.currentDef = maxDef;
        this.criticalRate = criticalRate;
        this.criticalResistance = criticalResistance;
        this.speed = speed;
        this.level = 1;
        this.frontRow = frontRow;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public int getLevel() {
        return level;
    }

    @Override
    public double getMaxHP() {
        double bonusHp = 0;
        if (armor != null) {
            bonusHp = armor.getBonusHp();
        }
        return maxHp + bonusHp;
    }

    @Override
    public double getCurrentHP() {
        return currentHp;
    }

    @Override
    public double getMaxDefense() {
        double bonusDef = 0;
        if (armor != null) {
            bonusDef = armor.getBonusDef();
        }
        return maxDef + bonusDef;
    }

    @Override
    public double getCurrentDefense() {
        return currentDef;
    }

    @Override
    public double getCriticalRate() {
        double bonusCrit = 0;
        if (helmet != null) {
            bonusCrit = helmet.getBonusCritRate();
        }
        return Math.min(1.0, criticalRate + bonusCrit);
    }

    @Override
    public double getCriticalResistance() {
        double bonusCritRes = 0;
        if (armor != null) {
            bonusCritRes = armor.getBonusCritResistance();
        }
        return Math.min(1.0, criticalResistance + bonusCritRes);
    }

    @Override
    public double getSpeed() {
        double bonusSpeed = 0;
        if (boots != null) {
            bonusSpeed = boots.getSpeedBonus();
        }
        return speed + bonusSpeed;
    }

    @Override
    public boolean isFrontRow() {
        return frontRow;
    }


    @Override
    public void equip(Equipment item) {
        if (!item.canEquip(this)) {
            System.out.println(name + " cannot equip " + item.getItemName());
            return;
        }
        if (item instanceof MainWeapon) {
            this.weapon = (MainWeapon) item;
        } else if (item instanceof Armor) {
            this.armor = (Armor) item;
        } else if (item instanceof Helmet) {
            this.helmet = (Helmet) item;
        } else if (item instanceof Boots) {
            this.boots = (Boots) item;
        } else if (item instanceof Amulet) {
            this.amulet = (Amulet) item;
        }
    }

    @Override
    public void unequipWeapon() { this.weapon = null; }

    @Override
    public void unequipArmor() { this.armor = null; }

    @Override
    public void unequipHelmet() { this.helmet = null; }

    @Override
    public void unequipBoots() { this.boots = null; }

    @Override
    public void unequipAmulet() { this.amulet = null; }

    @Override
    public MainWeapon getEquippedWeapon() { return weapon; }

    @Override
    public Armor getEquippedArmor() { return armor; }

    @Override
    public Helmet getEquippedHelmet() { return helmet; }

    @Override
    public Boots getEquippedBoots() { return boots; }

    @Override
    public Amulet getEquippedAmulet() { return amulet; }

    @Override
    public boolean canTarget(RPGCharacter target) {
        return target != null && target.getCurrentHP() > 0;
    }

    @Override
    public double calculateDamageMultiplier(RPGCharacter target) {
        if (this.isFrontRow() && !target.isFrontRow()) {
            return 0.5;
        }
        return 1.0;
    }

    public void receiveDamage(double damage) {
        double mitigated = (armor != null) ? armor.mitigateDamage(damage) : damage;
        double finalDamage = Math.max(1.0, mitigated - currentDef);
        currentHp = Math.max(0.0, currentHp - finalDamage);
        System.out.println(name + " took " + finalDamage + " damage! (HP: " + currentHp + "/" + getMaxHP() + ")");
    }

    public void heal(double amount) {
        currentHp = Math.min(getMaxHP(), currentHp + amount);
        System.out.println(name + " recovered " + amount + " HP! (HP: " + currentHp + "/" + getMaxHP() + ")");
    }

    public void modifyDefense(double amount) {
        currentDef = Math.max(0.0, currentDef + amount);
    }
}