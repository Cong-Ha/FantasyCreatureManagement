package com.fantasy.creatures.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for the Dragon class.
 * Tests all Dragon-specific functionality including abilities and attributes.
 *
 * @author Fantasy Creature Management System
 * @version 1.0
 */
@DisplayName("Dragon Tests")
class DragonTest {

    private Dragon dragon;

    @BeforeEach
    void setUp() {
        // Create a fresh dragon before each test
        dragon = new Dragon("Smaug", 500, Dragon.ElementType.FIRE);
    }

    @Test
    @DisplayName("Test Dragon creation with all parameters")
    void testDragonCreation() {
        assertNotNull(dragon);
        assertEquals("Smaug", dragon.getName());
        assertEquals(500, dragon.getAge());
        assertEquals("Dragon", dragon.getCreatureType());
        assertEquals(Dragon.ElementType.FIRE, dragon.getElementType());
        assertTrue(dragon.canFly());
    }

    @Test
    @DisplayName("Test Dragon creation with default element type")
    void testDragonCreationWithDefaultElement() {
        Dragon defaultDragon = new Dragon("Draco", 100);
        assertEquals(Dragon.ElementType.FIRE, defaultDragon.getElementType());
    }

    @Test
    @DisplayName("Test fire breath ability execution")
    void testFireBreathAbility() {
        String result = dragon.executeAbility();
        assertNotNull(result);
        assertTrue(result.contains("breath"));
        assertTrue(dragon.getMana() < dragon.getMaxMana()); // Mana should be consumed
    }

    @Test
    @DisplayName("Test ability execution with insufficient mana")
    void testAbilityWithInsufficientMana() {
        // Deplete mana
        dragon.setMana(0);
        String result = dragon.executeAbility();
        assertTrue(result.contains("cannot use") || result.contains("not enough mana"));
    }

    @Test
    @DisplayName("Test canUseAbility method")
    void testCanUseAbility() {
        assertTrue(dragon.canUseAbility());

        dragon.setMana(0);
        assertFalse(dragon.canUseAbility());
    }

    @Test
    @DisplayName("Test ability cost")
    void testAbilityCost() {
        int initialMana = dragon.getMana();
        dragon.executeAbility();
        assertEquals(initialMana - dragon.getAbilityCost(), dragon.getMana());
    }

    @Test
    @DisplayName("Test ability name matches element type")
    void testAbilityName() {
        String abilityName = dragon.getAbilityName();
        assertTrue(abilityName.contains("FIRE"));
        assertTrue(abilityName.contains("Breath"));
    }

    @Test
    @DisplayName("Test ability description")
    void testAbilityDescription() {
        String description = dragon.getAbilityDescription();
        assertNotNull(description);
        assertFalse(description.isEmpty());
    }

    @Test
    @DisplayName("Test melee attack")
    void testMeleeAttack() {
        String result = dragon.meleeAttack();
        assertNotNull(result);
        assertTrue(result.contains("slash") || result.contains("claw"));
    }

    @Test
    @DisplayName("Test take flight")
    void testTakeFlight() {
        String result = dragon.takeFlight();
        assertTrue(result.contains("wings") || result.contains("skies"));

        dragon.setCanFly(false);
        result = dragon.takeFlight();
        assertTrue(result.contains("unable"));
    }

    @Test
    @DisplayName("Test different element types")
    void testDifferentElementTypes() {
        Dragon iceDragon = new Dragon("Frost", 300, Dragon.ElementType.ICE);
        assertEquals(Dragon.ElementType.ICE, iceDragon.getElementType());

        Dragon lightningDragon = new Dragon("Storm", 400, Dragon.ElementType.LIGHTNING);
        assertEquals(Dragon.ElementType.LIGHTNING, lightningDragon.getElementType());
    }

    @Test
    @DisplayName("Test display info")
    void testDisplayInfo() {
        String info = dragon.displayInfo();
        assertNotNull(info);
        assertTrue(info.contains("DRAGON"));
        assertTrue(info.contains("Smaug"));
        assertTrue(info.contains("Element"));
    }

    @Test
    @DisplayName("Test toString method")
    void testToString() {
        String str = dragon.toString();
        assertTrue(str.contains("Dragon"));
        assertTrue(str.contains("Smaug"));
    }

    @Test
    @DisplayName("Test element type setter with null")
    void testSetElementTypeWithNull() {
        assertThrows(IllegalArgumentException.class, () -> dragon.setElementType(null));
    }

    @Test
    @DisplayName("Test fire breath power setter with negative value")
    void testSetFireBreathPowerNegative() {
        assertThrows(IllegalArgumentException.class, () -> dragon.setFireBreathPower(-10));
    }

    @Test
    @DisplayName("Test fire breath power increases with age")
    void testFireBreathPowerWithAge() {
        Dragon youngDragon = new Dragon("Baby", 10, Dragon.ElementType.FIRE);
        Dragon oldDragon = new Dragon("Ancient", 1000, Dragon.ElementType.FIRE);

        assertTrue(oldDragon.getFireBreathPower() > youngDragon.getFireBreathPower());
    }

    @Test
    @DisplayName("Test perform special ability")
    void testPerformSpecialAbility() {
        String result = dragon.performSpecialAbility();
        assertNotNull(result);
        assertTrue(result.length() > 0);
    }

    @Test
    @DisplayName("Test inherited health and mana")
    void testInheritedAttributes() {
        assertEquals(100, dragon.getHealth());
        assertEquals(100, dragon.getMana());
        assertEquals(1, dragon.getLevel());
        assertTrue(dragon.isAlive());
    }
}
