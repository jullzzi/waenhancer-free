package de.robv.android.xposed;

import de.robv.android.xposed.callbacks.XC_LoadPackage;

/**
 * Stubs de la API de Xposed (solo para compilación).
 * En tiempo de ejecución, LSPosed/Xposed provee las clases reales.
 */
public interface IXposedHookLoadPackage {
    void handleLoadPackage(XC_LoadPackage.LoadPackageParam lpparam) throws Throwable;
}
