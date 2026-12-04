package com.waenchancerfree.settings;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.waenchancerfree.service.WaEnhancerForegroundService;

/**
 * Actividad de configuracion de WaEnhancer Free.
 * Pantalla simple y estable que se mantiene abierta.
 */
public class SettingsActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Mantener pantalla encendida
        getWindow().addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON);

        // Iniciar servicio en primer plano para mantener el modulo activo en segundo plano
        Intent serviceIntent = new Intent(this, WaEnhancerForegroundService.class);
        if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O) {
            startForegroundService(serviceIntent);
        } else {
            startService(serviceIntent);
        }

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(32, 32, 32, 32);
        layout.setBackgroundColor(0xFFFFFFFF);

        // Título grande
        TextView title = new TextView(this);
        title.setText("WaEnhancer Free");
        title.setTextSize(30);
        title.setTextColor(0xFF00A884);
        title.setPadding(0, 0, 0, 12);
        layout.addView(title);

        // Subtítulo
        TextView subtitle = new TextView(this);
        subtitle.setText("Modulo LSPosed gratuito para WhatsApp");
        subtitle.setTextSize(16);
        subtitle.setTextColor(0xFF666666);
        subtitle.setPadding(0, 0, 0, 24);
        layout.addView(subtitle);

        // Estado
        TextView status = new TextView(this);
        status.setText("ESTADO: ACTIVO");
        status.setTextSize(18);
        status.setTextColor(0xFF00AA00);
        status.setPadding(0, 0, 0, 24);
        layout.addView(status);

        // Separador
        TextView spacer = new TextView(this);
        spacer.setHeight(16);
        layout.addView(spacer);

        // Informacion
        TextView info = new TextView(this);
        info.setText("Todas las funciones estan activas por defecto.\nSin funciones de pago, sin limites.\n\nConfigura el alcance en LSPosed Manager:");
        info.setTextSize(15);
        info.setTextColor(0xFF333333);
        info.setPadding(0, 0, 0, 24);
        layout.addView(info);

        // Lista de funciones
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
            item.setTextSize(16);
            item.setTextColor(0xFF333333);
            item.setPadding(0, 8, 0, 8);
            layout.addView(item);
        }

        TextView spacer2 = new TextView(this);
        spacer2.setHeight(32);
        layout.addView(spacer2);

        // Boton LSPosed
        Button btnLSPosed = new Button(this);
        btnLSPosed.setText("Como activar en LSPosed");
        btnLSPosed.setTextColor(0xFF00A884);
        btnLSPosed.setBackgroundColor(0xFFE0F7E8);
        btnLSPosed.setPadding(20, 16, 20, 16);
        btnLSPosed.setOnClickListener(v -> {
            Toast.makeText(this,
                "1. Abre LSPosed Manager\n" +
                "2. Ve a Modulos y activa 'WaEnhancer Free'\n" +
                "3. En alcance, marca WhatsApp y WhatsApp Business\n" +
                "4. Reinicia los procesos y abre WhatsApp",
                Toast.LENGTH_LONG).show();
        });
        layout.addView(btnLSPosed);

        // Boton informacion
        Button btnInfo = new Button(this);
        btnInfo.setText("Informacion");
        btnInfo.setPadding(20, 16, 20, 16);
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

        Toast.makeText(this, "WaEnhancer Free abierto", Toast.LENGTH_LONG).show();
    }

    @Override
    public void onBackPressed() {
        moveTaskToBack(true);
    }
}
