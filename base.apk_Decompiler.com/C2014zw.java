package com.google.android.gms.internal.ads;

import A.d;

/* renamed from: com.google.android.gms.internal.ads.zw  reason: case insensitive filesystem */
public final class C2014zw extends Pv implements Runnable {

    /* renamed from: y  reason: collision with root package name */
    public final Runnable f18092y;

    public C2014zw(Runnable runnable) {
        runnable.getClass();
        this.f18092y = runnable;
    }

    public final String d() {
        return d.k("task=[", this.f18092y.toString(), "]");
    }

    public final void run() {
        try {
            this.f18092y.run();
        } catch (Throwable th) {
            g(th);
            throw th;
        }
    }
}
