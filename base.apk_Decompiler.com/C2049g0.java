package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import i2.y;
import java.util.Objects;

/* renamed from: com.google.android.gms.internal.measurement.g0  reason: case insensitive filesystem */
public final class C2049g0 extends C2069k0 {

    /* renamed from: v  reason: collision with root package name */
    public final /* synthetic */ int f18436v;

    /* renamed from: w  reason: collision with root package name */
    public final /* synthetic */ G f18437w;

    /* renamed from: x  reason: collision with root package name */
    public final /* synthetic */ C2089o0 f18438x;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C2049g0(C2089o0 o0Var, G g6, int i6) {
        super(o0Var, true);
        this.f18436v = i6;
        switch (i6) {
            case 1:
                this.f18437w = g6;
                Objects.requireNonNull(o0Var);
                this.f18438x = o0Var;
                super(o0Var, true);
                return;
            case 2:
                this.f18437w = g6;
                Objects.requireNonNull(o0Var);
                this.f18438x = o0Var;
                super(o0Var, true);
                return;
            case 3:
                this.f18437w = g6;
                Objects.requireNonNull(o0Var);
                this.f18438x = o0Var;
                super(o0Var, true);
                return;
            case 4:
                this.f18437w = g6;
                Objects.requireNonNull(o0Var);
                this.f18438x = o0Var;
                super(o0Var, true);
                return;
            case 5:
                this.f18437w = g6;
                Objects.requireNonNull(o0Var);
                this.f18438x = o0Var;
                super(o0Var, true);
                return;
            case 6:
                this.f18437w = g6;
                Objects.requireNonNull(o0Var);
                this.f18438x = o0Var;
                super(o0Var, true);
                return;
            default:
                this.f18437w = g6;
                Objects.requireNonNull(o0Var);
                this.f18438x = o0Var;
                return;
        }
    }

    public final void a() {
        switch (this.f18436v) {
            case 0:
                J j = this.f18438x.f18508g;
                y.h(j);
                j.getGmpAppId(this.f18437w);
                return;
            case 1:
                J j5 = this.f18438x.f18508g;
                y.h(j5);
                j5.getCachedAppInstanceId(this.f18437w);
                return;
            case 2:
                J j6 = this.f18438x.f18508g;
                y.h(j6);
                j6.generateEventId(this.f18437w);
                return;
            case 3:
                J j7 = this.f18438x.f18508g;
                y.h(j7);
                j7.getCurrentScreenName(this.f18437w);
                return;
            case 4:
                J j8 = this.f18438x.f18508g;
                y.h(j8);
                j8.getCurrentScreenClass(this.f18437w);
                return;
            case 5:
                J j9 = this.f18438x.f18508g;
                y.h(j9);
                j9.getAppInstanceId(this.f18437w);
                return;
            default:
                J j10 = this.f18438x.f18508g;
                y.h(j10);
                j10.getSessionId(this.f18437w);
                return;
        }
    }

    public final void b() {
        switch (this.f18436v) {
            case 0:
                this.f18437w.l1((Bundle) null);
                return;
            case 1:
                this.f18437w.l1((Bundle) null);
                return;
            case 2:
                this.f18437w.l1((Bundle) null);
                return;
            case 3:
                this.f18437w.l1((Bundle) null);
                return;
            case 4:
                this.f18437w.l1((Bundle) null);
                return;
            case 5:
                this.f18437w.l1((Bundle) null);
                return;
            default:
                this.f18437w.l1((Bundle) null);
                return;
        }
    }
}
