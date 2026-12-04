package com.waenchancerfree;

import de.robv.android.xposed.IXposedHookInitPackageResources;
import de.robv.android.xposed.IXposedHookZygoteInit;
import de.robv.android.xposed.callbacks.XC_InitPackageResources;

/**
 * Punto de entrada para Xposed "clásico".
 * LSPosed lee principalmente del manifest (meta-data xposedmodule),
 * pero este archivo mantiene compatibilidad con gestores antiguos.
 */
public class XposedInit implements IXposedHookZygoteInit, IXposedHookInitPackageResources {

    @Override
    public void initZygote(StartupParam startupParam) throws Throwable {
        // Nada que inicializar en el zygote; todo se hace por paquete cargado.
    }

    @Override
    public void initPackageResources(XC_InitPackageResources.InitPackageResourcesParam resParam) throws Throwable {
        // No se inyectan recursos en el host; solo se leen preferencias propias.
    }
}
