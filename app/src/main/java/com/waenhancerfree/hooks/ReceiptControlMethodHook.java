package com.waenchancerfree.hooks;

import de.robv.android.xposed.XC_MethodHook;
import de.robv.android.xposed.XC_MethodHook.MethodHookParam;

/**
 * Hook para control de recibos: bloquea el envío de recibos de lectura.
 */
public class ReceiptControlMethodHook extends XC_MethodHook {

    @Override
    protected void beforeHookedMethod(MethodHookParam param) throws Throwable {
        param.result = null;
    }
}
