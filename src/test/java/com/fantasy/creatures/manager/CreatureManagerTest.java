package com.fantasy.creatures.manager;

import com.fantasy.creatures.model.*;
import org.junit.jupiter.api.*;

import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for the CreatureManager class.
 * Tests all CRUD operations, filtering, sorting, and statistics.
 *
 * @author Fantasy Creature Management System
 * @version 1.0
 */
@DisplayName("CreatureManager Tests")
class CreatureManagerTest {

    private CreatureManager manager;
    private Dragon dragon;
    private Unicorn unicorn;
    private Phoenix phoenix;

    @BeforeEach
    void setUp() {
        manager = new CreatureManager();
        dragon = new Dragon("Smaug", 500, Dragon.ElementType.FIRE);
        unicorn = new Unicorn("Celestia", 200, 90);
        phoenix = new Phoenix("Fawkes", 1000, 3);
    }

    @AfterEach
    void tearDown() {
        manager.shutdown();
    }

    // CRUD Operation Tests

    @Test
    @DisplayName("Test adding a creature")
    void testAddCreature() {
        assertTrue(manager.addCreature(dragon));
        assertEquals(1, manager.getCreatureCount());
    }

    @Test
    @DisplayName("Test adding null creature throws exception")
    void testAddNullCreature() {
        assertThrows(IllegalArgumentException.class, () -> manager.addCreature(null));
    }

    @Test
    @DisplayName("Test adding duplicate creature returns false")
    void testAddDuplicateCreature() {
        manager.addCreature(dragon);
        assertFalse(manager.addCreature(dragon)); // Same instance, same ID
    }

    @Test
    @DisplayName("Test adding multiple creatures")
    void testAddMultipleCreatures() {
        manager.addCreature(dragon);
        manager.addCreature(unicorn);
        manager.addCreature(phoenix);
        assertEquals(3, manager.getCreatureCount());
    }

    @Test
    @DisplayName("Test getting a creature by ID")
    void testGetCreature() {
        manager.addCreature(dragon);
        CreatureObjective retrieved = manager.getCreature(dragon.getId());
        assertNotNull(retrieved);
        assertEquals(dragon.getName(), retrieved.getName());
    }

    @Test
    @DisplayName("Test getting non-existent creature returns null")
    void testGetNonExistentCreature() {
        assertNull(manager.getCreature("non-existent-id"));
    }

    @Test
    @DisplayName("Test getting creature with null ID throws exception")
    void testGetCreatureWithNullId() {
        assertThrows(IllegalArgumentException.class, () -> manager.getCreature(null));
    }

    @Test
    @DisplayName("Test removing a creature")
    void testRemoveCreature() {
        manager.addCreature(dragon);
        assertTrue(manager.removeCreature(dragon.getId()));
        assertEquals(0, manager.getCreatureCount());
    }

    @Test
    @DisplayName("Test removing non-existent creature returns false")
    void testRemoveNonExistentCreature() {
        assertFalse(manager.removeCreature("non-existent-id"));
    }

    @Test
    @DisplayName("Test removing creature with null ID throws exception")
    void testRemoveCreatureWithNullId() {
        assertThrows(IllegalArgumentException.class, () -> manager.removeCreature(null));
    }

    @Test
    @DisplayName("Test updating a creature")
    void testUpdateCreature() {
        manager.addCreature(dragon);
        Dragon updatedDragon = new Dragon("Updated", 600, Dragon.ElementType.ICE);
        assertTrue(manager.updateCreature(dragon.getId(), updatedDragon));

        CreatureObjective retrieved = manager.getCreature(dragon.getId());
        assertEquals("Updated", retrieved.getName());
    }

    @Test
    @DisplayName("Test updating non-existent creature returns false")
    void testUpdateNonExistentCreature() {
        assertFalse(manager.updateCreature("non-existent-id", dragon));
    }

    @Test
    @DisplayName("Test get all creatures")
    void testGetAllCreatures() {
        manager.addCreature(dragon);
        manager.addCreature(unicorn);
        manager.addCreature(phoenix);

        List<CreatureObjective> all = manager.getAllCreatures();
        assertEquals(3, all.size());
    }

    @Test
    @DisplayName("Test get all creatures returns empty list when none exist")
    void testGetAllCreaturesEmpty() {
        List<CreatureObjective> all = manager.getAllCreatures();
        assertTrue(all.isEmpty());
    }

    // Filtering Tests

    @Test
    @DisplayName("Test filter by type - Dragon")
    void testFilterByTypeDragon() {
        manager.addCreature(dragon);
        manager.addCreature(unicorn);
        manager.addCreature(phoenix);

        List<CreatureObjective> dragons = manager.filterByType("Dragon");
        assertEquals(1, dragons.size());
        assertEquals("Dragon", dragons.get(0).getCreatureType());
    }

    @Test
    @DisplayName("Test filter by type - Unicorn")
    void testFilterByTypeUnicorn() {
        manager.addCreature(dragon);
        manager.addCreature(unicorn);

        List<CreatureObjective> unicorns = manager.filterByType("Unicorn");
        assertEquals(1, unicorns.size());
        assertEquals("Unicorn", unicorns.get(0).getCreatureType());
    }

    @Test
    @DisplayName("Test filter by type with null throws exception")
    void testFilterByTypeNull() {
        assertThrows(IllegalArgumentException.class, () -> manager.filterByType(null));
    }

    @Test
    @DisplayName("Test filter by age range")
    void testFilterByAgeRange() {
        manager.addCreature(dragon);    // Age 500
        manager.addCreature(unicorn);   // Age 200
        manager.addCreature(phoenix);   // Age 1000

        List<CreatureObjective> filtered = manager.filterByAgeRange(200, 600);
        assertEquals(2, filtered.size());
    }

    @Test
    @DisplayName("Test filter by age range with invalid range throws exception")
    void testFilterByAgeRangeInvalid() {
        assertThrows(IllegalArgumentException.class, () -> manager.filterByAgeRange(100, 50));
    }

    @Test
    @DisplayName("Test filter by level range")
    void testFilterByLevelRange() {
        manager.addCreature(dragon);
        dragon.setLevel(5);
        manager.addCreature(unicorn);
        unicorn.setLevel(3);
        manager.addCreature(phoenix);
        phoenix.setLevel(10);

        List<CreatureObjective> filtered = manager.filterByLevelRange(3, 6);
        assertEquals(2, filtered.size());
    }

    @Test
    @DisplayName("Test search by name")
    void testSearchByName() {
        manager.addCreature(dragon);    // Smaug
        manager.addCreature(unicorn);   // Celestia
        manager.addCreature(phoenix);   // Fawkes

        List<CreatureObjective> results = manager.searchByName("sma");
        assertEquals(1, results.size());
        assertEquals("Smaug", results.get(0).getName());
    }

    @Test
    @DisplayName("Test search by name is case-insensitive")
    void testSearchByNameCaseInsensitive() {
        manager.addCreature(dragon);
        List<CreatureObjective> results = manager.searchByName("SMAUG");
        assertEquals(1, results.size());
    }

    // Sorting Tests

    @Test
    @DisplayName("Test sort by name ascending")
    void testSortByNameAscending() {
        manager.addCreature(dragon);    // Smaug
        manager.addCreature(unicorn);   // Celestia
        manager.addCreature(phoenix);   // Fawkes

        List<CreatureObjective> sorted = manager.sortByName(true);
        assertEquals("Celestia", sorted.get(0).getName());
        assertEquals("Fawkes", sorted.get(1).getName());
        assertEquals("Smaug", sorted.get(2).getName());
    }

    @Test
    @DisplayName("Test sort by name descending")
    void testSortByNameDescending() {
        manager.addCreature(dragon);
        manager.addCreature(unicorn);
        manager.addCreature(phoenix);

        List<CreatureObjective> sorted = manager.sortByName(false);
        assertEquals("Smaug", sorted.get(0).getName());
    }

    @Test
    @DisplayName("Test sort by age ascending")
    void testSortByAgeAscending() {
        manager.addCreature(dragon);    // 500
        manager.addCreature(unicorn);   // 200
        manager.addCreature(phoenix);   // 1000

        List<CreatureObjective> sorted = manager.sortByAge(true);
        assertEquals(200, sorted.get(0).getAge());
        assertEquals(500, sorted.get(1).getAge());
        assertEquals(1000, sorted.get(2).getAge());
    }

    @Test
    @DisplayName("Test sort by level ascending")
    void testSortByLevelAscending() {
        dragon.setLevel(5);
        unicorn.setLevel(2);
        phoenix.setLevel(8);

        manager.addCreature(dragon);
        manager.addCreature(unicorn);
        manager.addCreature(phoenix);

        List<CreatureObjective> sorted = manager.sortByLevel(true);
        assertEquals(2, sorted.get(0).getLevel());
        assertEquals(5, sorted.get(1).getLevel());
        assertEquals(8, sorted.get(2).getLevel());
    }

    @Test
    @DisplayName("Test sort by type")
    void testSortByType() {
        manager.addCreature(phoenix);
        manager.addCreature(dragon);
        manager.addCreature(unicorn);

        List<CreatureObjective> sorted = manager.sortByType(true);
        assertEquals("Dragon", sorted.get(0).getCreatureType());
        assertEquals("Phoenix", sorted.get(1).getCreatureType());
        assertEquals("Unicorn", sorted.get(2).getCreatureType());
    }

    // Statistics Tests

    @Test
    @DisplayName("Test get average age")
    void testGetAverageAge() {
        manager.addCreature(dragon);    // 500
        manager.addCreature(unicorn);   // 200
        manager.addCreature(phoenix);   // 1000

        double avgAge = manager.getAverageAge();
        assertEquals(566.67, avgAge, 0.1);
    }

    @Test
    @DisplayName("Test get average age with no creatures")
    void testGetAverageAgeEmpty() {
        assertEquals(0.0, manager.getAverageAge());
    }

    @Test
    @DisplayName("Test get average level")
    void testGetAverageLevel() {
        dragon.setLevel(5);
        unicorn.setLevel(3);
        phoenix.setLevel(7);

        manager.addCreature(dragon);
        manager.addCreature(unicorn);
        manager.addCreature(phoenix);

        double avgLevel = manager.getAverageLevel();
        assertEquals(5.0, avgLevel, 0.01);
    }

    @Test
    @DisplayName("Test get type distribution")
    void testGetTypeDistribution() {
        manager.addCreature(dragon);
        manager.addCreature(new Dragon("Draco", 300, Dragon.ElementType.ICE));
        manager.addCreature(unicorn);
        manager.addCreature(phoenix);

        Map<String, Long> distribution = manager.getTypeDistribution();
        assertEquals(2L, distribution.get("Dragon"));
        assertEquals(1L, distribution.get("Unicorn"));
        assertEquals(1L, distribution.get("Phoenix"));
    }

    @Test
    @DisplayName("Test get statistics")
    void testGetStatistics() {
        manager.addCreature(dragon);
        manager.addCreature(unicorn);
        manager.addCreature(phoenix);

        String stats = manager.getStatistics();
        assertNotNull(stats);
        assertTrue(stats.contains("Total Creatures"));
        assertTrue(stats.contains("Average Age"));
        assertTrue(stats.contains("Type Distribution"));
    }

    @Test
    @DisplayName("Test get statistics with no creatures")
    void testGetStatisticsEmpty() {
        String stats = manager.getStatistics();
        assertTrue(stats.contains("No creatures"));
    }

    // Multi-threading Tests

    @Test
    @DisplayName("Test execute all abilities in parallel")
    void testExecuteAllAbilitiesInParallel() {
        manager.addCreature(dragon);
        manager.addCreature(unicorn);
        manager.addCreature(phoenix);

        List<String> results = manager.executeAllAbilitiesInParallel();
        assertEquals(3, results.size());

        for (String result : results) {
            assertNotNull(result);
            assertFalse(result.isEmpty());
        }
    }

    @Test
    @DisplayName("Test execute abilities with no creatures")
    void testExecuteAbilitiesEmpty() {
        List<String> results = manager.executeAllAbilitiesInParallel();
        assertTrue(results.isEmpty());
    }

    // Utility Tests

    @Test
    @DisplayName("Test clear all")
    void testClearAll() {
        manager.addCreature(dragon);
        manager.addCreature(unicorn);
        manager.addCreature(phoenix);

        manager.clearAll();
        assertEquals(0, manager.getCreatureCount());
    }

    @Test
    @DisplayName("Test replace all")
    void testReplaceAll() {
        manager.addCreature(dragon);

        List<CreatureObjective> newCreatures = List.of(unicorn, phoenix);
        manager.replaceAll(newCreatures);

        assertEquals(2, manager.getCreatureCount());
        assertNull(manager.getCreature(dragon.getId()));
        assertNotNull(manager.getCreature(unicorn.getId()));
    }

    @Test
    @DisplayName("Test replace all with null throws exception")
    void testReplaceAllWithNull() {
        assertThrows(IllegalArgumentException.class, () -> manager.replaceAll(null));
    }

    @Test
    @DisplayName("Test toString method")
    void testToString() {
        manager.addCreature(dragon);
        String str = manager.toString();
        assertTrue(str.contains("CreatureManager"));
        assertTrue(str.contains("1"));
    }
}
