package com.util.json;

import java.io.*;
import java.nio.file.*;
import java.util.*;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

interface JSONFileManagerInterface {
	Object read(String key);
	void write(String key, Object value);
	void create();
}

public class JSONFileManager implements JSONFileManagerInterface {
	private String path;
	private Map<String, Object> jsonObject;

	public JSONFileManager(String path) {
		this.path = path;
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

	private void open() {
        ObjectMapper objectMapper = new ObjectMapper();

        try {
            String content = Files.readString(Paths.get(this.path));
            this.jsonObject = objectMapper.readValue(content, new TypeReference<Map<String, Object>>() {});
        } catch (IOException e) {
            this.jsonObject = new HashMap<>();
            System.err.println("Erreur lors de la lecture du fichier JSON : " + e.getMessage());
        }
    }

	private Map<String, Object> parseJson(String json) {
		Map<String, Object> map = new HashMap<>();
		json = json.replaceAll("[{}]", "").trim();
		String[] pairs = json.split(",");
		for (String pair : pairs) {
			String[] keyValue = pair.split(":");
			if (keyValue.length == 2) {
				String key = keyValue[0].replace("\"", "").trim();
				String value = keyValue[1].replace("\"", "").trim();
				map.put(key, value.matches("\\d+") ? Integer.parseInt(value) : value);
			}
		}
		return map;
	}
	

	//! Ecriture

	public void write(String key, Object value) {
		this.open();
		String[] keys = key.split("\\.");
		Map<String, Object> current = this.jsonObject;
	
		for (int i = 0; i < keys.length - 1; i++) {
			Object obj = current.get(keys[i]);
			
			if (!(obj instanceof Map)) {
				obj = new HashMap<String, Object>();
				current.put(keys[i], obj);
			}
	
			current = (Map<String, Object>) obj;
		}
	
		current.put(keys[keys.length - 1], value);
		this.saveToFile();
	}

	private String toJsonString(Object obj, int indentLevel) {
		String indent = "\t".repeat(indentLevel);
		String indentInner = "\t".repeat(indentLevel + 1);
	
		if (obj instanceof Map) {
			StringBuilder sb = new StringBuilder("{\n");
			Map<String, Object> map = (Map<String, Object>) obj;
			for (Map.Entry<String, Object> entry : map.entrySet()) {
				sb.append(indentInner)
				  .append("\"").append(entry.getKey()).append("\": ")
				  .append(toJsonString(entry.getValue(), indentLevel + 1))
				  .append(",\n");
			}
			if (!map.isEmpty()) sb.delete(sb.length() - 2, sb.length());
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
			if (!list.isEmpty()) sb.delete(sb.length() - 2, sb.length());
			sb.append("\n").append(indent).append("]");
			return sb.toString();
		} else if (obj instanceof String) {
			return "\"" + obj + "\"";
		} else {
			return obj.toString();
		}
	}

	private void saveToFile() {
		try (FileWriter writer = new FileWriter(this.path)) {
			writer.write(toJsonString(this.jsonObject, 0));
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	//! Lecture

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
                        current = (Map<String, Object>) list.get(index);
                    } else {
                        return null;
                    }
                } else {
                    return null;
                }
            } else {
                Object obj = current.get(keyPart);
                if (obj instanceof Map) {
                    current = (Map<String, Object>) obj;
                } else {
                    return obj;
                }
            }
        }
        return current.get(keys[keys.length - 1]);
    }

	public static void main(String[] args) {
        // Remplacez "data.json" par le chemin de votre fichier JSON
        JSONFileManager reader = new JSONFileManager("assets/level/level1.json");
    
        // Lire les valeurs spécifiques pour tile1
        System.out.println("Position X de tile1 : " + reader.read("tile1.x"));    // Affiche 10
        System.out.println("Position Y de tile1 : " + reader.read("tile1.y"));    // Affiche 20
    
        // Lire le tableau des côtés de tile1
        List<Map<String, Object>> sidesTile1 = (List<Map<String, Object>>) reader.read("tile1.sides");
    
        // Accéder à un élément spécifique dans l'array de tile1
        if (sidesTile1 != null && !sidesTile1.isEmpty()) {
            Map<String, Object> firstSideTile1 = sidesTile1.get(0);
            System.out.println("Premier côté de tile1 - type : " + firstSideTile1.get("type"));  // Affiche 1
            System.out.println("Premier côté de tile1 - isGarage : " + firstSideTile1.get("isGarage"));  // Affiche true
            System.out.println("Premier côté de tile1 - isHeavy : " + firstSideTile1.get("isHeavy"));  // Affiche false
        }
        
        // Lire les valeurs spécifiques pour tile2
        System.out.println("Position X de tile2 : " + reader.read("tile2.x"));    // Affiche 1
        System.out.println("Position Y de tile2 : " + reader.read("tile2.y"));    // Affiche 2
    
        // Lire le tableau des côtés de tile2
        List<Map<String, Object>> sidesTile2 = (List<Map<String, Object>>) reader.read("tile2.sides");
    
        // Accéder à un élément spécifique dans l'array de tile2
        if (sidesTile2 != null && !sidesTile2.isEmpty()) {
            for(int i = 0; i < 4 ; i++){
                Map<String, Object> firstSideTile2 = sidesTile2.get(i);
                System.out.println("Premier côté de tile2 - type : " + firstSideTile2.get("type"));
                System.out.println("Premier côté de tile2 - isGarage : " + firstSideTile2.get("isGarage"));
                System.out.println("Premier côté de tile2 - isHeavy : " + firstSideTile2.get("isHeavy"));
            }
        }
    }
}