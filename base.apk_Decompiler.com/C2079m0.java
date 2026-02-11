package com.google.android.gms.internal.measurement;

import android.app.Activity;
import i2.y;

/* renamed from: com.google.android.gms.internal.measurement.m0  reason: case insensitive filesystem */
public final class C2079m0 extends C2069k0 {

    /* renamed from: v  reason: collision with root package name */
    public final /* synthetic */ int f18482v;

    /* renamed from: w  reason: collision with root package name */
    public final /* synthetic */ Activity f18483w;

    /* renamed from: x  reason: collision with root package name */
    public final /* synthetic */ C2084n0 f18484x;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C2079m0(C2084n0 n0Var, Activity activity, int i6) {
        super(n0Var.f18496r, true);
        this.f18482v = i6;
        switch (i6) {
            case 1:
                this.f18483w = activity;
                this.f18484x = n0Var;
                super(n0Var.f18496r, true);
                return;
            case 2:
                this.f18483w = activity;
                this.f18484x = n0Var;
                super(n0Var.f18496r, true);
                return;
            case 3:
                this.f18483w = activity;
                this.f18484x = n0Var;
                super(n0Var.f18496r, true);
                return;
            case 4:
                this.f18483w = activity;
                this.f18484x = n0Var;
                super(n0Var.f18496r, true);
                return;
            default:
                this.f18483w = activity;
                this.f18484x = n0Var;
                return;
        }
    }

    public final void a() {
        switch (this.f18482v) {
            case 0:
                J j = this.f18484x.f18496r.f18508g;
                y.h(j);
                j.onActivityStartedByScionActivityInfo(W.b(this.f18483w), this.f18468s);
                return;
            case 1:
                J j5 = this.f18484x.f18496r.f18508g;
                y.h(j5);
                j5.onActivityResumedByScionActivityInfo(W.b(this.f18483w), this.f18468s);
                return;
            case 2:
                J j6 = this.f18484x.f18496r.f18508g;
                y.h(j6);
                j6.onActivityPausedByScionActivityInfo(W.b(this.f18483w), this.f18468s);
                return;
            case 3:
                J j7 = this.f18484x.f18496r.f18508g;
                y.h(j7);
                j7.onActivityStoppedByScionActivityInfo(W.b(this.f18483w), this.f18468s);
                return;
            default:
                J j8 = this.f18484x.f18496r.f18508g;
                y.h(j8);
                j8.onActivityDestroyedByScionActivityInfo(W.b(this.f18483w), this.f18468s);
                return;
        }
    }
}
