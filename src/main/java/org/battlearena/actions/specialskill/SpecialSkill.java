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
                IO.println(useBerserk(skill));
                break;
            case FIRESTORM:
                IO.println(useFirestorm(skill));
                break;
            case DRAIN:
                IO.println(useDrain(skill));
            default:
                break;
        }
    }

    public String useBerserk(SpecialSkillEnum skill) {
        opponent.setHp(calculateBerserkDamage(skill));

        return skill.getFlavourText();
    }

    private int calculateBerserkDamage(SpecialSkillEnum skill) {
        int opponentHp = opponent.getHp();

        if (berserkerIsBelowThreshold(attacker.getHp())) {
            return opponentHp - skill.getInflictOnOpponent();
        }

        return opponentHp - skill.getInflictWhenFailed();
    }

    private boolean berserkerIsBelowThreshold(int attackerHp) {
        return attackerHp < (attacker.getPlayerCharacter().getMaxHp() * SpecialSkillEnum.BERSERK_THRESHOLD_MULTIPLIER);
    }

    public String useFirestorm(SpecialSkillEnum skill) {
        opponent.setHp(calculateFirestormDamage(skill));
        attacker.setHp(calculateFirestormSelfDamage(skill));

        return skill.getFlavourText();
    }

    private int calculateFirestormDamage(SpecialSkillEnum skill) {
        return opponent.getHp() - skill.getInflictOnOpponent();
    }
    private int calculateFirestormSelfDamage(SpecialSkillEnum skill) {
        return attacker.getHp() - skill.getInflictOnSelf();
    }

    public String useDrain(SpecialSkillEnum skill) {
        opponent.setHp(calculateDrainDamage(skill));
        attacker.setHp(calculateDrainHpGain(skill));

        return SpecialSkillEnum.FIRESTORM.getFlavourText();
    }

    private int calculateDrainDamage(SpecialSkillEnum skill) {
        return opponent.getHp() - skill.getInflictOnOpponent();
    }

    private int calculateDrainHpGain(SpecialSkillEnum skill) {
        return attacker.getHp() + SpecialSkillEnum.DRAIN.getInflictOnSelf();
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
