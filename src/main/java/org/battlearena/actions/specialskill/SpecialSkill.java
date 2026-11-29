package org.battlearena.actions.specialskill;

import org.battlearena.actions.Actionable;
import org.battlearena.player.Player;

public class SpecialSkill implements Actionable {
    private Player attacker;
    private Player opponent;

    public SpecialSkill(Player attacker, Player opponent) {
        this.attacker = attacker;
        this.opponent = opponent;
    }

    @Override
    public void perform() {
        SpecialSkillEnum skill = this.attacker.getPlayerCharacter().getSpecialSkill();

        switch (skill) {
            case BERSERK:
                break;
            case FIRESTORM:
                IO.println(useFirestorm());
                break;
            case DRAIN:
            default:
                break;
        }
    }

    public String useFirestorm() {
        int attackerHp = attacker.getHp();
        int opponentHp = opponent.getHp();
        opponent.setHp((opponentHp - SpecialSkillEnum.FIRESTORM.getInflictOnOpponent()));
        attacker.setHp((attackerHp - SpecialSkillEnum.FIRESTORM.getInflictOnSelf()));

        return SpecialSkillEnum.FIRESTORM.getFailFlavourText();
    }

    @Override
    public String getActionSummary() {
        String summaryOfSpecialSkill = "Special skills not available yet! stay tuned!";
//                + healingPlayer.getPlayerCharacter().getName() +
//                " played by " + healingPlayer.getName() +
//                " has healed for: " + healAmount +
//                "HP, and now stand with: " + healingPlayer.getHp() + "Hp"

        return summaryOfSpecialSkill;
    }
}
