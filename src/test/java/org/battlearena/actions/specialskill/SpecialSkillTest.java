package org.battlearena.actions.specialskill;

import org.battlearena.characters.mage.Mage;
import org.battlearena.characters.necromancer.Necromancer;
import org.battlearena.player.Player;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SpecialSkillTest {
    Player attacker;
    Player opponent;
    SpecialSkill specialSkill;

    @BeforeEach
    void setUp() {
        attacker = new Player("Picard", new Mage());
        opponent = new Player("Locutus", new Necromancer());
        specialSkill = new SpecialSkill(attacker, opponent);
    }

    @Test
    void useFirestormShouldDealDamageToBothPlayers() {
        opponent.setHp(68);
        attacker.setHp(73);

        SpecialSkillEnum skill = this.attacker.getPlayerCharacter().getSpecialSkill();
        specialSkill.useFirestorm(skill);

        int attackerExpectedHp = 70;
        int opponentExpectedHp = 50;

        assertEquals(attackerExpectedHp, attacker.getHp());
        assertEquals(opponentExpectedHp, opponent.getHp());
    }
}