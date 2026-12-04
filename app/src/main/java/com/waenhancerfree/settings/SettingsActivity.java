package com.waenchancerfree.settings;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

/**
 * Actividad de configuracion de WaEnhancer Free.
 * Se abre desde el launcher del dispositivo.
 * Sin dependencia de recursos XML para evitar crasheos.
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
        title.setPadding(0, 0, 0, 24);
        layout.addView(title);

        TextView subtitle = new TextView(this);
        subtitle.setText("Modulo LSPosed gratuito para WhatsApp");
        subtitle.setTextSize(14);
        subtitle.setTextColor(0xFF666666);
        subtitle.setPadding(0, 0, 0, 16);
        layout.addView(subtitle);

        // Separador visual (espacio)
        TextView spacer = new TextView(this);
        spacer.setHeight(8);
        layout.addView(spacer);

        // Lista de funciones
        String[] funciones = {
            "Anti-borrado de mensajes y estados",
            "Control de recibos (ticks azules)",
            "Ghost Mode - ocultar en linea",
            "Congelar ultimo visto",
            "Vista unica ilimitada / descargar",
            "Colores de burbujas personalizados",
            "Quitar 'Ver mas' en mensajes largos",
            "Ocultar Meta AI",
            "Bloqueo de llamadas por contacto",
            "Desactivar sensor de proximidad",
            "Timestamps personalizados",
            "Puntos de presencia en linea"
        };

        for (String f : funciones) {
            TextView item = new TextView(this);
            item.setText("" + f);
            item.setTextSize(15);
            item.setTextColor(0xFF333333);
            item.setPadding(0, 6, 0, 6);
            layout.addView(item);
        }

        // Espacio
        TextView spacer2 = new TextView(this);
        spacer2.setHeight(16);
        layout.addView(spacer2);

        // Boton de instrucciones
        Button btnInfo = new Button(this);
        btnInfo.setText("Como activar en LSPosed");
        btnInfo.setTextColor(0xFF00A884);
        btnInfo.setPadding(16, 12, 16, 12);
        btnInfo.setBackgroundColor(0xFFE0F7E8);
        btnInfo.setOnClickListener(v -> {
            Toast.makeText(this,
                "1. Abre LSPosed Manager\n" +
                "2. Ve a Modulos y activa 'WaEnhancer Free'\n" +
                "3. En alcance, marca WhatsApp y WhatsApp Business\n" +
                "4. Reinicia los procesos y abre WhatsApp",
                Toast.LENGTH_LONG).show();
        });
        layout.addView(btnInfo);

        // Boton de creditos
        Button btnCreditos = new Button(this);
        btnCreditos.setText("Informacion");
        btnCreditos.setPadding(16, 12, 16, 12);
        btnCreditos.setOnClickListener(v -> {
            Toast.makeText(this,
                "WaEnhancer Free v2.0.4\n" +
                "Modulo LSPosed gratuito y ligero\n" +
                "Sin funciones de pago\n" +
                "github.com/jullzzi/waenhancer-free",
                Toast.LENGTH_LONG).show();
        });
        layout.addView(btnCreditos);

        setContentView(layout);
    }
}
