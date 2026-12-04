package com.waenchancerfree.settings;

import android.app.Activity;
import android.os.Bundle;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

/**
 * Actividad de configuracion de WaEnhancer Free.
 * Version simple y estable que se abre desde el launcher.
 */
public class SettingsActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(32, 32, 32, 32);
        layout.setBackgroundColor(0xFFFFFFFF);

        TextView title = new TextView(this);
        title.setText("WaEnhancer Free");
        title.setTextSize(26);
        title.setTextColor(0xFF00A884);
        title.setPadding(0, 0, 0, 16);
        layout.addView(title);

        TextView subtitle = new TextView(this);
        subtitle.setText("Modulo LSPosed gratuito para WhatsApp");
        subtitle.setTextSize(14);
        subtitle.setTextColor(0xFF666666);
        subtitle.setPadding(0, 0, 0, 24);
        layout.addView(subtitle);

        TextView info = new TextView(this);
        info.setText("Todas las funciones estan activas por defecto.\nSin funciones de pago.\n\nConfigura el alcance en LSPosed Manager:");
        info.setTextSize(15);
        info.setTextColor(0xFF333333);
        info.setPadding(0, 0, 0, 24);
        layout.addView(info);

        String[] funciones = {
            "Anti-borrado de mensajes y estados",
            "Control de recibos (ticks azules)",
            "Ghost Mode - ocultar en linea",
            "Congelar ultimo visto",
            "Vista unica ilimitada / descargar",
            "Colores de burbujas personalizados",
            "Quitar 'Ver mas'",
            "Ocultar Meta AI",
            "Bloqueo de llamadas por contacto",
            "Desactivar sensor de proximidad"
        };

        for (String f : funciones) {
            TextView item = new TextView(this);
            item.setText("" + f);
            item.setTextSize(15);
            item.setTextColor(0xFF333333);
            item.setPadding(0, 6, 0, 6);
            layout.addView(item);
        }

        TextView spacer = new TextView(this);
        spacer.setHeight(24);
        layout.addView(spacer);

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

        setContentView(layout);

        // Mostrar toast de bienvenida
        Toast.makeText(this, "WaEnhancer Free - Abierto correctamente", Toast.LENGTH_LONG).show();
    }

    @Override
    public void onBackPressed() {
        moveTaskToBack(true);
    }
}
