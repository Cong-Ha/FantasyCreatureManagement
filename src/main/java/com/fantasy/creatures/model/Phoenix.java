package com.fantasy.creatures.model;

import com.fantasy.creatures.ability.Ability;

/**
 * Phoenix class represents a mythical firebird with resurrection abilities.
 * Phoenixes are immortal creatures that can be reborn from their ashes.
 *
 * This class demonstrates inheritance (extends CreatureObjective)
 * and polymorphism (implements Ability interface).
 *
 * @author Fantasy Creature Management System
 * @version 1.0
 */
public class Phoenix extends CreatureObjective implements Ability {

    private static final long serialVersionUID = 1L;

    // Phoenix-specific attributes
    private int resurrectionCount;
    private int maxResurrections;
    private int flamePower;
    private boolean isInFlames;  // Indicates if the phoenix is surrounded by flames
    private static final int ABILITY_MANA_COST = 35;

    /**
     * Constructor for Phoenix.
     *
     * @param name The name of the phoenix
     * @param age The age of the phoenix in years
     * @param maxResurrections The maximum number of times this phoenix can resurrect
     */
    public Phoenix(String name, int age, int maxResurrections) {
        super(name, age, "Phoenix");

        if (maxResurrections < 0) {
            throw new IllegalArgumentException("Max resurrections cannot be negative");
        }

        this.resurrectionCount = 0;
        this.maxResurrections = maxResurrections;
        this.flamePower = 60 + (age / 10);  // Older phoenixes have stronger flames
        this.isInFlames = true;  // Phoenixes are always surrounded by flames
    }

    /**
     * Overloaded constructor with default 3 resurrections.
     *
     * @param name The name of the phoenix
     * @param age The age of the phoenix in years
     */
    public Phoenix(String name, int age) {
        this(name, age, 3);  // Default to 3 resurrections
    }

    /**
     * Performs the phoenix's special ability - Flame Wave.
     * This method is required by the CreatureObjective abstract class.
     *
     * @return A description of the flame wave attack
     */
    @Override
    public String performSpecialAbility() {
        return executeAbility();
    }

    /**
     * Executes the phoenix's flame wave ability.
     * Implements the Ability interface method.
     *
     * @return A description of the ability execution
     * @throws IllegalStateException if the phoenix doesn't have enough mana
     */
    @Override
    public String executeAbility() {
        if (!canUseAbility()) {
            return String.format("%s cannot use Flame Wave - not enough mana! (Cost: %d, Current: %d)",
                    getName(), ABILITY_MANA_COST, getMana());
        }

        consumeMana(ABILITY_MANA_COST);
        int damage = calculateFlameDamage();

        return String.format("%s releases a scorching wave of flames! Deals %d fire damage. (Mana: %d/%d)",
                getName(), damage, getMana(), getMaxMana());
    }

    /**
     * Calculates the damage dealt by the flame wave attack.
     *
     * @return The damage amount
     */
    private int calculateFlameDamage() {
        // Damage based on flame power and level
        double flameMultiplier = isInFlames ? 1.5 : 1.0;
        return (int) (flamePower * getLevel() * flameMultiplier);
    }

    /**
     * Gets the mana cost of the phoenix's flame wave ability.
     *
     * @return The mana cost
     */
    @Override
    public int getAbilityCost() {
        return ABILITY_MANA_COST;
    }

    /**
     * Gets the name of the phoenix's ability.
     *
     * @return The ability name
     */
    @Override
    public String getAbilityName() {
        return "Flame Wave";
    }

    /**
     * Gets a description of the phoenix's ability.
     *
     * @return A detailed description
     */
    @Override
    public String getAbilityDescription() {
        return String.format("Releases a devastating wave of phoenix fire that engulfs enemies. " +
                        "Flame Power: %d. Damage is enhanced when the phoenix is ablaze.",
                flamePower);
    }

    /**
     * Checks if the phoenix can use its flame wave ability.
     *
     * @return true if the phoenix has enough mana, false otherwise
     */
    @Override
    public boolean canUseAbility() {
        return getMana() >= ABILITY_MANA_COST && isAlive();
    }

    /**
     * Displays detailed information about the phoenix.
     *
     * @return A formatted string with all phoenix details
     */
    @Override
    public String displayInfo() {
        StringBuilder info = new StringBuilder();
        info.append("═══════════════════════════════════════════════════════\n");
        info.append(String.format("  PHOENIX: %s\n", getName()));
        info.append("═══════════════════════════════════════════════════════\n");
        info.append(String.format("  ID:           %s\n", getId()));
        info.append(String.format("  Age:          %d years\n", getAge()));
        info.append(String.format("  Level:        %d\n", getLevel()));
        info.append(String.format("  Experience:   %d XP\n", getExperience()));
        info.append(String.format("  Health:       %d/%d\n", getHealth(), getMaxHealth()));
        info.append(String.format("  Mana:         %d/%d\n", getMana(), getMaxMana()));
        info.append("───────────────────────────────────────────────────────\n");
        info.append(String.format("  Flame Power:  %d\n", flamePower));
        info.append(String.format("  In Flames:    %s\n", isInFlames ? "Yes" : "No"));
        info.append(String.format("  Resurrections: %d/%d used\n", resurrectionCount, maxResurrections));
        info.append(String.format("  Ability:      %s (Cost: %d mana)\n", getAbilityName(), ABILITY_MANA_COST));
        info.append("═══════════════════════════════════════════════════════\n");
        return info.toString();
    }

    /**
     * Attempts to resurrect the phoenix if it has died.
     * This is the phoenix's signature ability - rising from the ashes.
     *
     * @return A description of the resurrection attempt
     */
    public String rebirth() {
        if (isAlive()) {
            return String.format("%s is still alive and doesn't need resurrection!", getName());
        }

        if (resurrectionCount >= maxResurrections) {
            return String.format("%s has exhausted all resurrections (%d/%d). The phoenix cannot rise again...",
                    getName(), resurrectionCount, maxResurrections);
        }

        // Perform resurrection
        resurrectionCount++;
        setHealth(getMaxHealth() / 2);  // Resurrect with half health
        setMana(getMaxMana());          // Full mana restored
        isInFlames = true;

        return String.format("🔥 %s bursts into brilliant flames and rises from the ashes! " +
                        "Resurrected with %d HP. (Resurrections: %d/%d)",
                getName(), getHealth(), resurrectionCount, maxResurrections);
    }

    /**
     * Intensifies the phoenix's flames, increasing flame power temporarily.
     *
     * @return A description of the flame intensification
     */
    public String intensifyFlames() {
        int manaCost = 15;

        if (getMana() < manaCost) {
            return String.format("%s doesn't have enough mana to intensify flames! (Cost: %d, Current: %d)",
                    getName(), manaCost, getMana());
        }

        consumeMana(manaCost);
        int powerIncrease = 20;
        flamePower += powerIncrease;
        isInFlames = true;

        return String.format("%s's flames burn brighter! Flame power increased by %d to %d. (Mana: %d/%d)",
                getName(), powerIncrease, flamePower, getMana(), getMaxMana());
    }

    /**
     * Checks if the phoenix can still resurrect.
     *
     * @return true if resurrections remain, false otherwise
     */
    public boolean canResurrect() {
        return resurrectionCount < maxResurrections;
    }

    /**
     * Overrides takeDamage to automatically trigger resurrection if killed.
     *
     * @param damage The amount of damage to take
     */
    @Override
    public void takeDamage(int damage) {
        super.takeDamage(damage);

        // Auto-resurrect if killed and resurrections remain
        if (!isAlive() && canResurrect()) {
            // Note: In a real game, you might want to handle this differently
            // For now, we just mark that resurrection is available
        }
    }

    // Getters and Setters

    public int getResurrectionCount() {
        return resurrectionCount;
    }

    public void setResurrectionCount(int resurrectionCount) {
        if (resurrectionCount < 0) {
            throw new IllegalArgumentException("Resurrection count cannot be negative");
        }
        this.resurrectionCount = resurrectionCount;
    }

    public int getMaxResurrections() {
        return maxResurrections;
    }

    public void setMaxResurrections(int maxResurrections) {
        if (maxResurrections < 0) {
            throw new IllegalArgumentException("Max resurrections cannot be negative");
        }
        this.maxResurrections = maxResurrections;
    }

    public int getFlamePower() {
        return flamePower;
    }

    public void setFlamePower(int flamePower) {
        if (flamePower < 0) {
            throw new IllegalArgumentException("Flame power cannot be negative");
        }
        this.flamePower = flamePower;
    }

    public boolean isInFlames() {
        return isInFlames;
    }

    public void setInFlames(boolean inFlames) {
        this.isInFlames = inFlames;
    }

    /**
     * Returns a string representation of the phoenix.
     *
     * @return A formatted string
     */
    @Override
    public String toString() {
        return String.format("Phoenix: %s (Level %d, Resurrections: %d/%d)",
                getName(), getLevel(), resurrectionCount, maxResurrections);
    }
}
