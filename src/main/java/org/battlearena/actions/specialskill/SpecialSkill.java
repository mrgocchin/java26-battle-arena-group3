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
        int damage = getBerserkDamage(skill);
        applyOnOpponent(damage);

        if (damage == skill.getInflictWhenFailed()) {
            actionSummary = skill.getFailFlavourText();

            return;
        }

        actionSummary = skill.getFlavourText();
    }

    private int getBerserkDamage(SpecialSkillEnum skill) {
        if (berserkerIsBelowThreshold(attacker.getHp())) {
            return skill.getInflictOnOpponent();
        }

        return skill.getInflictWhenFailed();
    }

    private void applyOnOpponent(int damage) {
        int newHp = opponent.getHp() - damage;
        if (newHp < opponent.getPlayerCharacter().getMinHp()) {
            newHp = opponent.getPlayerCharacter().getMinHp();
        }

        opponent.setHp(newHp);
    }

    private boolean berserkerIsBelowThreshold(int attackerHp) {
        return attackerHp < (attacker.getPlayerCharacter().getMaxHp() * SpecialSkillEnum.BERSERK_THRESHOLD_MULTIPLIER);
    }

    public void useFirestorm(SpecialSkillEnum skill) {
        opponent.setHp(opponent.getHp() - skill.getInflictOnOpponent());
        attacker.setHp(attacker.getHp() - skill.getInflictOnSelf());

        actionSummary = skill.getFlavourText();
    }

    public void useDrain(SpecialSkillEnum skill) {
        opponent.setHp(opponent.getHp() - skill.getInflictOnOpponent());
        attacker.setHp(attacker.getHp() + skill.getInflictOnSelf());

        actionSummary = skill.getFlavourText();
    }

    @Override
    public String getActionSummary() {
        SpecialSkillEnum skill = attacker.getPlayerCharacter().getSpecialSkill();

        return replaceInString(actionSummary, skill);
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
