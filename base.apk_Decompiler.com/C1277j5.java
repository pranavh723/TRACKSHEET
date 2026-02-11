package com.google.android.gms.internal.ads;

import android.util.DisplayMetrics;

/* renamed from: com.google.android.gms.internal.ads.j5  reason: case insensitive filesystem */
public abstract class C1277j5 {

    /* renamed from: a  reason: collision with root package name */
    public static final char[] f14660a = "0123456789abcdef".toCharArray();

    public static long a(double d6, DisplayMetrics displayMetrics) {
        return Math.round(d6 / ((double) displayMetrics.density));
    }

    public static byte[] b(String str) {
        int length = str.length();
        if (length % 2 == 0) {
            byte[] bArr = new byte[(length / 2)];
            for (int i6 = 0; i6 < length; i6 += 2) {
                bArr[i6 / 2] = (byte) (Character.digit(str.charAt(i6 + 1), 16) + (Character.digit(str.charAt(i6), 16) << 4));
            }
            return bArr;
        }
        throw new IllegalArgumentException("String must be of even-length");
    }
}
