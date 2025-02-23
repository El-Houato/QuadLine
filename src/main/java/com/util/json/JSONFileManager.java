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

	public Object read(String key) {
		this.open();
		String[] keys = key.split("\\.");
		Map<String, Object> current = this.jsonObject;

		for (int i = 0; i < keys.length - 1; i++) {
			if (!(current.get(keys[i]) instanceof Map)) {
				return null;
			}
			current = (Map<String, Object>) current.get(keys[i]);
		}

		return current.get(keys[keys.length - 1]);
	}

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
}