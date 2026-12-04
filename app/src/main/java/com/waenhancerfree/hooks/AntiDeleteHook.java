package com.waenchancerfree.hooks;

import android.content.Context;
import de.robv.android.xposed.callbacks.XC_LoadPackage;

/**
 * Anti-borrado: evita que los mensajes desaparezcan cuando el remitente los borra.
 */
public class AntiDeleteHook {

    public void install(XC_LoadPackage.LoadPackageParam lpparam, Context moduleCtx) {
        // Placeholder: hook se registra en tiempo de ejecucion segun la build de WhatsApp
    }
}
