package com.google.android.gms.internal.measurement;

import i2.y;
import java.util.Objects;

/* renamed from: com.google.android.gms.internal.measurement.d0  reason: case insensitive filesystem */
public final class C2034d0 extends C2069k0 {

    /* renamed from: v  reason: collision with root package name */
    public final /* synthetic */ long f18342v;

    /* renamed from: w  reason: collision with root package name */
    public final /* synthetic */ C2089o0 f18343w;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C2034d0(C2089o0 o0Var, long j) {
        super(o0Var, true);
        this.f18342v = j;
        Objects.requireNonNull(o0Var);
        this.f18343w = o0Var;
    }

    public final void a() {
        J j = this.f18343w.f18508g;
        y.h(j);
        j.setSessionTimeoutDuration(this.f18342v);
    }
}
