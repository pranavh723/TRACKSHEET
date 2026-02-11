package com.google.android.gms.internal.ads;

/* renamed from: com.google.android.gms.internal.ads.r1  reason: case insensitive filesystem */
public final class C1624r1 {

    /* renamed from: a  reason: collision with root package name */
    public final C0965c0 f16192a;

    /* renamed from: b  reason: collision with root package name */
    public final A1 f16193b = new A1();

    /* renamed from: c  reason: collision with root package name */
    public final C1128fn f16194c = new C1128fn();

    /* renamed from: d  reason: collision with root package name */
    public B1 f16195d;

    /* renamed from: e  reason: collision with root package name */
    public C1493o1 f16196e;

    /* renamed from: f  reason: collision with root package name */
    public int f16197f;

    /* renamed from: g  reason: collision with root package name */
    public int f16198g;

    /* renamed from: h  reason: collision with root package name */
    public int f16199h;

    /* renamed from: i  reason: collision with root package name */
    public int f16200i;
    public final String j;

    /* renamed from: k  reason: collision with root package name */
    public final C1128fn f16201k = new C1128fn(1);

    /* renamed from: l  reason: collision with root package name */
    public final C1128fn f16202l = new C1128fn();

    /* renamed from: m  reason: collision with root package name */
    public boolean f16203m;

    public C1624r1(C0965c0 c0Var, B1 b12, C1493o1 o1Var, String str) {
        this.f16192a = c0Var;
        this.f16195d = b12;
        this.f16196e = o1Var;
        this.j = str;
        d(b12, o1Var);
    }

    public final int a() {
        int i6;
        if (!this.f16203m) {
            i6 = this.f16195d.f8937g[this.f16197f];
        } else if (this.f16193b.j[this.f16197f]) {
            i6 = 1;
        } else {
            i6 = 0;
        }
        if (c() != null) {
            return i6 | 1073741824;
        }
        return i6;
    }

    public final int b(int i6, int i7) {
        C1128fn fnVar;
        boolean z3;
        boolean z6;
        int i8;
        C1976z1 c2 = c();
        if (c2 == null) {
            return 0;
        }
        A1 a12 = this.f16193b;
        int i9 = c2.f17930d;
        if (i9 != 0) {
            fnVar = a12.f8703n;
        } else {
            int i10 = So.f11890a;
            byte[] bArr = c2.f17931e;
            i9 = bArr.length;
            C1128fn fnVar2 = this.f16202l;
            fnVar2.h(i9, bArr);
            fnVar = fnVar2;
        }
        int i11 = this.f16197f;
        if (!a12.f8700k || !a12.f8701l[i11]) {
            z3 = false;
        } else {
            z3 = true;
        }
        if (z3 || i7 != 0) {
            z6 = true;
        } else {
            z6 = false;
        }
        if (true != z6) {
            i8 = 0;
        } else {
            i8 = 128;
        }
        C1128fn fnVar3 = this.f16201k;
        fnVar3.f14189a[0] = (byte) (i8 | i9);
        fnVar3.j(0);
        C0965c0 c0Var = this.f16192a;
        c0Var.b(fnVar3, 1, 1);
        c0Var.b(fnVar, i9, 1);
        if (!z6) {
            return i9 + 1;
        }
        C1128fn fnVar4 = this.f16194c;
        if (!z3) {
            fnVar4.g(8);
            byte[] bArr2 = fnVar4.f14189a;
            bArr2[0] = 0;
            bArr2[1] = 1;
            bArr2[2] = 0;
            bArr2[3] = (byte) i7;
            bArr2[4] = (byte) ((i6 >> 24) & 255);
            bArr2[5] = (byte) ((i6 >> 16) & 255);
            bArr2[6] = (byte) ((i6 >> 8) & 255);
            bArr2[7] = (byte) (i6 & 255);
            c0Var.b(fnVar4, 8, 1);
            return i9 + 9;
        }
        int i12 = i9 + 1;
        C1128fn fnVar5 = a12.f8703n;
        int z7 = fnVar5.z();
        fnVar5.k(-2);
        int i13 = (z7 * 6) + 2;
        if (i7 != 0) {
            fnVar4.g(i13);
            byte[] bArr3 = fnVar4.f14189a;
            fnVar5.f(bArr3, 0, i13);
            int i14 = (((bArr3[2] & 255) << 8) | (bArr3[3] & 255)) + i7;
            bArr3[2] = (byte) ((i14 >> 8) & 255);
            bArr3[3] = (byte) (i14 & 255);
        } else {
            fnVar4 = fnVar5;
        }
        c0Var.b(fnVar4, i13, 1);
        return i12 + i13;
    }

    public final C1976z1 c() {
        if (!this.f16203m) {
            return null;
        }
        A1 a12 = this.f16193b;
        C1493o1 o1Var = a12.f8691a;
        int i6 = So.f11890a;
        int i7 = o1Var.f15491a;
        C1976z1 z1Var = a12.f8702m;
        if (z1Var == null) {
            z1Var = this.f16195d.f8931a.f17697l[i7];
        }
        if (z1Var == null || !z1Var.f17927a) {
            return null;
        }
        return z1Var;
    }

    public final void d(B1 b12, C1493o1 o1Var) {
        this.f16195d = b12;
        this.f16196e = o1Var;
        WG wg = b12.f8931a.f17693g;
        wg.getClass();
        C1947yG yGVar = new C1947yG(wg);
        yGVar.a(this.j);
        this.f16192a.f(new WG(yGVar));
        e();
    }

    public final void e() {
        A1 a12 = this.f16193b;
        a12.f8694d = 0;
        a12.f8705p = 0;
        a12.f8706q = false;
        a12.f8700k = false;
        a12.f8704o = false;
        a12.f8702m = null;
        this.f16197f = 0;
        this.f16199h = 0;
        this.f16198g = 0;
        this.f16200i = 0;
        this.f16203m = false;
    }

    public final boolean f() {
        this.f16197f++;
        if (!this.f16203m) {
            return false;
        }
        int i6 = this.f16198g + 1;
        this.f16198g = i6;
        int[] iArr = this.f16193b.f8697g;
        int i7 = this.f16199h;
        if (i6 != iArr[i7]) {
            return true;
        }
        this.f16199h = i7 + 1;
        this.f16198g = 0;
        return false;
    }
}
