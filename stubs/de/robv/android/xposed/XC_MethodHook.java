package de.robv.android.xposed;

/**
 * Stubs de la API de Xposed (solo para compilación).
 */
public abstract class XC_MethodHook {
    public static class MethodHookParam {
        public Object[] args;
        public Object result;
        public Throwable throwable;
        public MethodHookParam() {}
    }

    protected void beforeHookedMethod(MethodHookParam param) throws Throwable {}
    protected void afterHookedMethod(MethodHookParam param) throws Throwable {}
}
