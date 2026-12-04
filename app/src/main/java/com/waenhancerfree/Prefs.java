package com.waenhancerfree;

import android.content.Context;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Bundle;

import de.robv.android.xposed.XSharedPreferences;

/**
 * Acceso a los ajustes del modulo desde los dos mundos:
 *
 *  - Dentro de la app (com.waenhancerfree): lee/escribe SharedPreferences normales.
 *  - Dentro de WhatsApp (proceso inyectado por LSPosed): NO puede abrir el archivo
 *    de preferencias de otra app, asi que se usa el ContentProvider del modulo
 *    (mismo patron que el WaEnhancer oficial) y, como respaldo, XSharedPreferences.
 */
public final class Prefs {

    /** Nombre del archivo de preferencias (debe coincidir con el del provider). */
    public static final String PREFS_NAME = "waenhancerfree_prefs";

    /** Authority del puente de preferencias. */
    public static final String AUTHORITY = "com.waenhancerfree.hookprovider";

    private static final String SELF_PACKAGE = "com.waenhancerfree";

    private Prefs() {
    }

    /** Guarda un ajuste (solo se usa desde la app). */
    public static void putBoolean(Context context, String key, boolean value) {
        context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
                .edit().putBoolean(key, value).apply();
    }

    public static void putLong(Context context, String key, long value) {
        context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
                .edit().putLong(key, value).apply();
    }

    public static long getLong(Context context, String key, long defaultValue) {
        if (context == null) {
            return defaultValue;
        }
        if (SELF_PACKAGE.equals(context.getPackageName())) {
            return context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
                    .getLong(key, defaultValue);
        }
        Bundle values = queryProvider(context);
        if (values != null && values.containsKey(key)) {
            return values.getLong(key, defaultValue);
        }
        return defaultValue;
    }

    /**
     * Avisa al provider de que el hook se ha cargado en el proceso de WhatsApp.
     * Permite que la app muestre un estado real ("activo en WhatsApp").
     */
    public static void reportLoaded(Context context, String targetPackage) {
        if (context == null || SELF_PACKAGE.equals(context.getPackageName())) {
            return;
        }
        try {
            Bundle extras = new Bundle();
            extras.putString("package", targetPackage);
            context.getContentResolver().call(Uri.parse("content://" + AUTHORITY),
                    "report_loaded", targetPackage, extras);
        } catch (Throwable ignored) {
            // El estado es informativo: nunca debe romper el hook.
        }
    }

    /** Lee un ajuste desde cualquier proceso. */
    public static boolean getBoolean(Context context, String key, boolean defaultValue) {
        if (context == null) {
            return fromXSharedPreferences(key, defaultValue);
        }

        // Proceso de la propia app: acceso directo al archivo.
        if (SELF_PACKAGE.equals(context.getPackageName())) {
            return context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
                    .getBoolean(key, defaultValue);
        }

        // Proceso inyectado (WhatsApp): primero XSharedPreferences, que no
        // necesita Context y es el mecanismo oficial de LSPosed.
        try {
            XSharedPreferences prefs = new XSharedPreferences(SELF_PACKAGE, PREFS_NAME);
            prefs.reload();
            if (prefs.contains(key)) {
                return prefs.getBoolean(key, defaultValue);
            }
        } catch (Throwable ignored) {
            // Se intenta el provider a continuacion.
        }

        // Respaldo: provider del modulo (por si XSharedPreferences no esta disponible).
        Bundle values = queryProvider(context);
        if (values != null && values.containsKey(key)) {
            return values.getBoolean(key, defaultValue);
        }

        return defaultValue;
    }

    private static Bundle queryProvider(Context context) {
        if (context == null) {
            return null;
        }
        try {
            Uri uri = Uri.parse("content://" + AUTHORITY);
            return context.getContentResolver().call(uri, "get_all", null, null);
        } catch (Throwable ignored) {
            return null;
        }
    }
}
