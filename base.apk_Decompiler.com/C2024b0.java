package com.google.android.gms.internal.measurement;

import B2.C0058p;
import i2.y;
import java.util.Objects;

/* renamed from: com.google.android.gms.internal.measurement.b0  reason: case insensitive filesystem */
public final class C2024b0 extends C2069k0 {

    /* renamed from: v  reason: collision with root package name */
    public final /* synthetic */ int f18323v = 1;

    /* renamed from: w  reason: collision with root package name */
    public final /* synthetic */ C2089o0 f18324w;

    /* renamed from: x  reason: collision with root package name */
    public final /* synthetic */ Object f18325x;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C2024b0(C2089o0 o0Var, C0058p pVar) {
        super(o0Var, true);
        this.f18325x = pVar;
        this.f18324w = o0Var;
    }

    public final void a() {
        switch (this.f18323v) {
            case 0:
                J j = this.f18324w.f18508g;
                y.h(j);
                j.setMeasurementEnabled(((Boolean) this.f18325x).booleanValue(), this.f18467r);
                return;
            case 1:
                J j5 = this.f18324w.f18508g;
                y.h(j5);
                j5.retrieveAndUploadBatches(new C2044f0(this, (C0058p) this.f18325x));
                return;
            default:
                J j6 = this.f18324w.f18508g;
                y.h(j6);
                j6.registerOnMeasurementEventListener((C2074l0) this.f18325x);
                return;
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C2024b0(C2089o0 o0Var, C2074l0 l0Var) {
        super(o0Var, true);
        this.f18325x = l0Var;
        Objects.requireNonNull(o0Var);
        this.f18324w = o0Var;
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C2024b0(C2089o0 o0Var, Boolean bool) {
        super(o0Var, true);
        this.f18325x = bool;
        Objects.requireNonNull(o0Var);
        this.f18324w = o0Var;
    }
}
