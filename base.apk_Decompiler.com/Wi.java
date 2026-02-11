package com.google.android.gms.internal.ads;

import java.util.Map;

public final class Wi implements C0790Ng {

    /* renamed from: a  reason: collision with root package name */
    public final Map f12622a;

    /* renamed from: b  reason: collision with root package name */
    public final Map f12623b;

    /* renamed from: c  reason: collision with root package name */
    public final Map f12624c;

    /* renamed from: d  reason: collision with root package name */
    public final C1417mD f12625d;

    /* renamed from: e  reason: collision with root package name */
    public final C1737tj f12626e;

    public Wi(Map map, Map map2, Map map3, C1417mD mDVar, C1737tj tjVar) {
        this.f12622a = map;
        this.f12623b = map2;
        this.f12624c = map3;
        this.f12625d = mDVar;
        this.f12626e = tjVar;
    }

    public final Om a(int i6, String str) {
        Om om;
        Om om2 = (Om) this.f12622a.get(str);
        if (om2 != null) {
            return om2;
        }
        if (i6 != 1) {
            if (i6 != 4) {
                return null;
            }
            C1697sn snVar = (C1697sn) this.f12624c.get(str);
            if (snVar != null) {
                return new Pm(snVar, new C1537p1(5));
            }
            om = (Om) this.f12623b.get(str);
            if (om == null) {
                return null;
            }
        } else if (this.f12626e.f16765d == null || (om = ((C0790Ng) this.f12625d.e()).a(i6, str)) == null) {
            return null;
        }
        return new Pm(om, new C1537p1(6));
    }
}
