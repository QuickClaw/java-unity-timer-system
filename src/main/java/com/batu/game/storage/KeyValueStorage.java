package com.batu.game.storage;

import java.util.HashMap;
import java.util.Map;

/**
 * Basit key-value storage yapısı.
 * Unity PlayerPrefs mantığının Java karşılığı gibi çalışır.
 */
public class KeyValueStorage {

    private static final Map<String, Float> floatStorage = new HashMap<>();

    // Anahtar var mı kontrol eder
    public static boolean hasKey(String key) {
        return floatStorage.containsKey(key);
    }

    // Float değer okur
    public static float getFloat(String key) {
        return floatStorage.getOrDefault(key, 0f);
    }

    // Float değer yazar
    public static void setFloat(String key, float value) {
        floatStorage.put(key, value);
    }

    // Kalıcı kayıt işlemi (gerçek projede dosya/db olur)
    public static void save() {
        // Dosya, veritabanı veya JSON'a yazılabilir
    }
}
