package org.battlearena.actions;

import org.battlearena.player.Player;

public class Heal implements Actionable {
    private Player healingPlayer;
    private int healAmount;

    @Override
    public void perform() {
        calculateHealAmount();
        applyHealing();
    }

    public Heal(Player healingPlayer) {
        this.healingPlayer = healingPlayer;
    }

    public int calculateHealAmount() {
        int healAmount = healingPlayer.getPlayerCharacter().getMaxHp() / 10;
        return healAmount;
    }

    public void applyHealing() {
        int currentHp = healingPlayer.getHp();
        healAmount = calculateHealAmount();
        int newHp = currentHp + healAmount;
        if (newHp > healingPlayer.getPlayerCharacter().getMaxHp()) {
            newHp = healingPlayer.getPlayerCharacter().getMaxHp();
        }
        healingPlayer.setHp(newHp);
    }

    @Override
    public String getActionSummary() {
        return healingPlayer.getName() + " uses a healing potion and gains " + healAmount + "hp";
    }

    public int getHealAmount() {
        return healAmount;
    }

    public void setHealAmount(int healAmount) {
        this.healAmount = healAmount;
    }
}
