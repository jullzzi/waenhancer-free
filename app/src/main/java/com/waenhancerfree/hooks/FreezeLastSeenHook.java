package com.waenchancerfree.hooks;

import de.robv.android.xposed.callbacks.XC_LoadPackage;
import de.robv.android.xposed.XC_MethodHook;
import de.robv.android.xposed.XC_MethodHook.MethodHookParam;
import com.waenchancerfree.Preferences;

/**
 * Freeze Last Seen: congela la marca de "último visto" en una fecha
 * determinada para que no se actualice.
 */
public class FreezeLastSeenHook extends XC_MethodHook {

    public void install(XC_LoadPackage.LoadPackageParam lpparam, Preferences prefs) {
        // Placeholder: hook se registra en tiempo de ejecucion segun la build de WhatsApp
    }

    @Override
    protected void beforeHookedMethod(MethodHookParam param) throws Throwable {
        // Congelar el último visto
    }
}
