package com.waenchancerfree.hooks;

import de.robv.android.xposed.callbacks.XC_LoadPackage;
import de.robv.android.xposed.XC_MethodHook;
import de.robv.android.xposed.XC_MethodHook.MethodHookParam;
import com.waenchancerfree.Preferences;

/**
 * Bloqueo de llamadas por contacto (Call Privacy).
 * Permite bloquear llamadas entrantes de contactos específicos.
 */
public class CallBlockHook extends XC_MethodHook {

    public void install(XC_LoadPackage.LoadPackageParam lpparam, Preferences prefs) {
        // Placeholder: hook se registra en tiempo de ejecucion segun la build de WhatsApp
    }

    @Override
    protected void beforeHookedMethod(MethodHookParam param) throws Throwable {
        // Bloquear llamada entrante de contacto en la lista negra
    }
}
