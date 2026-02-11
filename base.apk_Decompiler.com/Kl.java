package com.google.android.gms.internal.ads;

import L1.m;
import M1.G0;
import M1.r;
import P1.F;
import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorManager;

public final class Kl extends C1484nt {

    /* renamed from: a  reason: collision with root package name */
    public final Context f10563a;

    /* renamed from: b  reason: collision with root package name */
    public SensorManager f10564b;

    /* renamed from: c  reason: collision with root package name */
    public Sensor f10565c;

    /* renamed from: d  reason: collision with root package name */
    public long f10566d;

    /* renamed from: e  reason: collision with root package name */
    public int f10567e;

    /* renamed from: f  reason: collision with root package name */
    public Cl f10568f;

    /* renamed from: g  reason: collision with root package name */
    public boolean f10569g;

    public Kl(Context context) {
        this.f10563a = context;
    }

    public final void a(SensorEvent sensorEvent) {
        D7 d7 = H7.K8;
        r rVar = r.f3035d;
        if (((Boolean) rVar.f3038c.a(d7)).booleanValue()) {
            float[] fArr = sensorEvent.values;
            float f6 = fArr[0];
            float f7 = f6 / 9.80665f;
            float f8 = fArr[1] / 9.80665f;
            float f9 = fArr[2] / 9.80665f;
            float f10 = f8 * f8;
            float f11 = f9 * f9;
            D7 d72 = H7.L8;
            F7 f72 = rVar.f3038c;
            if (((float) Math.sqrt((double) (f11 + f10 + (f7 * f7)))) >= ((Float) f72.a(d72)).floatValue()) {
                m.f2706B.j.getClass();
                long currentTimeMillis = System.currentTimeMillis();
                if (this.f10566d + ((long) ((Integer) f72.a(H7.M8)).intValue()) <= currentTimeMillis) {
                    if (this.f10566d + ((long) ((Integer) f72.a(H7.N8)).intValue()) < currentTimeMillis) {
                        this.f10567e = 0;
                    }
                    F.m("Shake detected.");
                    this.f10566d = currentTimeMillis;
                    int i6 = this.f10567e + 1;
                    this.f10567e = i6;
                    Cl cl = this.f10568f;
                    if (cl != null && i6 == ((Integer) f72.a(H7.O8)).intValue()) {
                        cl.d(new G0(1), Bl.f9001t);
                    }
                }
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:24:0x006c, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void b() {
        /*
            r5 = this;
            monitor-enter(r5)
            com.google.android.gms.internal.ads.D7 r0 = com.google.android.gms.internal.ads.H7.K8     // Catch:{ all -> 0x0015 }
            M1.r r1 = M1.r.f3035d     // Catch:{ all -> 0x0015 }
            com.google.android.gms.internal.ads.F7 r2 = r1.f3038c     // Catch:{ all -> 0x0015 }
            java.lang.Object r0 = r2.a(r0)     // Catch:{ all -> 0x0015 }
            java.lang.Boolean r0 = (java.lang.Boolean) r0     // Catch:{ all -> 0x0015 }
            boolean r0 = r0.booleanValue()     // Catch:{ all -> 0x0015 }
            if (r0 != 0) goto L_0x0017
            monitor-exit(r5)     // Catch:{ all -> 0x0015 }
            return
        L_0x0015:
            r0 = move-exception
            goto L_0x006d
        L_0x0017:
            android.hardware.SensorManager r0 = r5.f10564b     // Catch:{ all -> 0x0015 }
            r2 = 1
            if (r0 != 0) goto L_0x0037
            android.content.Context r0 = r5.f10563a     // Catch:{ all -> 0x0015 }
            java.lang.String r3 = "sensor"
            java.lang.Object r0 = r0.getSystemService(r3)     // Catch:{ all -> 0x0015 }
            android.hardware.SensorManager r0 = (android.hardware.SensorManager) r0     // Catch:{ all -> 0x0015 }
            r5.f10564b = r0     // Catch:{ all -> 0x0015 }
            if (r0 != 0) goto L_0x0031
            java.lang.String r0 = "Shake detection failed to initialize. Failed to obtain accelerometer."
            Q1.j.i(r0)     // Catch:{ all -> 0x0015 }
            monitor-exit(r5)     // Catch:{ all -> 0x0015 }
            return
        L_0x0031:
            android.hardware.Sensor r0 = r0.getDefaultSensor(r2)     // Catch:{ all -> 0x0015 }
            r5.f10565c = r0     // Catch:{ all -> 0x0015 }
        L_0x0037:
            boolean r0 = r5.f10569g     // Catch:{ all -> 0x0015 }
            if (r0 != 0) goto L_0x006b
            android.hardware.SensorManager r0 = r5.f10564b     // Catch:{ all -> 0x0015 }
            if (r0 == 0) goto L_0x006b
            android.hardware.Sensor r3 = r5.f10565c     // Catch:{ all -> 0x0015 }
            if (r3 == 0) goto L_0x006b
            r4 = 2
            r0.registerListener(r5, r3, r4)     // Catch:{ all -> 0x0015 }
            L1.m r0 = L1.m.f2706B     // Catch:{ all -> 0x0015 }
            m2.a r0 = r0.j     // Catch:{ all -> 0x0015 }
            r0.getClass()     // Catch:{ all -> 0x0015 }
            long r3 = java.lang.System.currentTimeMillis()     // Catch:{ all -> 0x0015 }
            com.google.android.gms.internal.ads.D7 r0 = com.google.android.gms.internal.ads.H7.M8     // Catch:{ all -> 0x0015 }
            com.google.android.gms.internal.ads.F7 r1 = r1.f3038c     // Catch:{ all -> 0x0015 }
            java.lang.Object r0 = r1.a(r0)     // Catch:{ all -> 0x0015 }
            java.lang.Integer r0 = (java.lang.Integer) r0     // Catch:{ all -> 0x0015 }
            int r0 = r0.intValue()     // Catch:{ all -> 0x0015 }
            long r0 = (long) r0     // Catch:{ all -> 0x0015 }
            long r3 = r3 - r0
            r5.f10566d = r3     // Catch:{ all -> 0x0015 }
            r5.f10569g = r2     // Catch:{ all -> 0x0015 }
            java.lang.String r0 = "Listening for shake gestures."
            P1.F.m(r0)     // Catch:{ all -> 0x0015 }
        L_0x006b:
            monitor-exit(r5)     // Catch:{ all -> 0x0015 }
            return
        L_0x006d:
            monitor-exit(r5)     // Catch:{ all -> 0x0015 }
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.Kl.b():void");
    }
}
