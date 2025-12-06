package com.fantasy.creatures.manager;

import com.fantasy.creatures.model.CreatureObjective;

import java.util.*;
import java.util.concurrent.*;
import java.util.stream.Collectors;

/**
 * CreatureManager handles all CRUD operations for fantasy creatures.
 * This class provides functionality for adding, removing, updating, and querying creatures.
 * It also includes advanced features like filtering, sorting, and statistical analysis.
 *
 * This class demonstrates the use of collections, streams, and multi-threading.
 *
 * @author Fantasy Creature Management System
 * @version 1.0
 */
public class CreatureManager {

    // Store creatures in a HashMap for O(1) lookup by ID
    private final Map<String, CreatureObjective> creatures;

    // Thread pool for executing abilities in parallel
    private final ExecutorService executorService;

    /**
     * Constructor initializes the creature storage and thread pool.
     */
    public CreatureManager() {
        this.creatures = new ConcurrentHashMap<>();
        this.executorService = Executors.newFixedThreadPool(4);
    }

    /**
     * Adds a new creature to the management system.
     *
     * @param creature The creature to add
     * @return true if added successfully, false if creature with same ID already exists
     * @throws IllegalArgumentException if creature is null
     */
    public boolean addCreature(CreatureObjective creature) {
        if (creature == null) {
            throw new IllegalArgumentException("Creature cannot be null");
        }

        if (creatures.containsKey(creature.getId())) {
            return false;  // Creature with this ID already exists
        }

        creatures.put(creature.getId(), creature);
        return true;
    }

    /**
     * Removes a creature from the management system.
     *
     * @param id The ID of the creature to remove
     * @return true if removed successfully, false if creature not found
     * @throws IllegalArgumentException if id is null or empty
     */
    public boolean removeCreature(String id) {
        if (id == null || id.trim().isEmpty()) {
            throw new IllegalArgumentException("ID cannot be null or empty");
        }

        return creatures.remove(id) != null;
    }

    /**
     * Gets a creature by its ID.
     *
     * @param id The ID of the creature to retrieve
     * @return The creature if found, null otherwise
     * @throws IllegalArgumentException if id is null or empty
     */
    public CreatureObjective getCreature(String id) {
        if (id == null || id.trim().isEmpty()) {
            throw new IllegalArgumentException("ID cannot be null or empty");
        }

        return creatures.get(id);
    }

    /**
     * Updates a creature's attributes.
     *
     * @param id The ID of the creature to update
     * @param updatedCreature The creature with updated values
     * @return true if updated successfully, false if creature not found
     * @throws IllegalArgumentException if parameters are invalid
     */
    public boolean updateCreature(String id, CreatureObjective updatedCreature) {
        if (id == null || id.trim().isEmpty()) {
            throw new IllegalArgumentException("ID cannot be null or empty");
        }
        if (updatedCreature == null) {
            throw new IllegalArgumentException("Updated creature cannot be null");
        }

        if (!creatures.containsKey(id)) {
            return false;
        }

        creatures.put(id, updatedCreature);
        return true;
    }

    /**
     * Gets all creatures in the system.
     *
     * @return A list of all creatures
     */
    public List<CreatureObjective> getAllCreatures() {
        return new ArrayList<>(creatures.values());
    }

    /**
     * Gets the total number of creatures.
     *
     * @return The count of creatures
     */
    public int getCreatureCount() {
        return creatures.size();
    }

    /**
     * Filters creatures by type (Dragon, Unicorn, Phoenix).
     *
     * @param type The type of creature to filter
     * @return A list of creatures matching the specified type
     * @throws IllegalArgumentException if type is null or empty
     */
    public List<CreatureObjective> filterByType(String type) {
        if (type == null || type.trim().isEmpty()) {
            throw new IllegalArgumentException("Type cannot be null or empty");
        }

        return creatures.values().stream()
                .filter(c -> c.getCreatureType().equalsIgnoreCase(type))
                .collect(Collectors.toList());
    }

    /**
     * Filters creatures by age range.
     *
     * @param minAge The minimum age (inclusive)
     * @param maxAge The maximum age (inclusive)
     * @return A list of creatures within the age range
     * @throws IllegalArgumentException if age range is invalid
     */
    public List<CreatureObjective> filterByAgeRange(int minAge, int maxAge) {
        if (minAge < 0 || maxAge < 0) {
            throw new IllegalArgumentException("Age cannot be negative");
        }
        if (minAge > maxAge) {
            throw new IllegalArgumentException("Min age cannot be greater than max age");
        }

        return creatures.values().stream()
                .filter(c -> c.getAge() >= minAge && c.getAge() <= maxAge)
                .collect(Collectors.toList());
    }

    /**
     * Filters creatures by level range.
     *
     * @param minLevel The minimum level (inclusive)
     * @param maxLevel The maximum level (inclusive)
     * @return A list of creatures within the level range
     * @throws IllegalArgumentException if level range is invalid
     */
    public List<CreatureObjective> filterByLevelRange(int minLevel, int maxLevel) {
        if (minLevel < 1 || maxLevel < 1) {
            throw new IllegalArgumentException("Level must be at least 1");
        }
        if (minLevel > maxLevel) {
            throw new IllegalArgumentException("Min level cannot be greater than max level");
        }

        return creatures.values().stream()
                .filter(c -> c.getLevel() >= minLevel && c.getLevel() <= maxLevel)
                .collect(Collectors.toList());
    }

    /**
     * Searches for creatures by name (case-insensitive partial match).
     *
     * @param nameQuery The search query
     * @return A list of creatures matching the name query
     * @throws IllegalArgumentException if query is null or empty
     */
    public List<CreatureObjective> searchByName(String nameQuery) {
        if (nameQuery == null || nameQuery.trim().isEmpty()) {
            throw new IllegalArgumentException("Name query cannot be null or empty");
        }

        String query = nameQuery.toLowerCase();
        return creatures.values().stream()
                .filter(c -> c.getName().toLowerCase().contains(query))
                .collect(Collectors.toList());
    }

    /**
     * Sorts creatures by name (alphabetically).
     *
     * @param ascending true for A-Z, false for Z-A
     * @return A sorted list of creatures
     */
    public List<CreatureObjective> sortByName(boolean ascending) {
        Comparator<CreatureObjective> comparator = Comparator.comparing(CreatureObjective::getName);
        if (!ascending) {
            comparator = comparator.reversed();
        }

        return creatures.values().stream()
                .sorted(comparator)
                .collect(Collectors.toList());
    }

    /**
     * Sorts creatures by age.
     *
     * @param ascending true for youngest first, false for oldest first
     * @return A sorted list of creatures
     */
    public List<CreatureObjective> sortByAge(boolean ascending) {
        Comparator<CreatureObjective> comparator = Comparator.comparingInt(CreatureObjective::getAge);
        if (!ascending) {
            comparator = comparator.reversed();
        }

        return creatures.values().stream()
                .sorted(comparator)
                .collect(Collectors.toList());
    }

    /**
     * Sorts creatures by level.
     *
     * @param ascending true for lowest first, false for highest first
     * @return A sorted list of creatures
     */
    public List<CreatureObjective> sortByLevel(boolean ascending) {
        Comparator<CreatureObjective> comparator = Comparator.comparingInt(CreatureObjective::getLevel);
        if (!ascending) {
            comparator = comparator.reversed();
        }

        return creatures.values().stream()
                .sorted(comparator)
                .collect(Collectors.toList());
    }

    /**
     * Sorts creatures by type.
     *
     * @param ascending true for A-Z, false for Z-A
     * @return A sorted list of creatures
     */
    public List<CreatureObjective> sortByType(boolean ascending) {
        Comparator<CreatureObjective> comparator = Comparator.comparing(CreatureObjective::getCreatureType);
        if (!ascending) {
            comparator = comparator.reversed();
        }

        return creatures.values().stream()
                .sorted(comparator)
                .collect(Collectors.toList());
    }

    /**
     * Calculates the average age of all creatures.
     *
     * @return The average age, or 0.0 if no creatures exist
     */
    public double getAverageAge() {
        if (creatures.isEmpty()) {
            return 0.0;
        }

        return creatures.values().stream()
                .mapToInt(CreatureObjective::getAge)
                .average()
                .orElse(0.0);
    }

    /**
     * Calculates the average level of all creatures.
     *
     * @return The average level, or 0.0 if no creatures exist
     */
    public double getAverageLevel() {
        if (creatures.isEmpty()) {
            return 0.0;
        }

        return creatures.values().stream()
                .mapToInt(CreatureObjective::getLevel)
                .average()
                .orElse(0.0);
    }

    /**
     * Gets the distribution of creature types.
     *
     * @return A map with creature types as keys and counts as values
     */
    public Map<String, Long> getTypeDistribution() {
        return creatures.values().stream()
                .collect(Collectors.groupingBy(
                        CreatureObjective::getCreatureType,
                        Collectors.counting()
                ));
    }

    /**
     * Gets detailed statistics about all creatures.
     *
     * @return A formatted string with comprehensive statistics
     */
    public String getStatistics() {
        if (creatures.isEmpty()) {
            return "No creatures in the system.";
        }

        StringBuilder stats = new StringBuilder();
        stats.append("═══════════════════════════════════════════════════════\n");
        stats.append("  CREATURE STATISTICS\n");
        stats.append("═══════════════════════════════════════════════════════\n");
        stats.append(String.format("  Total Creatures:  %d\n", getCreatureCount()));
        stats.append(String.format("  Average Age:      %.1f years\n", getAverageAge()));
        stats.append(String.format("  Average Level:    %.1f\n", getAverageLevel()));
        stats.append("───────────────────────────────────────────────────────\n");
        stats.append("  Type Distribution:\n");

        Map<String, Long> distribution = getTypeDistribution();
        distribution.forEach((type, count) ->
                stats.append(String.format("    - %s: %d (%.1f%%)\n",
                        type, count, (count * 100.0 / getCreatureCount())))
        );

        stats.append("═══════════════════════════════════════════════════════\n");
        return stats.toString();
    }

    /**
     * Executes abilities for all creatures in parallel using multi-threading.
     * This demonstrates the use of ExecutorService for concurrent operations.
     *
     * @return A list of ability execution results
     */
    public List<String> executeAllAbilitiesInParallel() {
        List<Future<String>> futures = new ArrayList<>();

        // Submit all ability executions to the thread pool
        for (CreatureObjective creature : creatures.values()) {
            Future<String> future = executorService.submit(() -> {
                try {
                    return creature.performSpecialAbility();
                } catch (Exception e) {
                    return String.format("Error executing ability for %s: %s",
                            creature.getName(), e.getMessage());
                }
            });
            futures.add(future);
        }

        // Collect all results
        List<String> results = new ArrayList<>();
        for (Future<String> future : futures) {
            try {
                results.add(future.get(5, TimeUnit.SECONDS));  // Timeout after 5 seconds
            } catch (TimeoutException e) {
                results.add("Ability execution timed out");
            } catch (InterruptedException | ExecutionException e) {
                results.add("Error: " + e.getMessage());
            }
        }

        return results;
    }

    /**
     * Removes all creatures from the system.
     */
    public void clearAll() {
        creatures.clear();
    }

    /**
     * Replaces all creatures with a new collection.
     * Useful for loading from file.
     *
     * @param newCreatures The new collection of creatures
     * @throws IllegalArgumentException if newCreatures is null
     */
    public void replaceAll(List<CreatureObjective> newCreatures) {
        if (newCreatures == null) {
            throw new IllegalArgumentException("Creatures list cannot be null");
        }

        creatures.clear();
        for (CreatureObjective creature : newCreatures) {
            if (creature != null) {
                creatures.put(creature.getId(), creature);
            }
        }
    }

    /**
     * Shuts down the executor service.
     * Should be called when the application is closing.
     */
    public void shutdown() {
        executorService.shutdown();
        try {
            if (!executorService.awaitTermination(5, TimeUnit.SECONDS)) {
                executorService.shutdownNow();
            }
        } catch (InterruptedException e) {
            executorService.shutdownNow();
            Thread.currentThread().interrupt();
        }
    }

    /**
     * Returns a summary of the manager state.
     *
     * @return A string with manager information
     */
    @Override
    public String toString() {
        return String.format("CreatureManager[creatures=%d, types=%s]",
                creatures.size(), getTypeDistribution().keySet());
    }
}
