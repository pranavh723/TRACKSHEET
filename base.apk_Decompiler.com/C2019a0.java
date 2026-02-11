package com.google.android.gms.internal.measurement;

import i2.y;
import java.util.Objects;

/* renamed from: com.google.android.gms.internal.measurement.a0  reason: case insensitive filesystem */
public final class C2019a0 extends C2069k0 {

    /* renamed from: v  reason: collision with root package name */
    public final /* synthetic */ int f18310v;

    /* renamed from: w  reason: collision with root package name */
    public final /* synthetic */ String f18311w;

    /* renamed from: x  reason: collision with root package name */
    public final /* synthetic */ C2089o0 f18312x;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C2019a0(C2089o0 o0Var, String str, int i6) {
        super(o0Var, true);
        this.f18310v = i6;
        switch (i6) {
            case 1:
                this.f18311w = str;
                Objects.requireNonNull(o0Var);
                this.f18312x = o0Var;
                super(o0Var, true);
                return;
            case 2:
                this.f18311w = str;
                Objects.requireNonNull(o0Var);
                this.f18312x = o0Var;
                super(o0Var, true);
                return;
            default:
                this.f18311w = str;
                Objects.requireNonNull(o0Var);
                this.f18312x = o0Var;
                return;
        }
    }

    public final void a() {
        switch (this.f18310v) {
            case 0:
                J j = this.f18312x.f18508g;
                y.h(j);
                j.setUserId(this.f18311w, this.f18467r);
                return;
            case 1:
                J j5 = this.f18312x.f18508g;
                y.h(j5);
                j5.beginAdUnitExposure(this.f18311w, this.f18468s);
                return;
            default:
                J j6 = this.f18312x.f18508g;
                y.h(j6);
                j6.endAdUnitExposure(this.f18311w, this.f18468s);
                return;
        }
    }
}
