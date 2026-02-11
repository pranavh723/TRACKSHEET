package com.google.android.gms.internal.ads;

/* renamed from: com.google.android.gms.internal.ads.gG  reason: case insensitive filesystem */
public final /* synthetic */ class C1158gG implements Runnable {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f14276r;

    /* renamed from: s  reason: collision with root package name */
    public final C1376lG f14277s;

    public /* synthetic */ C1158gG(C1376lG lGVar, int i6) {
        this.f14276r = i6;
        this.f14277s = lGVar;
    }

    public final void run() {
        switch (this.f14276r) {
            case 0:
                this.f14277s.f15033W = true;
                return;
            case 1:
                this.f14277s.w();
                return;
            case 2:
                C1376lG lGVar = this.f14277s;
                if (!lGVar.f15039c0) {
                    UF uf = lGVar.f15018F;
                    uf.getClass();
                    uf.d(lGVar);
                    return;
                }
                return;
            default:
                C1376lG lGVar2 = this.f14277s;
                for (C1596qG qGVar : lGVar2.f15020H) {
                    qGVar.m(true);
                    if (qGVar.f16067A != null) {
                        qGVar.f16067A = null;
                        qGVar.f16073f = null;
                    }
                }
                C1663rx rxVar = lGVar2.f15014A;
                if (((I) rxVar.f16342r) != null) {
                    rxVar.f16342r = null;
                }
                rxVar.f16343s = null;
                return;
        }
    }
}
