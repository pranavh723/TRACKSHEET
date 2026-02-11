package com.google.android.gms.internal.ads;

public final class Z5 {

    /* renamed from: a  reason: collision with root package name */
    public final long f13042a;

    /* renamed from: b  reason: collision with root package name */
    public final String f13043b;

    /* renamed from: c  reason: collision with root package name */
    public final int f13044c;

    public Z5(int i6, String str, long j) {
        this.f13042a = j;
        this.f13043b = str;
        this.f13044c = i6;
    }

    public final boolean equals(Object obj) {
        if (obj != null && (obj instanceof Z5)) {
            Z5 z52 = (Z5) obj;
            if (z52.f13042a == this.f13042a && z52.f13044c == this.f13044c) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        return (int) this.f13042a;
    }
}
