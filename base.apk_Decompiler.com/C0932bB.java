package com.google.android.gms.internal.ads;

import A.d;
import java.util.Arrays;

/* renamed from: com.google.android.gms.internal.ads.bB  reason: case insensitive filesystem */
public final class C0932bB {

    /* renamed from: a  reason: collision with root package name */
    public final byte[] f13419a;

    public C0932bB(int i6, byte[] bArr) {
        byte[] bArr2 = new byte[i6];
        this.f13419a = bArr2;
        System.arraycopy(bArr, 0, bArr2, 0, i6);
    }

    public static C0932bB a(byte[] bArr) {
        if (bArr != null) {
            int length = bArr.length;
            int length2 = bArr.length;
            if (length > length2) {
                length = length2;
            }
            return new C0932bB(length, bArr);
        }
        throw new NullPointerException("data must be non-null");
    }

    public final byte[] b() {
        byte[] bArr = this.f13419a;
        int length = bArr.length;
        byte[] bArr2 = new byte[length];
        System.arraycopy(bArr, 0, bArr2, 0, length);
        return bArr2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C0932bB)) {
            return false;
        }
        return Arrays.equals(((C0932bB) obj).f13419a, this.f13419a);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f13419a);
    }

    public final String toString() {
        byte[] bArr = this.f13419a;
        int length = bArr.length;
        StringBuilder sb = new StringBuilder(length + length);
        for (byte b6 : bArr) {
            sb.append("0123456789abcdef".charAt((b6 & 255) >> 4));
            sb.append("0123456789abcdef".charAt(b6 & 15));
        }
        return d.k("Bytes(", sb.toString(), ")");
    }
}
