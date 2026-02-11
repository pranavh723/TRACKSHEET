package com.google.android.gms.internal.ads;

import L2.f;
import java.io.InputStream;
import java.util.ArrayDeque;
import java.util.Arrays;

/* renamed from: com.google.android.gms.internal.ads.wv  reason: case insensitive filesystem */
public abstract class C1881wv {

    /* renamed from: a  reason: collision with root package name */
    public static final /* synthetic */ int f17441a = 0;

    static {
        new f(1);
    }

    public static byte[] a(InputStream inputStream) {
        int i6;
        inputStream.getClass();
        ArrayDeque arrayDeque = new ArrayDeque(20);
        int highestOneBit = Integer.highestOneBit(0);
        int min = Math.min(8192, Math.max(128, highestOneBit + highestOneBit));
        int i7 = 0;
        while (i7 < 2147483639) {
            int min2 = Math.min(min, 2147483639 - i7);
            byte[] bArr = new byte[min2];
            arrayDeque.add(bArr);
            int i8 = 0;
            while (i8 < min2) {
                int read = inputStream.read(bArr, i8, min2 - i8);
                if (read == -1) {
                    return b(arrayDeque, i7);
                }
                i8 += read;
                i7 += read;
            }
            if (min < 4096) {
                i6 = 4;
            } else {
                i6 = 2;
            }
            min = J7.S(((long) min) * ((long) i6));
        }
        if (inputStream.read() == -1) {
            return b(arrayDeque, 2147483639);
        }
        throw new OutOfMemoryError("input is too large to fit in a byte array");
    }

    public static byte[] b(ArrayDeque arrayDeque, int i6) {
        if (arrayDeque.isEmpty()) {
            return new byte[0];
        }
        byte[] bArr = (byte[]) arrayDeque.remove();
        int length = bArr.length;
        if (length == i6) {
            return bArr;
        }
        byte[] copyOf = Arrays.copyOf(bArr, i6);
        int i7 = i6 - length;
        while (i7 > 0) {
            byte[] bArr2 = (byte[]) arrayDeque.remove();
            int min = Math.min(i7, bArr2.length);
            System.arraycopy(bArr2, 0, copyOf, i6 - i7, min);
            i7 -= min;
        }
        return copyOf;
    }
}
