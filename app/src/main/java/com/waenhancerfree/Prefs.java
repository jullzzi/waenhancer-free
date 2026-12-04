package com.waenchancerfree;

import android.content.Context;
import android.content.SharedPreferences;

/**
 * Utilidad para leer y guardar el estado de cada funcion (encendido/apagado).
 * Las preferencias se guardan en el almacenamiento privado del modulo
 * para que tanto la Activity como los hooks puedan leerlas.
 */
public class Prefs {

    private static final String PREFS_NAME = "waenhancerfree_prefs";

    /**
     * Guarda un booleano en las preferencias del modulo.
     */
    public static void putBoolean(Context context, String key, boolean value) {
        SharedPreferences sp = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        sp.edit().putBoolean(key, value).apply();
    }

    /**
     * Lee un booleano de las preferencias del modulo.
     * Si no existe, devuelve el valor por defecto.
     */
    public static boolean getBoolean(Context context, String key, boolean defaultValue) {
        SharedPreferences sp = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        return sp.getBoolean(key, defaultValue);
    }
}
