package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: com.google.android.gms.internal.measurement.f  reason: case insensitive filesystem */
public final class C2043f implements C2083n {

    /* renamed from: r  reason: collision with root package name */
    public final C2083n f18426r;

    /* renamed from: s  reason: collision with root package name */
    public final String f18427s;

    public C2043f(String str) {
        this.f18426r = C2083n.f18489f;
        this.f18427s = str;
    }

    public final Boolean b() {
        throw new IllegalStateException("Control is not a boolean");
    }

    public final Iterator c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C2043f)) {
            return false;
        }
        C2043f fVar = (C2043f) obj;
        if (!this.f18427s.equals(fVar.f18427s) || !this.f18426r.equals(fVar.f18426r)) {
            return false;
        }
        return true;
    }

    public final Double h() {
        throw new IllegalStateException("Control is not a double");
    }

    public final int hashCode() {
        return this.f18426r.hashCode() + (this.f18427s.hashCode() * 31);
    }

    public final String j() {
        throw new IllegalStateException("Control is not a String");
    }

    public final C2083n n(String str, D0 d02, ArrayList arrayList) {
        throw new IllegalStateException("Control does not have functions");
    }

    public final C2083n t() {
        return new C2043f(this.f18427s, this.f18426r.t());
    }

    public C2043f(String str, C2083n nVar) {
        this.f18426r = nVar;
        this.f18427s = str;
    }
}
