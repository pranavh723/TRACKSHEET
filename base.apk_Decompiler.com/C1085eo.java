package com.google.android.gms.internal.ads;

import I1.a;
import I1.d;
import M1.C0172x;
import M1.D;
import M1.F;
import M1.U;
import M1.Y0;
import M1.e1;
import android.content.Context;
import java.util.ArrayList;
import s.j;

/* renamed from: com.google.android.gms.internal.ads.eo  reason: case insensitive filesystem */
public final class C1085eo extends F {

    /* renamed from: r  reason: collision with root package name */
    public final Context f14040r;

    /* renamed from: s  reason: collision with root package name */
    public final C1558pf f14041s;

    /* renamed from: t  reason: collision with root package name */
    public final Bq f14042t;

    /* renamed from: u  reason: collision with root package name */
    public final C0967c2 f14043u = new C0967c2();

    /* renamed from: v  reason: collision with root package name */
    public C0172x f14044v;

    public C1085eo(C1558pf pfVar, Context context, String str) {
        Bq bq = new Bq();
        this.f14042t = bq;
        this.f14041s = pfVar;
        bq.f9016c = str;
        this.f14040r = context;
    }

    public final void B0(C1063e9 e9Var, e1 e1Var) {
        this.f14043u.f13624u = e9Var;
        this.f14042t.f9015b = e1Var;
    }

    public final void C0(C1151g9 g9Var) {
        this.f14043u.f13623t = g9Var;
    }

    public final void E0(U u6) {
        this.f14042t.f9033u = u6;
    }

    public final void M0(a aVar) {
        Bq bq = this.f14042t;
        bq.j = aVar;
        if (aVar != null) {
            bq.f9018e = aVar.f2354r;
        }
    }

    public final void N2(C0172x xVar) {
        this.f14044v = xVar;
    }

    public final void R3(d dVar) {
        Bq bq = this.f14042t;
        bq.f9023k = dVar;
        if (dVar != null) {
            bq.f9018e = dVar.f2362r;
            bq.f9024l = dVar.f2363s;
        }
    }

    public final void T2(Y8 y8) {
        this.f14043u.f13621r = y8;
    }

    public final void U1(W9 w9) {
        Bq bq = this.f14042t;
        bq.f9026n = w9;
        bq.f9017d = new Y0(false, true, false);
    }

    public final void a3(D8 d8) {
        this.f14042t.f9021h = d8;
    }

    public final D b() {
        C0967c2 c2Var = this.f14043u;
        c2Var.getClass();
        C1737tj tjVar = new C1737tj(c2Var);
        ArrayList arrayList = new ArrayList();
        if (tjVar.f16764c != null) {
            arrayList.add(Integer.toString(6));
        }
        if (tjVar.f16762a != null) {
            arrayList.add(Integer.toString(1));
        }
        if (tjVar.f16763b != null) {
            arrayList.add(Integer.toString(2));
        }
        j jVar = tjVar.f16767f;
        if (!jVar.isEmpty()) {
            arrayList.add(Integer.toString(3));
        }
        if (tjVar.f16766e != null) {
            arrayList.add(Integer.toString(7));
        }
        Bq bq = this.f14042t;
        bq.f9019f = arrayList;
        ArrayList arrayList2 = new ArrayList(jVar.f21306t);
        for (int i6 = 0; i6 < jVar.f21306t; i6++) {
            arrayList2.add((String) jVar.f(i6));
        }
        bq.f9020g = arrayList2;
        if (bq.f9015b == null) {
            bq.f9015b = e1.c();
        }
        C0172x xVar = this.f14044v;
        return new C1129fo(this.f14040r, this.f14041s, this.f14042t, tjVar, xVar);
    }

    public final void f3(X8 x8) {
        this.f14043u.f13622s = x8;
    }

    public final void o3(String str, C0974c9 c9Var, C0885a9 a9Var) {
        C0967c2 c2Var = this.f14043u;
        ((j) c2Var.f13626w).put(str, c9Var);
        if (a9Var != null) {
            ((j) c2Var.f13627x).put(str, a9Var);
        }
    }

    public final void q3(C0894aa aaVar) {
        this.f14043u.f13625v = aaVar;
    }
}
