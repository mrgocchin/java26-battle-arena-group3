package org.battlearena.player;

import org.battlearena.Prompter;
import org.battlearena.characters.Character;
import org.battlearena.characters.mage.Mage;
import org.battlearena.characters.necromancer.Necromancer;
import org.battlearena.characters.warrior.Warrior;

import java.util.*;

public class CharacterCreator {

    private Scanner scanner;
    private Random random;
    private ArrayList<Player> players;
    private ArrayList<Character> availableCharacters;

    public CharacterCreator(Scanner scanner) {
        this.scanner = scanner;
        this.random = new Random();
        this.players = new ArrayList<>();
        this.availableCharacters = new ArrayList<>();
        availableCharacters.add(new Warrior());
        availableCharacters.add(new Mage());
        availableCharacters.add(new Necromancer());
    }

    public void addPlayer(Player player) {
        players.add(player);
    }

    private Player getComputerPlayer() {
        Character computerCharacter = getComputerPlayerCharacter();
        System.out.println("The computer got the character: " + computerCharacter.getClass().getSimpleName());
        return new Player(randomisedComputerName(), computerCharacter);
    }

    private String randomisedComputerName() {
        List<String> names = new ArrayList<>();
        names.add("HAL 9000");
        names.add("Hex");
        names.add("Skynet");
        names.add("J.A.R.V.I.S.");
        names.add("V'ger");

        Collections.shuffle(names);

        return names.getFirst();
    }

    private Character getComputerPlayerCharacter() {
        int randomNumber = random.nextInt(3);
        if (randomNumber == 0) {
            return new Warrior();
        } else if (randomNumber == 1) {
            return new Mage();
        } else {
            return new Necromancer();
        }
    }

    private Player getHumanPlayer() {
        System.out.print("Enter your name: ");
        String name = scanner.nextLine();
        Character selectedCharacter = null;
        while (selectedCharacter == null) {
            System.out.print("Your choice of character? (Warrior/ Mage / Necromancer): ");
            if (scanner.hasNextLine()) {
                String chosenCharacter = scanner.nextLine();
                for (Character c : availableCharacters) {
                    if (chosenCharacter.trim().equalsIgnoreCase(c.getClass().getSimpleName())) {
                        System.out.println("You have chosen the character " + c.getClass().getSimpleName() + " and your name is: " + name);
                        selectedCharacter = c;
                        break;
                    }
                }
            }
            if (selectedCharacter == null) {
                System.out.println("You have to type in a valid character, do you want to quit? (Y/N)");
                Prompter.promptQuitGame();
            }
        }
        Player humanPlayer = new Player(name, selectedCharacter);
        humanPlayer.setIsHuman();
        return humanPlayer;
    }

    public ArrayList<Player> getPlayers() {
        if (players.isEmpty()) {
            addPlayer(getHumanPlayer());
            addPlayer(getComputerPlayer());
        }
        return players;
    }
}
