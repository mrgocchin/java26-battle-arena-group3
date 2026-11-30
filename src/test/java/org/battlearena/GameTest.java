package org.battlearena;

import org.battlearena.characters.Mage;
import org.battlearena.matchhistory.MatchHistory;
import org.battlearena.player.Player;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import java.util.Scanner;



class GameTest {
    Scanner scanner;
    Game game;
    MatchHistory matchHistory;

    @BeforeEach
    void setUp() {
        this.scanner = new Scanner(System.in);
        this.matchHistory = new MatchHistory();
        this.game = new Game(this.scanner);

        Player humanPlayer = new Player("TestNameHuman", new Mage());
        humanPlayer.setIsHuman();
        Player computerPlayer = new Player("TestNameComputer", new Mage());
    }

    @AfterEach
    void tearDown() {
    }

}
