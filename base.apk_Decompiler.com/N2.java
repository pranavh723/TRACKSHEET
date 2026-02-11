package com.google.android.gms.internal.measurement;

import java.util.Map;
import java.util.Objects;

public final class N2 implements Map.Entry, Comparable {

    /* renamed from: r  reason: collision with root package name */
    public final Comparable f18188r;

    /* renamed from: s  reason: collision with root package name */
    public Object f18189s;

    /* renamed from: t  reason: collision with root package name */
    public final /* synthetic */ M2 f18190t;

    public N2(M2 m22, Comparable comparable, Object obj) {
        Objects.requireNonNull(m22);
        this.f18190t = m22;
        this.f18188r = comparable;
        this.f18189s = obj;
    }

    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        return this.f18188r.compareTo(((N2) obj).f18188r);
    }

    public final boolean equals(Object obj) {
        boolean z3;
        boolean z6;
        if (obj != this) {
            if (obj instanceof Map.Entry) {
                Map.Entry entry = (Map.Entry) obj;
                Object key = entry.getKey();
                Comparable comparable = this.f18188r;
                if (comparable != null) {
                    z3 = comparable.equals(key);
                } else if (key != null) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                if (z3) {
                    Object obj2 = this.f18189s;
                    Object value = entry.getValue();
                    if (obj2 != null) {
                        z6 = obj2.equals(value);
                    } else if (value != null) {
                        z6 = false;
                    } else {
                        z6 = true;
                    }
                    if (z6) {
                        return true;
                    }
                }
            }
            return false;
        }
        return true;
    }

    public final /* synthetic */ Object getKey() {
        return this.f18188r;
    }

    public final Object getValue() {
        return this.f18189s;
    }

    public final int hashCode() {
        int i6;
        int i7 = 0;
        Comparable comparable = this.f18188r;
        if (comparable == null) {
            i6 = 0;
        } else {
            i6 = comparable.hashCode();
        }
        Object obj = this.f18189s;
        if (obj != null) {
            i7 = obj.hashCode();
        }
        return i7 ^ i6;
    }

    public final Object setValue(Object obj) {
        this.f18190t.f();
        Object obj2 = this.f18189s;
        this.f18189s = obj;
        return obj2;
    }

    public final String toString() {
        String valueOf = String.valueOf(this.f18188r);
        String valueOf2 = String.valueOf(this.f18189s);
        StringBuilder sb = new StringBuilder(valueOf.length() + 1 + valueOf2.length());
        sb.append(valueOf);
        sb.append("=");
        sb.append(valueOf2);
        return sb.toString();
    }
}
