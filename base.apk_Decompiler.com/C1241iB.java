package com.google.android.gms.internal.ads;

import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Arrays;

/* renamed from: com.google.android.gms.internal.ads.iB  reason: case insensitive filesystem */
public final class C1241iB extends OutputStream {

    /* renamed from: w  reason: collision with root package name */
    public static final byte[] f14530w = new byte[0];

    /* renamed from: r  reason: collision with root package name */
    public final int f14531r = 128;

    /* renamed from: s  reason: collision with root package name */
    public final ArrayList f14532s = new ArrayList();

    /* renamed from: t  reason: collision with root package name */
    public int f14533t;

    /* renamed from: u  reason: collision with root package name */
    public byte[] f14534u = new byte[128];

    /* renamed from: v  reason: collision with root package name */
    public int f14535v;

    public final synchronized C1283jB a() {
        try {
            int i6 = this.f14535v;
            byte[] bArr = this.f14534u;
            if (i6 >= bArr.length) {
                this.f14532s.add(new C1197hB(this.f14534u));
                this.f14534u = f14530w;
            } else if (i6 > 0) {
                this.f14532s.add(new C1197hB(Arrays.copyOf(bArr, i6)));
            }
            this.f14533t += this.f14535v;
            this.f14535v = 0;
        } catch (Throwable th) {
            while (true) {
                throw th;
            }
        }
        return C1283jB.u(this.f14532s);
    }

    public final void b(int i6) {
        this.f14532s.add(new C1197hB(this.f14534u));
        int length = this.f14533t + this.f14534u.length;
        this.f14533t = length;
        this.f14534u = new byte[Math.max(this.f14531r, Math.max(i6, length >>> 1))];
        this.f14535v = 0;
    }

    public final String toString() {
        int i6;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        synchronized (this) {
            i6 = this.f14533t + this.f14535v;
        }
        return String.format("<ByteString.Output@%s size=%d>", new Object[]{hexString, Integer.valueOf(i6)});
    }

    public final synchronized void write(int i6) {
        try {
            if (this.f14535v == this.f14534u.length) {
                b(1);
            }
            byte[] bArr = this.f14534u;
            int i7 = this.f14535v;
            this.f14535v = i7 + 1;
            bArr[i7] = (byte) i6;
        } catch (Throwable th) {
            while (true) {
                throw th;
            }
        }
    }

    public final synchronized void write(byte[] bArr, int i6, int i7) {
        byte[] bArr2 = this.f14534u;
        int length = bArr2.length;
        int i8 = this.f14535v;
        int i9 = length - i8;
        if (i7 <= i9) {
            System.arraycopy(bArr, i6, bArr2, i8, i7);
            this.f14535v += i7;
            return;
        }
        System.arraycopy(bArr, i6, bArr2, i8, i9);
        int i10 = i7 - i9;
        b(i10);
        System.arraycopy(bArr, i6 + i9, this.f14534u, 0, i10);
        this.f14535v = i10;
    }
}
