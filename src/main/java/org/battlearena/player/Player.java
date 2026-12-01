package org.battlearena.player;

import org.battlearena.characters.Character;
import org.battlearena.exceptions.ExceededActionException;

import java.util.HashMap;
import java.util.Map;

public class Player {
    private static final int ACTIONS_COUNT_MAX = 2;
    private String name;
    private int hp;
    private Character playerCharacter;
    private boolean defending = false;
    private boolean hasAttackedThisTurn = false;
    private PlayerStatus playerStatus = PlayerStatus.PLAYING;
    private boolean isHumanPlayer = false;
    private int actionCount = 0;
    //playerStatus enum instead of isAlive, so only one status at the time is possible.

    public Player(String name, Character playerCharacter) {
        this.name = name;
        this.playerCharacter = playerCharacter;
        this.hp = playerCharacter.getMaxHp();
    }

    public int getHp() {
        return this.hp;
    }

    public void setHp(int hp) {
        this.hp = hp;
    }

    public void setHasAttackedThisTurn(boolean hasAttackedThisTurn) {
        this.hasAttackedThisTurn = hasAttackedThisTurn;
    }

    public boolean hasAttackedThisTurn() {
        return hasAttackedThisTurn;
    }

    public PlayerStatus getPlayerStatus() {
        return playerStatus;
    }

    public void setPlayerStatus(PlayerStatus playerStatus) {
        this.playerStatus = playerStatus;
    }

    public boolean isHumanPlayer() {
        return isHumanPlayer;
    }

    public void setIsHuman() {
        isHumanPlayer = true;
    }

    public String winnerMessage() {
        return """
                You won!
                
                You stand over the dead body of your opponent. You're still high on adrenaline, breathing fast.
                You can hardly believe it's over, and that you live to see another day, another battle ...""";
    }

    public String gameOverMessage() {
        return """
                You lost!
                
                Birds are already flocking around your dead body, which is still warm. Better fortune next time!""";
    }

    public Character getPlayerCharacter() {
        return this.playerCharacter;
    }

    public void setDefending() {
        this.defending = true;
    }

    public void setNotDefending() {
        this.defending = false;
    }

    public boolean isDefending() {
        return this.defending;
    }

    public String getName() {
        return name;
    }

    public void increaseActionCount() throws ExceededActionException {
        if (actionCount >= ACTIONS_COUNT_MAX) {
            throw new ExceededActionException("You have already used your two actions, and cannot do anything else until your next turn.");
        }
        actionCount++;
    }

    public void resetActionCount() {
        actionCount = 0;
    }

    public boolean hasRemainingActions() {
        return actionCount < ACTIONS_COUNT_MAX;
    }

    public int getActionCount() {
        return actionCount;
    }

    public String displayPlayerStatusInfo() {
        String playerStatusInfo = "The "
                + (this.getPlayerCharacter().getClass().getSimpleName()) +
                " played by " + this.getName() +
                " has " + this.getHp() + "HP.";

        return playerStatusInfo;
    }
}
