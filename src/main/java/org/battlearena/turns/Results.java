package org.battlearena.turns;

import org.battlearena.player.Player;
import org.battlearena.player.PlayerStatus;

import java.util.ArrayList;

public class Results {

    public boolean alivePlayersCheck(ArrayList<Player> players) {
        boolean arePlayersAlive = true;
        for (Player player : players) {
            if (player.getHp() <= 0) {
                arePlayersAlive = false;
                break;
            }
        }
        return arePlayersAlive;
    }

    public String assignWinner(ArrayList<Player> players) {
        StringBuilder endGameMessage = new StringBuilder();
        endGameMessage.append("G A M E   O V E R\n");

        boolean hasAWinner = false;
        for (Player player : players) {
            if (player.getHp() <= 0) {
                player.setPlayerStatus(PlayerStatus.LOSER);
            }
        }
        for (Player player : players) {
            if (player.getPlayerStatus() != PlayerStatus.LOSER) {
                player.setPlayerStatus(PlayerStatus.WINNER);
                hasAWinner = true;
            }
        }

        for (Player player : players) {
            if (player.isHumanPlayer()) {
                if (player.getPlayerStatus() == PlayerStatus.WINNER) {
                    endGameMessage.append(player.winnerMessage());
                } else if (player.getPlayerStatus() == PlayerStatus.LOSER && hasAWinner) {
                    endGameMessage.append(player.gameOverMessage());
                }
            }
        }

        if (!hasAWinner) {
            endGameMessage.append("""
                No one won!
        
                The crowd is shouting angrily. The bodies of the combatants are dragged to a cart and unceremoniously dumped onto it to be taken away.
                The arena now stands empty, until the next fight ...
                """);
        }
        return endGameMessage.toString();
    }
}
