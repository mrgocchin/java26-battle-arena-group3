package org.battlearena.actions.specialskill;

public enum SpecialSkillEnum {
    BERSERK("Berserk", 20,  5, 0),
    FIRESTORM("Firestorm", 18, 0, 3),
    DRAIN("Vampiric drain", 10, 0, 5);

    public final String name;
    public final int inflictOnOpponent;
    public final int inflictWhenFailed;
    public final int inflictOnSelf;

    public static final double BERSERK_THRESHOLD_MULTIPLIER =  0.3;

    SpecialSkillEnum(String name, int inflictOnOpponent, int inflictWhenFailed, int inflictOnSelf) {
        this.name = name;
        this.inflictOnOpponent = inflictOnOpponent;
        this.inflictWhenFailed = inflictWhenFailed;
        this.inflictOnSelf = inflictOnSelf;
    }

    public String getName() {
        return name;
    }

    public int getInflictOnOpponent() {
        return inflictOnOpponent;
    }

    public int getInflictWhenFailed() {
        return inflictWhenFailed;
    }

    public int getInflictOnSelf() {
        return inflictOnSelf;
    }

    public String getFlavourText() {
        switch (this) {
            case BERSERK:
                return "{name} goes berserk on {opponent} and deals {inflictOnOpponent} damage.";
            case FIRESTORM:
                return "{name} casts Firestorm and deals {inflictOnOpponent} damage. Unfortunately, {name} is caught by the edge of it and takes {inflictOnSelf} damage.";
            case DRAIN:
                return "{name} drains {opponent} of {inflictOnOpponent} HP and gains {inflictOnSelf} HP";
            default:
                return "Nothing happened.";
        }
    }

    public String getFailFlavourText() {
        switch (this) {
            case BERSERK:
                return "{name} rushes at {opponent} in a blind rage, but only manages a shallow cut as {opponent} evades. {opponent} takes {inflictWhenFailed} damage.";
            case FIRESTORM:
            case DRAIN:
                return "The spell has no effect.";
            default:
                return "Nothing happened.";
        }
    }
}


