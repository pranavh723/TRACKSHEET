package com.google.android.gms.internal.ads;

import android.content.Context;
import android.hardware.SensorEvent;
import android.hardware.SensorManager;
import android.view.Display;
import android.view.WindowManager;

/* renamed from: com.google.android.gms.internal.ads.Td  reason: case insensitive filesystem */
public final class C0829Td extends C1484nt {

    /* renamed from: a  reason: collision with root package name */
    public final SensorManager f11971a;

    /* renamed from: b  reason: collision with root package name */
    public final Object f11972b = new Object();

    /* renamed from: c  reason: collision with root package name */
    public final Display f11973c;

    /* renamed from: d  reason: collision with root package name */
    public final float[] f11974d = new float[9];

    /* renamed from: e  reason: collision with root package name */
    public final float[] f11975e = new float[9];

    /* renamed from: f  reason: collision with root package name */
    public float[] f11976f;

    /* renamed from: g  reason: collision with root package name */
    public C1440mt f11977g;

    /* renamed from: h  reason: collision with root package name */
    public C0836Ud f11978h;

    public C0829Td(Context context) {
        this.f11971a = (SensorManager) context.getSystemService("sensor");
        this.f11973c = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
    }

    public final void a(SensorEvent sensorEvent) {
        float[] fArr = sensorEvent.values;
        if (fArr[0] != 0.0f || fArr[1] != 0.0f || fArr[2] != 0.0f) {
            synchronized (this.f11972b) {
                try {
                    if (this.f11976f == null) {
                        this.f11976f = new float[9];
                    }
                } catch (Throwable th) {
                    while (true) {
                        throw th;
                    }
                }
            }
            SensorManager.getRotationMatrixFromVector(this.f11974d, fArr);
            int rotation = this.f11973c.getRotation();
            if (rotation == 1) {
                SensorManager.remapCoordinateSystem(this.f11974d, 2, 129, this.f11975e);
            } else if (rotation == 2) {
                SensorManager.remapCoordinateSystem(this.f11974d, 129, 130, this.f11975e);
            } else if (rotation != 3) {
                System.arraycopy(this.f11974d, 0, this.f11975e, 0, 9);
            } else {
                SensorManager.remapCoordinateSystem(this.f11974d, 130, 1, this.f11975e);
            }
            float[] fArr2 = this.f11975e;
            float f6 = fArr2[1];
            fArr2[1] = fArr2[3];
            fArr2[3] = f6;
            float f7 = fArr2[2];
            fArr2[2] = fArr2[6];
            fArr2[6] = f7;
            float f8 = fArr2[5];
            fArr2[5] = fArr2[7];
            fArr2[7] = f8;
            synchronized (this.f11972b) {
                System.arraycopy(this.f11975e, 0, this.f11976f, 0, 9);
            }
            C0836Ud ud = this.f11978h;
            if (ud != null) {
                synchronized (ud.f12194L) {
                    ud.f12194L.notifyAll();
                }
            }
        }
    }

    public final void b() {
        if (this.f11977g != null) {
            this.f11971a.unregisterListener(this);
            this.f11977g.post(new C1097f(3));
            this.f11977g = null;
        }
    }

    public final boolean c(float[] fArr) {
        synchronized (this.f11972b) {
            try {
                float[] fArr2 = this.f11976f;
                if (fArr2 == null) {
                    return false;
                }
                System.arraycopy(fArr2, 0, fArr, 0, 9);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
