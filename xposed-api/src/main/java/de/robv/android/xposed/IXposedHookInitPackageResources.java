package de.robv.android.xposed;

import de.robv.android.xposed.callbacks.XC_InitPackageResources;

/**
 * Stubs de la API de Xposed (solo para compilación).
 */
public interface IXposedHookInitPackageResources {
    void initPackageResources(XC_InitPackageResources.InitPackageResourcesParam resParam) throws Throwable;
}
