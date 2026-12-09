package com.ainyl.automation.support;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

/**
 * Membaca konfigurasi dari config.properties.
 * Urutan prioritas: System property -> Environment variable -> config.properties.
 * Contoh: key "api.app.id" bisa di-override dengan env var API_APP_ID.
 */
public final class ConfigReader {

    private static final Properties PROPERTIES = new Properties();

    static {
        try (InputStream in = ConfigReader.class.getClassLoader().getResourceAsStream("config.properties")) {
            if (in == null) {
                throw new IllegalStateException("config.properties tidak ditemukan di classpath");
            }
            PROPERTIES.load(in);
        } catch (IOException e) {
            throw new IllegalStateException("Gagal membaca config.properties", e);
        }
    }

    private ConfigReader() {
    }

    public static String get(String key) {
        String fromSystem = System.getProperty(key);
        if (fromSystem != null && !fromSystem.isBlank()) {
            return fromSystem.trim();
        }
        String fromEnv = System.getenv(key.toUpperCase().replace('.', '_'));
        if (fromEnv != null && !fromEnv.isBlank()) {
            return fromEnv.trim();
        }
        String fromFile = PROPERTIES.getProperty(key);
        if (fromFile == null) {
            throw new IllegalStateException("Konfigurasi '" + key + "' tidak ditemukan");
        }
        return fromFile.trim();
    }

    public static int getInt(String key) {
        return Integer.parseInt(get(key));
    }

    public static boolean getBoolean(String key) {
        return Boolean.parseBoolean(get(key));
    }
}
