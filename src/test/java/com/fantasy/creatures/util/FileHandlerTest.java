package com.fantasy.creatures.util;

import com.fantasy.creatures.model.*;
import org.junit.jupiter.api.*;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for the FileHandler class.
 * Tests file I/O operations, JSON serialization, and backup functionality.
 *
 * @author Fantasy Creature Management System
 * @version 1.0
 */
@DisplayName("FileHandler Tests")
class FileHandlerTest {

    private FileHandler fileHandler;
    private List<CreatureObjective> testCreatures;
    private static final String TEST_FILE = "test_creatures.json";
    private static final String TEST_REPORT = "test_report.txt";

    @BeforeEach
    void setUp() {
        fileHandler = new FileHandler();
        testCreatures = new ArrayList<>();

        // Create sample creatures for testing
        testCreatures.add(new Dragon("Smaug", 500, Dragon.ElementType.FIRE));
        testCreatures.add(new Unicorn("Celestia", 200, 90));
        testCreatures.add(new Phoenix("Fawkes", 1000, 3));
    }

    @AfterEach
    void tearDown() {
        // Clean up test files
        deleteTestFile(TEST_FILE);
        deleteTestFile(TEST_REPORT);
        deleteTestFile(fileHandler.getDefaultFileName());

        // Clean up any backup files
        File currentDir = new File(".");
        File[] backupFiles = currentDir.listFiles((dir, name) ->
                name.endsWith(".backup") || name.contains(".backup"));
        if (backupFiles != null) {
            for (File backupFile : backupFiles) {
                backupFile.delete();
            }
        }
    }

    private void deleteTestFile(String fileName) {
        try {
            Files.deleteIfExists(Paths.get(fileName));
        } catch (Exception e) {
            // Ignore cleanup errors
        }
    }

    // Save Operation Tests

    @Test
    @DisplayName("Test save creatures to file")
    void testSaveCreatures() {
        boolean result = fileHandler.saveCreatures(testCreatures, TEST_FILE);
        assertTrue(result);
        assertTrue(fileHandler.fileExists(TEST_FILE));
    }

    @Test
    @DisplayName("Test save creatures with null list throws exception")
    void testSaveCreaturesNullList() {
        assertThrows(IllegalArgumentException.class,
                () -> fileHandler.saveCreatures(null, TEST_FILE));
    }

    @Test
    @DisplayName("Test save creatures with null filename throws exception")
    void testSaveCreaturesNullFilename() {
        assertThrows(IllegalArgumentException.class,
                () -> fileHandler.saveCreatures(testCreatures, null));
    }

    @Test
    @DisplayName("Test save empty list")
    void testSaveEmptyList() {
        List<CreatureObjective> emptyList = new ArrayList<>();
        boolean result = fileHandler.saveCreatures(emptyList, TEST_FILE);
        assertTrue(result);
    }

    @Test
    @DisplayName("Test save to default file")
    void testSaveToDefaultFile() {
        boolean result = fileHandler.saveCreatures(testCreatures);
        assertTrue(result);
        assertTrue(fileHandler.fileExists());
    }

    // Load Operation Tests

    @Test
    @DisplayName("Test load creatures from file")
    void testLoadCreatures() {
        // First save creatures
        fileHandler.saveCreatures(testCreatures, TEST_FILE);

        // Then load them
        List<CreatureObjective> loaded = fileHandler.loadCreatures(TEST_FILE);

        assertNotNull(loaded);
        assertEquals(3, loaded.size());
    }

    @Test
    @DisplayName("Test load creatures verifies types")
    void testLoadCreaturesVerifyTypes() {
        fileHandler.saveCreatures(testCreatures, TEST_FILE);
        List<CreatureObjective> loaded = fileHandler.loadCreatures(TEST_FILE);

        // Verify we have one of each type
        long dragonCount = loaded.stream()
                .filter(c -> c instanceof Dragon)
                .count();
        long unicornCount = loaded.stream()
                .filter(c -> c instanceof Unicorn)
                .count();
        long phoenixCount = loaded.stream()
                .filter(c -> c instanceof Phoenix)
                .count();

        assertEquals(1, dragonCount);
        assertEquals(1, unicornCount);
        assertEquals(1, phoenixCount);
    }

    @Test
    @DisplayName("Test load creatures preserves attributes")
    void testLoadCreaturesPreservesAttributes() {
        fileHandler.saveCreatures(testCreatures, TEST_FILE);
        List<CreatureObjective> loaded = fileHandler.loadCreatures(TEST_FILE);

        // Find the dragon and verify its attributes
        Dragon loadedDragon = (Dragon) loaded.stream()
                .filter(c -> c instanceof Dragon)
                .findFirst()
                .orElse(null);

        assertNotNull(loadedDragon);
        assertEquals("Smaug", loadedDragon.getName());
        assertEquals(500, loadedDragon.getAge());
        assertEquals(Dragon.ElementType.FIRE, loadedDragon.getElementType());
    }

    @Test
    @DisplayName("Test load from non-existent file returns empty list")
    void testLoadFromNonExistentFile() {
        List<CreatureObjective> loaded = fileHandler.loadCreatures("nonexistent.json");
        assertNotNull(loaded);
        assertTrue(loaded.isEmpty());
    }

    @Test
    @DisplayName("Test load with null filename throws exception")
    void testLoadWithNullFilename() {
        assertThrows(IllegalArgumentException.class,
                () -> fileHandler.loadCreatures(null));
    }

    @Test
    @DisplayName("Test load from default file")
    void testLoadFromDefaultFile() {
        fileHandler.saveCreatures(testCreatures);
        List<CreatureObjective> loaded = fileHandler.loadCreatures();

        assertEquals(3, loaded.size());
    }

    // Backup Tests

    @Test
    @DisplayName("Test backup is created when overwriting")
    void testBackupCreation() throws Exception {
        // Save initial file
        fileHandler.saveCreatures(testCreatures, TEST_FILE);

        // Save again to trigger backup
        Thread.sleep(1000); // Wait to ensure different timestamp
        fileHandler.saveCreatures(testCreatures, TEST_FILE);

        // Check if backup file was created
        File currentDir = new File(".");
        File[] backupFiles = currentDir.listFiles((dir, name) ->
                name.startsWith(TEST_FILE) && name.contains(".backup"));

        assertNotNull(backupFiles);
        assertTrue(backupFiles.length > 0);
    }

    // File Existence Tests

    @Test
    @DisplayName("Test fileExists method")
    void testFileExists() {
        assertFalse(fileHandler.fileExists(TEST_FILE));

        fileHandler.saveCreatures(testCreatures, TEST_FILE);
        assertTrue(fileHandler.fileExists(TEST_FILE));
    }

    @Test
    @DisplayName("Test fileExists with null returns false")
    void testFileExistsWithNull() {
        assertFalse(fileHandler.fileExists(null));
    }

    @Test
    @DisplayName("Test default file existence")
    void testDefaultFileExists() {
        assertFalse(fileHandler.fileExists());

        fileHandler.saveCreatures(testCreatures);
        assertTrue(fileHandler.fileExists());
    }

    // Delete File Tests

    @Test
    @DisplayName("Test delete file")
    void testDeleteFile() {
        fileHandler.saveCreatures(testCreatures, TEST_FILE);
        assertTrue(fileHandler.fileExists(TEST_FILE));

        boolean deleted = fileHandler.deleteFile(TEST_FILE);
        assertTrue(deleted);
        assertFalse(fileHandler.fileExists(TEST_FILE));
    }

    @Test
    @DisplayName("Test delete non-existent file returns false")
    void testDeleteNonExistentFile() {
        boolean deleted = fileHandler.deleteFile("nonexistent.json");
        assertFalse(deleted);
    }

    @Test
    @DisplayName("Test delete with null returns false")
    void testDeleteWithNull() {
        assertFalse(fileHandler.deleteFile(null));
    }

    // Validation Tests

    @Test
    @DisplayName("Test validate valid file")
    void testValidateValidFile() {
        fileHandler.saveCreatures(testCreatures, TEST_FILE);
        assertTrue(fileHandler.validateFile(TEST_FILE));
    }

    @Test
    @DisplayName("Test validate non-existent file returns false")
    void testValidateNonExistentFile() {
        assertFalse(fileHandler.validateFile("nonexistent.json"));
    }

    @Test
    @DisplayName("Test validate with null returns false")
    void testValidateWithNull() {
        assertFalse(fileHandler.validateFile(null));
    }

    // Export Text Report Tests

    @Test
    @DisplayName("Test export text report")
    void testExportTextReport() {
        boolean result = fileHandler.exportToTextReport(testCreatures, TEST_REPORT);
        assertTrue(result);
        assertTrue(fileHandler.fileExists(TEST_REPORT));
    }

    @Test
    @DisplayName("Test export text report with null creatures returns false")
    void testExportTextReportNullCreatures() {
        assertFalse(fileHandler.exportToTextReport(null, TEST_REPORT));
    }

    @Test
    @DisplayName("Test export text report with null filename returns false")
    void testExportTextReportNullFilename() {
        assertFalse(fileHandler.exportToTextReport(testCreatures, null));
    }

    @Test
    @DisplayName("Test export text report with empty list")
    void testExportTextReportEmptyList() {
        List<CreatureObjective> emptyList = new ArrayList<>();
        boolean result = fileHandler.exportToTextReport(emptyList, TEST_REPORT);
        assertTrue(result);
    }

    @Test
    @DisplayName("Test export text report contains creature info")
    void testExportTextReportContent() throws Exception {
        fileHandler.exportToTextReport(testCreatures, TEST_REPORT);

        String content = new String(Files.readAllBytes(Paths.get(TEST_REPORT)));
        assertTrue(content.contains("FANTASY CREATURE MANAGEMENT SYSTEM"));
        assertTrue(content.contains("Total Creatures: 3"));
        assertTrue(content.contains("Smaug"));
        assertTrue(content.contains("Celestia"));
        assertTrue(content.contains("Fawkes"));
    }

    // Get Default File Name Test

    @Test
    @DisplayName("Test get default file name")
    void testGetDefaultFileName() {
        String defaultName = fileHandler.getDefaultFileName();
        assertNotNull(defaultName);
        assertFalse(defaultName.isEmpty());
        assertEquals("creatures.json", defaultName);
    }

    // Integration Tests

    @Test
    @DisplayName("Test save and load cycle preserves data")
    void testSaveLoadCycle() {
        // Save creatures
        fileHandler.saveCreatures(testCreatures, TEST_FILE);

        // Load creatures
        List<CreatureObjective> loaded = fileHandler.loadCreatures(TEST_FILE);

        // Verify all data is preserved
        assertEquals(testCreatures.size(), loaded.size());

        for (int i = 0; i < testCreatures.size(); i++) {
            CreatureObjective original = testCreatures.get(i);
            CreatureObjective loadedCreature = loaded.get(i);

            assertEquals(original.getName(), loadedCreature.getName());
            assertEquals(original.getAge(), loadedCreature.getAge());
            assertEquals(original.getCreatureType(), loadedCreature.getCreatureType());
            assertEquals(original.getLevel(), loadedCreature.getLevel());
        }
    }

    @Test
    @DisplayName("Test save and load with modified creatures")
    void testSaveLoadWithModifications() {
        // Modify a creature
        Dragon dragon = (Dragon) testCreatures.get(0);
        dragon.setAge(600);
        dragon.setLevel(5);
        dragon.gainExperience(50);

        // Save and load
        fileHandler.saveCreatures(testCreatures, TEST_FILE);
        List<CreatureObjective> loaded = fileHandler.loadCreatures(TEST_FILE);

        // Verify modifications persisted
        Dragon loadedDragon = (Dragon) loaded.stream()
                .filter(c -> c instanceof Dragon)
                .findFirst()
                .orElse(null);

        assertNotNull(loadedDragon);
        assertEquals(600, loadedDragon.getAge());
        assertEquals(5, loadedDragon.getLevel());
    }

    @Test
    @DisplayName("Test multiple save operations")
    void testMultipleSaveOperations() {
        fileHandler.saveCreatures(testCreatures, TEST_FILE);

        // Add more creatures
        testCreatures.add(new Dragon("Draco", 300, Dragon.ElementType.ICE));
        fileHandler.saveCreatures(testCreatures, TEST_FILE);

        List<CreatureObjective> loaded = fileHandler.loadCreatures(TEST_FILE);
        assertEquals(4, loaded.size());
    }
}
