package com.google.android.gms.internal.ads;

import android.net.Uri;

public final class Jt extends C1703st {

    /* renamed from: A  reason: collision with root package name */
    public final C1701sr f10463A;

    /* renamed from: v  reason: collision with root package name */
    public Uri f10464v;

    /* renamed from: w  reason: collision with root package name */
    public byte[] f10465w;

    /* renamed from: x  reason: collision with root package name */
    public int f10466x;

    /* renamed from: y  reason: collision with root package name */
    public int f10467y;

    /* renamed from: z  reason: collision with root package name */
    public boolean f10468z;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public Jt(byte[] bArr) {
        super(false);
        C1701sr srVar = new C1701sr(2, (Object) bArr);
        boolean z3 = false;
        this.f10463A = srVar;
        C7.V(bArr.length > 0 ? true : z3);
    }

    public final long a(Dw dw) {
        g(dw);
        this.f10464v = dw.f9395a;
        byte[] bArr = (byte[]) this.f10463A.f16645s;
        this.f10465w = bArr;
        int length = bArr.length;
        long j = dw.f9397c;
        if (j <= ((long) length)) {
            int i6 = (int) j;
            this.f10466x = i6;
            int i7 = length - i6;
            this.f10467y = i7;
            long j5 = dw.f9398d;
            int i8 = (j5 > -1 ? 1 : (j5 == -1 ? 0 : -1));
            if (i8 != 0) {
                this.f10467y = (int) Math.min((long) i7, j5);
            }
            this.f10468z = true;
            k(dw);
            if (i8 != 0) {
                return j5;
            }
            return (long) this.f10467y;
        }
        throw new C1266iv();
    }

    public final int e(byte[] bArr, int i6, int i7) {
        if (i7 == 0) {
            return 0;
        }
        int i8 = this.f10467y;
        if (i8 == 0) {
            return -1;
        }
        int min = Math.min(i7, i8);
        byte[] bArr2 = this.f10465w;
        C7.I(bArr2);
        System.arraycopy(bArr2, this.f10466x, bArr, i6, min);
        this.f10466x += min;
        this.f10467y -= min;
        w(min);
        return min;
    }

    public final void h() {
        if (this.f10468z) {
            this.f10468z = false;
            f();
        }
        this.f10464v = null;
        this.f10465w = null;
    }

    public final Uri j() {
        return this.f10464v;
    }
}
