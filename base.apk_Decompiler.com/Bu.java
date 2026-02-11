package com.google.android.gms.internal.ads;

import java.io.Serializable;

public final class Bu extends C0915av implements Serializable {

    /* renamed from: r  reason: collision with root package name */
    public final C1845w2 f9050r;

    public Bu(C1845w2 w2Var) {
        this.f9050r = w2Var;
    }

    public final int compare(Object obj, Object obj2) {
        return this.f9050r.compare(obj, obj2);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof Bu) {
            return this.f9050r.equals(((Bu) obj).f9050r);
        }
        return false;
    }

    public final int hashCode() {
        return this.f9050r.hashCode();
    }

    public final String toString() {
        return this.f9050r.toString();
    }
}
