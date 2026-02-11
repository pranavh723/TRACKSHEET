package com.google.android.gms.internal.ads;

import java.util.concurrent.atomic.AtomicInteger;

public final class C4 implements Fu {

    /* renamed from: r  reason: collision with root package name */
    public final byte[] f9090r;

    public C4(int i6, byte[] bArr) {
        switch (i6) {
            case 1:
                this.f9090r = bArr;
                return;
            default:
                this.f9090r = new byte[256];
                for (int i7 = 0; i7 < 256; i7++) {
                    this.f9090r[i7] = (byte) i7;
                }
                byte b6 = 0;
                for (int i8 = 0; i8 < 256; i8++) {
                    byte[] bArr2 = this.f9090r;
                    byte b7 = bArr2[i8];
                    b6 = (b6 + b7 + bArr[i8 % bArr.length]) & 255;
                    bArr2[i8] = bArr2[b6];
                    bArr2[b6] = b7;
                }
                return;
        }
    }

    public Xu a() {
        AtomicInteger atomicInteger = C0697Ae.f8767L;
        return new Jt(this.f9090r);
    }
}
