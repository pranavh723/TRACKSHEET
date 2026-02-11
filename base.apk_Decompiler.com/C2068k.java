package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* renamed from: com.google.android.gms.internal.measurement.k  reason: case insensitive filesystem */
public class C2068k implements C2083n, C2063j {

    /* renamed from: r  reason: collision with root package name */
    public final HashMap f18466r = new HashMap();

    public final Boolean b() {
        return Boolean.TRUE;
    }

    public final Iterator c() {
        return new C2058i(this.f18466r.keySet().iterator());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2068k)) {
            return false;
        }
        return this.f18466r.equals(((C2068k) obj).f18466r);
    }

    public final C2083n g(String str) {
        HashMap hashMap = this.f18466r;
        if (hashMap.containsKey(str)) {
            return (C2083n) hashMap.get(str);
        }
        return C2083n.f18489f;
    }

    public final Double h() {
        return Double.valueOf(Double.NaN);
    }

    public final int hashCode() {
        return this.f18466r.hashCode();
    }

    public final String j() {
        return "[object Object]";
    }

    public final boolean k(String str) {
        return this.f18466r.containsKey(str);
    }

    public final void l(String str, C2083n nVar) {
        HashMap hashMap = this.f18466r;
        if (nVar == null) {
            hashMap.remove(str);
        } else {
            hashMap.put(str, nVar);
        }
    }

    public C2083n n(String str, D0 d02, ArrayList arrayList) {
        if ("toString".equals(str)) {
            return new C2098q(toString());
        }
        return C2063j.f(this, new C2098q(str), d02, arrayList);
    }

    public final C2083n t() {
        C2068k kVar = new C2068k();
        for (Map.Entry entry : this.f18466r.entrySet()) {
            boolean z3 = entry.getValue() instanceof C2063j;
            HashMap hashMap = kVar.f18466r;
            if (z3) {
                hashMap.put((String) entry.getKey(), (C2083n) entry.getValue());
            } else {
                hashMap.put((String) entry.getKey(), ((C2083n) entry.getValue()).t());
            }
        }
        return kVar;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("{");
        HashMap hashMap = this.f18466r;
        if (!hashMap.isEmpty()) {
            for (String str : hashMap.keySet()) {
                sb.append(String.format("%s: %s,", new Object[]{str, hashMap.get(str)}));
            }
            sb.deleteCharAt(sb.lastIndexOf(","));
        }
        sb.append("}");
        return sb.toString();
    }
}
