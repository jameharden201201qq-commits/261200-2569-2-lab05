public class Archer extends AbstractCharacter implements Marksman {
    private int ammoCount;
    private int maxAmmo;
    private double critPenetration;

    public Archer(String name) {
        super(name, 750.0, 30.0, 0.30, 0.05, 80.0, false);
        this.maxAmmo = 10;
        this.ammoCount = 10;
        this.critPenetration = 0.25;
    }

    @Override
    public void levelUp() {
        level++;
        maxHp += 80;
        maxDef += 5;
        speed += 10;
        criticalRate = Math.min(1.0, criticalRate + 0.02);
        critPenetration = Math.min(1.0, critPenetration + 0.02);
        currentHp = getMaxHP();
        currentDef = getMaxDefense();
        System.out.println(name + " leveled up to Lv." + level + "!");
    }

    @Override
    public int getAmmoCount() {
        return ammoCount;
    }

    @Override
    public double getCritPenetration() {
        return critPenetration;
    }

    @Override
    public boolean hasClearLineOfSight(RPGCharacter target) {
        return canTarget(target);
    }

    @Override
    public void snipe(RPGCharacter target) {
        if (!canTarget(target) || !hasClearLineOfSight(target)) return;
        if (ammoCount <= 0) {
            System.out.println(name + " is out of ammo! Needs to reload.");
            return;
        }
        ammoCount--;

        double weaponAtk;
        if (weapon != null) {
            weaponAtk = weapon.getBonusPhysicalAttack();
        } else {
            weaponAtk = 25.0;
        }

        double damage = (weaponAtk * 2.2) * calculateDamageMultiplier(target);
        System.out.println(name + " snipes " + target.getName() + "! (Ammo left: " + ammoCount + ")");
        if (target instanceof AbstractCharacter) {
            ((AbstractCharacter) target).receiveDamage(damage);
        }
    }

    public boolean canEquip(RPGCharacter wearer) {
        return wearer instanceof Marksman;
    }

    @Override
    public void reload() {
        ammoCount = maxAmmo;
        System.out.println(name + " reloaded quiver! (Ammo: " + ammoCount + "/" + maxAmmo + ")");
    }

    @Override
    public void basicAttack(RPGCharacter target) {
        if (!canTarget(target)) return;
        if (ammoCount <= 0) {
            reload();
            return;
        }
        ammoCount--;

        double weaponAtk;
        if (weapon != null) {
            weaponAtk = weapon.getBonusPhysicalAttack();
        } else {
            weaponAtk = 20.0;
        }

        double damage = weaponAtk * calculateDamageMultiplier(target);
        System.out.println(name + " shoots an arrow at " + target.getName() + "! (Ammo left: " + ammoCount + ")");
        if (target instanceof AbstractCharacter) {
            ((AbstractCharacter) target).receiveDamage(damage);
        }
        if (weapon != null) {
            weapon.onAttackEffect(this, target);
        }
    }
}