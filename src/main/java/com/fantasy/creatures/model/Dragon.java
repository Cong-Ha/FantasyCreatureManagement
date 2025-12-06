package com.fantasy.creatures.model;

import com.fantasy.creatures.ability.Ability;

/**
 * Dragon class represents a powerful dragon creature.
 * Dragons have elemental affinities and can breathe fire.
 *
 * This class demonstrates inheritance (extends CreatureObjective)
 * and polymorphism (implements Ability interface).
 *
 * @author Fantasy Creature Management System
 * @version 1.0
 */
public class Dragon extends CreatureObjective implements Ability {

    private static final long serialVersionUID = 1L;

    /**
     * Enum representing different dragon elemental types.
     */
    public enum ElementType {
        FIRE, ICE, LIGHTNING, POISON, EARTH
    }

    // Dragon-specific attributes
    private ElementType elementType;
    private boolean canFly;
    private int fireBreathPower;
    private static final int ABILITY_MANA_COST = 30;

    /**
     * Constructor for Dragon.
     *
     * @param name The name of the dragon
     * @param age The age of the dragon in years
     * @param elementType The elemental affinity of the dragon
     */
    public Dragon(String name, int age, ElementType elementType) {
        super(name, age, "Dragon");
        this.elementType = elementType;
        this.canFly = true;  // Dragons can fly by default
        this.fireBreathPower = 50 + (age * 2);  // Power increases with age
    }

    /**
     * Overloaded constructor with default Fire element.
     *
     * @param name The name of the dragon
     * @param age The age of the dragon in years
     */
    public Dragon(String name, int age) {
        this(name, age, ElementType.FIRE);
    }

    /**
     * Performs the dragon's special ability - Fire Breath.
     * This method is required by the CreatureObjective abstract class.
     *
     * @return A description of the fire breath attack
     */
    @Override
    public String performSpecialAbility() {
        return executeAbility();
    }

    /**
     * Executes the dragon's elemental breath ability.
     * Implements the Ability interface method.
     *
     * @return A description of the ability execution
     * @throws IllegalStateException if the dragon doesn't have enough mana
     */
    @Override
    public String executeAbility() {
        if (!canUseAbility()) {
            return String.format("%s cannot use %s Breath - not enough mana! (Cost: %d, Current: %d)",
                    getName(), elementType, ABILITY_MANA_COST, getMana());
        }

        consumeMana(ABILITY_MANA_COST);
        int damage = calculateBreathDamage();

        String breathType = elementType.toString().toLowerCase();
        return String.format("%s unleashes a devastating %s breath attack! Deals %d damage. (Mana: %d/%d)",
                getName(), breathType, damage, getMana(), getMaxMana());
    }

    /**
     * Calculates the damage dealt by the dragon's breath attack.
     *
     * @return The damage amount
     */
    private int calculateBreathDamage() {
        // Damage based on level, fire breath power, and element type multiplier
        double elementMultiplier = getElementMultiplier();
        return (int) (fireBreathPower * getLevel() * elementMultiplier);
    }

    /**
     * Gets the damage multiplier based on element type.
     *
     * @return The multiplier value
     */
    private double getElementMultiplier() {
        switch (elementType) {
            case FIRE:
                return 1.2;
            case ICE:
                return 1.0;
            case LIGHTNING:
                return 1.5;
            case POISON:
                return 1.1;
            case EARTH:
                return 0.9;
            default:
                return 1.0;
        }
    }

    /**
     * Gets the mana cost of the dragon's ability.
     *
     * @return The mana cost
     */
    @Override
    public int getAbilityCost() {
        return ABILITY_MANA_COST;
    }

    /**
     * Gets the name of the dragon's ability.
     *
     * @return The ability name
     */
    @Override
    public String getAbilityName() {
        return elementType + " Breath";
    }

    /**
     * Gets a description of the dragon's ability.
     *
     * @return A detailed description
     */
    @Override
    public String getAbilityDescription() {
        return String.format("Unleashes a powerful %s breath attack dealing massive damage to enemies. " +
                        "Damage scales with level and breath power (Current power: %d).",
                elementType.toString().toLowerCase(), fireBreathPower);
    }

    /**
     * Checks if the dragon can use its breath ability.
     *
     * @return true if the dragon has enough mana, false otherwise
     */
    @Override
    public boolean canUseAbility() {
        return getMana() >= ABILITY_MANA_COST && isAlive();
    }

    /**
     * Displays detailed information about the dragon.
     *
     * @return A formatted string with all dragon details
     */
    @Override
    public String displayInfo() {
        StringBuilder info = new StringBuilder();
        info.append("═══════════════════════════════════════════════════════\n");
        info.append(String.format("  DRAGON: %s\n", getName()));
        info.append("═══════════════════════════════════════════════════════\n");
        info.append(String.format("  ID:           %s\n", getId()));
        info.append(String.format("  Age:          %d years\n", getAge()));
        info.append(String.format("  Level:        %d\n", getLevel()));
        info.append(String.format("  Experience:   %d XP\n", getExperience()));
        info.append(String.format("  Health:       %d/%d\n", getHealth(), getMaxHealth()));
        info.append(String.format("  Mana:         %d/%d\n", getMana(), getMaxMana()));
        info.append("───────────────────────────────────────────────────────\n");
        info.append(String.format("  Element:      %s\n", elementType));
        info.append(String.format("  Can Fly:      %s\n", canFly ? "Yes" : "No"));
        info.append(String.format("  Breath Power: %d\n", fireBreathPower));
        info.append(String.format("  Ability:      %s (Cost: %d mana)\n", getAbilityName(), ABILITY_MANA_COST));
        info.append("═══════════════════════════════════════════════════════\n");
        return info.toString();
    }

    /**
     * Allows the dragon to perform a powerful melee attack.
     *
     * @return A description of the melee attack
     */
    public String meleeAttack() {
        int damage = 20 * getLevel();
        return String.format("%s slashes with razor-sharp claws! Deals %d physical damage.",
                getName(), damage);
    }

    /**
     * Dragon takes flight, possibly avoiding ground-based attacks.
     *
     * @return A description of the flight action
     */
    public String takeFlight() {
        if (!canFly) {
            return String.format("%s is unable to fly!", getName());
        }
        return String.format("%s spreads its mighty wings and takes to the skies!", getName());
    }

    // Getters and Setters

    public ElementType getElementType() {
        return elementType;
    }

    public void setElementType(ElementType elementType) {
        if (elementType == null) {
            throw new IllegalArgumentException("Element type cannot be null");
        }
        this.elementType = elementType;
    }

    public boolean canFly() {
        return canFly;
    }

    public void setCanFly(boolean canFly) {
        this.canFly = canFly;
    }

    public int getFireBreathPower() {
        return fireBreathPower;
    }

    public void setFireBreathPower(int fireBreathPower) {
        if (fireBreathPower < 0) {
            throw new IllegalArgumentException("Fire breath power cannot be negative");
        }
        this.fireBreathPower = fireBreathPower;
    }

    /**
     * Returns a string representation of the dragon.
     *
     * @return A formatted string
     */
    @Override
    public String toString() {
        return String.format("%s Dragon: %s (Level %d, %s element)",
                getAge() > 100 ? "Ancient" : "Young", getName(), getLevel(), elementType);
    }
}
