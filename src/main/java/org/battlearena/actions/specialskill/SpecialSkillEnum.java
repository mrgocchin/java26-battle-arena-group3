package org.battlearena.actions.specialskill;

public enum SpecialSkillEnum {
    CHARGE("Charge", 15, 0),
    FIRESTORM("Firestorm", 18, 3),
    DRAIN("Vampiric drain", 10, 5);

    public final String name;
    public final int value;
    public final int userValue;

    SpecialSkillEnum(String name, int value, int userValue) {
        this.name = name;
        this.value = value;
        this.userValue = userValue;
    }

    public String getName() {
        return name;
    }

    public int getValue() {
        return value;
    }

    public int getUserValue() {
        return userValue;
    }
}


