package org.battlearena.actions.heal;

import org.battlearena.actions.Heal;
import org.battlearena.characters.Warrior;
import org.battlearena.player.Player;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class HealTest {
    private Player healingPlayer;
    private int healAmount;
    private Heal healActionTest;

    @BeforeEach
    void setUp() {
        healingPlayer = new Player("testHealer", new Warrior());
        healActionTest = new Heal(healingPlayer);
    }

    @Test
    void calculateHealShouldBe1TenthOfMaxHp() {
        int expectedHealingWarrior = healingPlayer.getPlayerCharacter().getMaxHp() / 10;
        int actualHealing = healActionTest.calculateHealAmount();
        assertEquals(expectedHealingWarrior, actualHealing);
    }

    @Test
    void applyHealingShouldNotGoAboveMaxHp() {
        int maxHealthWarrior = healingPlayer.getPlayerCharacter().getMaxHp();
        healingPlayer.setHp(95);
        healActionTest.applyHealing();
        assertEquals(maxHealthWarrior, healingPlayer.getHp());
    }

    @Test
    void healSummaryShouldReturnRightString() {
        int healTest = 10;
        healingPlayer.setHp(50);
        healActionTest.setHealAmount(healTest);
        String summaryOfTheHealingAction = healActionTest.getActionSummary();
        String expectedSummary = "testHealer uses a healing potion and gains 10hp";
        assertEquals(expectedSummary, summaryOfTheHealingAction);
    }
}