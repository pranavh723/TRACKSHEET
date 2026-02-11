package com.google.android.gms.internal.ads;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;

/* renamed from: com.google.android.gms.internal.ads.nt  reason: case insensitive filesystem */
public abstract class C1484nt implements SensorEventListener {
    public abstract void a(SensorEvent sensorEvent);

    public final void onAccuracyChanged(Sensor sensor, int i6) {
    }

    public final void onSensorChanged(SensorEvent sensorEvent) {
        a(sensorEvent);
    }
}
