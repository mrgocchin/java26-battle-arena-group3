package org.battlearena;

import org.battlearena.matchhistory.Client;
import org.battlearena.matchhistory.MatchHistory;
import org.battlearena.player.CharacterCreator;
import org.battlearena.player.Player;
import org.battlearena.turns.Results;
import org.battlearena.turns.Turn;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;
import java.util.logging.Logger;

public class Game {
    private CharacterCreator characterCreator;
    private ArrayList<Player> players;
    private Results results;
    private static final Logger LOG = Logger.getLogger(Game.class.getName());

    public Game(Scanner scanner) {
        this.players = new ArrayList<>();
        this.characterCreator = new CharacterCreator(scanner);
        this.results = new Results();
    }

    public void run() {
        this.players = characterCreator.getPlayers();

        playGame();
    }

    private void playGame() {
        do {
            playTurn();
        } while (!isGameOver());

        System.out.println(results.assignWinner(players));
        MatchHistory matchHistory = new MatchHistory();
        System.out.println("Results from all matches:");
        try {
            matchHistory.showMatchHistory(sendAndRetrieveMatchHistory(matchHistory));
        }catch (Exception e){
            LOG.warning("Server is unreachable. " + e.getMessage());
            System.exit(1);
        }
    }

    private List<String> sendAndRetrieveMatchHistory(MatchHistory matchHistory) {
        String matchSummary = matchHistory.buildMatchSummary(players);
        Client matchHistoryClient = new Client();

            return matchHistoryClient.saveMatchAndGetHistory(matchSummary);
    }

    private void playTurn() {
        Turn turn = new Turn();

        Collections.shuffle(players);
        Player firstPlayer = players.getFirst();
        Player secondPlayer = players.getLast();
        firstPlayer.setHasAttackedThisTurn(false);
        secondPlayer.setHasAttackedThisTurn(false);

        turn.setFirstPlayer(firstPlayer);
        turn.setSecondPlayer(secondPlayer);
        turn.play();
        System.out.println("Turn " + Turn.getTurnCount() + " has ended");
    }

    private boolean isGameOver() {
        return !results.alivePlayersCheck(players);
    }
}
