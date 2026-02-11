package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: com.google.android.gms.internal.measurement.e  reason: case insensitive filesystem */
public final class C2038e implements C2083n {

    /* renamed from: r  reason: collision with root package name */
    public final boolean f18416r;

    public C2038e(Boolean bool) {
        boolean booleanValue;
        if (bool == null) {
            booleanValue = false;
        } else {
            booleanValue = bool.booleanValue();
        }
        this.f18416r = booleanValue;
    }

    public final Boolean b() {
        return Boolean.valueOf(this.f18416r);
    }

    public final Iterator c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof C2038e) && this.f18416r == ((C2038e) obj).f18416r) {
            return true;
        }
        return false;
    }

    public final Double h() {
        double d6;
        if (true != this.f18416r) {
            d6 = 0.0d;
        } else {
            d6 = 1.0d;
        }
        return Double.valueOf(d6);
    }

    public final int hashCode() {
        return Boolean.valueOf(this.f18416r).hashCode();
    }

    public final String j() {
        return Boolean.toString(this.f18416r);
    }

    public final C2083n n(String str, D0 d02, ArrayList arrayList) {
        boolean equals = "toString".equals(str);
        boolean z3 = this.f18416r;
        if (equals) {
            return new C2098q(Boolean.toString(z3));
        }
        String bool = Boolean.toString(z3);
        throw new IllegalArgumentException(bool + "." + str + " is not a function.");
    }

    public final C2083n t() {
        return new C2038e(Boolean.valueOf(this.f18416r));
    }

    public final String toString() {
        return String.valueOf(this.f18416r);
    }
}
