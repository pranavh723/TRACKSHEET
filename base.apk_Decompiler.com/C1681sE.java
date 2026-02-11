package com.google.android.gms.internal.ads;

/* renamed from: com.google.android.gms.internal.ads.sE  reason: case insensitive filesystem */
public final class C1681sE {

    /* renamed from: c  reason: collision with root package name */
    public static final C1681sE f16438c;

    /* renamed from: a  reason: collision with root package name */
    public final long f16439a;

    /* renamed from: b  reason: collision with root package name */
    public final long f16440b;

    static {
        C1681sE sEVar = new C1681sE(0, 0);
        new C1681sE(Long.MAX_VALUE, Long.MAX_VALUE);
        new C1681sE(Long.MAX_VALUE, 0);
        new C1681sE(0, Long.MAX_VALUE);
        f16438c = sEVar;
    }

    public C1681sE(long j, long j5) {
        boolean z3;
        boolean z6 = false;
        if (j >= 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        C7.V(z3);
        C7.V(j5 >= 0 ? true : z6);
        this.f16439a = j;
        this.f16440b = j5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C1681sE.class == obj.getClass()) {
            C1681sE sEVar = (C1681sE) obj;
            if (this.f16439a == sEVar.f16439a && this.f16440b == sEVar.f16440b) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        return (((int) this.f16439a) * 31) + ((int) this.f16440b);
    }
}
