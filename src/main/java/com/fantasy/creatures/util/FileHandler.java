package com.fantasy.creatures.util;

import com.fantasy.creatures.model.CreatureObjective;
import com.fantasy.creatures.model.Dragon;
import com.fantasy.creatures.model.Phoenix;
import com.fantasy.creatures.model.Unicorn;
import com.google.gson.*;
import com.google.gson.reflect.TypeToken;

import java.io.*;
import java.lang.reflect.Type;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

/**
 * FileHandler provides utility methods for saving and loading creature data to/from JSON files.
 * This class uses Gson for JSON serialization and handles polymorphic creature types.
 *
 * Features include:
 * - JSON serialization/deserialization
 * - Automatic backup creation
 * - Error handling and validation
 * - Support for different creature types (Dragon, Unicorn, Phoenix)
 *
 * @author Fantasy Creature Management System
 * @version 1.0
 */
public class FileHandler {

    private static final String DEFAULT_FILE_NAME = "creatures.json";
    private static final String BACKUP_SUFFIX = ".backup";

    // Gson instance with custom configuration for polymorphism
    private final Gson gson;

    /**
     * Constructor initializes Gson with custom serialization settings.
     */
    public FileHandler() {
        this.gson = new GsonBuilder()
                .setPrettyPrinting()
                .registerTypeAdapter(CreatureObjective.class, new CreatureTypeAdapter())
                .create();
    }

    /**
     * Saves a list of creatures to a JSON file.
     * Creates a backup of the existing file before overwriting.
     *
     * @param creatures The list of creatures to save
     * @param fileName The name of the file to save to
     * @return true if saved successfully, false otherwise
     * @throws IllegalArgumentException if parameters are invalid
     */
    public boolean saveCreatures(List<CreatureObjective> creatures, String fileName) {
        if (creatures == null) {
            throw new IllegalArgumentException("Creatures list cannot be null");
        }
        if (fileName == null || fileName.trim().isEmpty()) {
            throw new IllegalArgumentException("File name cannot be null or empty");
        }

        try {
            Path filePath = Paths.get(fileName);

            // Create backup if file exists
            if (Files.exists(filePath)) {
                createBackup(fileName);
            }

            // Convert creatures to JSON
            String json = gson.toJson(creatures);

            // Write to file
            try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileName))) {
                writer.write(json);
            }

            System.out.println("Successfully saved " + creatures.size() + " creatures to " + fileName);
            return true;

        } catch (IOException e) {
            System.err.println("Error saving creatures to file: " + e.getMessage());
            return false;
        } catch (Exception e) {
            System.err.println("Unexpected error during save: " + e.getMessage());
            return false;
        }
    }

    /**
     * Saves creatures to the default file location.
     *
     * @param creatures The list of creatures to save
     * @return true if saved successfully, false otherwise
     */
    public boolean saveCreatures(List<CreatureObjective> creatures) {
        return saveCreatures(creatures, DEFAULT_FILE_NAME);
    }

    /**
     * Loads creatures from a JSON file.
     *
     * @param fileName The name of the file to load from
     * @return A list of creatures, or an empty list if file doesn't exist or error occurs
     * @throws IllegalArgumentException if fileName is invalid
     */
    public List<CreatureObjective> loadCreatures(String fileName) {
        if (fileName == null || fileName.trim().isEmpty()) {
            throw new IllegalArgumentException("File name cannot be null or empty");
        }

        Path filePath = Paths.get(fileName);

        // Check if file exists
        if (!Files.exists(filePath)) {
            System.out.println("File not found: " + fileName);
            return new ArrayList<>();
        }

        try {
            // Read JSON from file
            String json;
            try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
                StringBuilder sb = new StringBuilder();
                String line;
                while ((line = reader.readLine()) != null) {
                    sb.append(line);
                }
                json = sb.toString();
            }

            // Parse JSON to list of creatures
            Type listType = new TypeToken<ArrayList<CreatureObjective>>() {}.getType();
            List<CreatureObjective> creatures = gson.fromJson(json, listType);

            if (creatures == null) {
                System.out.println("No creatures found in file");
                return new ArrayList<>();
            }

            System.out.println("Successfully loaded " + creatures.size() + " creatures from " + fileName);
            return creatures;

        } catch (IOException e) {
            System.err.println("Error reading file: " + e.getMessage());
            return new ArrayList<>();
        } catch (JsonSyntaxException e) {
            System.err.println("Error parsing JSON: " + e.getMessage());
            return new ArrayList<>();
        } catch (Exception e) {
            System.err.println("Unexpected error during load: " + e.getMessage());
            return new ArrayList<>();
        }
    }

    /**
     * Loads creatures from the default file location.
     *
     * @return A list of creatures, or an empty list if file doesn't exist
     */
    public List<CreatureObjective> loadCreatures() {
        return loadCreatures(DEFAULT_FILE_NAME);
    }

    /**
     * Creates a backup of the specified file with a timestamp.
     *
     * @param fileName The file to backup
     * @return true if backup created successfully, false otherwise
     */
    private boolean createBackup(String fileName) {
        try {
            Path source = Paths.get(fileName);
            if (!Files.exists(source)) {
                return false;
            }

            // Create backup file name with timestamp
            String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));
            String backupFileName = fileName + "." + timestamp + BACKUP_SUFFIX;
            Path backup = Paths.get(backupFileName);

            // Copy file
            Files.copy(source, backup, StandardCopyOption.REPLACE_EXISTING);
            System.out.println("Backup created: " + backupFileName);
            return true;

        } catch (IOException e) {
            System.err.println("Error creating backup: " + e.getMessage());
            return false;
        }
    }

    /**
     * Checks if the default file exists.
     *
     * @return true if the file exists, false otherwise
     */
    public boolean fileExists() {
        return fileExists(DEFAULT_FILE_NAME);
    }

    /**
     * Checks if a specific file exists.
     *
     * @param fileName The file to check
     * @return true if the file exists, false otherwise
     */
    public boolean fileExists(String fileName) {
        if (fileName == null || fileName.trim().isEmpty()) {
            return false;
        }
        return Files.exists(Paths.get(fileName));
    }

    /**
     * Deletes the specified file.
     *
     * @param fileName The file to delete
     * @return true if deleted successfully, false otherwise
     */
    public boolean deleteFile(String fileName) {
        if (fileName == null || fileName.trim().isEmpty()) {
            return false;
        }

        try {
            Path filePath = Paths.get(fileName);
            return Files.deleteIfExists(filePath);
        } catch (IOException e) {
            System.err.println("Error deleting file: " + e.getMessage());
            return false;
        }
    }

    /**
     * Gets the default file name.
     *
     * @return The default file name
     */
    public String getDefaultFileName() {
        return DEFAULT_FILE_NAME;
    }

    /**
     * Custom TypeAdapter for handling polymorphic creature serialization/deserialization.
     * This allows Gson to properly handle Dragon, Unicorn, and Phoenix types.
     */
    private static class CreatureTypeAdapter implements JsonSerializer<CreatureObjective>,
            JsonDeserializer<CreatureObjective> {

        private static final String TYPE_FIELD = "creatureType";

        @Override
        public JsonElement serialize(CreatureObjective src, Type typeOfSrc,
                                      JsonSerializationContext context) {
            JsonObject result = new JsonObject();

            // Add type information
            result.addProperty(TYPE_FIELD, src.getCreatureType());

            // Serialize based on actual class
            JsonElement element;
            if (src instanceof Dragon) {
                element = context.serialize(src, Dragon.class);
            } else if (src instanceof Unicorn) {
                element = context.serialize(src, Unicorn.class);
            } else if (src instanceof Phoenix) {
                element = context.serialize(src, Phoenix.class);
            } else {
                element = context.serialize(src);
            }

            // Merge the serialized object with the type information
            if (element.isJsonObject()) {
                JsonObject obj = element.getAsJsonObject();
                for (String key : obj.keySet()) {
                    result.add(key, obj.get(key));
                }
            }

            return result;
        }

        @Override
        public CreatureObjective deserialize(JsonElement json, Type typeOfT,
                                              JsonDeserializationContext context)
                throws JsonParseException {
            JsonObject jsonObject = json.getAsJsonObject();

            // Get the creature type
            String type = jsonObject.get(TYPE_FIELD).getAsString();

            // Deserialize based on type
            switch (type) {
                case "Dragon":
                    return context.deserialize(json, Dragon.class);
                case "Unicorn":
                    return context.deserialize(json, Unicorn.class);
                case "Phoenix":
                    return context.deserialize(json, Phoenix.class);
                default:
                    throw new JsonParseException("Unknown creature type: " + type);
            }
        }
    }

    /**
     * Validates the structure of a JSON file.
     *
     * @param fileName The file to validate
     * @return true if valid JSON structure, false otherwise
     */
    public boolean validateFile(String fileName) {
        if (fileName == null || fileName.trim().isEmpty()) {
            return false;
        }

        try {
            List<CreatureObjective> creatures = loadCreatures(fileName);
            return true;  // If we can load it, it's valid
        } catch (Exception e) {
            System.err.println("File validation failed: " + e.getMessage());
            return false;
        }
    }

    /**
     * Exports creatures to a formatted text report.
     *
     * @param creatures The creatures to export
     * @param fileName The output file name
     * @return true if exported successfully, false otherwise
     */
    public boolean exportToTextReport(List<CreatureObjective> creatures, String fileName) {
        if (creatures == null || fileName == null || fileName.trim().isEmpty()) {
            return false;
        }

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileName))) {
            writer.write("═══════════════════════════════════════════════════════\n");
            writer.write("  FANTASY CREATURE MANAGEMENT SYSTEM - REPORT\n");
            writer.write("  Generated: " + LocalDateTime.now().format(
                    DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")) + "\n");
            writer.write("═══════════════════════════════════════════════════════\n\n");
            writer.write("Total Creatures: " + creatures.size() + "\n\n");

            for (CreatureObjective creature : creatures) {
                writer.write(creature.displayInfo());
                writer.write("\n");
            }

            System.out.println("Text report exported to: " + fileName);
            return true;

        } catch (IOException e) {
            System.err.println("Error exporting text report: " + e.getMessage());
            return false;
        }
    }
}
