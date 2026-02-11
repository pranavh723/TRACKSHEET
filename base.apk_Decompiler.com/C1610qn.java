package com.google.android.gms.internal.ads;

/* renamed from: com.google.android.gms.internal.ads.qn  reason: case insensitive filesystem */
public final class C1610qn {

    /* renamed from: c  reason: collision with root package name */
    public static final C1610qn f16151c = new C1610qn(-1, -1);

    /* renamed from: a  reason: collision with root package name */
    public final int f16152a;

    /* renamed from: b  reason: collision with root package name */
    public final int f16153b;

    static {
        new C1610qn(0, 0);
    }

    public C1610qn(int i6, int i7) {
        boolean z3 = false;
        if ((i6 == -1 || i6 >= 0) && (i7 == -1 || i7 >= 0)) {
            z3 = true;
        }
        C7.V(z3);
        this.f16152a = i6;
        this.f16153b = i7;
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1610qn) {
            C1610qn qnVar = (C1610qn) obj;
            if (this.f16152a == qnVar.f16152a && this.f16153b == qnVar.f16153b) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        int i6 = this.f16152a;
        return ((i6 >>> 16) | (i6 << 16)) ^ this.f16153b;
    }

    public final String toString() {
        return this.f16152a + "x" + this.f16153b;
    }
}
