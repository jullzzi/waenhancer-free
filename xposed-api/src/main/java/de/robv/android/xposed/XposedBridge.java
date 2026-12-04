package de.robv.android.xposed;

/**
 * Stubs de la API de Xposed (solo para compilación).
 */
public final class XposedBridge {
    private XposedBridge() {}

    public static void log(String message) {
        // No-op en compilación; LSPosed provee la implementación real en runtime.
    }

    public static void hookMethod(Object method, XC_MethodHook hook) {
        // No-op en compilación.
    }

    public static Object hookMethod(Class<?> clazz, String methodName, Object... parameterTypes) {
        return null;
    }
}
