package com.google.android.gms.internal.measurement;

import android.os.SystemClock;
import java.util.Objects;

/* renamed from: com.google.android.gms.internal.measurement.k0  reason: case insensitive filesystem */
public abstract class C2069k0 implements Runnable {

    /* renamed from: r  reason: collision with root package name */
    public final long f18467r = System.currentTimeMillis();

    /* renamed from: s  reason: collision with root package name */
    public final long f18468s = SystemClock.elapsedRealtime();

    /* renamed from: t  reason: collision with root package name */
    public final boolean f18469t;

    /* renamed from: u  reason: collision with root package name */
    public final /* synthetic */ C2089o0 f18470u;

    public C2069k0(C2089o0 o0Var, boolean z3) {
        Objects.requireNonNull(o0Var);
        this.f18470u = o0Var;
        this.f18469t = z3;
    }

    public abstract void a();

    public void b() {
    }

    public final void run() {
        C2089o0 o0Var = this.f18470u;
        if (o0Var.f18506e) {
            b();
            return;
        }
        try {
            a();
        } catch (Exception e4) {
            o0Var.d(e4, false, this.f18469t);
            b();
        }
    }
}
