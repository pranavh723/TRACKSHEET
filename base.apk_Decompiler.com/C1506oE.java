package com.google.android.gms.internal.ads;

import android.os.Looper;

/* renamed from: com.google.android.gms.internal.ads.oE  reason: case insensitive filesystem */
public final class C1506oE {

    /* renamed from: a  reason: collision with root package name */
    public final C1902xF f15524a;

    /* renamed from: b  reason: collision with root package name */
    public final C1418mE f15525b;

    /* renamed from: c  reason: collision with root package name */
    public int f15526c;

    /* renamed from: d  reason: collision with root package name */
    public Object f15527d;

    /* renamed from: e  reason: collision with root package name */
    public final Looper f15528e;

    /* renamed from: f  reason: collision with root package name */
    public boolean f15529f;

    public C1506oE(C1418mE mEVar, C1902xF xFVar, Looper looper) {
        this.f15525b = mEVar;
        this.f15524a = xFVar;
        this.f15528e = looper;
    }

    public final void a() {
        C7.k0(!this.f15529f);
        this.f15529f = true;
        UD ud = (UD) this.f15525b;
        synchronized (ud) {
            if (!ud.f12131R) {
                if (ud.f12116A.getThread().isAlive()) {
                    ud.f12158y.a(14, this).a();
                    return;
                }
            }
            Ih.M("ExoPlayerImplInternal", "Ignoring messages sent after release.");
            b(false);
        }
    }

    public final synchronized void b(boolean z3) {
        notifyAll();
    }
}
