
package gamecharactersystem;

public class Healer extends GameCharacter implements Supporter {
    private int healAmount;

    public Healer(String name, int level, int maxHealth, int healAmount) {
        super(name, level, maxHealth);
        this.healAmount = Math.max(0, healAmount);
    }

    public int getHealAmount() {
        return healAmount;
    }

    @Override
    public int calculatePower() {
        return getLevel() * 5 + healAmount;
    }

    @Override
    public int heal(GameCharacter target) {
        if (!isAlive() || target == null || !target.isAlive()) {
            return 0;
        }
        int totalHeal = healAmount + getLevel();
        return target.restoreHealth(totalHeal);
    }

    @Override
    public String getCharacterInfo() {
        return String.format(
            "[Healer]  Name: %s | Level: %d | HP: %d/%d | HealAmount: %d | Power: %d | Status: %s",
            getName(), getLevel(), getHealth(), getMaxHealth(), healAmount, calculatePower(),
            isAlive() ? "Alive" : "Defeated"
        );
    }
}
