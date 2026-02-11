package com.google.android.gms.internal.ads;

import F1.B;
import M1.C0171w0;
import Z1.d;
import a2.b;

/* renamed from: com.google.android.gms.internal.ads.Pc  reason: case insensitive filesystem */
public final class C0800Pc extends C0772Lc {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f11389r;

    /* renamed from: s  reason: collision with root package name */
    public final B f11390s;

    /* renamed from: t  reason: collision with root package name */
    public final Object f11391t;

    public /* synthetic */ C0800Pc(B b6, Object obj, int i6) {
        this.f11389r = i6;
        this.f11390s = b6;
        this.f11391t = obj;
    }

    public final void f() {
        C0828Tc tc;
        switch (this.f11389r) {
            case 0:
                d dVar = (d) this.f11390s;
                if (dVar != null) {
                    dVar.onAdLoaded((C0793Oc) this.f11391t);
                    return;
                }
                return;
            default:
                b bVar = (b) this.f11390s;
                if (bVar != null && (tc = (C0828Tc) this.f11391t) != null) {
                    bVar.onAdLoaded(tc);
                    return;
                }
                return;
        }
    }

    public final void q(C0171w0 w0Var) {
        switch (this.f11389r) {
            case 0:
                d dVar = (d) this.f11390s;
                if (dVar != null) {
                    dVar.onAdFailedToLoad(w0Var.c());
                    return;
                }
                return;
            default:
                b bVar = (b) this.f11390s;
                if (bVar != null) {
                    bVar.onAdFailedToLoad(w0Var.c());
                    return;
                }
                return;
        }
    }

    public final void y(int i6) {
        int i7 = this.f11389r;
    }

    private final void c4(int i6) {
    }

    private final void d4(int i6) {
    }
}
