package com.waenhancerfree.settings;

import android.app.Activity;
import android.content.pm.PackageManager;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.Toast;

import com.waenhancerfree.Prefs;

/**
 * Pantalla de ajustes de WaEnhancer Free.
 *
 * Cada funcion tiene su propio interruptor (igual que el WaEnhancer original).
 * El estado se guarda en SharedPreferences y el hook lo lee en el proceso de
 * WhatsApp a traves del ContentProvider del modulo.
 */
public class SettingsActivity extends Activity {

    private static final int COLOR_BG = 0xFF0B141A;
    private static final int COLOR_CARD = 0xFF111B21;
    private static final int COLOR_TEXT = 0xFFE9EDEF;
    private static final int COLOR_SUB = 0xFF8696A0;
    private static final int COLOR_ACCENT = 0xFF00A884;

    private LinearLayout container;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        ScrollView scroll = new ScrollView(this);
        scroll.setBackgroundColor(COLOR_BG);

        container = new LinearLayout(this);
        container.setOrientation(LinearLayout.VERTICAL);
        container.setPadding(dp(20), dp(24), dp(20), dp(32));
        scroll.addView(container);
        setContentView(scroll);

        buildHeader();
        buildSwitches();
        buildFooter();
    }

    // ------------------------------------------------------------------ UI

    private void buildHeader() {
        TextView title = new TextView(this);
        title.setText("WaEnhancer Free");
        title.setTextSize(26);
        title.setTextColor(COLOR_ACCENT);
        title.setPadding(0, 0, 0, dp(4));
        container.addView(title);

        TextView subtitle = new TextView(this);
        subtitle.setText("Modulo LSPosed para WhatsApp - todas las funciones gratis");
        subtitle.setTextSize(13);
        subtitle.setTextColor(COLOR_SUB);
        subtitle.setPadding(0, 0, 0, dp(16));
        container.addView(subtitle);

        String estado;
        int color;
        long lastLoad = Prefs.getLong(this, "last_hook_load", 0L);
        if (lastLoad > 0L) {
            estado = "Hook activo en WhatsApp. Ultima carga: " + formatTime(lastLoad);
            color = COLOR_ACCENT;
        } else {
            estado = "Aun no se ha cargado en WhatsApp.\n"
                    + "Activa el modulo en LSPosed/Vector, marca WhatsApp en el alcance "
                    + "y reinicia WhatsApp.";
            color = 0xFFF0B429;
        }
        TextView status = new TextView(this);
        status.setText(estado);
        status.setTextSize(13);
        status.setTextColor(color);
        status.setBackgroundColor(COLOR_CARD);
        status.setPadding(dp(12), dp(10), dp(12), dp(10));
        container.addView(status);

        addSpace(16);
    }

    private void buildSwitches() {
        section("Privacidad");
        addSwitch("pref_antidelete", "Anti-borrado de mensajes",
                "Guarda los mensajes aunque el remitente los borre.", true);
        addSwitch("pref_antidelete_status", "Anti-borrado de estados",
                "Conserva los estados antes de que expiren.", true);
        addSwitch("pref_receipts", "Ocultar ticks azules",
                "No envia confirmacion de lectura.", false);
        addSwitch("pref_ghost_mode", "Ghost Mode",
                "Oculta tu estado en linea mientras usas WhatsApp.", false);
        addSwitch("pref_freeze_last_seen", "Congelar ultimo visto",
                "Mantiene tu ultimo visto fijo.", false);
        addSwitch("pref_delete_for_me_preserve", "Conservar al borrar para mi",
                "Guarda una copia local antes de borrar un mensaje.", false);
        addSwitch("pref_hide_played", "Ocultar reproducido",
                "No muestra el recibo de notas de voz reproducidas.", false);

        section("Medios de vista unica");
        addSwitch("pref_viewonce", "Vista unica ilimitada",
                "Abre fotos y videos de vista unica sin limite.", true);
        addSwitch("pref_download_viewonce", "Descargar vista unica",
                "Permite guardar los medios de vista unica.", false);

        section("Ticks azules");
        addSwitch("pref_send_blue_tick", "Enviar tick azul",
                "Marca mensajes seleccionados como leidos.", false);
        addSwitch("pref_blue_tick_on_reply", "Tick azul al responder estado",
                "Marca el estado como visto al responderlo.", false);

        section("Meta AI");
        addSwitch("pref_metaai", "Ocultar Meta AI",
                "Quita botones e iconos de Meta AI de la interfaz.", false);

        section("Interfaz");
        addSwitch("pref_bubble_colors", "Colores de burbujas",
                "Colores personalizados para mensajes enviados y recibidos.", false);
        addSwitch("pref_remove_see_more", "Quitar \"Ver mas\"",
                "Muestra los mensajes largos completos.", false);
        addSwitch("pref_custom_timestamps", "Timestamps personalizados",
                "Cambia el formato de hora de los mensajes.", false);
        addSwitch("pref_online_dots", "Puntos de presencia",
                "Muestra puntos de estado en linea en la lista de chats.", false);
        addSwitch("pref_remove_stamp", "Quitar fecha al copiar",
                "Copia el mensaje sin fecha ni remitente.", false);

        section("Llamadas y sistema");
        addSwitch("pref_call_block", "Bloqueo de llamadas",
                "Bloquea llamadas entrantes de contactos concretos.", false);
        addSwitch("pref_disable_proximity", "Desactivar proximidad",
                "La pantalla no se apaga al escuchar notas de voz.", false);
    }

    private void buildFooter() {
        addSpace(8);

        TextView hint = new TextView(this);
        hint.setText("Los cambios se aplican al reiniciar WhatsApp.\n"
                + "1. LSPosed Manager > Modulos > activa WaEnhancer Free\n"
                + "2. Alcance: marca WhatsApp y/o WhatsApp Business\n"
                + "3. Fuerza la detencion de WhatsApp y vuelve a abrirlo");
        hint.setTextSize(12);
        hint.setTextColor(COLOR_SUB);
        hint.setPadding(0, dp(8), 0, dp(16));
        container.addView(hint);

        TextView version = new TextView(this);
        version.setText("v2.1.0 - gratis, sin funciones de pago");
        version.setTextSize(11);
        version.setTextColor(COLOR_SUB);
        container.addView(version);
    }

    private void section(String name) {
        TextView header = new TextView(this);
        header.setText(name.toUpperCase());
        header.setTextSize(12);
        header.setTextColor(COLOR_ACCENT);
        header.setPadding(0, dp(18), 0, dp(6));
        container.addView(header);
    }

    private void addSwitch(final String key, String title, String summary, boolean defValue) {
        LinearLayout row = new LinearLayout(this);
        row.setOrientation(LinearLayout.HORIZONTAL);
        row.setBackgroundColor(COLOR_CARD);
        row.setPadding(dp(12), dp(10), dp(12), dp(10));

        LinearLayout texts = new LinearLayout(this);
        texts.setOrientation(LinearLayout.VERTICAL);
        texts.setLayoutParams(new LinearLayout.LayoutParams(0,
                LinearLayout.LayoutParams.WRAP_CONTENT, 1f));

        TextView titleView = new TextView(this);
        titleView.setText(title);
        titleView.setTextSize(15);
        titleView.setTextColor(COLOR_TEXT);
        texts.addView(titleView);

        TextView summaryView = new TextView(this);
        summaryView.setText(summary);
        summaryView.setTextSize(12);
        summaryView.setTextColor(COLOR_SUB);
        summaryView.setPadding(0, dp(2), 0, 0);
        texts.addView(summaryView);

        Switch toggle = new Switch(this);
        boolean current = Prefs.getBoolean(this, key, defValue);
        toggle.setChecked(current);
        // Materializa el valor en disco al abrir la app, para que el hook
        // siempre encuentre el archivo de preferencias (XSharedPreferences).
        Prefs.putBoolean(this, key, current);
        toggle.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                Prefs.putBoolean(SettingsActivity.this, key, isChecked);
            }
        });

        row.addView(texts);
        row.addView(toggle);

        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT);
        params.setMargins(0, 0, 0, dp(2));
        container.addView(row, params);
    }

    private void addSpace(int dp) {
        View space = new View(this);
        space.setLayoutParams(new LinearLayout.LayoutParams(1, dp(dp)));
        container.addView(space);
    }

    private int dp(int value) {
        return Math.round(getResources().getDisplayMetrics().density * value);
    }

    private boolean isLsposedInstalled() {
        PackageManager pm = getPackageManager();
        String[] candidates = {"org.lsposed.manager", "io.github.lsposed.manager"};
        for (String pkg : candidates) {
            try {
                pm.getPackageInfo(pkg, 0);
                return true;
            } catch (Throwable ignored) {
                // siguiente
            }
        }
        return false;
    }

    private String formatTime(long millis) {
        try {
            return android.text.format.DateFormat.getTimeFormat(this)
                    .format(new java.util.Date(millis));
        } catch (Throwable ignored) {
            return "hace un momento";
        }
    }

    @Override
    public void onBackPressed() {
        super.onBackPressed();
    }
}
