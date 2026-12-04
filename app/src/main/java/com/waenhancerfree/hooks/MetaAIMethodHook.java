package com.waenchancerfree.hooks;

import android.view.View;
import de.robv.android.xposed.XC_MethodHook;
import de.robv.android.xposed.XC_MethodHook.MethodHookParam;

/**
 * Hook para ocultar Meta AI: establece la vista en GONE.
 */
public class MetaAIMethodHook extends XC_MethodHook {

    @Override
    protected void beforeHookedMethod(MethodHookParam param) throws Throwable {
        if (param.args != null && param.args.length > 0 && param.args[0] instanceof View) {
            ((View) param.args[0]).setVisibility(View.GONE);
        }
    }
}
