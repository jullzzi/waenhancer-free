package com.waenchancerfree.hooks;

import de.robv.android.xposed.callbacks.XC_LoadPackage;
import de.robv.android.xposed.XC_MethodHook;
import de.robv.android.xposed.XC_MethodHook.MethodHookParam;
import com.waenchancerfree.Preferences;

/**
 * Custom Timestamps: permite personalizar el formato y la visualización
 * de las marcas de tiempo en los mensajes.
 */
public class CustomTimestampsHook extends XC_MethodHook {

    public void install(XC_LoadPackage.LoadPackageParam lpparam, Preferences prefs) {
        // Placeholder: hook se registra en tiempo de ejecucion segun la build de WhatsApp
    }

    @Override
    protected void beforeHookedMethod(MethodHookParam param) throws Throwable {
        // Aplicar formato de timestamp personalizado
    }
}
