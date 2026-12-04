package com.waenchancerfree;

import de.robv.android.xposed.XposedBridge;
import de.robv.android.xposed.XposedHelpers;
import de.robv.android.xposed.callbacks.XC_LoadPackage;
import com.waenchancerfree.hooks.ReceiptControlMethodHook;

/**
 * Control de recibos: oculta los ticks azules (leído) y los ticks de entrega.
 */
public class ReceiptControlHook {

    private static final String TAG = "WaEnhancerFree.Receipts";

    public void install(XC_LoadPackage.LoadPackageParam lpparam, Preferences prefs) {
        if (!prefs.getBoolean("pref_receipts", false)) {
            return;
        }

        try {
            Class<?> receiptCls = XposedHelpers.findClass(
                    "com.whatsapp.MessageReceiptSender", lpparam.classLoader);
            if (receiptCls != null) {
                XposedHelpers.findAndHookMethod(receiptCls, "sendReadReceipt",
                        String.class, new ReceiptControlMethodHook());
                XposedBridge.log(TAG + ": control de recibos activado");
            }
        } catch (Throwable t) {
            XposedBridge.log(TAG + ": recibos no aplicables en esta build: " + t.getMessage());
        }
    }
}
