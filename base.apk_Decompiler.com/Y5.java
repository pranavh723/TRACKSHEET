package com.google.android.gms.internal.ads;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.security.MessageDigest;

public final class Y5 extends C1416mC {

    /* renamed from: t  reason: collision with root package name */
    public MessageDigest f12796t;

    public final byte[] m1(String str) {
        byte[] bArr;
        byte[] bArr2;
        String[] split = str.split(" ");
        int length = split.length;
        int i6 = 4;
        if (length == 1) {
            int d6 = Ih.d(split[0]);
            ByteBuffer allocate = ByteBuffer.allocate(4);
            allocate.order(ByteOrder.LITTLE_ENDIAN);
            allocate.putInt(d6);
            bArr = allocate.array();
        } else {
            if (length < 5) {
                bArr2 = new byte[(length + length)];
                for (int i7 = 0; i7 < split.length; i7++) {
                    int d7 = Ih.d(split[i7]);
                    char c2 = (d7 >> 16) ^ ((char) d7);
                    byte b6 = (byte) c2;
                    byte b7 = (byte) (c2 >> 8);
                    int i8 = i7 + i7;
                    bArr2[i8] = new byte[]{b6, b7}[0];
                    bArr2[i8 + 1] = b7;
                }
            } else {
                bArr2 = new byte[length];
                for (int i9 = 0; i9 < split.length; i9++) {
                    int d8 = Ih.d(split[i9]);
                    bArr2[i9] = (byte) ((d8 >> 24) ^ (((d8 & 255) ^ ((d8 >> 8) & 255)) ^ ((d8 >> 16) & 255)));
                }
            }
            bArr = bArr2;
        }
        this.f12796t = X0();
        synchronized (this.f15191r) {
            try {
                MessageDigest messageDigest = this.f12796t;
                if (messageDigest == null) {
                    byte[] bArr3 = new byte[0];
                    return bArr3;
                }
                messageDigest.reset();
                this.f12796t.update(bArr);
                byte[] digest = this.f12796t.digest();
                int length2 = digest.length;
                if (length2 <= 4) {
                    i6 = length2;
                }
                byte[] bArr4 = new byte[i6];
                System.arraycopy(digest, 0, bArr4, 0, i6);
                return bArr4;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
