package com.waenchancerfree.settings;

import android.app.Activity;
import android.os.Bundle;
import android.widget.TextView;

/**
 * Actividad de ajustes simple del módulo.
 * Se abre desde el gestor de módulos LSPosed o como actividad principal.
 */
public class SettingsActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        TextView textView = new TextView(this);
        textView.setText("WaEnhancer Free - Ajustes\n\n"
                + "Este es un módulo LSPosed gratuito y ligero para WhatsApp.\n"
                + "Todas las funciones están desbloqueadas: anti-borrado, "
                + "vista única, control de recibos, ocultar Meta AI y personalización de UI.\n\n"
                + "Configura los ajustes desde el gestor de módulos LSPosed.\n\n"
                + "Sin funciones de pago. Todo gratis, para siempre.");
        textView.setTextSize(16);
        textView.setPadding(24, 24, 24, 24);

        setContentView(textView);
    }
}
