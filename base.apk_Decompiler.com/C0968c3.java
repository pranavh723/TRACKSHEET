package com.google.android.gms.internal.ads;

import F1.u;

/* renamed from: com.google.android.gms.internal.ads.c3  reason: case insensitive filesystem */
public final class C0968c3 implements C1101f3 {

    /* renamed from: a  reason: collision with root package name */
    public final C0924b3 f13628a;

    /* renamed from: b  reason: collision with root package name */
    public final C1128fn f13629b = new C1128fn(32);

    /* renamed from: c  reason: collision with root package name */
    public int f13630c;

    /* renamed from: d  reason: collision with root package name */
    public int f13631d;

    /* renamed from: e  reason: collision with root package name */
    public boolean f13632e;

    /* renamed from: f  reason: collision with root package name */
    public boolean f13633f;

    public C0968c3(C0924b3 b3Var) {
        this.f13628a = b3Var;
    }

    public final void a(int i6, C1128fn fnVar) {
        int i7;
        boolean z3;
        int i8 = i6 & 1;
        if (i8 != 0) {
            i7 = fnVar.f14190b + fnVar.v();
        } else {
            i7 = -1;
        }
        if (this.f13633f) {
            if (i8 != 0) {
                this.f13633f = false;
                fnVar.j(i7);
                this.f13631d = 0;
            } else {
                return;
            }
        }
        while (fnVar.o() > 0) {
            int i9 = this.f13631d;
            C1128fn fnVar2 = this.f13629b;
            if (i9 < 3) {
                if (i9 == 0) {
                    int v6 = fnVar.v();
                    fnVar.j(fnVar.f14190b - 1);
                    if (v6 == 255) {
                    }
                }
                int min = Math.min(fnVar.o(), 3 - this.f13631d);
                fnVar.f(fnVar2.f14189a, this.f13631d, min);
                int i10 = this.f13631d + min;
                this.f13631d = i10;
                if (i10 == 3) {
                    fnVar2.j(0);
                    fnVar2.i(3);
                    fnVar2.k(1);
                    int v7 = fnVar2.v();
                    if ((v7 & 128) != 0) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    int v8 = fnVar2.v();
                    this.f13632e = z3;
                    int i11 = (((v7 & 15) << 8) | v8) + 3;
                    this.f13630c = i11;
                    byte[] bArr = fnVar2.f14189a;
                    if (bArr.length < i11) {
                        int length = bArr.length;
                        fnVar2.e(Math.min(4098, Math.max(i11, length + length)));
                    }
                }
            } else {
                int min2 = Math.min(fnVar.o(), this.f13630c - i9);
                fnVar.f(fnVar2.f14189a, this.f13631d, min2);
                int i12 = this.f13631d + min2;
                this.f13631d = i12;
                int i13 = this.f13630c;
                if (i12 != i13) {
                    continue;
                } else {
                    if (!this.f13632e) {
                        fnVar2.i(i13);
                    } else if (So.l(0, i13, -1, fnVar2.f14189a) == 0) {
                        fnVar2.i(this.f13630c - 4);
                    }
                    fnVar2.j(0);
                    this.f13628a.c(fnVar2);
                    this.f13631d = 0;
                }
            }
            this.f13633f = true;
            return;
        }
    }

    public final void b(C1567po poVar, K k5, u uVar) {
        this.f13628a.b(poVar, k5, uVar);
        this.f13633f = true;
    }

    public final void j() {
        this.f13633f = true;
    }
}
