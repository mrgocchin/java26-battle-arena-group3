package org.battlearena.matchhistory;

import org.battlearena.player.Player;
import org.battlearena.player.PlayerStatus;
import org.battlearena.turns.Turn;

import java.util.List;

public class MatchHistory {

    public String buildMatchSummary(List<Player> players) {
        String winner = "";
        StringBuilder matchSummary = new StringBuilder();
        for (Player player : players) {
            if (player.isHumanPlayer()) {
                matchSummary.append("Player: ");
            } else {
                matchSummary.append("Computer: ");
            }

            if (player.getPlayerStatus() == PlayerStatus.WINNER) {
                winner = player.getName();
            }

            matchSummary.append(player.getName());
            matchSummary.append(", ");
            matchSummary.append(player.getPlayerCharacter().getClass().getSimpleName());
            matchSummary.append(" | ");
        }

        if (winner.isBlank()) {
            matchSummary.append("No one won!");
        } else {
            matchSummary.append("Winner: ");
            matchSummary.append(winner);
        }
        matchSummary.append(" | ");
        matchSummary.append("Number of turns: ");
        matchSummary.append(Turn.getTurnCount());

        return matchSummary.toString();
    }

    public void showMatchHistory(List<String> history) {
        if(history == null){
            System.out.println("History is empty.");
        } else {
                for (int i = 0; i < history.size(); i++) {
                    int rowCount = i + 1;
                    System.out.print(rowCount + ". ");
                    System.out.println(history.get(i));
                }
        }
    }
}
