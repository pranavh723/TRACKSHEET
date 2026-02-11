package com.google.android.gms.internal.ads;

/* renamed from: com.google.android.gms.internal.ads.zG  reason: case insensitive filesystem */
public final class C1991zG {

    /* renamed from: a  reason: collision with root package name */
    public final long f18007a;

    /* renamed from: b  reason: collision with root package name */
    public final long f18008b;

    public C1991zG(long j, long j5) {
        this.f18007a = j;
        this.f18008b = j5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1991zG)) {
            return false;
        }
        C1991zG zGVar = (C1991zG) obj;
        if (this.f18007a == zGVar.f18007a && this.f18008b == zGVar.f18008b) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return (((int) this.f18007a) * 31) + ((int) this.f18008b);
    }
}
