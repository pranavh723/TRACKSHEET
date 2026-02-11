package com.google.android.gms.internal.ads;

import J1.b;
import f2.g;
import f2.h;
import java.io.IOException;

/* renamed from: com.google.android.gms.internal.ads.g5  reason: case insensitive filesystem */
public final class C1147g5 implements Runnable {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f14261r;

    /* renamed from: s  reason: collision with root package name */
    public final /* synthetic */ C1191h5 f14262s;

    public /* synthetic */ C1147g5(C1191h5 h5Var, int i6) {
        this.f14261r = i6;
        this.f14262s = h5Var;
    }

    public final void run() {
        switch (this.f14261r) {
            case 0:
                C1191h5 h5Var = this.f14262s;
                try {
                    if (h5Var.f14373f == null && h5Var.f14374g) {
                        b bVar = new b(h5Var.f14368a, 30000, false);
                        bVar.d(true);
                        h5Var.f14373f = bVar;
                        return;
                    }
                    return;
                } catch (g | h | IOException unused) {
                    h5Var.f14373f = null;
                    return;
                }
            default:
                H7.a(this.f14262s.f14368a);
                return;
        }
    }
}
