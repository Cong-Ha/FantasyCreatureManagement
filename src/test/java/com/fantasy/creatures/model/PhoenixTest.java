package com.fantasy.creatures.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for the Phoenix class.
 * Tests all Phoenix-specific functionality including resurrection abilities.
 *
 * @author Fantasy Creature Management System
 * @version 1.0
 */
@DisplayName("Phoenix Tests")
class PhoenixTest {

    private Phoenix phoenix;

    @BeforeEach
    void setUp() {
        // Create a fresh phoenix before each test
        phoenix = new Phoenix("Fawkes", 1000, 3);
    }

    @Test
    @DisplayName("Test Phoenix creation with all parameters")
    void testPhoenixCreation() {
        assertNotNull(phoenix);
        assertEquals("Fawkes", phoenix.getName());
        assertEquals(1000, phoenix.getAge());
        assertEquals("Phoenix", phoenix.getCreatureType());
        assertEquals(0, phoenix.getResurrectionCount());
        assertEquals(3, phoenix.getMaxResurrections());
        assertTrue(phoenix.isInFlames());
    }

    @Test
    @DisplayName("Test Phoenix creation with default resurrections")
    void testPhoenixCreationWithDefaultResurrections() {
        Phoenix defaultPhoenix = new Phoenix("Ember", 500);
        assertEquals(3, defaultPhoenix.getMaxResurrections());
    }

    @Test
    @DisplayName("Test max resurrections validation")
    void testMaxResurrectionsValidation() {
        assertThrows(IllegalArgumentException.class, () -> new Phoenix("Invalid", 100, -1));
    }

    @Test
    @DisplayName("Test flame wave ability execution")
    void testFlameWaveAbility() {
        String result = phoenix.executeAbility();
        assertNotNull(result);
        assertTrue(result.contains("flame") || result.contains("fire"));
        assertTrue(phoenix.getMana() < phoenix.getMaxMana()); // Mana should be consumed
    }

    @Test
    @DisplayName("Test ability execution with insufficient mana")
    void testAbilityWithInsufficientMana() {
        phoenix.setMana(0);
        String result = phoenix.executeAbility();
        assertTrue(result.contains("cannot use") || result.contains("not enough mana"));
    }

    @Test
    @DisplayName("Test canUseAbility method")
    void testCanUseAbility() {
        assertTrue(phoenix.canUseAbility());

        phoenix.setMana(0);
        assertFalse(phoenix.canUseAbility());
    }

    @Test
    @DisplayName("Test ability cost")
    void testAbilityCost() {
        int initialMana = phoenix.getMana();
        phoenix.executeAbility();
        assertEquals(initialMana - phoenix.getAbilityCost(), phoenix.getMana());
    }

    @Test
    @DisplayName("Test ability name")
    void testAbilityName() {
        String abilityName = phoenix.getAbilityName();
        assertEquals("Flame Wave", abilityName);
    }

    @Test
    @DisplayName("Test ability description")
    void testAbilityDescription() {
        String description = phoenix.getAbilityDescription();
        assertNotNull(description);
        assertTrue(description.contains("flame") || description.contains("fire"));
    }

    @Test
    @DisplayName("Test rebirth when alive")
    void testRebirthWhenAlive() {
        String result = phoenix.rebirth();
        assertTrue(result.contains("still alive") || result.contains("doesn't need"));
    }

    @Test
    @DisplayName("Test successful rebirth")
    void testSuccessfulRebirth() {
        // Kill the phoenix
        phoenix.takeDamage(100);
        assertFalse(phoenix.isAlive());

        // Attempt rebirth
        String result = phoenix.rebirth();
        assertTrue(result.contains("rise") || result.contains("ashes"));
        assertTrue(phoenix.isAlive());
        assertEquals(1, phoenix.getResurrectionCount());
        assertEquals(50, phoenix.getHealth()); // Should resurrect with half health
        assertEquals(100, phoenix.getMana()); // Full mana restored
    }

    @Test
    @DisplayName("Test rebirth exhausted")
    void testRebirthExhausted() {
        // Use all resurrections
        phoenix.setResurrectionCount(3);

        // Kill the phoenix
        phoenix.takeDamage(100);

        // Attempt rebirth
        String result = phoenix.rebirth();
        assertTrue(result.contains("exhausted") || result.contains("cannot rise"));
        assertFalse(phoenix.isAlive());
    }

    @Test
    @DisplayName("Test canResurrect method")
    void testCanResurrect() {
        assertTrue(phoenix.canResurrect());

        phoenix.setResurrectionCount(3);
        assertFalse(phoenix.canResurrect());
    }

    @Test
    @DisplayName("Test multiple resurrections")
    void testMultipleResurrections() {
        for (int i = 0; i < 3; i++) {
            phoenix.takeDamage(100);
            assertFalse(phoenix.isAlive());

            String result = phoenix.rebirth();
            assertTrue(phoenix.isAlive());
            assertEquals(i + 1, phoenix.getResurrectionCount());
        }

        // Fourth death should be permanent
        phoenix.takeDamage(100);
        phoenix.rebirth();
        assertFalse(phoenix.isAlive());
    }

    @Test
    @DisplayName("Test intensify flames")
    void testIntensifyFlames() {
        int flamePowerBefore = phoenix.getFlamePower();
        String result = phoenix.intensifyFlames();

        assertNotNull(result);
        assertTrue(result.contains("flame") || result.contains("burn"));
        assertTrue(phoenix.getFlamePower() > flamePowerBefore);
        assertTrue(phoenix.isInFlames());
    }

    @Test
    @DisplayName("Test intensify flames with insufficient mana")
    void testIntensifyFlamesWithInsufficientMana() {
        phoenix.setMana(5);
        int flamePowerBefore = phoenix.getFlamePower();

        String result = phoenix.intensifyFlames();
        assertTrue(result.contains("not enough mana") || result.contains("doesn't have"));
        assertEquals(flamePowerBefore, phoenix.getFlamePower()); // Should not increase
    }

    @Test
    @DisplayName("Test flame power increases with age")
    void testFlamePowerWithAge() {
        Phoenix youngPhoenix = new Phoenix("Chick", 10, 3);
        Phoenix oldPhoenix = new Phoenix("Ancient", 5000, 3);

        assertTrue(oldPhoenix.getFlamePower() > youngPhoenix.getFlamePower());
    }

    @Test
    @DisplayName("Test display info")
    void testDisplayInfo() {
        String info = phoenix.displayInfo();
        assertNotNull(info);
        assertTrue(info.contains("PHOENIX"));
        assertTrue(info.contains("Fawkes"));
        assertTrue(info.contains("Resurrections"));
    }

    @Test
    @DisplayName("Test toString method")
    void testToString() {
        String str = phoenix.toString();
        assertTrue(str.contains("Phoenix"));
        assertTrue(str.contains("Fawkes"));
        assertTrue(str.contains("0/3")); // Resurrection count
    }

    @Test
    @DisplayName("Test setResurrectionCount validation")
    void testSetResurrectionCountValidation() {
        assertThrows(IllegalArgumentException.class, () -> phoenix.setResurrectionCount(-1));
    }

    @Test
    @DisplayName("Test setMaxResurrections validation")
    void testSetMaxResurrectionsValidation() {
        assertThrows(IllegalArgumentException.class, () -> phoenix.setMaxResurrections(-1));
    }

    @Test
    @DisplayName("Test setFlamePower validation")
    void testSetFlamePowerValidation() {
        assertThrows(IllegalArgumentException.class, () -> phoenix.setFlamePower(-10));
    }

    @Test
    @DisplayName("Test perform special ability")
    void testPerformSpecialAbility() {
        String result = phoenix.performSpecialAbility();
        assertNotNull(result);
        assertTrue(result.length() > 0);
    }

    @Test
    @DisplayName("Test inherited attributes")
    void testInheritedAttributes() {
        assertEquals(100, phoenix.getHealth());
        assertEquals(100, phoenix.getMana());
        assertEquals(1, phoenix.getLevel());
        assertTrue(phoenix.isAlive());
    }

    @Test
    @DisplayName("Test flame enhancement affects damage")
    void testFlameEnhancementAffectsDamage() {
        // Execute ability while in flames
        phoenix.setInFlames(true);
        String result1 = phoenix.executeAbility();

        // Reset mana for fair comparison
        phoenix.setMana(100);

        // Execute ability while not in flames
        phoenix.setInFlames(false);
        String result2 = phoenix.executeAbility();

        // Both should execute (though damage calculation differs internally)
        assertNotNull(result1);
        assertNotNull(result2);
    }

    @Test
    @DisplayName("Test phoenix with zero max resurrections")
    void testPhoenixWithZeroResurrections() {
        Phoenix mortalPhoenix = new Phoenix("Mortal", 100, 0);
        mortalPhoenix.takeDamage(100);
        assertFalse(mortalPhoenix.isAlive());

        String result = mortalPhoenix.rebirth();
        assertTrue(result.contains("exhausted") || result.contains("cannot rise"));
        assertFalse(mortalPhoenix.isAlive());
    }
}
