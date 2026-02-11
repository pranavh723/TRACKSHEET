package com.google.android.gms.internal.measurement;

import i2.y;
import java.util.Objects;

/* renamed from: com.google.android.gms.internal.measurement.j0  reason: case insensitive filesystem */
public final class C2064j0 extends C2069k0 {

    /* renamed from: v  reason: collision with root package name */
    public final /* synthetic */ boolean f18460v;

    /* renamed from: w  reason: collision with root package name */
    public final /* synthetic */ C2089o0 f18461w;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C2064j0(C2089o0 o0Var, boolean z3) {
        super(o0Var, true);
        this.f18460v = z3;
        Objects.requireNonNull(o0Var);
        this.f18461w = o0Var;
    }

    public final void a() {
        J j = this.f18461w.f18508g;
        y.h(j);
        j.setDataCollectionEnabled(this.f18460v);
    }
}
