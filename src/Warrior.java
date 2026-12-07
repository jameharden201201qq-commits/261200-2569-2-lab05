public class Warrior extends AbstractCharacter implements Fighter {
    private double physicalAttack;

    public Warrior(String name) {
        super(name, 950.0, 50.0, 0.15, 0.10, 50.0, true);
        this.physicalAttack = 110.0;
    }

    @Override
    public void levelUp() {
        level++;
        maxHp += 130;
        maxDef += 12;
        speed += 5;
        physicalAttack += 15;
        currentHp = getMaxHP();
        currentDef = getMaxDefense();
        System.out.println(name + " leveled up to Lv." + level + "!");
    }

    @Override
    public double getPhysicalAttack() {
        double bonus = (weapon != null) ? weapon.getBonusPhysicalAttack() : 0.0;
        return physicalAttack + bonus;
    }

    @Override
    public void heavySlash(RPGCharacter target) {
        if (!canTarget(target)) return;
        double damage = (getPhysicalAttack() * 1.8) * calculateDamageMultiplier(target);
        System.out.println(name + " unleashes Heavy Slash on " + target.getName() + "!");
        if (target instanceof AbstractCharacter) {
            ((AbstractCharacter) target).receiveDamage(damage);
        }
    }

    @Override
    public void battleCry() {
        physicalAttack += 20;
        System.out.println(name + " roars Battle Cry! Physical Attack increased to " + getPhysicalAttack());
    }

    @Override
    public void dashToTarget(RPGCharacter target) {
        if (canTarget(target)) {
            System.out.println(name + " charges aggressively at " + target.getName() + "!");
        }
    }

    public boolean canEquip(RPGCharacter wearer) {
        return wearer instanceof Fighter;
    }

    @Override
    public void guardStance() {
        modifyDefense(10);
        System.out.println(name + " enters Guard Stance! (+10 Defense)");
    }

    @Override
    public void basicAttack(RPGCharacter target) {
        if (!canTarget(target)) return;
        double damage = getPhysicalAttack() * calculateDamageMultiplier(target);
        System.out.println(name + " slashes " + target.getName() + "!");
        if (target instanceof AbstractCharacter) {
            ((AbstractCharacter) target).receiveDamage(damage);
        }
        if (weapon != null) {
            weapon.onAttackEffect(this, target);
        }
    }
}