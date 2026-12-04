package com.waenchancerfree;

import de.robv.android.xposed.XposedBridge;
import de.robv.android.xposed.callbacks.XC_LoadPackage;
import com.waenchancerfree.hooks.*;

/**
 * Punto de entrada principal del módulo LSPosed.
 * Instala todos los hooks gratuitos sobre WhatsApp y WhatsApp Business.
 * Sin funciones de pago: todo está desbloqueado.
 */
public class WaEnhancerHook {

    private static final String TAG = "WaEnhancerFree";

    public void install(XC_LoadPackage.LoadPackageParam lpparam, Preferences prefs) {
        String pkg = lpparam.packageName;
        if (!"com.whatsapp".equals(pkg) && !"com.whatsapp.w4b".equals(pkg)) {
            return;
        }

        XposedBridge.log(TAG + ": cargando hooks en " + pkg);

        // --- Privacidad ---
        new AntiDeleteHook().install(lpparam, prefs);
        new AntiDeleteStatusHook().install(lpparam, prefs);
        new ReceiptControlHook().install(lpparam, prefs);
        new GhostModeHook().install(lpparam, prefs);
        new FreezeLastSeenHook().install(lpparam, prefs);
        new DeleteForMePreserveHook().install(lpparam, prefs);
        new HidePlayedHook().install(lpparam, prefs);

        // --- Medios de vista única ---
        new ViewOnceHook().install(lpparam, prefs);
        new DownloadViewOnceHook().install(lpparam, prefs);

        // --- Ticks azules / recibos ---
        new SendBlueTickHook().install(lpparam, prefs);
        new BlueTickOnReplyHook().install(lpparam, prefs);

        // --- Meta AI ---
        new MetaAICleanupHook().install(lpparam, prefs);

        // --- Interfaz y personalización ---
        new UICustomizationHook().install(lpparam, prefs);
        new BubbleColorsHook().install(lpparam, prefs);
        new RemoveSeeMoreHook().install(lpparam, prefs);
        new CustomTimestampsHook().install(lpparam, prefs);
        new OnlineDotsHook().install(lpparam, prefs);

        // --- Llamadas ---
        new CallBlockHook().install(lpparam, prefs);

        // --- Copiar y pegar ---
        new RemoveStampHook().install(lpparam, prefs);

        // --- Proximidad ---
        new DisableProximityHook().install(lpparam, prefs);

        XposedBridge.log(TAG + ": todos los hooks instalados en " + pkg);
    }
}
