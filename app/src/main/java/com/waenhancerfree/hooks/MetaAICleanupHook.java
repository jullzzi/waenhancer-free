package com.waenchancerfree;

import android.view.View;
import de.robv.android.xposed.XposedBridge;
import de.robv.android.xposed.XposedHelpers;
import de.robv.android.xposed.callbacks.XC_LoadPackage;
import com.waenchancerfree.hooks.MetaAIMethodHook;

/**
 * Oculta los iconos, botones flotantes y entradas de chat de Meta AI.
 */
public class MetaAICleanupHook {

    private static final String TAG = "WaEnhancerFree.MetaAI";

    public void install(XC_LoadPackage.LoadPackageParam lpparam, Preferences prefs) {
        if (!prefs.getBoolean("pref_metaai", false)) {
            return;
        }

        try {
            Class<?> aiCls = XposedHelpers.findClass(
                    "com.whatsapp.MetaAIHelper", lpparam.classLoader);
            if (aiCls != null) {
                XposedHelpers.findAndHookMethod(aiCls, "injectMetaAIEntry",
                        View.class, new MetaAIMethodHook());
                XposedBridge.log(TAG + ": Meta AI ocultado");
            }
        } catch (Throwable t) {
            XposedBridge.log(TAG + ": Meta AI cleanup no aplicable en esta build: " + t.getMessage());
        }
    }
}
