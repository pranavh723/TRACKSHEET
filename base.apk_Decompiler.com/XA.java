package com.google.android.gms.internal.ads;

public final class XA {

    /* renamed from: b  reason: collision with root package name */
    public static final XA f12685b = new XA(new C1578pz(9));

    /* renamed from: c  reason: collision with root package name */
    public static final XA f12686c = new XA(new C1578pz(13));

    /* renamed from: a  reason: collision with root package name */
    public final WA f12687a;

    static {
        new XA(new C1578pz(15));
        new XA(new C1578pz(14));
        new XA(new C1578pz(10));
        new XA(new C1578pz(12));
        new XA(new C1578pz(11));
    }

    public XA(C1578pz pzVar) {
        WA mqVar;
        if (C1269iy.a()) {
            mqVar = new C1437mq(7, (Object) pzVar);
        } else if ("The Android Project".equals(System.getProperty("java.vendor"))) {
            mqVar = new Wt(pzVar);
        } else {
            mqVar = new C1262iq(6, pzVar);
        }
        this.f12687a = mqVar;
    }
}
