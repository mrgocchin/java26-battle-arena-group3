package org.battlearena.turns;

import org.battlearena.Prompter;
import org.battlearena.actions.Attack;
import org.battlearena.actions.Defend;
import org.battlearena.actions.Heal;
import org.battlearena.actions.specialskill.SpecialSkill;
import org.battlearena.exceptions.ExceededActionException;
import org.battlearena.exceptions.InvalidInputException;
import org.battlearena.player.Player;
import org.battlearena.actions.Actionable;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.TimeUnit;

import static org.battlearena.Main.LOG;

public class Turn {
    private static int turnCount = 0;
    private TurnType currentRound;
    private Player firstPlayer;
    private Player secondPlayer;

    private ArrayList<Actionable> performedActions;

    public Turn() {
        this.performedActions = new ArrayList<>();
        turnCount++;
        this.currentRound = TurnType.FIRST_ROUND;
    }

    public static int getTurnCount() {
        return turnCount;
    }

    public void setFirstPlayer(Player player) {
        firstPlayer = player;
    }

    public Player getFirstPlayer() {
        return firstPlayer;
    }

    public void setSecondPlayer(Player player) {
        secondPlayer = player;
    }

    public Player getSecondPlayer() {
        return secondPlayer;
    }

    public void addPerformedAction(Actionable action) {
        performedActions.add(action);
    }

    public void decreaseRounds() {
        if (currentRound == TurnType.FIRST_ROUND) {
            currentRound = TurnType.LAST_ROUND;
        } else if (currentRound == TurnType.LAST_ROUND) {
            currentRound = TurnType.OUT_OF_ROUNDS;
        }
    }

    public boolean isOutOfRounds() {
        return currentRound.isOutOfRounds();
    }

    public boolean play() {
        System.out.println(firstPlayer.getName() + " starts.");
        boolean isGameOver = false;

        while (!isOutOfRounds()) {
            try {
                isGameOver = turnActions(firstPlayer, secondPlayer);
                if (isGameOver) {
                    break;
                }
                isGameOver = turnActions(secondPlayer, firstPlayer);
                if (isGameOver) {
                    break;
                }
                decreaseRounds();
                if (!isOutOfRounds()) {
                    Prompter.promptConfirmNextActionRound();
                    System.out.println();
                } else {
                    TimeUnit.MILLISECONDS.sleep(3000);
                }
            } catch (ExceededActionException e) {
                // TODO this needs better handling
                System.out.println(e.getMessage());
            } catch (InterruptedException e) {
                LOG.warning("Error: Sleep interrupted");

            }
        }
        firstPlayer.resetActionCount();
        secondPlayer.resetActionCount();

        return isGameOver;
    }

    private boolean isGameOver() {
        Results results = new Results();

        return !results.alivePlayersCheck(new ArrayList<>(Arrays.asList(firstPlayer, secondPlayer)));
    }

    protected boolean turnActions(Player player, Player opponent) throws ExceededActionException {
        if (player.getHp() <= 0) {
            return true;
        }

        if (!player.hasRemainingActions()) {
            return false;
        }

        Actionable action = null;
        while (action == null) {
            if (currentRound == TurnType.LAST_ROUND && !player.hasAttackedThisTurn()) {
                if (player.isHumanPlayer()) {
                    System.out.println("Player " + player.getName() + " has not yet attacked in this turn, thus this is the only available action now.");
                }
                action = new Attack(player, opponent);
            }else{
                try {
                String input;
                if (player.isHumanPlayer()) {
                    input = Prompter.promptForAction(player.hasAttackedThisTurn());
                } else {
                    input = randomiseAction(player.hasAttackedThisTurn());
                }
                action = selectAction(input, player, opponent);
            } catch (InvalidInputException e) {
                System.out.println(e.getMessage());
                System.out.print("Do you want to quit? (Y/N): ");
                Prompter.promptQuitGame();
            }
        }

            
        }

        action.perform();

        System.out.println("> " + action.getActionSummary());
        printPlayerHealth();
        System.out.println();
        addPerformedAction(action);
        player.increaseActionCount();

        return isGameOver();
    }

    private void printPlayerHealth() {
        Player humanPlayer = getHumanPlayer();
        System.out.println(humanPlayer.getName() + ": " + humanPlayer.getHp() + "hp");

        Player computerPlayer = getComputerPlayer();
        System.out.println(computerPlayer.getName() + ": " + computerPlayer.getHp() + "hp");
    }

    private Player getHumanPlayer() {
        return firstPlayer.isHumanPlayer() ? firstPlayer : secondPlayer;
    }

    private Player getComputerPlayer() {
        return firstPlayer.isHumanPlayer() ? secondPlayer : firstPlayer;
    }

    public Actionable selectAction(String input, Player player, Player opponent) throws InvalidInputException, ExceededActionException {
        switch (input.toLowerCase().trim()) {
            case "attack":
                if (player.hasAttackedThisTurn()) {
                    throw new ExceededActionException("You have already attacked this turn! Please select a different action.");
                }
                return new Attack(player, opponent);
            case "defend":
                return new Defend(player, opponent);
            case "heal":
                return new Heal(player);
            case "special":
                return new SpecialSkill(player, opponent);
            default:
                throw new InvalidInputException("Sorry, we don't have such an action. Please type either of: Attack, Defend, Heal or Special");
        }
    }

    public String randomiseAction(boolean excludeAttack) {
        List<String> actions = new ArrayList<>();
        if (!excludeAttack) {
            actions.add("attack");
        }
        actions.add("heal");
        actions.add("defend");
        actions.add("special");

        Collections.shuffle(actions);

        return actions.getFirst();
    }
}
