package com.google.android.gms.internal.ads;

import C3.c;

public final /* synthetic */ class JD implements C1343kk {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f10426r;

    /* renamed from: s  reason: collision with root package name */
    public final /* synthetic */ C1374lE f10427s;

    public /* synthetic */ JD(C1374lE lEVar, int i6) {
        this.f10426r = i6;
        this.f10427s = lEVar;
    }

    public final void k(Object obj) {
        C1813vE vEVar;
        C1374lE lEVar = this.f10427s;
        AE ae = (AE) obj;
        switch (this.f10426r) {
            case 0:
                int i6 = PD.f11312q0;
                int i7 = lEVar.f14994e;
                C1813vE g6 = ae.g();
                ae.i(g6, 4, new c(g6, i7));
                return;
            case 1:
                int i8 = PD.f11312q0;
                int i9 = lEVar.f15002n;
                ae.i(ae.g(), 6, new KD(20));
                return;
            default:
                int i10 = PD.f11312q0;
                DD dd = lEVar.f14995f;
                if (dd != null) {
                    ae.getClass();
                    WF wf = dd.f9323y;
                    if (wf != null) {
                        vEVar = ae.j(wf);
                        ae.i(vEVar, 10, new KD(22));
                        return;
                    }
                }
                vEVar = ae.g();
                ae.i(vEVar, 10, new KD(22));
                return;
        }
    }
}
