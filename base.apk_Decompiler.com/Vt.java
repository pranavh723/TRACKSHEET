package com.google.android.gms.internal.ads;

import A.d;

public final class Vt extends St {

    /* renamed from: r  reason: collision with root package name */
    public final Object f12483r;

    public Vt(Object obj) {
        this.f12483r = obj;
    }

    public final St a(Pt pt) {
        Object apply = pt.apply(this.f12483r);
        I7.H("the Function passed to Optional.transform() must not return null.", apply);
        return new Vt(apply);
    }

    public final Object b() {
        return this.f12483r;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof Vt) {
            return this.f12483r.equals(((Vt) obj).f12483r);
        }
        return false;
    }

    public final int hashCode() {
        return this.f12483r.hashCode() + 1502476572;
    }

    public final String toString() {
        return d.k("Optional.of(", this.f12483r.toString(), ")");
    }
}
