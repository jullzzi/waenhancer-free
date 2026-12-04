package com.waenchancerfree.hooks;

import de.robv.android.xposed.XC_MethodHook;
import de.robv.android.xposed.XC_MethodHook.MethodHookParam;

/**
 * Hook para anti-borrado: evita marcar mensajes como eliminados localmente.
 */
public class AntiDeleteMethodHook extends XC_MethodHook {

    @Override
    protected void beforeHookedMethod(MethodHookParam param) throws Throwable {
        if (param.args != null && param.args.length > 1) {
            param.args[1] = false;
        }
    }
}
