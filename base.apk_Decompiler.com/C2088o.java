package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: com.google.android.gms.internal.measurement.o  reason: case insensitive filesystem */
public final class C2088o implements C2083n {

    /* renamed from: r  reason: collision with root package name */
    public final String f18499r;

    /* renamed from: s  reason: collision with root package name */
    public final ArrayList f18500s;

    public C2088o(String str, ArrayList arrayList) {
        this.f18499r = str;
        ArrayList arrayList2 = new ArrayList();
        this.f18500s = arrayList2;
        arrayList2.addAll(arrayList);
    }

    public final Boolean b() {
        throw new IllegalStateException("Statement cannot be cast as Boolean");
    }

    public final Iterator c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2088o)) {
            return false;
        }
        C2088o oVar = (C2088o) obj;
        String str = this.f18499r;
        if (str == null ? oVar.f18499r == null : str.equals(oVar.f18499r)) {
            return this.f18500s.equals(oVar.f18500s);
        }
        return false;
    }

    public final Double h() {
        throw new IllegalStateException("Statement cannot be cast as Double");
    }

    public final int hashCode() {
        int i6;
        String str = this.f18499r;
        if (str != null) {
            i6 = str.hashCode();
        } else {
            i6 = 0;
        }
        return this.f18500s.hashCode() + (i6 * 31);
    }

    public final String j() {
        throw new IllegalStateException("Statement cannot be cast as String");
    }

    public final C2083n n(String str, D0 d02, ArrayList arrayList) {
        throw new IllegalStateException("Statement is not an evaluated entity");
    }

    public final C2083n t() {
        return this;
    }
}
