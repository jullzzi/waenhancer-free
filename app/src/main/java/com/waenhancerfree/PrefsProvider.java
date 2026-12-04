package com.waenhancerfree;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.net.Uri;
import android.os.Binder;
import android.os.Bundle;
import android.os.Process;

import java.util.Map;

/**
 * Puente de preferencias entre la app y el proceso de WhatsApp.
 *
 * El proceso inyectado por LSPosed corre con el UID de WhatsApp y no puede leer
 * /data/data/com.waenhancerfree. Este ContentProvider exportado responde a
 * call("get_all") con todos los ajustes, igual que hace el WaEnhancer oficial
 * con su HookProvider.
 */
public class PrefsProvider extends ContentProvider {

    public static final String AUTHORITY = "com.waenhancerfree.hookprovider";
    private static final String METHOD_GET_ALL = "get_all";
    private static final String METHOD_SET = "set";

    @Override
    public boolean onCreate() {
        return getContext() != null;
    }

    private SharedPreferences prefs() {
        Context context = getContext();
        if (context == null) {
            return null;
        }
        return context.getSharedPreferences(Prefs.PREFS_NAME, Context.MODE_PRIVATE);
    }

    @Override
    public Bundle call(String method, String arg, Bundle extras) {
        if (!isAllowedCaller()) {
            throw new SecurityException("Llamador no autorizado para " + AUTHORITY);
        }

        SharedPreferences sp = prefs();
        if (sp == null) {
            return null;
        }

        if (METHOD_GET_ALL.equals(method)) {
            Bundle result = new Bundle();
            for (Map.Entry<String, ?> entry : sp.getAll().entrySet()) {
                Object value = entry.getValue();
                if (value instanceof Boolean) {
                    result.putBoolean(entry.getKey(), (Boolean) value);
                } else if (value instanceof String) {
                    result.putString(entry.getKey(), (String) value);
                } else if (value instanceof Integer) {
                    result.putInt(entry.getKey(), (Integer) value);
                } else if (value instanceof Long) {
                    result.putLong(entry.getKey(), (Long) value);
                } else if (value instanceof Float) {
                    result.putFloat(entry.getKey(), (Float) value);
                }
            }
            result.putLong("_timestamp", System.currentTimeMillis());
            return result;
        }

        if ("report_loaded".equals(method)) {
            // El hook acaba de cargarse dentro de WhatsApp: dejar constancia.
            sp.edit()
                    .putLong("last_hook_load", System.currentTimeMillis())
                    .putString("last_hook_package", arg != null ? arg : "")
                    .apply();
            Bundle result = new Bundle();
            result.putBoolean("ok", true);
            return result;
        }

        if (METHOD_SET.equals(method) && extras != null && arg != null) {
            SharedPreferences.Editor editor = sp.edit();
            if (extras.containsKey("value")) {
                Object value = extras.get("value");
                if (value instanceof Boolean) {
                    editor.putBoolean(arg, (Boolean) value);
                } else if (value instanceof String) {
                    editor.putString(arg, (String) value);
                } else if (value instanceof Integer) {
                    editor.putInt(arg, (Integer) value);
                }
            }
            boolean ok = editor.commit();
            Bundle result = new Bundle();
            result.putBoolean("ok", ok);
            return result;
        }

        return null;
    }

    /** Solo la propia app y WhatsApp / WhatsApp Business pueden consultar. */
    private boolean isAllowedCaller() {
        int uid = Binder.getCallingUid();
        if (uid == Process.myUid()) {
            return true;
        }
        Context context = getContext();
        if (context == null) {
            return false;
        }
        try {
            String[] packages = context.getPackageManager().getPackagesForUid(uid);
            if (packages == null) {
                return false;
            }
            for (String pkg : packages) {
                if ("com.whatsapp".equals(pkg) || "com.whatsapp.w4b".equals(pkg)) {
                    return true;
                }
            }
        } catch (Throwable ignored) {
            return false;
        }
        return false;
    }

    @Override
    public Cursor query(Uri uri, String[] projection, String selection,
                        String[] selectionArgs, String sortOrder) {
        return null;
    }

    @Override
    public String getType(Uri uri) {
        return null;
    }

    @Override
    public Uri insert(Uri uri, ContentValues values) {
        return null;
    }

    @Override
    public int delete(Uri uri, String selection, String[] selectionArgs) {
        return 0;
    }

    @Override
    public int update(Uri uri, ContentValues values, String selection, String[] selectionArgs) {
        return 0;
    }
}
