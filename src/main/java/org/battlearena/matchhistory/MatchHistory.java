package org.battlearena.matchhistory;

import org.battlearena.player.Player;
import org.battlearena.player.PlayerStatus;
import org.battlearena.turns.Turn;

import java.util.List;

public class MatchHistory {

    public String buildHistoryString(List<Player> players) {
        String winner = "";
        StringBuilder historyLine = new StringBuilder();
        for (Player player : players) {
            if (player.isHumanPlayer()) {
                historyLine.append("Player: ");
            } else {
                historyLine.append("Computer: ");
            }

            if (player.getPlayerStatus() == PlayerStatus.WINNER) {
                winner = player.getName();
            }

            historyLine.append(player.getName());
            historyLine.append(", ");
            historyLine.append(player.getPlayerCharacter().getClass().getSimpleName());
            historyLine.append(" | ");
        }

        if (winner.isBlank()) {
            historyLine.append("No one won!");
        } else {
            historyLine.append("Winner: ");
            historyLine.append(winner);
        }
        historyLine.append(" | ");
        historyLine.append("Number of turns: ");
        historyLine.append(Turn.getTurnCount());

        return historyLine.toString();
    }

    public void showMatchHistory(List<String> history) {
        for (int i = 0; i < history.size(); i++) {
            System.out.print(i + ". ");
            System.out.println(history.get(i));
        }
    }
}
