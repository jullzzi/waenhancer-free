package com.waenchancerfree.hooks;

import de.robv.android.xposed.callbacks.XC_LoadPackage;
import de.robv.android.xposed.XC_MethodHook;
import de.robv.android.xposed.XC_MethodHook.MethodHookParam;
import com.waenchancerfree.Preferences;

/**
 * Colores de burbujas personalizados (Bubble Colors),
 * con colores separados para mensajes enviados y recibidos.
 */
public class BubbleColorsHook extends XC_MethodHook {

    public void install(XC_LoadPackage.LoadPackageParam lpparam, Preferences prefs) {
        // Placeholder: hook se registra en tiempo de ejecucion segun la build de WhatsApp
    }

    @Override
    protected void beforeHookedMethod(MethodHookParam param) throws Throwable {
        // Aplicar colores de burbuja personalizados
    }
}
