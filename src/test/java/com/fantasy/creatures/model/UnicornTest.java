package com.fantasy.creatures.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for the Unicorn class.
 * Tests all Unicorn-specific functionality including healing abilities.
 *
 * @author Fantasy Creature Management System
 * @version 1.0
 */
@DisplayName("Unicorn Tests")
class UnicornTest {

    private Unicorn unicorn;

    @BeforeEach
    void setUp() {
        // Create a fresh unicorn before each test
        unicorn = new Unicorn("Celestia", 200, 90);
    }

    @Test
    @DisplayName("Test Unicorn creation with all parameters")
    void testUnicornCreation() {
        assertNotNull(unicorn);
        assertEquals("Celestia", unicorn.getName());
        assertEquals(200, unicorn.getAge());
        assertEquals("Unicorn", unicorn.getCreatureType());
        assertEquals(90, unicorn.getPurityLevel());
    }

    @Test
    @DisplayName("Test Unicorn creation with default purity")
    void testUnicornCreationWithDefaultPurity() {
        Unicorn defaultUnicorn = new Unicorn("Luna", 150);
        assertEquals(100, defaultUnicorn.getPurityLevel());
    }

    @Test
    @DisplayName("Test purity level validation in constructor")
    void testPurityLevelValidation() {
        assertThrows(IllegalArgumentException.class, () -> new Unicorn("Invalid", 100, -10));
        assertThrows(IllegalArgumentException.class, () -> new Unicorn("Invalid", 100, 150));
    }

    @Test
    @DisplayName("Test divine healing ability execution")
    void testDivineHealingAbility() {
        // Damage the unicorn first
        unicorn.takeDamage(50);
        int healthBefore = unicorn.getHealth();

        String result = unicorn.executeAbility();
        assertNotNull(result);
        assertTrue(result.contains("heal") || result.contains("divine"));

        // Health should increase (or at least not decrease further)
        assertTrue(unicorn.getHealth() >= healthBefore);
    }

    @Test
    @DisplayName("Test ability execution with insufficient mana")
    void testAbilityWithInsufficientMana() {
        unicorn.setMana(0);
        String result = unicorn.executeAbility();
        assertTrue(result.contains("cannot use") || result.contains("not enough mana"));
    }

    @Test
    @DisplayName("Test canUseAbility method")
    void testCanUseAbility() {
        assertTrue(unicorn.canUseAbility());

        unicorn.setMana(0);
        assertFalse(unicorn.canUseAbility());
    }

    @Test
    @DisplayName("Test ability cost")
    void testAbilityCost() {
        int initialMana = unicorn.getMana();
        unicorn.takeDamage(30); // Ensure unicorn can heal
        unicorn.executeAbility();
        assertEquals(initialMana - unicorn.getAbilityCost(), unicorn.getMana());
    }

    @Test
    @DisplayName("Test ability name")
    void testAbilityName() {
        String abilityName = unicorn.getAbilityName();
        assertEquals("Divine Healing", abilityName);
    }

    @Test
    @DisplayName("Test ability description")
    void testAbilityDescription() {
        String description = unicorn.getAbilityDescription();
        assertNotNull(description);
        assertTrue(description.contains("purity") || description.contains("heal"));
    }

    @Test
    @DisplayName("Test magical shield creation")
    void testCreateMagicalShield() {
        String result = unicorn.createMagicalShield();
        assertNotNull(result);
        assertTrue(result.contains("shield"));
        assertTrue(unicorn.hasShield());
    }

    @Test
    @DisplayName("Test shield creation with insufficient mana")
    void testShieldWithInsufficientMana() {
        unicorn.setMana(10); // Not enough for shield (costs 20)
        String result = unicorn.createMagicalShield();
        assertTrue(result.contains("not enough mana") || result.contains("doesn't have"));
        assertFalse(unicorn.hasShield());
    }

    @Test
    @DisplayName("Test shield cannot be created twice")
    void testDuplicateShieldCreation() {
        unicorn.createMagicalShield();
        String result = unicorn.createMagicalShield();
        assertTrue(result.contains("already has"));
    }

    @Test
    @DisplayName("Test shield reduces damage")
    void testShieldReducesDamage() {
        unicorn.createMagicalShield();
        assertTrue(unicorn.hasShield());

        int healthBefore = unicorn.getHealth();
        unicorn.takeDamage(40);

        // Shield should have reduced damage and broken
        assertTrue(unicorn.getHealth() > healthBefore - 40);
        assertFalse(unicorn.hasShield()); // Shield breaks after taking damage
    }

    @Test
    @DisplayName("Test purify method")
    void testPurify() {
        Unicorn impureUnicorn = new Unicorn("Shadow", 100, 50);
        int purityBefore = impureUnicorn.getPurityLevel();

        String result = impureUnicorn.purify();
        assertNotNull(result);
        assertTrue(result.contains("purity") || result.contains("purification"));
        assertTrue(impureUnicorn.getPurityLevel() > purityBefore);
    }

    @Test
    @DisplayName("Test purity affects magic power")
    void testPurityAffectsMagicPower() {
        Unicorn lowPurityUnicorn = new Unicorn("Dark", 100, 20);
        Unicorn highPurityUnicorn = new Unicorn("Light", 100, 100);

        assertTrue(highPurityUnicorn.getMagicPower() > lowPurityUnicorn.getMagicPower());
    }

    @Test
    @DisplayName("Test display info")
    void testDisplayInfo() {
        String info = unicorn.displayInfo();
        assertNotNull(info);
        assertTrue(info.contains("UNICORN"));
        assertTrue(info.contains("Celestia"));
        assertTrue(info.contains("Purity"));
    }

    @Test
    @DisplayName("Test toString method")
    void testToString() {
        String str = unicorn.toString();
        assertTrue(str.contains("Unicorn"));
        assertTrue(str.contains("Celestia"));
        assertTrue(str.contains("90"));
    }

    @Test
    @DisplayName("Test setPurityLevel updates magic power")
    void testSetPurityLevelUpdatesMagicPower() {
        int magicBefore = unicorn.getMagicPower();
        unicorn.setPurityLevel(100);
        assertTrue(unicorn.getMagicPower() >= magicBefore);
    }

    @Test
    @DisplayName("Test setPurityLevel validation")
    void testSetPurityLevelValidation() {
        assertThrows(IllegalArgumentException.class, () -> unicorn.setPurityLevel(-10));
        assertThrows(IllegalArgumentException.class, () -> unicorn.setPurityLevel(150));
    }

    @Test
    @DisplayName("Test setMagicPower validation")
    void testSetMagicPowerValidation() {
        assertThrows(IllegalArgumentException.class, () -> unicorn.setMagicPower(-10));
    }

    @Test
    @DisplayName("Test perform special ability")
    void testPerformSpecialAbility() {
        unicorn.takeDamage(30);
        String result = unicorn.performSpecialAbility();
        assertNotNull(result);
        assertTrue(result.length() > 0);
    }

    @Test
    @DisplayName("Test inherited attributes")
    void testInheritedAttributes() {
        assertEquals(100, unicorn.getHealth());
        assertEquals(100, unicorn.getMana());
        assertEquals(1, unicorn.getLevel());
        assertTrue(unicorn.isAlive());
    }

    @Test
    @DisplayName("Test purify at max purity")
    void testPurifyAtMaxPurity() {
        Unicorn maxPurityUnicorn = new Unicorn("Pure", 100, 100);
        int purityBefore = maxPurityUnicorn.getPurityLevel();
        maxPurityUnicorn.purify();
        assertEquals(100, maxPurityUnicorn.getPurityLevel()); // Should stay at 100
    }
}
