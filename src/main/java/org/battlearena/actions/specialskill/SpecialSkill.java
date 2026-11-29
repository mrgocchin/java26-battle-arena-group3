package org.battlearena.actions.specialskill;

import org.battlearena.actions.Actionable;
import org.battlearena.player.Player;

public class SpecialSkill implements Actionable {
    private Player attacker;
    private Player opponent;

    private String actionSummary;

    public SpecialSkill(Player attacker, Player opponent) {
        this.attacker = attacker;
        this.opponent = opponent;
    }

    @Override
    public void perform() {
        SpecialSkillEnum skill = attacker.getPlayerCharacter().getSpecialSkill();

        switch (skill) {
            case BERSERK:
                useBerserk(skill);
                break;
            case FIRESTORM:
                useFirestorm(skill);
                break;
            case DRAIN:
                useDrain(skill);
            default:
                break;
        }
    }

    public void useBerserk(SpecialSkillEnum skill) {
        int damage = calculateBerserkDamage(skill);
        opponent.setHp(damage);

        if (damage == skill.getInflictWhenFailed()) {
            actionSummary = skill.getFailFlavourText();

            return;
        }

        actionSummary = skill.getFlavourText();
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

    public void useFirestorm(SpecialSkillEnum skill) {
        opponent.setHp(calculateFirestormDamage(skill));
        attacker.setHp(calculateFirestormSelfDamage(skill));

        actionSummary = skill.getFlavourText();
    }

    private int calculateFirestormDamage(SpecialSkillEnum skill) {
        return opponent.getHp() - skill.getInflictOnOpponent();
    }

    private int calculateFirestormSelfDamage(SpecialSkillEnum skill) {
        return attacker.getHp() - skill.getInflictOnSelf();
    }

    public void useDrain(SpecialSkillEnum skill) {
        opponent.setHp(calculateDrainDamage(skill));
        attacker.setHp(calculateDrainHpGain(skill));

        actionSummary = SpecialSkillEnum.FIRESTORM.getFlavourText();
    }

    private int calculateDrainDamage(SpecialSkillEnum skill) {
        return opponent.getHp() - skill.getInflictOnOpponent();
    }

    private int calculateDrainHpGain(SpecialSkillEnum skill) {
        return attacker.getHp() + SpecialSkillEnum.DRAIN.getInflictOnSelf();
    }

    @Override
    public String getActionSummary() {
        String rawString = actionSummary;
        SpecialSkillEnum skill = attacker.getPlayerCharacter().getSpecialSkill();

        return replaceInString(rawString, skill)
                + " "
                + opponent.getName() + "'s HP: " + opponent.getHp() + ". "
                + attacker.getName() + "'s HP: " + attacker.getHp() + ".";
    }

    private String replaceInString(String rawString, SpecialSkillEnum skill) {
        rawString = rawString.replace("{name}", attacker.getName());
        rawString = rawString.replace("{opponent}", opponent.getName());
        rawString = rawString.replace("{inflictOnOpponent}", Integer.toString(skill.getInflictOnOpponent()));
        rawString = rawString.replace("{inflictOnSelf}", Integer.toString(skill.getInflictOnSelf()));
        rawString = rawString.replace("{inflictWhenFailed}", Integer.toString(skill.getInflictWhenFailed()));

        return rawString;
    }
}
