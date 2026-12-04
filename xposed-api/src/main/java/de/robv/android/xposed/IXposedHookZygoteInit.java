package de.robv.android.xposed;

/**
 * Stubs de la API de Xposed (solo para compilación).
 */
public interface IXposedHookZygoteInit {
    void initZygote(StartupParam startupParam) throws Throwable;

    class StartupParam {}
}
