package com.google.android.gms.internal.ads;

import A.d;
import java.util.Arrays;
import java.util.List;

/* renamed from: com.google.android.gms.internal.ads.a5  reason: case insensitive filesystem */
public final class C0881a5 {

    /* renamed from: a  reason: collision with root package name */
    public final M4[] f13194a;

    public C0881a5(M4... m4Arr) {
        this.f13194a = m4Arr;
    }

    public final C0881a5 a(M4... m4Arr) {
        int length = m4Arr.length;
        if (length == 0) {
            return this;
        }
        int i6 = So.f11890a;
        M4[] m4Arr2 = this.f13194a;
        int length2 = m4Arr2.length;
        Object[] copyOf = Arrays.copyOf(m4Arr2, length2 + length);
        System.arraycopy(m4Arr, 0, copyOf, length2, length);
        return new C0881a5((M4[]) copyOf);
    }

    public final C0881a5 b(C0881a5 a5Var) {
        if (a5Var == null) {
            return this;
        }
        return a(a5Var.f13194a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C0881a5.class != obj.getClass() || !Arrays.equals(this.f13194a, ((C0881a5) obj).f13194a)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return (Arrays.hashCode(this.f13194a) * 31) + ((int) -9223372034707292159L);
    }

    public final String toString() {
        return d.k("entries=", Arrays.toString(this.f13194a), "");
    }

    public C0881a5(List list) {
        this.f13194a = (M4[]) list.toArray(new M4[0]);
    }
}
