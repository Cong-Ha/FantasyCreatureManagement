package com.fantasy.creatures.ability;

/**
 * The Ability interface defines the contract for all creature abilities.
 * Each creature can implement this interface to provide unique special abilities.
 *
 * This interface demonstrates polymorphism by allowing different creatures
 * to implement abilities in their own unique ways.
 *
 * @author Fantasy Creature Management System
 * @version 1.0
 */
public interface Ability {

    /**
     * Executes the special ability of the creature.
     * This method will perform the ability action and return a description
     * of what happened.
     *
     * @return A String describing the result of the ability execution
     * @throws IllegalStateException if the creature doesn't have enough mana or resources
     */
    String executeAbility();

    /**
     * Gets the mana cost required to execute this ability.
     *
     * @return The mana cost as an integer value
     */
    int getAbilityCost();

    /**
     * Gets the name of this ability.
     *
     * @return The name of the ability as a String
     */
    String getAbilityName();

    /**
     * Gets a detailed description of what this ability does.
     *
     * @return A String describing the ability's effects and mechanics
     */
    String getAbilityDescription();

    /**
     * Checks if the creature can currently use this ability.
     * This typically checks if the creature has enough mana or other resources.
     *
     * @return true if the ability can be used, false otherwise
     */
    boolean canUseAbility();
}
