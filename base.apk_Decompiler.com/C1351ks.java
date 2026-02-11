package com.google.android.gms.internal.ads;

import android.content.Context;
import android.database.ContentObserver;
import android.media.AudioManager;
import android.os.Handler;
import java.util.Collections;

/* renamed from: com.google.android.gms.internal.ads.ks  reason: case insensitive filesystem */
public final class C1351ks extends ContentObserver {

    /* renamed from: a  reason: collision with root package name */
    public final Context f14897a;

    /* renamed from: b  reason: collision with root package name */
    public final AudioManager f14898b;

    /* renamed from: c  reason: collision with root package name */
    public float f14899c;

    /* renamed from: d  reason: collision with root package name */
    public final C1746ts f14900d;

    public C1351ks(Handler handler, Context context, C1746ts tsVar) {
        super(handler);
        this.f14897a = context;
        this.f14898b = (AudioManager) context.getSystemService("audio");
        this.f14900d = tsVar;
    }

    public final float a() {
        AudioManager audioManager = this.f14898b;
        int streamVolume = audioManager.getStreamVolume(3);
        int streamMaxVolume = audioManager.getStreamMaxVolume(3);
        float f6 = 0.0f;
        if (streamMaxVolume > 0) {
            if (streamVolume <= 0) {
                return 0.0f;
            }
            f6 = ((float) streamVolume) / ((float) streamMaxVolume);
            if (f6 > 1.0f) {
                return 1.0f;
            }
        }
        return f6;
    }

    public final void b() {
        float f6 = this.f14899c;
        C1746ts tsVar = this.f14900d;
        tsVar.f16810a = f6;
        if (tsVar.f16812c == null) {
            tsVar.f16812c = C1483ns.f15461c;
        }
        for (C1133fs fsVar : Collections.unmodifiableCollection(tsVar.f16812c.f15463b)) {
            C1834vs vsVar = fsVar.f14211d;
            I7.z(vsVar.a(), "setDeviceVolume", Float.valueOf(f6), vsVar.f17305a);
        }
    }

    public final void onChange(boolean z3) {
        super.onChange(z3);
        float a6 = a();
        if (a6 != this.f14899c) {
            this.f14899c = a6;
            b();
        }
    }
}
