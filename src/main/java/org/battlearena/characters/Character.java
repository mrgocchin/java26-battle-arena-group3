package org.battlearena.characters;

import org.battlearena.actions.specialskill.SpecialSkillEnum;

import java.util.Random;

public abstract class Character {
    protected String name;
    protected int maxHp;
    protected int minHp;
    protected int minAttackDamage;
    protected int maxAttackDamage;
    protected SpecialSkillEnum specialSkill;
    protected Random random;

    protected Character(
            String name,
            int maxHp,
            int minHp,
            int minAttackDamage,
            int maxAttackDamage,
            SpecialSkillEnum specialSkill
    ) {
        this.name = name;
        this.maxHp = maxHp;
        this.minHp = minHp;
        this.minAttackDamage = minAttackDamage;
        this.maxAttackDamage = maxAttackDamage;
        this.specialSkill = specialSkill;
        this.random = new Random(); // Is this dead code?
    }

    public String getName() {
        return name;
    }

    public int getMinAttackDamage() {
        return minAttackDamage;
    }

    public int getMaxAttackDamage() {
        return maxAttackDamage;
    }

    public int getMaxHp() {
        return maxHp;
    }

    public int getMinHp() {
        return minHp;
    }

    public SpecialSkillEnum getSpecialSkill() {
        return specialSkill;
    }
}
