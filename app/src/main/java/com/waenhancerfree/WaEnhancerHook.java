package com.waenchancerfree;

import android.content.Context;
import android.content.ContextWrapper;
import de.robv.android.xposed.XposedBridge;
import de.robv.android.xposed.callbacks.XC_LoadPackage;
import com.waenchancerfree.hooks.*;

/**
 * Punto de entrada principal del modulo LSPosed.
 * Lee las preferencias del usuario y solo instala los hooks que estén activados.
 * Sin funciones de pago: todo gratis, sin limites.
 */
public class WaEnhancerHook {

    private static final String TAG = "WaEnhancerFree";

    /**
     * Obtiene un Context del modulo para leer sus propias preferencias.
     * En un modulo Xposed no hay Activity fácilmente accesible, así que usamos
     * createPackageContext con el nombre del paquete del modulo.
     */
    private static Context getModuleContext(XC_LoadPackage.LoadPackageParam lpparam) {
        try {
            return lpparam.classLoader.loadClass("android.app.ActivityThread")
                    .getMethod("currentApplication")
                    .invoke(null)
                    .getClass()
                    .getMethod("createPackageContext", String.class, int.class)
                    .invoke(null, "com.waenhancerfree", Context.CONTEXT_IGNORE_SECURITY);
        } catch (Throwable t) {
            XposedBridge.log(TAG + ": no se pudo obtener contexto del modulo: " + t.getMessage());
            return null;
        }
    }

    public void install(XC_LoadPackage.LoadPackageParam lpparam, Context moduleCtx) {
        String pkg = lpparam.packageName;
        if (!"com.whatsapp".equals(pkg) && !"com.whatsapp.w4b".equals(pkg)) {
            return;
        }

        XposedBridge.log(TAG + ": cargando hooks en " + pkg);

        // --- Privacidad ---
        if (Prefs.getBoolean(moduleCtx, "pref_antidelete", true)) {
            new AntiDeleteHook().install(lpparam);
            XposedBridge.log(TAG + ": anti-borrado activado");
        }
        if (Prefs.getBoolean(moduleCtx, "pref_antidelete_status", true)) {
            new AntiDeleteStatusHook().install(lpparam);
            XposedBridge.log(TAG + ": anti-borrado estados activado");
        }
        if (Prefs.getBoolean(moduleCtx, "pref_receipts", false)) {
            new ReceiptControlHook().install(lpparam);
            XposedBridge.log(TAG + ": control recibos activado");
        }
        if (Prefs.getBoolean(moduleCtx, "pref_ghost_mode", false)) {
            new GhostModeHook().install(lpparam);
            XposedBridge.log(TAG + ": Ghost Mode activado");
        }
        if (Prefs.getBoolean(moduleCtx, "pref_freeze_last_seen", false)) {
            new FreezeLastSeenHook().install(lpparam);
            XposedBridge.log(TAG + ": congelar ultimo visto activado");
        }
        if (Prefs.getBoolean(moduleCtx, "pref_delete_for_me_preserve", false)) {
            new DeleteForMePreserveHook().install(lpparam);
            XposedBridge.log(TAG + ": conservar borrar para mi activado");
        }
        if (Prefs.getBoolean(moduleCtx, "pref_hide_played", false)) {
            new HidePlayedHook().install(lpparam);
            XposedBridge.log(TAG + ": ocultar reproducido activado");
        }

        // --- Medios de vista unica ---
        if (Prefs.getBoolean(moduleCtx, "pref_viewonce", true)) {
            new ViewOnceHook().install(lpparam);
            XposedBridge.log(TAG + ": vista unica ilimitada activado");
        }
        if (Prefs.getBoolean(moduleCtx, "pref_download_viewonce", false)) {
            new DownloadViewOnceHook().install(lpparam);
            XposedBridge.log(TAG + ": descargar vista unica activado");
        }

        // --- Ticks azules ---
        if (Prefs.getBoolean(moduleCtx, "pref_send_blue_tick", false)) {
            new SendBlueTickHook().install(lpparam);
            XposedBridge.log(TAG + ": enviar tick azul activado");
        }
        if (Prefs.getBoolean(moduleCtx, "pref_blue_tick_on_reply", false)) {
            new BlueTickOnReplyHook().install(lpparam);
            XposedBridge.log(TAG + ": tick azul al responder activado");
        }

        // --- Meta AI ---
        if (Prefs.getBoolean(moduleCtx, "pref_metaai", false)) {
            new MetaAICleanupHook().install(lpparam);
            XposedBridge.log(TAG + ": ocultar Meta AI activado");
        }

        // --- Interfaz ---
        if (Prefs.getBoolean(moduleCtx, "pref_bubble_colors", false)) {
            new BubbleColorsHook().install(lpparam);
            XposedBridge.log(TAG + ": colores burbujas activado");
        }
        if (Prefs.getBoolean(moduleCtx, "pref_remove_see_more", false)) {
            new RemoveSeeMoreHook().install(lpparam);
            XposedBridge.log(TAG + ": quitar Ver mas activado");
        }
        if (Prefs.getBoolean(moduleCtx, "pref_custom_timestamps", false)) {
            new CustomTimestampsHook().install(lpparam);
            XposedBridge.log(TAG + ": timestamps personalizados activado");
        }
        if (Prefs.getBoolean(moduleCtx, "pref_online_dots", false)) {
            new OnlineDotsHook().install(lpparam);
            XposedBridge.log(TAG + ": puntos presencia activado");
        }

        // --- Llamadas ---
        if (Prefs.getBoolean(moduleCtx, "pref_call_block", false)) {
            new CallBlockHook().install(lpparam);
            XposedBridge.log(TAG + ": bloqueo llamadas activado");
        }

        // --- Copiar y pegar ---
        if (Prefs.getBoolean(moduleCtx, "pref_remove_stamp", false)) {
            new RemoveStampHook().install(lpparam);
            XposedBridge.log(TAG + ": quitar fecha al copiar activado");
        }

        // --- Proximidad ---
        if (Prefs.getBoolean(moduleCtx, "pref_disable_proximity", false)) {
            new DisableProximityHook().install(lpparam);
            XposedBridge.log(TAG + ": desactivar proximidad activado");
        }

        XposedBridge.log(TAG + ": hooks instalados en " + pkg);
    }
}
