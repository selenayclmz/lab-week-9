
package gamecharactersystem;
import java.util.ArrayList;

public class Team {
    private ArrayList<GameCharacter> members;

    public Team() {
        this.members = new ArrayList<>();
    }

    public boolean addCharacter(GameCharacter character) {
        if (character == null) {
            return false;
        }
        if (findByName(character.getName()) != null) {
            System.out.println("Warning: Character '" + character.getName() + "' is already in the team. Duplicate names are not allowed.");
            return false;
        }
        members.add(character);
        return true;
    }

    public GameCharacter findByName(String name) {
        if (name == null) {
            return null;
        }
        for (GameCharacter member : members) {
            if (member.getName().equalsIgnoreCase(name)) {
                return member;
            }
        }
        return null;
    }

    public boolean removeCharacter(String name) {
        GameCharacter target = findByName(name);
        if (target != null) {
            members.remove(target);
            System.out.println(target.getName() + " has been removed from the team.");
            return true;
        }
        System.out.println("Character '" + name + "' not found in the team.");
        return false;
    }

    public void attackAll(GameCharacter target) {
        if (target == null || !target.isAlive()) {
            System.out.println("Target cannot be attacked.");
            return;
        }
        for (GameCharacter member : members) {
            if (member.isAlive() && member instanceof Attacker) {
                if (!target.isAlive()) {
                    break;
                }
                int damageDealt = ((Attacker) member).attack(target);
                System.out.println(member.getName() + " attacks " + target.getName() + " for " + damageDealt + " damage! (" + target.getName() + " HP: " + target.getHealth() + "/" + target.getMaxHealth() + ")");
            }
        }
    }

    public void healTeam() {
        for (GameCharacter member : members) {
            if (member.isAlive() && member instanceof Supporter) {
                GameCharacter lowestHealthMember = null;
                double lowestRatio = Double.MAX_VALUE;

                for (GameCharacter candidate : members) {
                    if (candidate.isAlive()) {
                        double ratio = (double) candidate.getHealth() / candidate.getMaxHealth();
                        if (ratio < lowestRatio) {
                            lowestRatio = ratio;
                            lowestHealthMember = candidate;
                        }
                    }
                }

                if (lowestHealthMember != null) {
                    int restored = ((Supporter) member).heal(lowestHealthMember);
                    if (restored > 0) {
                        System.out.println(member.getName() + " heals " + lowestHealthMember.getName() + " for " + restored + " HP! (" + lowestHealthMember.getName() + " HP: " + lowestHealthMember.getHealth() + "/" + lowestHealthMember.getMaxHealth() + ")");
                    }
                }
            }
        }
    }

    public int getTotalPower() {
        int totalPower = 0;
        for (GameCharacter member : members) {
            if (member.isAlive()) {
                totalPower += member.calculatePower();
            }
        }
        return totalPower;
    }

    public void displayTeam() {
        System.out.println("--------------------------------------------------------------------------------");
        System.out.println("TEAM ROSTER (Total Alive Power: " + getTotalPower() + ")");
        System.out.println("--------------------------------------------------------------------------------");
        if (members.isEmpty()) {
            System.out.println("No members in the team.");
        } else {
            for (GameCharacter member : members) {
                System.out.println(member.getCharacterInfo());
            }
        }
        System.out.println("--------------------------------------------------------------------------------");
    }
}