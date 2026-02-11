package com.google.android.gms.internal.ads;

import java.util.Arrays;

/* renamed from: com.google.android.gms.internal.ads.b0  reason: case insensitive filesystem */
public final class C0921b0 {

    /* renamed from: a  reason: collision with root package name */
    public final int f13336a;

    /* renamed from: b  reason: collision with root package name */
    public final byte[] f13337b;

    /* renamed from: c  reason: collision with root package name */
    public final int f13338c;

    /* renamed from: d  reason: collision with root package name */
    public final int f13339d;

    public C0921b0(int i6, int i7, int i8, byte[] bArr) {
        this.f13336a = i6;
        this.f13337b = bArr;
        this.f13338c = i7;
        this.f13339d = i8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C0921b0.class == obj.getClass()) {
            C0921b0 b0Var = (C0921b0) obj;
            if (this.f13336a == b0Var.f13336a && this.f13338c == b0Var.f13338c && this.f13339d == b0Var.f13339d && Arrays.equals(this.f13337b, b0Var.f13337b)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        return ((((Arrays.hashCode(this.f13337b) + (this.f13336a * 31)) * 31) + this.f13338c) * 31) + this.f13339d;
    }
}
