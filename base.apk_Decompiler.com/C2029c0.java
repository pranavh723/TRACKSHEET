package com.google.android.gms.internal.measurement;

import i2.y;
import java.util.Objects;

/* renamed from: com.google.android.gms.internal.measurement.c0  reason: case insensitive filesystem */
public final class C2029c0 extends C2069k0 {

    /* renamed from: v  reason: collision with root package name */
    public final /* synthetic */ C2089o0 f18336v;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C2029c0(C2089o0 o0Var) {
        super(o0Var, true);
        Objects.requireNonNull(o0Var);
        this.f18336v = o0Var;
    }

    public final void a() {
        J j = this.f18336v.f18508g;
        y.h(j);
        j.resetAnalyticsData(this.f18467r);
    }
}
