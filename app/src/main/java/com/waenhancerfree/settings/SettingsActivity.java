package com.waenchancerfree.settings;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.Toast;

import com.waenchancerfree.Prefs;

/**
 * Actividad de configuracion de WaEnhancer Free.
 * Tiene interruptores (Switch) para encender y apagar cada funcion,
 * igual que la app original de WaEnhancer.
 */
public class SettingsActivity extends Activity {

    private static final String PREFS_NAME = "waenhancerfree_prefs";

    // Claves de preferencia (deben coincidir con las de WaEnhancerHook)
    private static final String KEY_ANTIDELETE = "pref_antidelete";
    private static final String KEY_ANTIDELETE_STATUS = "pref_antidelete_status";
    private static final String KEY_RECEIPTS = "pref_receipts";
    private static final String KEY_GHOST_MODE = "pref_ghost_mode";
    private static final String KEY_FREEZE_LAST_SEEN = "pref_freeze_last_seen";
    private static final String KEY_DELETE_FOR_ME = "pref_delete_for_me_preserve";
    private static final String KEY_HIDE_PLAYED = "pref_hide_played";
    private static final String KEY_VIEWONCE = "pref_viewonce";
    private static final String KEY_DOWNLOAD_VIEWONCE = "pref_download_viewonce";
    private static final String KEY_SEND_BLUE_TICK = "pref_send_blue_tick";
    private static final String KEY_BLUE_TICK_REPLY = "pref_blue_tick_on_reply";
    private static final String KEY_META_AI = "pref_metaai";
    private static final String KEY_BUBBLE_COLORS = "pref_bubble_colors";
    private static final String KEY_REMOVE_SEE_MORE = "pref_remove_see_more";
    private static final String KEY_CUSTOM_TIMESTAMPS = "pref_custom_timestamps";
    private static final String KEY_ONLINE_DOTS = "pref_online_dots";
    private static final String KEY_CALL_BLOCK = "pref_call_block";
    private static final String KEY_REMOVE_STAMP = "pref_remove_stamp";
    private static final String KEY_DISABLE_PROXIMITY = "pref_disable_proximity";

    private Switch swAntidelete;
    private Switch swAntideleteStatus;
    private Switch swReceipts;
    private Switch swGhostMode;
    private Switch swFreezeLastSeen;
    private Switch swDeleteForMe;
    private Switch swHidePlayed;
    private Switch swViewOnce;
    private Switch swDownloadViewOnce;
    private Switch swSendBlueTick;
    private Switch swBlueTickReply;
    private Switch swMetaAI;
    private Switch swBubbleColors;
    private Switch swRemoveSeeMore;
    private Switch swCustomTimestamps;
    private Switch swOnlineDots;
    private Switch swCallBlock;
    private Switch swRemoveStamp;
    private Switch swDisableProximity;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        ScrollView scroll = new ScrollView(this);
        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(24, 24, 24, 24);
        layout.setBackgroundColor(0xFFFFFFFF);

        // Título
        TextView title = new TextView(this);
        title.setText("WaEnhancer Free");
        title.setTextSize(24);
        title.setTextColor(0xFF00A884);
        title.setPadding(0, 0, 0, 16);
        layout.addView(title);

        TextView subtitle = new TextView(this);
        subtitle.setText("Modulo LSPosed gratuito para WhatsApp");
        subtitle.setTextSize(14);
        subtitle.setTextColor(0xFF666666);
        subtitle.setPadding(0, 0, 0, 24);
        layout.addView(subtitle);

        // Crear todos los switches
        swAntidelete = addSwitch(layout, "Anti-borrado de mensajes", "Evita que los mensajes desaparezcan cuando el remitente los borra", KEY_ANTIDELETE, true);
        swAntideleteStatus = addSwitch(layout, "Anti-borrado de estados", "Protege los estados para que no se borren automaticamente", KEY_ANTIDELETE_STATUS, true);
        swReceipts = addSwitch(layout, "Control de recibos (ticks azules)", "Oculta los ticks azules y recibos de entrega", KEY_RECEIPTS, false);
        swGhostMode = addSwitch(layout, "Ghost Mode", "Oculta tu estado en linea y ultimo visto", KEY_GHOST_MODE, false);
        swFreezeLastSeen = addSwitch(layout, "Congelar ultimo visto", "Mantiene el ultimo visto en una fecha fija", KEY_FREEZE_LAST_SEEN, false);
        swDeleteForMe = addSwitch(layout, "Conservar al borrar para mi", "Guarda copia local antes de borrar solo para ti", KEY_DELETE_FOR_ME, false);
        swHidePlayed = addSwitch(layout, "Ocultar recibos de reproducido", "Oculta recibos de notas de voz y vista unica", KEY_HIDE_PLAYED, false);
        swViewOnce = addSwitch(layout, "Vista unica ilimitada", "Reabrir medios de vista unica tantas veces como quieras", KEY_VIEWONCE, true);
        swDownloadViewOnce = addSwitch(layout, "Descargar vista unica", "Agrega boton para descargar medios de vista unica", KEY_DOWNLOAD_VIEWONCE, false);
        swSendBlueTick = addSwitch(layout, "Enviar tick azul", "Libera ticks azules de mensajes retenidos", KEY_SEND_BLUE_TICK, false);
        swBlueTickReply = addSwitch(layout, "Tick azul al responder estado", "Marca un estado como visto al responderle", KEY_BLUE_TICK_REPLY, false);
        swMetaAI = addSwitch(layout, "Ocultar Meta AI", "Elimina iconos y botones de Meta AI", KEY_META_AI, false);
        swBubbleColors = addSwitch(layout, "Colores de burbujas", "Colores personalizados para mensajes enviados y recibidos", KEY_BUBBLE_COLORS, false);
        swRemoveSeeMore = addSwitch(layout, "Quitar Ver mas", "Muestra mensajes largos en su totalidad", KEY_REMOVE_SEE_MORE, false);
        swCustomTimestamps = addSwitch(layout, "Timestamps personalizados", "Personaliza el formato de las marcas de tiempo", KEY_CUSTOM_TIMESTAMPS, false);
        swOnlineDots = addSwitch(layout, "Puntos presencia en linea", "Muestra puntos de estado en linea en chats", KEY_ONLINE_DOTS, false);
        swCallBlock = addSwitch(layout, "Bloqueo de llamadas", "Bloquea llamadas entrantes de contactos especificos", KEY_CALL_BLOCK, false);
        swRemoveStamp = addSwitch(layout, "Quitar fecha al copiar", "Elimina fecha y remitente del mensaje copiado", KEY_REMOVE_STAMP, false);
        swDisableProximity = addSwitch(layout, "Desactivar proximidad", "Evita que la pantalla se apague en notas de voz", KEY_DISABLE_PROXIMITY, false);

        // Separador
        TextView spacer = new TextView(this);
        spacer.setHeight(24);
        layout.addView(spacer);

        // Boton de instrucciones LSPosed
        Button btnLSPosed = new Button(this);
        btnLSPosed.setText("Como activar en LSPosed");
        btnLSPosed.setTextColor(0xFF00A884);
        btnLSPosed.setBackgroundColor(0xFFE0F7E8);
        btnLSPosed.setPadding(16, 12, 16, 12);
        btnLSPosed.setOnClickListener(v -> {
            Toast.makeText(this,
                "1. Abre LSPosed Manager\n" +
                "2. Ve a Modulos y activa 'WaEnhancer Free'\n" +
                "3. En alcance, marca WhatsApp y WhatsApp Business\n" +
                "4. Reinicia los procesos y abre WhatsApp",
                Toast.LENGTH_LONG).show();
        });
        layout.addView(btnLSPosed);

        // Boton de informacion
        Button btnInfo = new Button(this);
        btnInfo.setText("Informacion");
        btnInfo.setPadding(16, 12, 16, 12);
        btnInfo.setOnClickListener(v -> {
            Toast.makeText(this,
                "WaEnhancer Free v2.0.4\n" +
                "Modulo LSPosed gratuito y ligero\n" +
                "Sin funciones de pago\n" +
                "github.com/jullzzi/waenhancer-free",
                Toast.LENGTH_LONG).show();
        });
        layout.addView(btnInfo);

        scroll.addView(layout);
        setContentView(scroll);
    }

    /**
     * Crea un Switch con titulo, descripcion y estado inicial.
     * Guarda el estado en SharedPreferences al cambiar.
     */
    private Switch addSwitch(LinearLayout layout, String title, String desc, String key, boolean defaultValue) {
        Context ctx = this;
        android.content.SharedPreferences sp = ctx.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        boolean currentValue = sp.getBoolean(key, defaultValue);

        Switch sw = new Switch(ctx);
        sw.setText(title);
        sw.setChecked(currentValue);
        sw.setTextSize(16);

        TextView descView = new TextView(ctx);
        descView.setText(desc);
        descView.setTextSize(13);
        descView.setTextColor(0xFF888888);
        descView.setPadding(28, 0, 0, 16);

        sw.setOnCheckedChangeListener((buttonView, isChecked) -> {
            sp.edit().putBoolean(key, isChecked).apply();
            Toast.makeText(ctx, title + ": " + (isChecked ? "ACTIVADO" : "DESACTIVADO"), Toast.LENGTH_SHORT).show();
        });

        layout.addView(sw);
        layout.addView(descView);

        return sw;
    }

    @Override
    protected void onResume() {
        super.onResume();
        // Refrescar estados desde SharedPreferences
        android.content.SharedPreferences sp = getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        swAntidelete.setChecked(sp.getBoolean(KEY_ANTIDELETE, true));
        swAntideleteStatus.setChecked(sp.getBoolean(KEY_ANTIDELETE_STATUS, true));
        swReceipts.setChecked(sp.getBoolean(KEY_RECEIPTS, false));
        swGhostMode.setChecked(sp.getBoolean(KEY_GHOST_MODE, false));
        swFreezeLastSeen.setChecked(sp.getBoolean(KEY_FREEZE_LAST_SEEN, false));
        swDeleteForMe.setChecked(sp.getBoolean(KEY_DELETE_FOR_ME, false));
        swHidePlayed.setChecked(sp.getBoolean(KEY_HIDE_PLAYED, false));
        swViewOnce.setChecked(sp.getBoolean(KEY_VIEWONCE, true));
        swDownloadViewOnce.setChecked(sp.getBoolean(KEY_DOWNLOAD_VIEWONCE, false));
        swSendBlueTick.setChecked(sp.getBoolean(KEY_SEND_BLUE_TICK, false));
        swBlueTickReply.setChecked(sp.getBoolean(KEY_BLUE_TICK_REPLY, false));
        swMetaAI.setChecked(sp.getBoolean(KEY_META_AI, false));
        swBubbleColors.setChecked(sp.getBoolean(KEY_BUBBLE_COLORS, false));
        swRemoveSeeMore.setChecked(sp.getBoolean(KEY_REMOVE_SEE_MORE, false));
        swCustomTimestamps.setChecked(sp.getBoolean(KEY_CUSTOM_TIMESTAMPS, false));
        swOnlineDots.setChecked(sp.getBoolean(KEY_ONLINE_DOTS, false));
        swCallBlock.setChecked(sp.getBoolean(KEY_CALL_BLOCK, false));
        swRemoveStamp.setChecked(sp.getBoolean(KEY_REMOVE_STAMP, false));
        swDisableProximity.setChecked(sp.getBoolean(KEY_DISABLE_PROXIMITY, false));
    }

    @Override
    public void onBackPressed() {
        // No cerrar la app, solo minimizar
        moveTaskToBack(true);
    }
}
