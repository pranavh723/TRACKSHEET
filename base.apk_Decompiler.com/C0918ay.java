package com.google.android.gms.internal.ads;

import Q2.k;

/* renamed from: com.google.android.gms.internal.ads.ay  reason: case insensitive filesystem */
public final class C0918ay extends k {

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f13328c;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0918ay(byte[] bArr, int i6, int i7) {
        super(bArr, i6, 1);
        this.f13328c = i7;
    }

    public final int e() {
        switch (this.f13328c) {
            case 0:
                return 12;
            default:
                return 24;
        }
    }

    public final int[] f(int[] iArr, int i6) {
        switch (this.f13328c) {
            case 0:
                int length = iArr.length;
                if (length == 3) {
                    int[] iArr2 = new int[16];
                    int[] iArr3 = this.f5085a;
                    int[] iArr4 = Zx.f13124a;
                    System.arraycopy(iArr4, 0, iArr2, 0, iArr4.length);
                    System.arraycopy(iArr3, 0, iArr2, iArr4.length, 8);
                    iArr2[12] = i6;
                    System.arraycopy(iArr, 0, iArr2, 13, 3);
                    return iArr2;
                }
                throw new IllegalArgumentException(String.format("ChaCha20 uses 96-bit nonces, but got a %d-bit nonce", new Object[]{Integer.valueOf(length * 32)}));
            default:
                int length2 = iArr.length;
                if (length2 == 6) {
                    int[] iArr5 = new int[16];
                    int[] c2 = Zx.c(this.f5085a, iArr);
                    int[] iArr6 = Zx.f13124a;
                    System.arraycopy(iArr6, 0, iArr5, 0, iArr6.length);
                    System.arraycopy(c2, 0, iArr5, iArr6.length, 8);
                    iArr5[12] = i6;
                    iArr5[13] = 0;
                    iArr5[14] = iArr[4];
                    iArr5[15] = iArr[5];
                    return iArr5;
                }
                throw new IllegalArgumentException(String.format("XChaCha20 uses 192-bit nonces, but got a %d-bit nonce", new Object[]{Integer.valueOf(length2 * 32)}));
        }
    }
}
