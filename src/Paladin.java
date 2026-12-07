import java.util.List;

public class Paladin extends AbstractCharacter implements Tank {
    private double blockChance;

    public Paladin(String name) {
        super(name, 1200.0, 80.0, 0.05, 0.25, 35.0, true);
        this.blockChance = 0.20;
    }

    @Override
    public void levelUp() {
        level++;
        maxHp += 200;
        maxDef += 20;
        speed += 3;
        blockChance = Math.min(0.75, blockChance + 0.02);
        currentHp = getMaxHP();
        currentDef = getMaxDefense();
        System.out.println(name + " leveled up to Lv." + level + "!");
    }

    @Override
    public double getBlockChance() {
        return blockChance;
    }

    @Override
    public void taunt(List<RPGCharacter> enemies) {
        System.out.println(name + " uses Taunt to draw enemy attention!");
    }

    @Override
    public void shieldWall() {
        double bonus = getMaxDefense() * 0.5;
        modifyDefense(bonus);
        System.out.println(name + " raises Shield Wall! Defense increased to " + currentDef);
    }

    @Override
    public void dashToTarget(RPGCharacter target) {
        if (canTarget(target)) {
            System.out.println(name + " dashes forward to engage " + target.getName() + "!");
        }
    }

    public boolean canEquip(RPGCharacter wearer) {
        return wearer instanceof Tank;
    }


    @Override
    public void guardStance() {
        modifyDefense(15);
        System.out.println(name + " enters Guard Stance! (+15 Defense)");
    }

    @Override
    public void basicAttack(RPGCharacter target) {
        if (!canTarget(target)) return;

        double weaponAtk;
        if (weapon != null) {
            weaponAtk = weapon.getBonusPhysicalAttack();
        } else {
            weaponAtk = 10.0;
        }

        double damage = (getMaxDefense() * 0.5 + weaponAtk) * calculateDamageMultiplier(target);
        System.out.println(name + " strikes " + target.getName() + " with a holy shield!");
        if (target instanceof AbstractCharacter) {
            ((AbstractCharacter) target).receiveDamage(damage);
        }
        if (weapon != null) {
            weapon.onAttackEffect(this, target);
        }
    }
}