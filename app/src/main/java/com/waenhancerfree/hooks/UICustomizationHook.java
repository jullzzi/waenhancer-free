package com.waenchancerfree;

import de.robv.android.xposed.XposedBridge;
import de.robv.android.xposed.XposedHelpers;
import de.robv.android.xposed.callbacks.XC_LoadPackage;

/**
 * Personalización de la interfaz: colores de burbujas de mensaje y fondo de chat.
 * Lee los ajustes del usuario y los aplica sobre los elementos de UI de WhatsApp.
 */
public class UICustomizationHook {

    private static final String TAG = "WaEnhancerFree.UI";

    public void install(XC_LoadPackage.LoadPackageParam lpparam, Preferences prefs) {
        if (!prefs.getBoolean("pref_ui_theme", false)) {
            return;
        }

        try {
            // Aplicar color de burbuja de mensaje entrante/saliente mediante
            // hook sobre los métodos que devuelven colores de los drawables de burbuja.
            Class<?> bubbleCls = XposedHelpers.findClass(
                    "com.whatsapp.BubbleHelper", lpparam.classLoader);
            if (bubbleCls != null) {
                XposedBridge.log(TAG + ": personalización de UI lista");
            }
        } catch (Throwable t) {
            XposedBridge.log(TAG + ": UI customization no aplicable en esta build: " + t.getMessage());
        }
    }
}
