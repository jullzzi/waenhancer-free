package com.waenhancerfree;

import android.content.Context;
import android.content.ContextWrapper;
import de.robv.android.xposed.IXposedHookLoadPackage;
import de.robv.android.xposed.XposedBridge;
import de.robv.android.xposed.callbacks.XC_LoadPackage;
import com.waenhancerfree.hooks.*;

/**
 * Punto de entrada principal del modulo LSPosed.
 * Implementa IXposedHookLoadPackage para que LSPosed lo llame al cargar cada paquete.
 * Lee las preferencias del usuario y solo instala los hooks que estén activados.
 * Sin funciones de pago: todo gratis, sin limites.
 */
public class WaEnhancerHook implements IXposedHookLoadPackage {

    private static final String TAG = "WaEnhancerFree";

    @Override
    public void handleLoadPackage(XC_LoadPackage.LoadPackageParam lpparam) throws Throwable {
        String pkg = lpparam.packageName;
        if (!"com.whatsapp".equals(pkg) && !"com.whatsapp.w4b".equals(pkg)) {
            return;
        }

        XposedBridge.log(TAG + ": cargando hooks en " + pkg);

        // Obtener contexto del modulo para leer preferencias
        Context appCtx = getModuleContext(lpparam);

        // Dejar constancia en el provider de que el hook esta vivo en este proceso.
        // currentApplication() todavia es null aqui, asi que se reintenta en 3 s.
        Prefs.reportLoaded(appCtx, pkg);
        try {
            new android.os.Handler(android.os.Looper.getMainLooper()).postDelayed(
                    new Runnable() {
                        @Override
                        public void run() {
                            try {
                                Prefs.reportLoaded(getModuleContext(lpparam), lpparam.packageName);
                            } catch (Throwable ignored) {
                                // Informativo: nunca debe romper el hook.
                            }
                        }
                    }, 3000L);
        } catch (Throwable ignored) {
            // Sin Looper disponible: se omite el estado informativo.
        }

        // --- Privacidad ---
        if (Prefs.getBoolean(appCtx, "pref_antidelete", true)) {
            new AntiDeleteHook().install(lpparam, appCtx);
            XposedBridge.log(TAG + ": anti-borrado activado");
        }
        if (Prefs.getBoolean(appCtx, "pref_antidelete_status", true)) {
            new AntiDeleteStatusHook().install(lpparam, appCtx);
            XposedBridge.log(TAG + ": anti-borrado estados activado");
        }
        if (Prefs.getBoolean(appCtx, "pref_receipts", false)) {
            new ReceiptControlHook().install(lpparam, appCtx);
            XposedBridge.log(TAG + ": control recibos activado");
        }
        if (Prefs.getBoolean(appCtx, "pref_ghost_mode", false)) {
            new GhostModeHook().install(lpparam, appCtx);
            XposedBridge.log(TAG + ": Ghost Mode activado");
        }
        if (Prefs.getBoolean(appCtx, "pref_freeze_last_seen", false)) {
            new FreezeLastSeenHook().install(lpparam, appCtx);
            XposedBridge.log(TAG + ": congelar ultimo visto activado");
        }
        if (Prefs.getBoolean(appCtx, "pref_delete_for_me_preserve", false)) {
            new DeleteForMePreserveHook().install(lpparam, appCtx);
            XposedBridge.log(TAG + ": conservar borrar para mi activado");
        }
        if (Prefs.getBoolean(appCtx, "pref_hide_played", false)) {
            new HidePlayedHook().install(lpparam, appCtx);
            XposedBridge.log(TAG + ": ocultar reproducido activado");
        }

        // --- Medios de vista unica ---
        if (Prefs.getBoolean(appCtx, "pref_viewonce", true)) {
            new ViewOnceHook().install(lpparam, appCtx);
            XposedBridge.log(TAG + ": vista unica ilimitada activado");
        }
        if (Prefs.getBoolean(appCtx, "pref_download_viewonce", false)) {
            new DownloadViewOnceHook().install(lpparam, appCtx);
            XposedBridge.log(TAG + ": descargar vista unica activado");
        }

        // --- Ticks azules ---
        if (Prefs.getBoolean(appCtx, "pref_send_blue_tick", false)) {
            new SendBlueTickHook().install(lpparam, appCtx);
            XposedBridge.log(TAG + ": enviar tick azul activado");
        }
        if (Prefs.getBoolean(appCtx, "pref_blue_tick_on_reply", false)) {
            new BlueTickOnReplyHook().install(lpparam, appCtx);
            XposedBridge.log(TAG + ": tick azul al responder activado");
        }

        // --- Meta AI ---
        if (Prefs.getBoolean(appCtx, "pref_metaai", false)) {
            new MetaAICleanupHook().install(lpparam, appCtx);
            XposedBridge.log(TAG + ": ocultar Meta AI activado");
        }

        // --- Interfaz ---
        if (Prefs.getBoolean(appCtx, "pref_bubble_colors", false)) {
            new BubbleColorsHook().install(lpparam, appCtx);
            XposedBridge.log(TAG + ": colores burbujas activado");
        }
        if (Prefs.getBoolean(appCtx, "pref_remove_see_more", false)) {
            new RemoveSeeMoreHook().install(lpparam, appCtx);
            XposedBridge.log(TAG + ": quitar Ver mas activado");
        }
        if (Prefs.getBoolean(appCtx, "pref_custom_timestamps", false)) {
            new CustomTimestampsHook().install(lpparam, appCtx);
            XposedBridge.log(TAG + ": timestamps personalizados activado");
        }
        if (Prefs.getBoolean(appCtx, "pref_online_dots", false)) {
            new OnlineDotsHook().install(lpparam, appCtx);
            XposedBridge.log(TAG + ": puntos presencia activado");
        }

        // --- Llamadas ---
        if (Prefs.getBoolean(appCtx, "pref_call_block", false)) {
            new CallBlockHook().install(lpparam, appCtx);
            XposedBridge.log(TAG + ": bloqueo llamadas activado");
        }

        // --- Copiar y pegar ---
        if (Prefs.getBoolean(appCtx, "pref_remove_stamp", false)) {
            new RemoveStampHook().install(lpparam, appCtx);
            XposedBridge.log(TAG + ": quitar fecha al copiar activado");
        }

        // --- Proximidad ---
        if (Prefs.getBoolean(appCtx, "pref_disable_proximity", false)) {
            new DisableProximityHook().install(lpparam, appCtx);
            XposedBridge.log(TAG + ": desactivar proximidad activado");
        }

        XposedBridge.log(TAG + ": hooks instalados en " + pkg);
    }

    /**
     * Obtiene el Context de la app anfitriona (WhatsApp).
     * NO se puede usar createPackageContext(): el proceso de WhatsApp no tiene
     * permiso para leer los datos privados de otro paquete. Los ajustes se leen
     * a traves del ContentProvider del modulo (ver Prefs).
     */
    private static Context getModuleContext(XC_LoadPackage.LoadPackageParam lpparam) throws Throwable {
        try {
            Class<?> activityThreadCls = lpparam.classLoader.loadClass("android.app.ActivityThread");
            Object currentApp = activityThreadCls.getMethod("currentApplication").invoke(null);
            if (currentApp instanceof Context) {
                return (Context) currentApp;
            }
        } catch (Throwable ignored) {
            // Se devuelve null y se usan los valores por defecto.
        }
        return null;
    }
}
