package com.google.android.gms.internal.ads;

/* renamed from: com.google.android.gms.internal.ads.rf  reason: case insensitive filesystem */
public final class C1645rf {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f16252a;

    /* renamed from: b  reason: collision with root package name */
    public final C1558pf f16253b;

    /* renamed from: c  reason: collision with root package name */
    public C0955bq f16254c;

    /* renamed from: d  reason: collision with root package name */
    public Sp f16255d;

    /* renamed from: e  reason: collision with root package name */
    public C1473ni f16256e;

    /* renamed from: f  reason: collision with root package name */
    public C1516oh f16257f;

    public /* synthetic */ C1645rf(C1558pf pfVar, int i6) {
        this.f16252a = i6;
        this.f16253b = pfVar;
    }

    public C1689sf a() {
        I7.G(C1473ni.class, this.f16256e);
        I7.G(C1516oh.class, this.f16257f);
        return new C1689sf(this.f16253b, new Fi(7, (byte) 0), this.f16256e, this.f16257f, new C1528ot(22, false), this.f16254c, this.f16255d);
    }

    public C0698Af b() {
        I7.G(C1473ni.class, this.f16256e);
        I7.G(C1516oh.class, this.f16257f);
        return new C0698Af(this.f16253b, new Fi(7, (byte) 0), this.f16256e, this.f16257f, new C1528ot(22, false), this.f16254c, this.f16255d);
    }

    public final /* bridge */ Object c() {
        switch (this.f16252a) {
            case 0:
                return a();
            default:
                return b();
        }
    }
}
