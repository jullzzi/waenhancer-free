package com.waenchancerfree.hooks;

import de.robv.android.xposed.callbacks.XC_LoadPackage;
import de.robv.android.xposed.XC_MethodHook;
import de.robv.android.xposed.XC_MethodHook.MethodHookParam;
import com.waenchancerfree.Preferences;

/**
 * Remove See More: muestra los mensajes largos en su totalidad
 * sin truncarlos con un botón "Ver más".
 */
public class RemoveSeeMoreHook extends XC_MethodHook {

    public void install(XC_LoadPackage.LoadPackageParam lpparam, Preferences prefs) {
        // Placeholder: hook se registra en tiempo de ejecucion segun la build de WhatsApp
    }

    @Override
    protected void beforeHookedMethod(MethodHookParam param) throws Throwable {
        // Expandir mensaje largo completamente
    }
}
