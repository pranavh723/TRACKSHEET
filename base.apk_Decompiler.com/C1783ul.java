package com.google.android.gms.internal.ads;

import L1.m;
import M1.G0;
import M1.r;
import P1.F;
import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorManager;

/* renamed from: com.google.android.gms.internal.ads.ul  reason: case insensitive filesystem */
public final class C1783ul extends C1484nt {

    /* renamed from: a  reason: collision with root package name */
    public final SensorManager f17062a;

    /* renamed from: b  reason: collision with root package name */
    public final Sensor f17063b;

    /* renamed from: c  reason: collision with root package name */
    public float f17064c = 0.0f;

    /* renamed from: d  reason: collision with root package name */
    public Float f17065d = Float.valueOf(0.0f);

    /* renamed from: e  reason: collision with root package name */
    public long f17066e;

    /* renamed from: f  reason: collision with root package name */
    public int f17067f;

    /* renamed from: g  reason: collision with root package name */
    public boolean f17068g;

    /* renamed from: h  reason: collision with root package name */
    public boolean f17069h;

    /* renamed from: i  reason: collision with root package name */
    public Cl f17070i;
    public boolean j;

    public C1783ul(Context context) {
        m.f2706B.j.getClass();
        this.f17066e = System.currentTimeMillis();
        this.f17067f = 0;
        this.f17068g = false;
        this.f17069h = false;
        this.f17070i = null;
        this.j = false;
        SensorManager sensorManager = (SensorManager) context.getSystemService("sensor");
        this.f17062a = sensorManager;
        if (sensorManager != null) {
            this.f17063b = sensorManager.getDefaultSensor(4);
        } else {
            this.f17063b = null;
        }
    }

    public final void a(SensorEvent sensorEvent) {
        D7 d7 = H7.P8;
        r rVar = r.f3035d;
        if (((Boolean) rVar.f3038c.a(d7)).booleanValue()) {
            m.f2706B.j.getClass();
            long currentTimeMillis = System.currentTimeMillis();
            long j5 = this.f17066e;
            D7 d72 = H7.R8;
            F7 f7 = rVar.f3038c;
            if (j5 + ((long) ((Integer) f7.a(d72)).intValue()) < currentTimeMillis) {
                this.f17067f = 0;
                this.f17066e = currentTimeMillis;
                this.f17068g = false;
                this.f17069h = false;
                this.f17064c = this.f17065d.floatValue();
            }
            float floatValue = this.f17065d.floatValue() + (sensorEvent.values[1] * 4.0f);
            this.f17065d = Float.valueOf(floatValue);
            float f6 = this.f17064c;
            D7 d73 = H7.Q8;
            if (floatValue > ((Float) f7.a(d73)).floatValue() + f6) {
                this.f17064c = this.f17065d.floatValue();
                this.f17069h = true;
            } else if (this.f17065d.floatValue() < this.f17064c - ((Float) f7.a(d73)).floatValue()) {
                this.f17064c = this.f17065d.floatValue();
                this.f17068g = true;
            }
            if (this.f17065d.isInfinite()) {
                this.f17065d = Float.valueOf(0.0f);
                this.f17064c = 0.0f;
            }
            if (this.f17068g && this.f17069h) {
                F.m("Flick detected.");
                this.f17066e = currentTimeMillis;
                int i6 = this.f17067f + 1;
                this.f17067f = i6;
                this.f17068g = false;
                this.f17069h = false;
                Cl cl = this.f17070i;
                if (cl != null && i6 == ((Integer) f7.a(H7.S8)).intValue()) {
                    cl.d(new G0(2), Bl.f9001t);
                }
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:17:0x0032, code lost:
        if (r3.f17062a == null) goto L_0x003a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0036, code lost:
        if (r3.f17063b != null) goto L_0x0039;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x0039, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x003a, code lost:
        Q1.j.i("Flick detection failed to initialize. Failed to obtain gyroscope.");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x003f, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void b() {
        /*
            r3 = this;
            monitor-enter(r3)
            com.google.android.gms.internal.ads.D7 r0 = com.google.android.gms.internal.ads.H7.P8     // Catch:{ all -> 0x0015 }
            M1.r r1 = M1.r.f3035d     // Catch:{ all -> 0x0015 }
            com.google.android.gms.internal.ads.F7 r1 = r1.f3038c     // Catch:{ all -> 0x0015 }
            java.lang.Object r0 = r1.a(r0)     // Catch:{ all -> 0x0015 }
            java.lang.Boolean r0 = (java.lang.Boolean) r0     // Catch:{ all -> 0x0015 }
            boolean r0 = r0.booleanValue()     // Catch:{ all -> 0x0015 }
            if (r0 != 0) goto L_0x0017
            monitor-exit(r3)     // Catch:{ all -> 0x0015 }
            return
        L_0x0015:
            r0 = move-exception
            goto L_0x0040
        L_0x0017:
            boolean r0 = r3.j     // Catch:{ all -> 0x0015 }
            if (r0 != 0) goto L_0x002f
            android.hardware.SensorManager r0 = r3.f17062a     // Catch:{ all -> 0x0015 }
            if (r0 == 0) goto L_0x002f
            android.hardware.Sensor r1 = r3.f17063b     // Catch:{ all -> 0x0015 }
            if (r1 == 0) goto L_0x002f
            r2 = 2
            r0.registerListener(r3, r1, r2)     // Catch:{ all -> 0x0015 }
            r0 = 1
            r3.j = r0     // Catch:{ all -> 0x0015 }
            java.lang.String r0 = "Listening for flick gestures."
            P1.F.m(r0)     // Catch:{ all -> 0x0015 }
        L_0x002f:
            monitor-exit(r3)     // Catch:{ all -> 0x0015 }
            android.hardware.SensorManager r0 = r3.f17062a
            if (r0 == 0) goto L_0x003a
            android.hardware.Sensor r0 = r3.f17063b
            if (r0 != 0) goto L_0x0039
            goto L_0x003a
        L_0x0039:
            return
        L_0x003a:
            java.lang.String r0 = "Flick detection failed to initialize. Failed to obtain gyroscope."
            Q1.j.i(r0)
            return
        L_0x0040:
            monitor-exit(r3)     // Catch:{ all -> 0x0015 }
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C1783ul.b():void");
    }
}
