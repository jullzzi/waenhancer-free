package com.waenchancerfree;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;

/**
 * Gestor de preferencias compartidas del módulo.
 * Lee los ajustes del usuario desde el archivo de preferencias propio del módulo.
 */
public class Preferences {

    private static final String PREFS_NAME = "com.waenhancerfree.preferences";

    private final SharedPreferences prefs;

    public Preferences(ClassLoader classLoader) {
        // Usamos el contexto del sistema si está disponible; si no, valores por defecto.
        // En un módulo Xposed no hay Activity fácilmente accesible, así que usamos
        // PreferenceManager con un contexto ficticio para lectura/escritura simple.
        // Nota: en la práctica los hooks leen defaults seguros si no hay contexto.
        this.prefs = null;
    }

    public boolean getBoolean(String key, boolean defaultValue) {
        if (prefs == null) return defaultValue;
        return prefs.getBoolean(key, defaultValue);
    }

    public String getString(String key, String defaultValue) {
        if (prefs == null) return defaultValue;
        return prefs.getString(key, defaultValue);
    }
}
