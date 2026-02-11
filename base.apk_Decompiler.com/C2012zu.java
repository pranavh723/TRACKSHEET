package com.google.android.gms.internal.ads;

import java.util.Map;

/* renamed from: com.google.android.gms.internal.ads.zu  reason: case insensitive filesystem */
public final class C2012zu extends C1792uu {

    /* renamed from: r  reason: collision with root package name */
    public final Object f18088r;

    /* renamed from: s  reason: collision with root package name */
    public int f18089s;

    /* renamed from: t  reason: collision with root package name */
    public final /* synthetic */ Au f18090t;

    public C2012zu(Au au, int i6) {
        this.f18090t = au;
        Object obj = Au.f8911A;
        this.f18088r = au.b()[i6];
        this.f18089s = i6;
    }

    public final void a() {
        int i6 = this.f18089s;
        Object obj = this.f18088r;
        Au au = this.f18090t;
        if (i6 != -1 && i6 < au.size()) {
            if (J7.r(obj, au.b()[this.f18089s])) {
                return;
            }
        }
        Object obj2 = Au.f8911A;
        this.f18089s = au.h(obj);
    }

    public final Object getKey() {
        return this.f18088r;
    }

    public final Object getValue() {
        Au au = this.f18090t;
        Map d6 = au.d();
        if (d6 != null) {
            return d6.get(this.f18088r);
        }
        a();
        int i6 = this.f18089s;
        if (i6 == -1) {
            return null;
        }
        return au.c()[i6];
    }

    public final Object setValue(Object obj) {
        Au au = this.f18090t;
        Map d6 = au.d();
        Object obj2 = this.f18088r;
        if (d6 != null) {
            return d6.put(obj2, obj);
        }
        a();
        int i6 = this.f18089s;
        if (i6 == -1) {
            au.put(obj2, obj);
            return null;
        }
        Object obj3 = au.c()[i6];
        au.c()[this.f18089s] = obj;
        return obj3;
    }
}
