package com.waenchancerfree.settings;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;

/**
 * View personalizada que se repinta constantemente para mantener
 * el hilo de UI activo y evitar que el sistema cierre el proceso.
 */
public class KeepAliveView extends View {

    private boolean running = true;

    public KeepAliveView(Context context) {
        super(context);
        // Iniciar bucle de repintado
        postInvalidateDelayed(50);
    }

    @Override
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (running) {
            // Repintar cada 50ms para mantener el hilo de UI activo
            postInvalidateDelayed(50);
        }
    }

    public void stop() {
        running = false;
    }
}
