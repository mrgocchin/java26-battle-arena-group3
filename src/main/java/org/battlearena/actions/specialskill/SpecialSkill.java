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
        applyDamage(opponent, damage);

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

    private void applyDamage(Player player, int damage) {
        int newHp = player.getHp() - damage;
        if (newHp < player.getPlayerCharacter().getMinHp()) {
            newHp = player.getPlayerCharacter().getMinHp();
        }

        player.setHp(newHp);
    }

    private void applyHealing(Player player, int amount) {
        int newHp = player.getHp() + amount;
        if (newHp > player.getPlayerCharacter().getMaxHp()) {
            newHp = player.getPlayerCharacter().getMaxHp();
        }

        player.setHp(newHp);
    }

    private boolean berserkerIsBelowThreshold(int attackerHp) {
        return attackerHp < (attacker.getPlayerCharacter().getMaxHp() * SpecialSkillEnum.BERSERK_THRESHOLD_MULTIPLIER);
    }

    public void useFirestorm(SpecialSkillEnum skill) {
        applyDamage(opponent, skill.getInflictOnOpponent());
        applyDamage(attacker, skill.getInflictOnSelf());

        actionSummary = skill.getFlavourText();
    }

    public void useDrain(SpecialSkillEnum skill) {
        applyDamage(opponent, skill.getInflictOnOpponent());
        applyHealing(attacker, skill.getInflictOnSelf());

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
