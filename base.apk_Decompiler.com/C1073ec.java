package com.google.android.gms.internal.ads;

import java.util.Arrays;

/* renamed from: com.google.android.gms.internal.ads.ec  reason: case insensitive filesystem */
public final class C1073ec {

    /* renamed from: a  reason: collision with root package name */
    public final int f14013a;

    /* renamed from: b  reason: collision with root package name */
    public final C0707Ca f14014b;

    /* renamed from: c  reason: collision with root package name */
    public final boolean f14015c;

    /* renamed from: d  reason: collision with root package name */
    public final int[] f14016d;

    /* renamed from: e  reason: collision with root package name */
    public final boolean[] f14017e;

    static {
        int i6 = So.f11890a;
        Integer.toString(0, 36);
        Integer.toString(1, 36);
        Integer.toString(3, 36);
        Integer.toString(4, 36);
    }

    public C1073ec(C0707Ca ca, boolean z3, int[] iArr, boolean[] zArr) {
        boolean z6;
        int i6 = ca.f9127a;
        this.f14013a = i6;
        boolean z7 = true;
        if (i6 == iArr.length && i6 == zArr.length) {
            z6 = true;
        } else {
            z6 = false;
        }
        C7.V(z6);
        this.f14014b = ca;
        this.f14015c = (!z3 || i6 <= 1) ? false : z7;
        this.f14016d = (int[]) iArr.clone();
        this.f14017e = (boolean[]) zArr.clone();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C1073ec.class == obj.getClass()) {
            C1073ec ecVar = (C1073ec) obj;
            if (this.f14015c != ecVar.f14015c || !this.f14014b.equals(ecVar.f14014b) || !Arrays.equals(this.f14016d, ecVar.f14016d) || !Arrays.equals(this.f14017e, ecVar.f14017e)) {
                return false;
            }
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = Arrays.hashCode(this.f14016d);
        return Arrays.hashCode(this.f14017e) + ((hashCode + (((this.f14014b.hashCode() * 31) + (this.f14015c ? 1 : 0)) * 31)) * 31);
    }
}
