package com.util.json;

import java.io.*;
import java.nio.file.*;
import java.util.*;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

interface JSONFileManagerInterface {
    Object read(String key);

    void writeLine(String key, Object value);

    void create();
}

public class JSONFileManager implements JSONFileManagerInterface {
    private String path;
    private final ObjectMapper objectMapper;
    private Map<String, Object> jsonObject;

    public JSONFileManager(String path) {
        this.path = path;
        this.objectMapper = new ObjectMapper();
        this.jsonObject = new HashMap<>();
    }

    public void create() {
        this.jsonObject = new HashMap<>();
        Path filePath = Paths.get(this.path);

        try {
            if (filePath.getParent() != null) {
                Files.createDirectories(filePath.getParent());
            }
            this.saveToFile();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // ! Ecriture

    public void writeLine(String key, Object value) {
        String[] keys = key.split("\\.");
        Map<String, Object> current = jsonObject;

        // Création automatique des clés intermédiaires si elles n'existent pas
        for (int i = 0; i < keys.length - 1; i++) {
            if (!current.containsKey(keys[i]) || !(current.get(keys[i]) instanceof Map)) {
                current.put(keys[i], new HashMap<>());
            }
            current = (Map<String, Object>) current.get(keys[i]); // TODO: Check the cast
        }

        // Mise à jour de la clé finale
        current.put(keys[keys.length - 1], value);
        this.saveToFile();
    }

    // ! Lecture

    public Object read(String key) {
        this.open();
        return readValueByKey(this.jsonObject, key);
    }

    private Object readValueByKey(Map<String, Object> root, String key) {
        String[] keys = key.split("\\.");
        Map<String, Object> current = root;

        for (int i = 0; i < keys.length - 1; i++) {
            String keyPart = keys[i];

            if (keyPart.contains("[")) {
                String arrayName = keyPart.substring(0, keyPart.indexOf("["));
                int index = Integer.parseInt(keyPart.substring(keyPart.indexOf("[") + 1, keyPart.indexOf("]")));

                Object obj = current.get(arrayName);
                if (obj instanceof List) {
                    List<?> list = (List<?>) obj;
                    if (index < list.size()) {
                        current = (Map<String, Object>) list.get(index);// TODO: Check the cast
                    } else {
                        return null;
                    }
                } else {
                    return null;
                }
            } else {
                Object obj = current.get(keyPart);
                if (obj instanceof Map) {
                    current = (Map<String, Object>) obj;// TODO: Check the cast
                } else {
                    return obj;
                }
            }
        }
        return current.get(keys[keys.length - 1]);
    }

    private void open() {
        ObjectMapper objectMapper = new ObjectMapper();

        try {
            String content = Files.readString(Paths.get(this.path));
            this.jsonObject = objectMapper.readValue(content, new TypeReference<Map<String, Object>>() {
            });
        } catch (IOException e) {
            this.jsonObject = new HashMap<>();
            System.err.println("Erreur lors de la lecture du fichier JSON : " + e.getMessage());
        }
    }

    // Chargement du fichier JSON existant
    private void loadFile() {
        File file = new File(this.path);
        if (file.exists()) {
            try {
                jsonObject = objectMapper.readValue(file, new TypeReference<>() {
                });
            } catch (IOException e) {
                System.err.println("Erreur lors de la lecture du fichier JSON : " + e.getMessage());
                jsonObject = new HashMap<>();
            }
        } else {
            jsonObject = new HashMap<>();
        }
    }

    // !Save

    private void saveToFile() {
        try (FileWriter writer = new FileWriter(this.path)) {
            writer.write(toJsonString(this.jsonObject, 0));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private String toJsonString(Object obj, int indentLevel) {
        String indent = "\t".repeat(indentLevel);
        String indentInner = "\t".repeat(indentLevel + 1);

        if (obj instanceof Map) {
            StringBuilder sb = new StringBuilder("{\n");
            Map<String, Object> map = (Map<String, Object>) obj; // TODO: Check the cast
            for (Map.Entry<String, Object> entry : map.entrySet()) {
                sb.append(indentInner)
                        .append("\"").append(entry.getKey()).append("\": ")
                        .append(toJsonString(entry.getValue(), indentLevel + 1))
                        .append(",\n");
            }
            if (!map.isEmpty())
                sb.delete(sb.length() - 2, sb.length());
            sb.append("\n").append(indent).append("}");
            return sb.toString();
        } else if (obj instanceof List) {
            StringBuilder sb = new StringBuilder("[\n");
            List<?> list = (List<?>) obj;
            for (Object item : list) {
                sb.append(indentInner)
                        .append(toJsonString(item, indentLevel + 1))
                        .append(",\n");
            }
            if (!list.isEmpty())
                sb.delete(sb.length() - 2, sb.length());
            sb.append("\n").append(indent).append("]");
            return sb.toString();
        } else if (obj instanceof String) {
            return "\"" + obj + "\"";
        } else {
            return obj.toString();
        }
    }

    public static void main(String[] args) {
        JSONFileManager manager = new JSONFileManager("assets/save/data.json");

        manager.loadFile();
        // Écriture directe d'une ligne spécifique
        manager.writeLine("chapter2.level5", true);
        manager.writeLine("chapter3.level3", true);

        for (int i = 1; i < 11; i++) {
            if (i % 2 == 0) {
                continue;
            } else {
                manager.writeLine("chapter4.level" + i, true);
            }
        }
    }
}
