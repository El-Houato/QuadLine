package com.util.json;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.*;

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
		try (BufferedReader reader = new BufferedReader(new FileReader(this.path))) {
			StringBuilder content = new StringBuilder();
			String line;
			while ((line = reader.readLine()) != null) {
				content.append(line);
			}
			this.jsonObject = parseJson(content.toString());
		} catch (IOException e) {
			this.jsonObject = new HashMap<>();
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
		String[] keys = key.split("\\."); // Séparer la clé en parties (par exemple "tile.x" devient ["tile", "x"])
		Map<String, Object> current = root;
	
		for (int i = 0; i < keys.length - 1; i++) {
			String keyPart = keys[i];
	
			// Si la partie de la clé fait référence à un tableau (par exemple "sides[0]"), on doit le gérer
			if (keyPart.contains("[")) {
				String arrayName = keyPart.substring(0, keyPart.indexOf("["));
				int index = Integer.parseInt(keyPart.substring(keyPart.indexOf("[") + 1, keyPart.indexOf("]")));
	
				// Naviguer dans l'objet parent
				Object obj = current.get(arrayName);
				if (obj instanceof List) {
					List<?> list = (List<?>) obj;
					if (index < list.size()) {
						current = (Map<String, Object>) list.get(index); // Extraire l'élément du tableau
					} else {
						return null; // Index invalide
					}
				} else {
					return null; // Si l'élément n'est pas un tableau, retourner null
				}
			} else {
				// Sinon, c'est un attribut d'objet simple
				Object obj = current.get(keyPart);
				if (obj instanceof Map) {
					current = (Map<String, Object>) obj; // Naviguer dans le sous-objet
				} else {
					return obj; // Retourner la valeur si on atteint la clé finale
				}
			}
		}
		// Retourner la valeur de la dernière clé
		return current.get(keys[keys.length - 1]);
	}
}