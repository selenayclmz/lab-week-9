
package gamecharactersystem;

public class Mage extends GameCharacter implements Attacker, Supporter {
    private int mana;

    public Mage(String name, int level, int maxHealth, int mana) {
        super(name, level, maxHealth);
        this.mana = Math.max(0, mana);
    }

    public int getMana() {
        return mana;
    }

    @Override
    public int calculatePower() {
        return getLevel() * 8 + mana;
    }

    @Override
    public int attack(GameCharacter target) {
        if (!isAlive() || target == null || !target.isAlive()) {
            return 0;
        }
        if (mana < 20) {
            System.out.println(getName() + " does not have enough mana to attack! (Current mana: " + mana + ")");
            return 0;
        }
        int currentPower = calculatePower();
        mana -= 20;
        int damage = currentPower / 3;
        return target.takeDamage(damage);
    }

    @Override
    public int heal(GameCharacter target) {
        if (!isAlive() || target == null || !target.isAlive()) {
            return 0;
        }
        if (mana < 15) {
            System.out.println(getName() + " does not have enough mana to heal! (Current mana: " + mana + ")");
            return 0;
        }
        mana -= 15;
        int healAmount = getLevel() * 2;
        return target.restoreHealth(healAmount);
    }

    @Override
    public String getCharacterInfo() {
        return String.format(
            "[Mage]    Name: %s | Level: %d | HP: %d/%d | Mana: %d | Power: %d | Status: %s",
            getName(), getLevel(), getHealth(), getMaxHealth(), mana, calculatePower(),
            isAlive() ? "Alive" : "Defeated"
        );
    }
}