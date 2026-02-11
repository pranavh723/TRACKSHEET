package com.google.android.gms.internal.ads;

public final /* synthetic */ class GD implements C1343kk {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f9725r;

    /* renamed from: s  reason: collision with root package name */
    public final /* synthetic */ C1374lE f9726s;

    public /* synthetic */ GD(C1374lE lEVar, int i6) {
        this.f9725r = 0;
        this.f9726s = lEVar;
    }

    public final void k(Object obj) {
        C1813vE vEVar;
        C1374lE lEVar = this.f9726s;
        AE ae = (AE) obj;
        switch (this.f9725r) {
            case 0:
                int i6 = PD.f11312q0;
                C1597qa qaVar = lEVar.f14990a;
                C1725tE tEVar = ae.f8742g;
                tEVar.getClass();
                C1498o6 o6Var = ae.f8739d;
                o6Var.f15509u = C1498o6.u(tEVar, (Mu) o6Var.f15507s, (WF) o6Var.f15510v, (Q9) o6Var.f15506r);
                o6Var.x(tEVar.j1());
                ae.i(ae.g(), 0, new KD(9));
                return;
            case 1:
                int i7 = PD.f11312q0;
                boolean z3 = lEVar.f15000l;
                ae.i(ae.g(), 5, new KD(23));
                return;
            default:
                int i8 = PD.f11312q0;
                DD dd = lEVar.f14995f;
                if (dd != null) {
                    ae.getClass();
                    WF wf = dd.f9323y;
                    if (wf != null) {
                        vEVar = ae.j(wf);
                        ae.i(vEVar, 10, new C1437mq(vEVar, dd));
                        return;
                    }
                }
                vEVar = ae.g();
                ae.i(vEVar, 10, new C1437mq(vEVar, dd));
                return;
        }
    }

    public /* synthetic */ GD(C1374lE lEVar, int i6, byte b6) {
        this.f9725r = i6;
        this.f9726s = lEVar;
    }
}
