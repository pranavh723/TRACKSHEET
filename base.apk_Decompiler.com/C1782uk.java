package com.google.android.gms.internal.ads;

/* renamed from: com.google.android.gms.internal.ads.uk  reason: case insensitive filesystem */
public final class C1782uk implements F9 {

    /* renamed from: r  reason: collision with root package name */
    public final Hh f17058r;

    /* renamed from: s  reason: collision with root package name */
    public final C0695Ac f17059s;

    /* renamed from: t  reason: collision with root package name */
    public final String f17060t;

    /* renamed from: u  reason: collision with root package name */
    public final String f17061u;

    public C1782uk(Hh hh, C1700sq sqVar) {
        this.f17058r = hh;
        this.f17059s = sqVar.f16615l;
        this.f17060t = sqVar.j;
        this.f17061u = sqVar.f16614k;
    }

    public final void L0(C0695Ac ac) {
        int i6;
        String str;
        C0695Ac ac2 = this.f17059s;
        if (ac2 != null) {
            ac = ac2;
        }
        if (ac != null) {
            str = ac.f8765r;
            i6 = ac.f8766s;
        } else {
            i6 = 1;
            str = "";
        }
        C1642rc rcVar = new C1642rc(str, i6);
        Hh hh = this.f17058r;
        hh.getClass();
        hh.l1(new Kq(12, rcVar, this.f17060t, this.f17061u, false));
    }

    public final void p() {
        this.f17058r.l1(new Gh(1));
    }

    public final void r() {
        this.f17058r.l1(new Gh(2));
    }
}
