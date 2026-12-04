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
 */
public class SettingsActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(32, 32, 32, 32);

        TextView title = new TextView(this);
        title.setText("WaEnhancer Free");
        title.setTextSize(24);
        title.setTextColor(0xFF00A884);
        layout.addView(title);

        TextView subtitle = new TextView(this);
        subtitle.setText("Modulo LSPosed gratuito y ligero para WhatsApp\nTodas las funciones desbloqueadas - Sin funciones de pago");
        subtitle.setTextSize(14);
        subtitle.setTextColor(0xFF666666);
        layout.addView(subtitle);

        // Separador
        View divider = new View(this);
        divider.setLayoutParams(new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, 2));
        divider.setBackgroundColor(0xFFCCCCCC);
        layout.addView(divider);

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
            item.setText("✓ " + f);
            item.setTextSize(16);
            item.setTextColor(0xFF333333);
            item.setPadding(0, 8, 0, 8);
            layout.addView(item);
        }

        // Separador
        View divider2 = new View(this);
        divider2.setLayoutParams(new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, 2));
        divider2.setBackgroundColor(0xFFCCCCCC);
        layout.addView(divider2);

        // Boton de instrucciones
        Button btnInfo = new Button(this);
        btnInfo.setText("Como activar en LSPosed");
        btnInfo.setOnClickListener(v -> {
            Toast.makeText(this,
                "1. Abre LSPosed Manager\n" +
                "2. Activa 'WaEnhancer Free'\n" +
                "3. En alcance, marca WhatsApp y WhatsApp Business\n" +
                "4. Reinicia los procesos",
                Toast.LENGTH_LONG).show();
        });
        btnInfo.setPadding(16, 12, 16, 12);
        layout.addView(btnInfo);

        // Boton de creditos
        Button btnCreditos = new Button(this);
        btnCreditos.setText("Informacion");
        btnCreditos.setOnClickListener(v -> {
            Toast.makeText(this,
                "WaEnhancer Free v2.0.4\n" +
                "Modulo LSPosed gratuito y ligero\n" +
                "Sin funciones de pago\n" +
                "Codigo fuente: github.com/jullzzi/waenhancer-free",
                Toast.LENGTH_LONG).show();
        });
        btnCreditos.setPadding(16, 12, 16, 12);
        layout.addView(btnCreditos);

        setContentView(layout);
    }
}
