package de.robv.android.xposed;

import java.io.File;
import java.util.Map;
import java.util.Set;

/**
 * Stub de compilacion de XSharedPreferences.
 * En ejecucion LSPosed/Xposed provee la implementacion real desde el boot classpath,
 * que es la que permite leer las preferencias del modulo desde otro proceso.
 */
public class XSharedPreferences {

    public XSharedPreferences(String packageName, String prefFileName) {
    }

    public XSharedPreferences(String packageName) {
    }

    public XSharedPreferences(File prefFile) {
    }

    public boolean getBoolean(String key, boolean defValue) {
        return defValue;
    }

    public String getString(String key, String defValue) {
        return defValue;
    }

    public int getInt(String key, int defValue) {
        return defValue;
    }

    public long getLong(String key, long defValue) {
        return defValue;
    }

    public float getFloat(String key, float defValue) {
        return defValue;
    }

    public Set<String> getStringSet(String key, Set<String> defValues) {
        return defValues;
    }

    public boolean contains(String key) {
        return false;
    }

    public Map<String, ?> getAll() {
        return null;
    }

    public void reload() {
    }

    public boolean hasFileChanged() {
        return false;
    }

    public File getFile() {
        return null;
    }

    public static boolean makeWorldReadable() {
        return false;
    }
}
