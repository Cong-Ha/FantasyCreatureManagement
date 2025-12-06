package com.fantasy.creatures.model;

import com.fantasy.creatures.ability.Ability;

/**
 * Unicorn class represents a magical unicorn creature with healing abilities.
 * Unicorns are known for their purity and powerful restorative magic.
 *
 * This class demonstrates inheritance (extends CreatureObjective)
 * and polymorphism (implements Ability interface).
 *
 * @author Fantasy Creature Management System
 * @version 1.0
 */
public class Unicorn extends CreatureObjective implements Ability {

    private static final long serialVersionUID = 1L;

    // Unicorn-specific attributes
    private int magicPower;
    private int purityLevel;  // 0-100, affects healing effectiveness
    private boolean hasShield;
    private static final int ABILITY_MANA_COST = 25;

    /**
     * Constructor for Unicorn.
     *
     * @param name The name of the unicorn
     * @param age The age of the unicorn in years
     * @param purityLevel The purity level (0-100) affecting magic strength
     */
    public Unicorn(String name, int age, int purityLevel) {
        super(name, age, "Unicorn");

        if (purityLevel < 0 || purityLevel > 100) {
            throw new IllegalArgumentException("Purity level must be between 0 and 100");
        }

        this.purityLevel = purityLevel;
        this.magicPower = 40 + (purityLevel / 2);  // Higher purity = stronger magic
        this.hasShield = false;
    }

    /**
     * Overloaded constructor with default maximum purity.
     *
     * @param name The name of the unicorn
     * @param age The age of the unicorn in years
     */
    public Unicorn(String name, int age) {
        this(name, age, 100);  // Default to maximum purity
    }

    /**
     * Performs the unicorn's special ability - Divine Healing.
     * This method is required by the CreatureObjective abstract class.
     *
     * @return A description of the healing action
     */
    @Override
    public String performSpecialAbility() {
        return executeAbility();
    }

    /**
     * Executes the unicorn's healing ability.
     * Implements the Ability interface method.
     *
     * @return A description of the ability execution
     * @throws IllegalStateException if the unicorn doesn't have enough mana
     */
    @Override
    public String executeAbility() {
        if (!canUseAbility()) {
            return String.format("%s cannot use Divine Healing - not enough mana! (Cost: %d, Current: %d)",
                    getName(), ABILITY_MANA_COST, getMana());
        }

        consumeMana(ABILITY_MANA_COST);
        int healAmount = calculateHealAmount();
        restoreHealth(healAmount);

        return String.format("%s channels divine energy and heals for %d HP! (Health: %d/%d, Mana: %d/%d)",
                getName(), healAmount, getHealth(), getMaxHealth(), getMana(), getMaxMana());
    }

    /**
     * Calculates the amount of health restored by the healing ability.
     *
     * @return The healing amount
     */
    private int calculateHealAmount() {
        // Healing based on magic power, level, and purity
        double purityMultiplier = 1.0 + (purityLevel / 100.0);
        return (int) (magicPower * getLevel() * purityMultiplier * 0.5);
    }

    /**
     * Gets the mana cost of the unicorn's healing ability.
     *
     * @return The mana cost
     */
    @Override
    public int getAbilityCost() {
        return ABILITY_MANA_COST;
    }

    /**
     * Gets the name of the unicorn's ability.
     *
     * @return The ability name
     */
    @Override
    public String getAbilityName() {
        return "Divine Healing";
    }

    /**
     * Gets a description of the unicorn's ability.
     *
     * @return A detailed description
     */
    @Override
    public String getAbilityDescription() {
        return String.format("Channels divine light to restore health. Healing power is enhanced by purity level " +
                        "(Current: %d%%). Magic Power: %d",
                purityLevel, magicPower);
    }

    /**
     * Checks if the unicorn can use its healing ability.
     *
     * @return true if the unicorn has enough mana, false otherwise
     */
    @Override
    public boolean canUseAbility() {
        return getMana() >= ABILITY_MANA_COST && isAlive();
    }

    /**
     * Displays detailed information about the unicorn.
     *
     * @return A formatted string with all unicorn details
     */
    @Override
    public String displayInfo() {
        StringBuilder info = new StringBuilder();
        info.append("═══════════════════════════════════════════════════════\n");
        info.append(String.format("  UNICORN: %s\n", getName()));
        info.append("═══════════════════════════════════════════════════════\n");
        info.append(String.format("  ID:           %s\n", getId()));
        info.append(String.format("  Age:          %d years\n", getAge()));
        info.append(String.format("  Level:        %d\n", getLevel()));
        info.append(String.format("  Experience:   %d XP\n", getExperience()));
        info.append(String.format("  Health:       %d/%d\n", getHealth(), getMaxHealth()));
        info.append(String.format("  Mana:         %d/%d\n", getMana(), getMaxMana()));
        info.append("───────────────────────────────────────────────────────\n");
        info.append(String.format("  Magic Power:  %d\n", magicPower));
        info.append(String.format("  Purity Level: %d%%\n", purityLevel));
        info.append(String.format("  Shield Active: %s\n", hasShield ? "Yes" : "No"));
        info.append(String.format("  Ability:      %s (Cost: %d mana)\n", getAbilityName(), ABILITY_MANA_COST));
        info.append("═══════════════════════════════════════════════════════\n");
        return info.toString();
    }

    /**
     * Creates a magical shield to protect the unicorn from damage.
     *
     * @return A description of the shield activation
     */
    public String createMagicalShield() {
        int shieldCost = 20;

        if (getMana() < shieldCost) {
            return String.format("%s doesn't have enough mana to create a shield! (Cost: %d, Current: %d)",
                    getName(), shieldCost, getMana());
        }

        if (hasShield) {
            return String.format("%s already has an active magical shield!", getName());
        }

        consumeMana(shieldCost);
        hasShield = true;
        return String.format("%s conjures a shimmering magical shield! (Mana: %d/%d)",
                getName(), getMana(), getMaxMana());
    }

    /**
     * Purifies the area, increasing the unicorn's purity level.
     *
     * @return A description of the purification
     */
    public String purify() {
        int increase = Math.min(10, 100 - purityLevel);
        purityLevel += increase;
        magicPower = 40 + (purityLevel / 2);

        return String.format("%s performs a purification ritual! Purity increased by %d to %d%%. Magic Power: %d",
                getName(), increase, purityLevel, magicPower);
    }

    /**
     * Overrides takeDamage to account for magical shield.
     *
     * @param damage The amount of damage to take
     */
    @Override
    public void takeDamage(int damage) {
        if (hasShield) {
            int reducedDamage = damage / 2;
            super.takeDamage(reducedDamage);
            hasShield = false;  // Shield breaks after absorbing damage
        } else {
            super.takeDamage(damage);
        }
    }

    // Getters and Setters

    public int getMagicPower() {
        return magicPower;
    }

    public void setMagicPower(int magicPower) {
        if (magicPower < 0) {
            throw new IllegalArgumentException("Magic power cannot be negative");
        }
        this.magicPower = magicPower;
    }

    public int getPurityLevel() {
        return purityLevel;
    }

    public void setPurityLevel(int purityLevel) {
        if (purityLevel < 0 || purityLevel > 100) {
            throw new IllegalArgumentException("Purity level must be between 0 and 100");
        }
        this.purityLevel = purityLevel;
        this.magicPower = 40 + (purityLevel / 2);  // Update magic power
    }

    public boolean hasShield() {
        return hasShield;
    }

    public void setHasShield(boolean hasShield) {
        this.hasShield = hasShield;
    }

    /**
     * Returns a string representation of the unicorn.
     *
     * @return A formatted string
     */
    @Override
    public String toString() {
        return String.format("Unicorn: %s (Level %d, Purity: %d%%)",
                getName(), getLevel(), purityLevel);
    }
}
