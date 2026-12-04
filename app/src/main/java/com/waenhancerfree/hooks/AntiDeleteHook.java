package com.waenchancerfree;

import de.robv.android.xposed.XposedBridge;
import de.robv.android.xposed.XposedHelpers;
import de.robv.android.xposed.callbacks.XC_LoadPackage;
import com.waenchancerfree.hooks.AntiDeleteMethodHook;

/**
 * Anti-borrado: evita que los mensajes entrantes desaparezcan cuando el remitente
 * los borra para todos ("Delete for everyone").
 */
public class AntiDeleteHook {

    private static final String TAG = "WaEnhancerFree.AntiDelete";

    public void install(XC_LoadPackage.LoadPackageParam lpparam, Preferences prefs) {
        if (!prefs.getBoolean("pref_antidelete", true)) {
            return;
        }

        try {
            Class<?> msgCls = XposedHelpers.findClass(
                    "com.whatsapp.MessageStore", lpparam.classLoader);
            if (msgCls != null) {
                XposedBridge.hookMethod(
                        XposedHelpers.findMethodExact(msgCls, "markMessageDeleted",
                                String.class, boolean.class),
                        new AntiDeleteMethodHook());
                XposedBridge.log(TAG + ": anti-borrado activado");
            }
        } catch (Throwable t) {
            XposedBridge.log(TAG + ": anti-borrado no aplicable en esta build: " + t.getMessage());
        }
    }
}
