package com.google.android.gms.internal.ads;

import io.flutter.embedding.android.KeyboardMap;

/* renamed from: com.google.android.gms.internal.ads.e0  reason: case insensitive filesystem */
public final class C1054e0 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f13974a;

    /* renamed from: b  reason: collision with root package name */
    public byte[] f13975b;

    /* renamed from: c  reason: collision with root package name */
    public int f13976c;

    /* renamed from: d  reason: collision with root package name */
    public int f13977d;

    /* renamed from: e  reason: collision with root package name */
    public int f13978e;

    public C1054e0(int i6, byte[] bArr) {
        this.f13974a = 1;
        this.f13975b = bArr;
        this.f13978e = i6;
    }

    public int a() {
        return ((this.f13978e - this.f13976c) * 8) - this.f13977d;
    }

    public int b(int i6) {
        int i7;
        int i8;
        byte[] bArr;
        this.f13978e += i6;
        int i9 = 0;
        while (true) {
            i7 = this.f13978e;
            i8 = 2;
            bArr = this.f13975b;
            if (i7 <= 8) {
                break;
            }
            int i10 = i7 - 8;
            this.f13978e = i10;
            int i11 = this.f13977d;
            i9 |= (bArr[i11] & 255) << i10;
            if (true != r(i11 + 1)) {
                i8 = 1;
            }
            this.f13977d = i11 + i8;
        }
        int i12 = this.f13977d;
        int i13 = i9 | ((bArr[i12] & 255) >> (8 - i7));
        int i14 = 32 - i6;
        if (i7 == 8) {
            this.f13978e = 0;
            if (true != r(i12 + 1)) {
                i8 = 1;
            }
            this.f13977d = i12 + i8;
        }
        int i15 = (-1 >>> i14) & i13;
        p();
        return i15;
    }

    public int c() {
        boolean z3;
        switch (this.f13974a) {
            case 1:
                if (this.f13977d == 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                C7.k0(z3);
                return this.f13976c;
            default:
                int o6 = o();
                int i6 = o6 % 2;
                int i7 = 1;
                int i8 = o6 + 1;
                if (i6 == 0) {
                    i7 = -1;
                }
                return (i8 / 2) * i7;
        }
    }

    public int d(int i6) {
        int i7 = this.f13977d;
        int i8 = i7 + 1;
        int min = Math.min(i6, 8 - this.f13978e);
        byte[] bArr = this.f13975b;
        int i9 = ((bArr[i7] & 255) >> this.f13978e) & (255 >> (8 - min));
        while (min < i6) {
            i9 |= (bArr[i8] & 255) << min;
            min += 8;
            i8++;
        }
        int i10 = i9 & (-1 >>> (32 - i6));
        e(i6);
        return i10;
    }

    public void e(int i6) {
        int i7;
        int i8 = i6 / 8;
        int i9 = this.f13977d + i8;
        this.f13977d = i9;
        int i10 = (i6 - (i8 * 8)) + this.f13978e;
        this.f13978e = i10;
        if (i10 > 7) {
            i9++;
            this.f13977d = i9;
            i10 -= 8;
            this.f13978e = i10;
        }
        boolean z3 = false;
        if (i9 >= 0 && (i9 < (i7 = this.f13976c) || (i9 == i7 && i10 == 0))) {
            z3 = true;
        }
        C7.k0(z3);
    }

    public int f(int i6) {
        int i7;
        if (i6 == 0) {
            return 0;
        }
        this.f13977d += i6;
        int i8 = 0;
        while (true) {
            i7 = this.f13977d;
            if (i7 <= 8) {
                break;
            }
            int i9 = i7 - 8;
            this.f13977d = i9;
            byte[] bArr = this.f13975b;
            int i10 = this.f13976c;
            this.f13976c = i10 + 1;
            i8 |= (bArr[i10] & 255) << i9;
        }
        byte[] bArr2 = this.f13975b;
        int i11 = this.f13976c;
        int i12 = i8 | ((bArr2[i11] & 255) >> (8 - i7));
        int i13 = 32 - i6;
        if (i7 == 8) {
            this.f13977d = 0;
            this.f13976c = i11 + 1;
        }
        int i14 = (-1 >>> i13) & i12;
        x();
        return i14;
    }

    public boolean g() {
        e(1);
        if (1 != (((this.f13975b[this.f13977d] & 255) >> this.f13978e) & 1)) {
            return false;
        }
        return true;
    }

    public long h(int i6) {
        if (i6 <= 32) {
            int f6 = f(i6);
            int i7 = So.f11890a;
            return KeyboardMap.kValueMask & ((long) f6);
        }
        int f7 = f(i6 - 32);
        int f8 = f(32);
        int i8 = So.f11890a;
        return (KeyboardMap.kValueMask & ((long) f8)) | ((((long) f7) & KeyboardMap.kValueMask) << 32);
    }

    public void i() {
        int i6 = 1;
        int i7 = this.f13978e + 1;
        this.f13978e = i7;
        if (i7 == 8) {
            this.f13978e = 0;
            int i8 = this.f13977d;
            if (true == r(i8 + 1)) {
                i6 = 2;
            }
            this.f13977d = i8 + i6;
        }
        p();
    }

    public void j() {
        if (this.f13977d != 0) {
            this.f13977d = 0;
            this.f13976c++;
            x();
        }
    }

    public void k(int i6) {
        int i7 = this.f13977d;
        int i8 = i6 / 8;
        int i9 = i7 + i8;
        this.f13977d = i9;
        int i10 = (i6 - (i8 * 8)) + this.f13978e;
        this.f13978e = i10;
        if (i10 > 7) {
            this.f13977d = i9 + 1;
            this.f13978e = i10 - 8;
        }
        while (true) {
            i7++;
            if (i7 > this.f13977d) {
                p();
                return;
            } else if (r(i7)) {
                this.f13977d++;
                i7 += 2;
            }
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:11:0x0028  */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x002f A[RETURN] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean l(int r5) {
        /*
            r4 = this;
            int r0 = r4.f13977d
            int r1 = r5 / 8
            int r2 = r0 + r1
            int r3 = r4.f13978e
            int r3 = r3 + r5
            int r1 = r1 * 8
            int r3 = r3 - r1
            r5 = 7
            if (r3 <= r5) goto L_0x0013
            int r2 = r2 + 1
            int r3 = r3 + -8
        L_0x0013:
            r5 = 1
        L_0x0014:
            int r0 = r0 + r5
            int r1 = r4.f13976c
            if (r0 > r2) goto L_0x0026
            if (r2 >= r1) goto L_0x0026
            boolean r1 = r4.r(r0)
            if (r1 == 0) goto L_0x0014
            int r2 = r2 + 1
            int r0 = r0 + 2
            goto L_0x0014
        L_0x0026:
            if (r2 < r1) goto L_0x002f
            r0 = 0
            if (r2 != r1) goto L_0x002e
            if (r3 != 0) goto L_0x002e
            return r5
        L_0x002e:
            return r0
        L_0x002f:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C1054e0.l(int):boolean");
    }

    public void m(int i6, byte[] bArr) {
        int i7;
        int i8 = 0;
        while (true) {
            i7 = i6 >> 3;
            if (i8 >= i7) {
                break;
            }
            byte[] bArr2 = this.f13975b;
            int i9 = this.f13976c;
            int i10 = i9 + 1;
            this.f13976c = i10;
            byte b6 = bArr2[i9];
            int i11 = this.f13977d;
            byte b7 = (byte) (b6 << i11);
            bArr[i8] = b7;
            bArr[i8] = (byte) (((bArr2[i10] & 255) >> (8 - i11)) | b7);
            i8++;
        }
        int i12 = i6 & 7;
        if (i12 != 0) {
            byte b8 = (byte) (bArr[i7] & (255 >> i12));
            bArr[i7] = b8;
            int i13 = this.f13977d;
            if (i13 + i12 > 8) {
                byte[] bArr3 = this.f13975b;
                int i14 = this.f13976c;
                this.f13976c = i14 + 1;
                b8 = (byte) (b8 | ((bArr3[i14] & 255) << i13));
                bArr[i7] = b8;
                i13 -= 8;
            }
            int i15 = i13 + i12;
            this.f13977d = i15;
            byte[] bArr4 = this.f13975b;
            int i16 = this.f13976c;
            bArr[i7] = (byte) (((byte) (((255 & bArr4[i16]) >> (8 - i15)) << (8 - i12))) | b8);
            if (i15 == 8) {
                this.f13977d = 0;
                this.f13976c = i16 + 1;
            }
            x();
        }
    }

    public boolean n() {
        byte b6 = this.f13975b[this.f13977d] & (128 >> this.f13978e);
        i();
        if (b6 != 0) {
            return true;
        }
        return false;
    }

    public int o() {
        int i6 = 0;
        int i7 = 0;
        while (!n()) {
            i7++;
        }
        int i8 = 1 << i7;
        if (i7 > 0) {
            i6 = b(i7);
        }
        return (i8 - 1) + i6;
    }

    public void p() {
        int i6;
        int i7 = this.f13977d;
        boolean z3 = false;
        if (i7 >= 0 && (i7 < (i6 = this.f13976c) || (i7 == i6 && this.f13978e == 0))) {
            z3 = true;
        }
        C7.k0(z3);
    }

    public void q(C1128fn fnVar) {
        byte[] bArr = fnVar.f14189a;
        int i6 = fnVar.f14191c;
        this.f13975b = bArr;
        this.f13976c = 0;
        this.f13977d = 0;
        this.f13978e = i6;
        s(fnVar.f14190b * 8);
    }

    public boolean r(int i6) {
        if (i6 < 2 || i6 >= this.f13976c) {
            return false;
        }
        byte[] bArr = this.f13975b;
        if (bArr[i6] == 3 && bArr[i6 - 2] == 0 && bArr[i6 - 1] == 0) {
            return true;
        }
        return false;
    }

    public void s(int i6) {
        int i7 = i6 / 8;
        this.f13976c = i7;
        this.f13977d = i6 - (i7 * 8);
        x();
    }

    public void t() {
        int i6 = this.f13977d + 1;
        this.f13977d = i6;
        if (i6 == 8) {
            this.f13977d = 0;
            this.f13976c++;
        }
        x();
    }

    public void u(int i6) {
        int i7 = i6 / 8;
        int i8 = this.f13976c + i7;
        this.f13976c = i8;
        int i9 = (i6 - (i7 * 8)) + this.f13977d;
        this.f13977d = i9;
        if (i9 > 7) {
            this.f13976c = i8 + 1;
            this.f13977d = i9 - 8;
        }
        x();
    }

    public void v(int i6) {
        boolean z3;
        if (this.f13977d == 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        C7.k0(z3);
        this.f13976c += i6;
        x();
    }

    public boolean w() {
        byte b6 = this.f13975b[this.f13976c] & (128 >> this.f13977d);
        t();
        if (b6 != 0) {
            return true;
        }
        return false;
    }

    public void x() {
        int i6;
        int i7 = this.f13976c;
        boolean z3 = false;
        if (i7 >= 0 && (i7 < (i6 = this.f13978e) || (i7 == i6 && this.f13977d == 0))) {
            z3 = true;
        }
        C7.k0(z3);
    }

    public C1054e0() {
        this.f13974a = 1;
        this.f13975b = So.f11892c;
    }

    public C1054e0(byte[] bArr) {
        this.f13974a = 0;
        this.f13975b = bArr;
        this.f13976c = bArr.length;
    }

    public C1054e0(byte[] bArr, int i6, int i7) {
        this.f13974a = 2;
        this.f13975b = bArr;
        this.f13977d = i6;
        this.f13976c = i7;
        this.f13978e = 0;
        p();
    }
}
