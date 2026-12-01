package org.battlearena.actions;

import org.battlearena.player.Player;

public class Defend implements Actionable {
    private Player player;

    public Defend(Player player, Player opponent) {
        this.player = player;
        this.opponent = opponent;
    }

    private Player opponent;

    @Override
    public void perform() {
        player.setDefending();
    }

    @Override
    public String getActionSummary() {
        return player.getName() + " moves into defence position and will block the next attack";
    }
}
