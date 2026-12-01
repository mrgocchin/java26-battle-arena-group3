package org.battlearena.actions.specialskill;

import org.battlearena.characters.mage.Mage;
import org.battlearena.characters.necromancer.Necromancer;
import org.battlearena.characters.warrior.Warrior;
import org.battlearena.player.Player;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SpecialSkillTest {
    Player opponent;

    @BeforeEach
    void setUp() {
        opponent = new Player("Locutus", new Necromancer());
    }

    @Test
    void useFirestormShouldDealDamageToBothPlayers() {
        Player attacker = new Player("Picard", new Mage());
        SpecialSkill specialSkill = new SpecialSkill(attacker, opponent);
        attacker.setHp(73);
        opponent.setHp(68);

        SpecialSkillEnum skill = attacker.getPlayerCharacter().getSpecialSkill();
        specialSkill.useFirestorm(skill);

        int attackerExpectedHp = 70;
        int opponentExpectedHp = 50;

        assertEquals(attackerExpectedHp, attacker.getHp());
        assertEquals(opponentExpectedHp, opponent.getHp());
    }

    @Test
    void useBerserkShouldOnlyDealFullDamageIfBelowThreshold() {
        Player attacker = new Player("Worf", new Warrior());
        SpecialSkill specialSkill = new SpecialSkill(attacker, opponent);
        opponent.setHp(35);
        attacker.setHp(20);

        SpecialSkillEnum skill = attacker.getPlayerCharacter().getSpecialSkill();
        specialSkill.useBerserk(skill);

        int opponentExpectedHp = 15;
        assertEquals(opponentExpectedHp, opponent.getHp());
    }

    @Test
    void useBerserkShouldDealMinorDamageIfAboveThreshold() {
        Player attacker = new Player("B'Elanna", new Warrior());
        SpecialSkill specialSkill = new SpecialSkill(attacker, opponent);
        opponent.setHp(35);
        attacker.setHp(80);

        SpecialSkillEnum skill = attacker.getPlayerCharacter().getSpecialSkill();
        specialSkill.useBerserk(skill);

        int opponentExpectedHp = 30;
        assertEquals(opponentExpectedHp, opponent.getHp());
    }

    @Test
    void useDrainShouldDecreaseOpponentHpAndIncreaseAttackerHp() {
        Player attacker = new Player("Seven", new Necromancer());
        SpecialSkill specialSkill = new SpecialSkill(attacker, opponent);
        opponent.setHp(50);
        attacker.setHp(50);

        SpecialSkillEnum skill = attacker.getPlayerCharacter().getSpecialSkill();
        specialSkill.useDrain(skill);

        int opponentExpectedHp = 40;
        int attackerExpectedHp = 55;
        assertEquals(opponentExpectedHp, opponent.getHp());
        assertEquals(attackerExpectedHp, attacker.getHp());
    }

    @Test
    void getActionSummaryIncludesActualValuesInsteadOfVariables() {
        Player attacker = new Player("Worf", new Warrior());
        attacker.setHp(20);
        opponent.setHp(30);
        SpecialSkill specialSkill = new SpecialSkill(attacker, opponent);
        SpecialSkillEnum skill = attacker.getPlayerCharacter().getSpecialSkill();
        specialSkill.useBerserk(skill);

        String expected = "Worf goes berserk on Locutus and deals 20 damage. Locutus's HP: 10. Worf's HP: 20.";
        String actual = specialSkill.getActionSummary();
        assertEquals(expected, actual);
    }
}
