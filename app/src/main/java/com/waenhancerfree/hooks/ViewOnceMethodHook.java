package com.waenchancerfree.hooks;

import de.robv.android.xposed.XC_MethodHook;
import de.robv.android.xposed.XC_MethodHook.MethodHookParam;

/**
 * Hook para medios de vista única: evita marcar el medio como "ya abierto"
 * para que siga disponible para reabrirse.
 */
public class ViewOnceMethodHook extends XC_MethodHook {

    @Override
    protected void beforeHookedMethod(MethodHookParam param) throws Throwable {
        // No hacer nada: el medio sigue disponible para reabrirse
    }
}
