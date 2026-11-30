package org.battlearena.matchhistory;

import org.battlearena.characters.necromancer.Necromancer;
import org.battlearena.characters.warrior.Warrior;
import org.battlearena.player.Player;
import org.battlearena.player.PlayerStatus;
import org.battlearena.turns.Turn;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class MatchHistoryTest {
    private Player player;
    private Player computer;
    private MatchHistory matchHistory;

    List<Player> players = new ArrayList<>();

    @BeforeEach
    void setUp() {
        matchHistory = new MatchHistory();

        player = new Player("Picard", new Warrior());
        computer = new Player("Locutus", new Necromancer());
    }

    @Test
    void buildHistoryStringThatIncludesAWinner() {
        new Turn();
        new Turn();

        player.setPlayerStatus(PlayerStatus.WINNER);
        player.setIsHuman();
        players.add(player);
        players.add(computer);

        String actual = matchHistory.buildHistoryString(players);
        // Can't use equals whole string, because the list is shuffled in the game
        assertTrue(actual.contains("Player: Picard, Warrior"));
        assertTrue(actual.contains("Computer: Locutus, Necromancer"));
        assertTrue(actual.contains("Winner: Picard"));
        assertTrue(actual.contains("Number of turns: 2"));
    }

    @Test
    void buildHistoryStringWithoutAWinner() {
        new Turn();
        new Turn();

        player.setIsHuman();
        players.add(player);
        players.add(computer);

        String actual = matchHistory.buildHistoryString(players);
        assertTrue(actual.contains("Player: Picard, Warrior"));
        assertTrue(actual.contains("Computer: Locutus, Necromancer"));
        assertTrue(actual.contains("No one won!"));
        assertTrue(actual.contains("Number of turns: 2"));
    }
}