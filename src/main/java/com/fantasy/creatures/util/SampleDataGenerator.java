package com.fantasy.creatures.util;

import com.fantasy.creatures.manager.CreatureManager;
import com.fantasy.creatures.model.*;

/**
 * Utility class to generate sample creatures for demonstration purposes.
 * This class creates a diverse set of creatures with different attributes.
 *
 * @author Fantasy Creature Management System
 * @version 1.0
 */
public class SampleDataGenerator {

    /**
     * Populates the manager with sample creatures.
     *
     * @param manager The CreatureManager to populate
     */
    public static void generateSampleCreatures(CreatureManager manager) {
        // Dragons
        Dragon smaug = new Dragon("Smaug", 500, Dragon.ElementType.FIRE);
        smaug.setLevel(10);
        smaug.gainExperience(250);
        manager.addCreature(smaug);

        Dragon frostWing = new Dragon("FrostWing", 350, Dragon.ElementType.ICE);
        frostWing.setLevel(7);
        manager.addCreature(frostWing);

        Dragon stormBreaker = new Dragon("StormBreaker", 800, Dragon.ElementType.LIGHTNING);
        stormBreaker.setLevel(15);
        stormBreaker.gainExperience(500);
        manager.addCreature(stormBreaker);

        // Unicorns
        Unicorn celestia = new Unicorn("Celestia", 200, 100);
        celestia.setLevel(5);
        manager.addCreature(celestia);

        Unicorn moonlight = new Unicorn("Moonlight", 150, 95);
        moonlight.setLevel(4);
        manager.addCreature(moonlight);

        Unicorn silverHorn = new Unicorn("SilverHorn", 300, 85);
        silverHorn.setLevel(8);
        silverHorn.gainExperience(150);
        manager.addCreature(silverHorn);

        // Phoenixes
        Phoenix fawkes = new Phoenix("Fawkes", 1000, 5);
        fawkes.setLevel(12);
        fawkes.gainExperience(400);
        manager.addCreature(fawkes);

        Phoenix ember = new Phoenix("Ember", 600, 3);
        ember.setLevel(6);
        manager.addCreature(ember);

        Phoenix sunfire = new Phoenix("Sunfire", 1500, 7);
        sunfire.setLevel(20);
        sunfire.gainExperience(800);
        manager.addCreature(sunfire);

        Phoenix ashen = new Phoenix("Ashen", 250, 2);
        ashen.setLevel(3);
        manager.addCreature(ashen);

        System.out.println("✓ Generated " + manager.getCreatureCount() + " sample creatures!");
    }

    /**
     * Main method to generate and save sample data to file.
     *
     * @param args Command line arguments (not used)
     */
    public static void main(String[] args) {
        CreatureManager manager = new CreatureManager();
        FileHandler fileHandler = new FileHandler();

        System.out.println("Generating sample creature data...");
        generateSampleCreatures(manager);

        System.out.println("\nSaving to file...");
        if (fileHandler.saveCreatures(manager.getAllCreatures(), "sample_creatures.json")) {
            System.out.println("✓ Sample data saved to sample_creatures.json");
        } else {
            System.out.println("✗ Failed to save sample data");
        }

        // Display statistics
        System.out.println("\n" + manager.getStatistics());

        manager.shutdown();
    }
}
