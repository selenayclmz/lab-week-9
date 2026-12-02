/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package gamecharactersystem;

/**
 *
 * @author selenay
 */
public class GameCharacterSystem {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {System.out.println("=== 1. INITIALIZING TEAM & ENEMY ===");
        Team team = new Team();

        Warrior warrior = new Warrior("Arthur", 10, 150, 10);
        Mage mage = new Mage("Merlin", 12, 100, 60);
        Healer healer = new Healer("Elena", 10, 110, 25);

        team.addCharacter(warrior);
        team.addCharacter(mage);
        team.addCharacter(healer);

        Warrior golem = new Warrior("Golem", 15, 300, 12);

        team.displayTeam();
        System.out.println("Enemy: " + golem.getCharacterInfo());

        System.out.println("\n=== 2. BATTLE SIMULATION: ROUND 1 ===");
        System.out.println("-- Team attacks Golem --");
        team.attackAll(golem);

        System.out.println("\n-- Golem counterattacks --");
        int dmg1 = golem.attack(warrior);
        System.out.println(golem.getName() + " attacks " + warrior.getName() + " for " + dmg1 + " damage!");
        int dmg2 = golem.attack(mage);
        System.out.println(golem.getName() + " attacks " + mage.getName() + " for " + dmg2 + " damage!");

        System.out.println("\n-- Team heals itself --");
        team.healTeam();

        System.out.println("\n=== 3. BATTLE SIMULATION: ROUND 2 ===");
        System.out.println("-- Team attacks Golem --");
        team.attackAll(golem);

        System.out.println("\n-- Golem counterattacks --");
        int dmg3 = golem.attack(healer);
        System.out.println(golem.getName() + " attacks " + healer.getName() + " for " + dmg3 + " damage!");

        System.out.println("\n-- Team heals itself --");
        team.healTeam();

        System.out.println("\n=== 4. TEAM MANAGEMENT & SEARCH ===");
        GameCharacter found = team.findByName("Merlin");
        System.out.println("Search result for 'Merlin': " + (found != null ? found.getCharacterInfo() : "Not found"));

        team.removeCharacter("Arthur");
        team.displayTeam();

        System.out.println("\n=== 5. TESTING INVALID INPUTS ===");
        Mage duplicateMage = new Mage("Merlin", 5, 90, 40);
        team.addCharacter(duplicateMage);

        Warrior invalidCharacter = new Warrior("Glitch", 150, -50, 8);
        System.out.println("Created with fallback defaults: " + invalidCharacter.getCharacterInfo());
    }
}
