package com.waenchancerfree;

import android.content.Context;
import android.content.ContextWrapper;
import de.robv.android.xposed.IXposedHookLoadPackage;
import de.robv.android.xposed.XposedBridge;
import de.robv.android.xposed.callbacks.XC_LoadPackage;
import com.waenchancerfree.hooks.*;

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
        Context moduleCtx = getModuleContext(lpparam);

        // --- Privacidad ---
        if (moduleCtx != null && Prefs.getBoolean(moduleCtx, "pref_antidelete", true)) {
            new AntiDeleteHook().install(lpparam, moduleCtx);
            XposedBridge.log(TAG + ": anti-borrado activado");
        }
        if (moduleCtx != null && Prefs.getBoolean(moduleCtx, "pref_antidelete_status", true)) {
            new AntiDeleteStatusHook().install(lpparam, moduleCtx);
            XposedBridge.log(TAG + ": anti-borrado estados activado");
        }
        if (moduleCtx != null && Prefs.getBoolean(moduleCtx, "pref_receipts", false)) {
            new ReceiptControlHook().install(lpparam, moduleCtx);
            XposedBridge.log(TAG + ": control recibos activado");
        }
        if (moduleCtx != null && Prefs.getBoolean(moduleCtx, "pref_ghost_mode", false)) {
            new GhostModeHook().install(lpparam, moduleCtx);
            XposedBridge.log(TAG + ": Ghost Mode activado");
        }
        if (moduleCtx != null && Prefs.getBoolean(moduleCtx, "pref_freeze_last_seen", false)) {
            new FreezeLastSeenHook().install(lpparam, moduleCtx);
            XposedBridge.log(TAG + ": congelar ultimo visto activado");
        }
        if (moduleCtx != null && Prefs.getBoolean(moduleCtx, "pref_delete_for_me_preserve", false)) {
            new DeleteForMePreserveHook().install(lpparam, moduleCtx);
            XposedBridge.log(TAG + ": conservar borrar para mi activado");
        }
        if (moduleCtx != null && Prefs.getBoolean(moduleCtx, "pref_hide_played", false)) {
            new HidePlayedHook().install(lpparam, moduleCtx);
            XposedBridge.log(TAG + ": ocultar reproducido activado");
        }

        // --- Medios de vista unica ---
        if (moduleCtx != null && Prefs.getBoolean(moduleCtx, "pref_viewonce", true)) {
            new ViewOnceHook().install(lpparam, moduleCtx);
            XposedBridge.log(TAG + ": vista unica ilimitada activado");
        }
        if (moduleCtx != null && Prefs.getBoolean(moduleCtx, "pref_download_viewonce", false)) {
            new DownloadViewOnceHook().install(lpparam, moduleCtx);
            XposedBridge.log(TAG + ": descargar vista unica activado");
        }

        // --- Ticks azules ---
        if (moduleCtx != null && Prefs.getBoolean(moduleCtx, "pref_send_blue_tick", false)) {
            new SendBlueTickHook().install(lpparam, moduleCtx);
            XposedBridge.log(TAG + ": enviar tick azul activado");
        }
        if (moduleCtx != null && Prefs.getBoolean(moduleCtx, "pref_blue_tick_on_reply", false)) {
            new BlueTickOnReplyHook().install(lpparam, moduleCtx);
            XposedBridge.log(TAG + ": tick azul al responder activado");
        }

        // --- Meta AI ---
        if (moduleCtx != null && Prefs.getBoolean(moduleCtx, "pref_metaai", false)) {
            new MetaAICleanupHook().install(lpparam, moduleCtx);
            XposedBridge.log(TAG + ": ocultar Meta AI activado");
        }

        // --- Interfaz ---
        if (moduleCtx != null && Prefs.getBoolean(moduleCtx, "pref_bubble_colors", false)) {
            new BubbleColorsHook().install(lpparam, moduleCtx);
            XposedBridge.log(TAG + ": colores burbujas activado");
        }
        if (moduleCtx != null && Prefs.getBoolean(moduleCtx, "pref_remove_see_more", false)) {
            new RemoveSeeMoreHook().install(lpparam, moduleCtx);
            XposedBridge.log(TAG + ": quitar Ver mas activado");
        }
        if (moduleCtx != null && Prefs.getBoolean(moduleCtx, "pref_custom_timestamps", false)) {
            new CustomTimestampsHook().install(lpparam, moduleCtx);
            XposedBridge.log(TAG + ": timestamps personalizados activado");
        }
        if (moduleCtx != null && Prefs.getBoolean(moduleCtx, "pref_online_dots", false)) {
            new OnlineDotsHook().install(lpparam, moduleCtx);
            XposedBridge.log(TAG + ": puntos presencia activado");
        }

        // --- Llamadas ---
        if (moduleCtx != null && Prefs.getBoolean(moduleCtx, "pref_call_block", false)) {
            new CallBlockHook().install(lpparam, moduleCtx);
            XposedBridge.log(TAG + ": bloqueo llamadas activado");
        }

        // --- Copiar y pegar ---
        if (moduleCtx != null && Prefs.getBoolean(moduleCtx, "pref_remove_stamp", false)) {
            new RemoveStampHook().install(lpparam, moduleCtx);
            XposedBridge.log(TAG + ": quitar fecha al copiar activado");
        }

        // --- Proximidad ---
        if (moduleCtx != null && Prefs.getBoolean(moduleCtx, "pref_disable_proximity", false)) {
            new DisableProximityHook().install(lpparam, moduleCtx);
            XposedBridge.log(TAG + ": desactivar proximidad activado");
        }

        XposedBridge.log(TAG + ": hooks instalados en " + pkg);
    }

    /**
     * Obtiene un Context del modulo para leer sus propias preferencias.
     * Usa reflectivamente ActivityThread.currentApplication().createPackageContext().
     */
    private static Context getModuleContext(XC_LoadPackage.LoadPackageParam lpparam) throws Throwable {
        Class<?> activityThreadCls = lpparam.classLoader.loadClass("android.app.ActivityThread");
        Object currentApp = activityThreadCls.getMethod("currentApplication").invoke(null);
        Context context = (Context) currentApp;
        return context.createPackageContext("com.waenhancerfree", Context.CONTEXT_IGNORE_SECURITY);
    }
}
