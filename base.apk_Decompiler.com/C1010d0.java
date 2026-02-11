package com.google.android.gms.internal.ads;

/* renamed from: com.google.android.gms.internal.ads.d0  reason: case insensitive filesystem */
public final class C1010d0 {

    /* renamed from: a  reason: collision with root package name */
    public final byte[] f13771a = new byte[10];

    /* renamed from: b  reason: collision with root package name */
    public boolean f13772b;

    /* renamed from: c  reason: collision with root package name */
    public int f13773c;

    /* renamed from: d  reason: collision with root package name */
    public long f13774d;

    /* renamed from: e  reason: collision with root package name */
    public int f13775e;

    /* renamed from: f  reason: collision with root package name */
    public int f13776f;

    /* renamed from: g  reason: collision with root package name */
    public int f13777g;

    public final void a(C0965c0 c0Var, C0921b0 b0Var) {
        if (this.f13773c > 0) {
            c0Var.e(this.f13774d, this.f13775e, this.f13776f, this.f13777g, b0Var);
            this.f13773c = 0;
        }
    }

    public final void b(C0965c0 c0Var, long j, int i6, int i7, int i8, C0921b0 b0Var) {
        boolean z3;
        if (this.f13777g <= i7 + i8) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (!z3) {
            throw new IllegalStateException("TrueHD chunk samples must be contiguous in the sample queue.");
        } else if (this.f13772b) {
            int i9 = this.f13773c;
            int i10 = i9 + 1;
            this.f13773c = i10;
            if (i9 == 0) {
                this.f13774d = j;
                this.f13775e = i6;
                this.f13776f = 0;
            }
            this.f13776f += i7;
            this.f13777g = i8;
            if (i10 >= 16) {
                a(c0Var, b0Var);
            }
        }
    }

    public final void c(J j) {
        if (!this.f13772b) {
            byte[] bArr = this.f13771a;
            j.z(bArr, 0, 10);
            j.i();
            if (bArr[4] == -8 && bArr[5] == 114 && bArr[6] == 111 && (bArr[7] & 254) == 186) {
                this.f13772b = true;
            }
        }
    }
}
