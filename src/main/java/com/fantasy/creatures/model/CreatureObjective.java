package com.fantasy.creatures.model;

import java.io.Serializable;
import java.util.UUID;

/**
 * CreatureObjective is an abstract base class representing a fantasy creature.
 * This class demonstrates abstraction and encapsulation principles.
 *
 * All creatures share common attributes like name, age, health, mana, level, and experience.
 * Subclasses must implement abstract methods to define their unique behaviors.
 *
 * @author Fantasy Creature Management System
 * @version 1.0
 */
public abstract class CreatureObjective implements Serializable {

    private static final long serialVersionUID = 1L;

    // Constants for game mechanics
    private static final int MAX_HEALTH = 100;
    private static final int MAX_MANA = 100;
    private static final int EXPERIENCE_PER_LEVEL = 100;

    // Private attributes demonstrating encapsulation
    private String id;
    private String name;
    private int age;
    private int health;
    private int mana;
    private int level;
    private int experience;
    private String creatureType;

    /**
     * Constructor for CreatureObjective.
     * Initializes a new creature with default values.
     *
     * @param name The name of the creature
     * @param age The age of the creature in years
     * @param creatureType The type/species of the creature
     */
    public CreatureObjective(String name, int age, String creatureType) {
        this.id = UUID.randomUUID().toString();
        this.name = name;
        this.age = age;
        this.creatureType = creatureType;
        this.health = MAX_HEALTH;
        this.mana = MAX_MANA;
        this.level = 1;
        this.experience = 0;
    }

    /**
     * Abstract method that subclasses must implement to perform their special ability.
     * This demonstrates abstraction - each creature type will have unique behavior.
     *
     * @return A description of the ability execution result
     */
    public abstract String performSpecialAbility();

    /**
     * Abstract method to display creature-specific information.
     * Each subclass provides its own implementation.
     *
     * @return A formatted string with creature details
     */
    public abstract String displayInfo();

    /**
     * Adds experience points to the creature and handles level ups.
     * This is a concrete method available to all creatures.
     *
     * @param exp The amount of experience to add
     */
    public void gainExperience(int exp) {
        if (exp < 0) {
            throw new IllegalArgumentException("Experience cannot be negative");
        }

        this.experience += exp;

        // Check for level up
        while (this.experience >= EXPERIENCE_PER_LEVEL) {
            levelUp();
            this.experience -= EXPERIENCE_PER_LEVEL;
        }
    }

    /**
     * Increases the creature's level and restores health and mana.
     * Called automatically when enough experience is gained.
     */
    private void levelUp() {
        this.level++;
        this.health = MAX_HEALTH;  // Restore health on level up
        this.mana = MAX_MANA;      // Restore mana on level up
    }

    /**
     * Reduces the creature's health by the specified damage amount.
     * Health cannot go below 0.
     *
     * @param damage The amount of damage to take
     */
    public void takeDamage(int damage) {
        if (damage < 0) {
            throw new IllegalArgumentException("Damage cannot be negative");
        }

        this.health = Math.max(0, this.health - damage);
    }

    /**
     * Restores the creature's health by the specified amount.
     * Health cannot exceed maximum health.
     *
     * @param amount The amount of health to restore
     */
    public void restoreHealth(int amount) {
        if (amount < 0) {
            throw new IllegalArgumentException("Restore amount cannot be negative");
        }

        this.health = Math.min(MAX_HEALTH, this.health + amount);
    }

    /**
     * Consumes mana for ability usage.
     * Returns true if successful, false if not enough mana.
     *
     * @param cost The amount of mana to consume
     * @return true if mana was consumed successfully, false otherwise
     */
    public boolean consumeMana(int cost) {
        if (cost < 0) {
            throw new IllegalArgumentException("Mana cost cannot be negative");
        }

        if (this.mana >= cost) {
            this.mana -= cost;
            return true;
        }
        return false;
    }

    /**
     * Restores the creature's mana by the specified amount.
     * Mana cannot exceed maximum mana.
     *
     * @param amount The amount of mana to restore
     */
    public void restoreMana(int amount) {
        if (amount < 0) {
            throw new IllegalArgumentException("Restore amount cannot be negative");
        }

        this.mana = Math.min(MAX_MANA, this.mana + amount);
    }

    /**
     * Checks if the creature is still alive.
     *
     * @return true if health > 0, false otherwise
     */
    public boolean isAlive() {
        return this.health > 0;
    }

    // Getters and Setters demonstrating encapsulation

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Name cannot be null or empty");
        }
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        if (age < 0) {
            throw new IllegalArgumentException("Age cannot be negative");
        }
        this.age = age;
    }

    public int getHealth() {
        return health;
    }

    public void setHealth(int health) {
        if (health < 0 || health > MAX_HEALTH) {
            throw new IllegalArgumentException("Health must be between 0 and " + MAX_HEALTH);
        }
        this.health = health;
    }

    public int getMana() {
        return mana;
    }

    public void setMana(int mana) {
        if (mana < 0 || mana > MAX_MANA) {
            throw new IllegalArgumentException("Mana must be between 0 and " + MAX_MANA);
        }
        this.mana = mana;
    }

    public int getLevel() {
        return level;
    }

    public void setLevel(int level) {
        if (level < 1) {
            throw new IllegalArgumentException("Level must be at least 1");
        }
        this.level = level;
    }

    public int getExperience() {
        return experience;
    }

    public void setExperience(int experience) {
        if (experience < 0) {
            throw new IllegalArgumentException("Experience cannot be negative");
        }
        this.experience = experience;
    }

    public String getCreatureType() {
        return creatureType;
    }

    public static int getMaxHealth() {
        return MAX_HEALTH;
    }

    public static int getMaxMana() {
        return MAX_MANA;
    }

    /**
     * Returns a basic string representation of the creature.
     *
     * @return A string with creature name and type
     */
    @Override
    public String toString() {
        return String.format("%s (%s) - Level %d", name, creatureType, level);
    }
}
