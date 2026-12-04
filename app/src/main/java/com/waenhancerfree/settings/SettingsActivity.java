package com.waenchancerfree.settings;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.os.Bundle;
import android.view.View;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;

import com.waenchancerfree.service.WaEnhancerForegroundService;

/**
 * Actividad de configuracion de WaEnhancer Free.
 * Usa una View personalizada que se repinta constantemente para mantener
 * el hilo de UI activo y que la actividad no se cierre.
 */
public class SettingsActivity extends Activity {

    private boolean running = true;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Mantener pantalla encendida
        getWindow().addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON);

        // Iniciar servicio en primer plano para mantener el proceso vivo
        Intent serviceIntent = new Intent(this, WaEnhancerForegroundService.class);
        if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O) {
            startForegroundService(serviceIntent);
        } else {
            startService(serviceIntent);
        }

        ScrollView scroll = new ScrollView(this);
        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(24, 24, 24, 24);
        layout.setBackgroundColor(Color.WHITE);

        // Título
        TextView title = new TextView(this);
        title.setText("WaEnhancer Free");
        title.setTextSize(24);
        title.setTextColor(Color.parseColor("#00A884"));
        title.setPadding(0, 0, 0, 8);
        layout.addView(title);

        TextView subtitle = new TextView(this);
        subtitle.setText("Modulo LSPosed gratuito para WhatsApp");
        subtitle.setTextSize(14);
        subtitle.setTextColor(Color.parseColor("#666666"));
        subtitle.setPadding(0, 0, 0, 16);
        layout.addView(subtitle);

        // Separador
        TextView spacer = new TextView(this);
        spacer.setHeight(16);
        layout.addView(spacer);

        // Estado
        TextView status = new TextView(this);
        status.setText("ESTADO: MODULO ACTIVO");
        status.setTextSize(15);
        status.setTextColor(Color.parseColor("#00AA00"));
        status.setPadding(0, 0, 0, 16);
        layout.addView(status);

        // Texto informativo
        TextView info = new TextView(this);
        info.setText("Todas las funciones estan activas por defecto.\nSin funciones de pago, sin límites.\n\nConfigura el alcance en LSPosed Manager:");
        info.setTextSize(13);
        info.setTextColor(Color.parseColor("#333333"));
        info.setPadding(0, 0, 0, 16);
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
            item.setTextSize(15);
            item.setTextColor(Color.parseColor("#333333"));
            item.setPadding(0, 6, 0, 6);
            layout.addView(item);
        }

        TextView spacer2 = new TextView(this);
        spacer2.setHeight(24);
        layout.addView(spacer2);

        Button btnLSPosed = new Button(this);
        btnLSPosed.setText("Como activar en LSPosed");
        btnLSPosed.setTextColor(Color.parseColor("#00A884"));
        btnLSPosed.setBackgroundColor(Color.parseColor("#E0F7E8"));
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

        scroll.addView(layout);
        setContentView(scroll);

        // Hilo que mantiene la actividad viva
        new Thread(() -> {
            while (running) {
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    break;
                }
            }
        }).start();

        Toast.makeText(this, "WaEnhancer Free - Abierto correctamente", Toast.LENGTH_LONG).show();
    }

    @Override
    protected void onDestroy() {
        running = false;
        super.onDestroy();
    }

    @Override
    public void onBackPressed() {
        moveTaskToBack(true);
    }
}
