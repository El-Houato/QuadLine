package com.util;

public interface Verbose {
	boolean VERBOSE_MODE = false;

	default void log(String message) {
		if (VERBOSE_MODE) {
			System.out.println("[VERBOSE]: " + message);
		}
	}
}