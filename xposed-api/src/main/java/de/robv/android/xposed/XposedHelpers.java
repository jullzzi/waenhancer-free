package de.robv.android.xposed;

import java.lang.reflect.Method;

/**
 * Stubs de la API de Xposed (solo para compilación).
 */
public final class XposedHelpers {
    private XposedHelpers() {}

    public static Class<?> findClass(String className, ClassLoader classLoader) throws Throwable {
        return Class.forName(className, false, classLoader);
    }

    public static Method findMethodExact(Class<?> clazz, String methodName, Class<?>... parameterTypes) throws Throwable {
        return clazz.getDeclaredMethod(methodName, parameterTypes);
    }

    public static Object findAndHookMethod(Class<?> clazz, String methodName, Class<?>[] parameterTypes, XC_MethodHook hook) throws Throwable {
        return null;
    }

    public static Object findAndHookMethod(Class<?> clazz, String methodName, Class<?> parameterType, XC_MethodHook hook) throws Throwable {
        return null;
    }
}
