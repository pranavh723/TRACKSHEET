package com.google.android.gms.internal.ads;

import M1.r;
import P1.K;
import android.graphics.SurfaceTexture;
import java.util.concurrent.TimeUnit;

/* renamed from: com.google.android.gms.internal.ads.Sd  reason: case insensitive filesystem */
public final class C0822Sd {

    /* renamed from: a  reason: collision with root package name */
    public final long f11834a = TimeUnit.MILLISECONDS.toNanos(((Long) r.f3035d.f3038c.a(H7.f9880J)).longValue());

    /* renamed from: b  reason: collision with root package name */
    public long f11835b;

    /* renamed from: c  reason: collision with root package name */
    public boolean f11836c = true;

    public final void a(SurfaceTexture surfaceTexture, C0808Qd qd) {
        if (qd != null) {
            long timestamp = surfaceTexture.getTimestamp();
            if (!this.f11836c) {
                if (Math.abs(timestamp - this.f11835b) < this.f11834a) {
                    return;
                }
            }
            this.f11836c = false;
            this.f11835b = timestamp;
            K.f4520l.post(new C0794Od(qd, 3));
        }
    }
}
