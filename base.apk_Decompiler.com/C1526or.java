package com.google.android.gms.internal.ads;

import M1.C0171w0;
import android.content.Context;

/* renamed from: com.google.android.gms.internal.ads.or  reason: case insensitive filesystem */
public final class C1526or implements C1736ti, Bh, C1824vi {

    /* renamed from: r  reason: collision with root package name */
    public final C1745tr f15719r;

    /* renamed from: s  reason: collision with root package name */
    public final C1570pr f15720s;

    public C1526or(Context context, C1745tr trVar) {
        this.f15719r = trVar;
        this.f15720s = J7.e(context, 13);
    }

    public final void h(C0171w0 w0Var) {
        if (((Boolean) C1062e8.f13995d.p()).booleanValue()) {
            String bVar = w0Var.b().toString();
            C1570pr prVar = this.f15720s;
            prVar.C(bVar);
            prVar.f0(false);
            this.f15719r.a(prVar);
        }
    }

    public final void k() {
    }

    public final void l() {
        if (((Boolean) C1062e8.f13995d.p()).booleanValue()) {
            this.f15720s.d();
        }
    }

    public final void r() {
        if (((Boolean) C1062e8.f13995d.p()).booleanValue()) {
            C1570pr prVar = this.f15720s;
            prVar.f0(true);
            this.f15719r.a(prVar);
        }
    }

    public final void a() {
    }
}
