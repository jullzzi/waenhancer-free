package com.waenchancerfree;

import de.robv.android.xposed.XposedBridge;
import de.robv.android.xposed.XposedHelpers;
import de.robv.android.xposed.callbacks.XC_LoadPackage;
import com.waenchancerfree.hooks.ViewOnceMethodHook;

/**
 * Medios de vista única: permite reabrir fotos/videos de "vista única"
 * sin que desaparezcan después de la primera visualización.
 */
public class ViewOnceHook {

    private static final String TAG = "WaEnhancerFree.ViewOnce";

    public void install(XC_LoadPackage.LoadPackageParam lpparam, Preferences prefs) {
        if (!prefs.getBoolean("pref_viewonce", true)) {
            return;
        }

        try {
            Class<?> mediaCls = XposedHelpers.findClass(
                    "com.whatsapp.ViewOnceManager", lpparam.classLoader);
            if (mediaCls != null) {
                XposedHelpers.findAndHookMethod(mediaCls, "markViewOnceMediaAsOpened",
                        String.class, new ViewOnceMethodHook());
                XposedBridge.log(TAG + ": vista única ilimitada activada");
            }
        } catch (Throwable t) {
            XposedBridge.log(TAG + ": vista única no aplicable en esta build: " + t.getMessage());
        }
    }
}
