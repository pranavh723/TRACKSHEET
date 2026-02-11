package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* renamed from: com.google.android.gms.internal.measurement.h  reason: case insensitive filesystem */
public abstract class C2053h implements C2083n, C2063j {

    /* renamed from: r  reason: collision with root package name */
    public final String f18447r;

    /* renamed from: s  reason: collision with root package name */
    public final HashMap f18448s = new HashMap();

    public C2053h(String str) {
        this.f18447r = str;
    }

    public abstract C2083n a(D0 d02, List list);

    public final Boolean b() {
        return Boolean.TRUE;
    }

    public final Iterator c() {
        return new C2058i(this.f18448s.keySet().iterator());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2053h)) {
            return false;
        }
        C2053h hVar = (C2053h) obj;
        String str = this.f18447r;
        if (str != null) {
            return str.equals(hVar.f18447r);
        }
        return false;
    }

    public final C2083n g(String str) {
        HashMap hashMap = this.f18448s;
        if (hashMap.containsKey(str)) {
            return (C2083n) hashMap.get(str);
        }
        return C2083n.f18489f;
    }

    public final Double h() {
        return Double.valueOf(Double.NaN);
    }

    public final int hashCode() {
        String str = this.f18447r;
        if (str != null) {
            return str.hashCode();
        }
        return 0;
    }

    public final String j() {
        return this.f18447r;
    }

    public final boolean k(String str) {
        return this.f18448s.containsKey(str);
    }

    public final void l(String str, C2083n nVar) {
        HashMap hashMap = this.f18448s;
        if (nVar == null) {
            hashMap.remove(str);
        } else {
            hashMap.put(str, nVar);
        }
    }

    public final C2083n n(String str, D0 d02, ArrayList arrayList) {
        if ("toString".equals(str)) {
            return new C2098q(this.f18447r);
        }
        return C2063j.f(this, new C2098q(str), d02, arrayList);
    }

    public C2083n t() {
        return this;
    }
}
