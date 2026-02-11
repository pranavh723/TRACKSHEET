package com.google.android.gms.internal.ads;

import Q3.z;
import java.util.Arrays;
import java.util.List;

/* renamed from: com.google.android.gms.internal.ads.s0  reason: case insensitive filesystem */
public final class C1667s0 implements I {

    /* renamed from: a  reason: collision with root package name */
    public final byte[] f16354a = new byte[42];

    /* renamed from: b  reason: collision with root package name */
    public final C1128fn f16355b = new C1128fn(0, new byte[32768]);

    /* renamed from: c  reason: collision with root package name */
    public final z f16356c = new Object();

    /* renamed from: d  reason: collision with root package name */
    public C1376lG f16357d;

    /* renamed from: e  reason: collision with root package name */
    public C0965c0 f16358e;

    /* renamed from: f  reason: collision with root package name */
    public int f16359f = 0;

    /* renamed from: g  reason: collision with root package name */
    public C0881a5 f16360g;

    /* renamed from: h  reason: collision with root package name */
    public N f16361h;

    /* renamed from: i  reason: collision with root package name */
    public int f16362i;
    public int j;

    /* renamed from: k  reason: collision with root package name */
    public C1580q0 f16363k;

    /* renamed from: l  reason: collision with root package name */
    public int f16364l;

    /* renamed from: m  reason: collision with root package name */
    public long f16365m;

    public final boolean c(J j5) {
        C1712t1 t1Var = C1554pb.f15804m;
        C0881a5 a6 = new S(0).a((E) j5, t1Var);
        if (a6 != null) {
            int length = a6.f13194a.length;
        }
        C1128fn fnVar = new C1128fn(4);
        ((E) j5).B(fnVar.f14189a, 0, 4, false);
        if (fnVar.D() == 1716281667) {
            return true;
        }
        return false;
    }

    public final void e(long j5, long j6) {
        long j7 = 0;
        if (j5 == 0) {
            this.f16359f = 0;
        } else {
            C1580q0 q0Var = this.f16363k;
            if (q0Var != null) {
                q0Var.b(j6);
            }
        }
        if (j6 != 0) {
            j7 = -1;
        }
        this.f16365m = j7;
        this.f16364l = 0;
        this.f16355b.g(0);
    }

    public final void f(K k5) {
        C1376lG lGVar = (C1376lG) k5;
        this.f16357d = lGVar;
        this.f16358e = lGVar.r(0, 1);
        lGVar.q();
    }

    public final List h() {
        Ku ku = Mu.f10874s;
        return C0960bv.f13573v;
    }

    public final int i(J j5, z zVar) {
        N n6;
        int i6;
        C1376lG lGVar;
        W w6;
        C1376lG lGVar2;
        long j6;
        boolean z3;
        long j7;
        boolean z6;
        boolean z7;
        boolean z8 = true;
        int i7 = this.f16359f;
        C0881a5 a5Var = null;
        if (i7 != 0) {
            byte[] bArr = this.f16354a;
            if (i7 != 1) {
                int i8 = 3;
                if (i7 != 2) {
                    int i9 = 7;
                    if (i7 != 3) {
                        long j8 = 0;
                        if (i7 != 4) {
                            this.f16358e.getClass();
                            N n7 = this.f16361h;
                            n7.getClass();
                            C1580q0 q0Var = this.f16363k;
                            if (q0Var != null && q0Var.f16021c != null) {
                                return q0Var.a((E) j5, zVar);
                            }
                            if (this.f16365m == -1) {
                                ((E) j5).f9411w = 0;
                                E e4 = (E) j5;
                                e4.g(1, false);
                                byte[] bArr2 = new byte[1];
                                e4.B(bArr2, 0, 1, false);
                                byte b6 = bArr2[0] & 1;
                                if (1 != b6) {
                                    z7 = false;
                                } else {
                                    z7 = true;
                                }
                                e4.g(2, false);
                                if (1 != b6) {
                                    i9 = 6;
                                }
                                C1128fn fnVar = new C1128fn(i9);
                                byte[] bArr3 = fnVar.f14189a;
                                int i10 = 0;
                                while (i10 < i9) {
                                    int f6 = e4.f(bArr3, i10, i9 - i10);
                                    if (f6 == -1) {
                                        break;
                                    }
                                    i10 += f6;
                                }
                                fnVar.i(i10);
                                e4.f9411w = 0;
                                try {
                                    j8 = fnVar.F();
                                    if (!z7) {
                                        j8 *= (long) n7.f10898b;
                                    }
                                } catch (NumberFormatException unused) {
                                    z8 = false;
                                }
                                if (z8) {
                                    this.f16365m = j8;
                                } else {
                                    throw X5.a((RuntimeException) null, (String) null);
                                }
                            } else {
                                C1128fn fnVar2 = this.f16355b;
                                int i11 = fnVar2.f14191c;
                                if (i11 < 32768) {
                                    int e6 = ((E) j5).e(fnVar2.f14189a, i11, 32768 - i11);
                                    if (e6 == -1) {
                                        z3 = true;
                                    } else {
                                        z3 = false;
                                    }
                                    if (!z3) {
                                        fnVar2.i(i11 + e6);
                                    } else if (fnVar2.o() == 0) {
                                        N n8 = this.f16361h;
                                        int i12 = So.f11890a;
                                        this.f16358e.e((this.f16365m * 1000000) / ((long) n8.f10901e), 1, this.f16364l, 0, (C0921b0) null);
                                        return -1;
                                    }
                                } else {
                                    z3 = false;
                                }
                                int i13 = fnVar2.f14190b;
                                int i14 = this.f16364l;
                                int i15 = this.f16362i;
                                if (i14 < i15) {
                                    fnVar2.k(Math.min(i15 - i14, fnVar2.o()));
                                }
                                this.f16361h.getClass();
                                int i16 = fnVar2.f14190b;
                                while (true) {
                                    int i17 = fnVar2.f14191c - 16;
                                    z zVar2 = this.f16356c;
                                    if (i16 <= i17) {
                                        fnVar2.j(i16);
                                        if (Ih.x(fnVar2, this.f16361h, this.j, zVar2)) {
                                            fnVar2.j(i16);
                                            j7 = zVar2.f5280a;
                                            break;
                                        }
                                        i16++;
                                    } else {
                                        if (z3) {
                                            while (true) {
                                                int i18 = fnVar2.f14191c;
                                                if (i16 > i18 - this.f16362i) {
                                                    fnVar2.j(i18);
                                                    break;
                                                }
                                                fnVar2.j(i16);
                                                try {
                                                    z6 = Ih.x(fnVar2, this.f16361h, this.j, zVar2);
                                                } catch (IndexOutOfBoundsException unused2) {
                                                    z6 = false;
                                                }
                                                if (fnVar2.f14190b <= fnVar2.f14191c && z6) {
                                                    fnVar2.j(i16);
                                                    j7 = zVar2.f5280a;
                                                    break;
                                                }
                                                i16++;
                                            }
                                        } else {
                                            fnVar2.j(i16);
                                        }
                                        j7 = -1;
                                    }
                                }
                                int i19 = fnVar2.f14190b - i13;
                                fnVar2.j(i13);
                                this.f16358e.d(i19, fnVar2);
                                int i20 = this.f16364l + i19;
                                this.f16364l = i20;
                                if (j7 != -1) {
                                    N n9 = this.f16361h;
                                    int i21 = So.f11890a;
                                    this.f16358e.e((this.f16365m * 1000000) / ((long) n9.f10901e), 1, i20, 0, (C0921b0) null);
                                    this.f16364l = 0;
                                    this.f16365m = j7;
                                }
                                if (fnVar2.o() < 16) {
                                    int o6 = fnVar2.o();
                                    byte[] bArr4 = fnVar2.f14189a;
                                    System.arraycopy(bArr4, fnVar2.f14190b, bArr4, 0, o6);
                                    fnVar2.j(0);
                                    fnVar2.i(o6);
                                    return 0;
                                }
                            }
                            return 0;
                        }
                        ((E) j5).f9411w = 0;
                        C1128fn fnVar3 = new C1128fn(2);
                        E e7 = (E) j5;
                        e7.B(fnVar3.f14189a, 0, 2, false);
                        int z9 = fnVar3.z();
                        if ((z9 >> 2) == 16382) {
                            e7.f9411w = 0;
                            this.j = z9;
                            C1376lG lGVar3 = this.f16357d;
                            int i22 = So.f11890a;
                            long j9 = e7.f9409u;
                            N n10 = this.f16361h;
                            n10.getClass();
                            if (n10.f10906k != null) {
                                w6 = new M(n10, j9, 0);
                                i6 = 0;
                                lGVar = lGVar3;
                            } else {
                                long j10 = e7.f9408t;
                                if (j10 == -1 || n10.j <= 0) {
                                    i6 = 0;
                                    lGVar2 = lGVar3;
                                    w6 = new M(n10.a(), 0);
                                } else {
                                    long j11 = j10;
                                    int i23 = this.j;
                                    C1528ot otVar = new C1528ot(2, (Object) n10);
                                    J3 j32 = new J3(n10, i23);
                                    long a6 = n10.a();
                                    int i24 = n10.f10899c;
                                    int i25 = n10.f10900d;
                                    if (i25 > 0) {
                                        j6 = ((((long) i25) + ((long) i24)) / 2) + 1;
                                        i6 = 0;
                                        lGVar2 = lGVar3;
                                    } else {
                                        int i26 = n10.f10898b;
                                        long j12 = 4096;
                                        int i27 = n10.f10897a;
                                        if (i27 == i26 && i27 > 0) {
                                            j12 = (long) i27;
                                        }
                                        i6 = 0;
                                        lGVar2 = lGVar3;
                                        j6 = (((j12 * ((long) n10.f10903g)) * ((long) n10.f10904h)) / 8) + 64;
                                    }
                                    C1580q0 q0Var2 = new C1580q0(otVar, j32, a6, n10.j, j9, j11, j6, Math.max(6, i24));
                                    this.f16363k = q0Var2;
                                    w6 = q0Var2.f16019a;
                                }
                                lGVar = lGVar2;
                            }
                            lGVar.t(w6);
                            this.f16359f = 5;
                            return i6;
                        }
                        e7.f9411w = 0;
                        throw X5.a((RuntimeException) null, "First frame does not start with sync code.");
                    }
                    boolean z10 = false;
                    N n11 = this.f16361h;
                    while (true) {
                        ((E) j5).f9411w = z10 ? 1 : 0;
                        byte[] bArr5 = new byte[4];
                        C1054e0 e0Var = new C1054e0(4, bArr5);
                        E e8 = (E) j5;
                        e8.B(bArr5, z10, 4, z10);
                        boolean w7 = e0Var.w();
                        int f7 = e0Var.f(i9);
                        int f8 = e0Var.f(24) + 4;
                        if (f7 == 0) {
                            byte[] bArr6 = new byte[38];
                            e8.A(bArr6, z10, 38, z10);
                            n11 = new N(4, bArr6);
                        } else if (n11 == null) {
                            throw new IllegalArgumentException();
                        } else if (f7 == i8) {
                            C1128fn fnVar4 = new C1128fn(f8);
                            e8.A(fnVar4.f14189a, 0, f8, false);
                            C0841Vb h6 = C1766uB.h(fnVar4);
                            int i28 = n11.f10904h;
                            long j13 = n11.j;
                            n11 = new N(n11.f10897a, n11.f10898b, n11.f10899c, n11.f10900d, n11.f10901e, n11.f10903g, i28, j13, h6, n11.f10907l);
                        } else {
                            C0881a5 a5Var2 = n11.f10907l;
                            if (f7 == 4) {
                                C1128fn fnVar5 = new C1128fn(f8);
                                e8.A(fnVar5.f14189a, 0, f8, false);
                                fnVar5.k(4);
                                C0881a5 n12 = Ih.n(Arrays.asList((String[]) Ih.v(fnVar5, false, false).f11889s));
                                if (a5Var2 != null) {
                                    n12 = a5Var2.b(n12);
                                }
                                C0881a5 a5Var3 = n12;
                                long j14 = n11.j;
                                C0841Vb vb = n11.f10906k;
                                long j15 = j14;
                                int i29 = n11.f10897a;
                                int i30 = n11.f10898b;
                                int i31 = n11.f10899c;
                                int i32 = n11.f10900d;
                                int i33 = n11.f10901e;
                                n6 = new N(i29, i30, i31, i32, i33, n11.f10903g, n11.f10904h, j15, vb, a5Var3);
                            } else if (f7 == 6) {
                                C1128fn fnVar6 = new C1128fn(f8);
                                e8.A(fnVar6.f14189a, 0, f8, false);
                                fnVar6.k(4);
                                C0881a5 a5Var4 = new C0881a5((List) Mu.r(C0.b(fnVar6)));
                                if (a5Var2 != null) {
                                    a5Var4 = a5Var2.b(a5Var4);
                                }
                                C0881a5 a5Var5 = a5Var4;
                                long j16 = n11.j;
                                C0841Vb vb2 = n11.f10906k;
                                long j17 = j16;
                                int i34 = n11.f10897a;
                                int i35 = n11.f10898b;
                                int i36 = n11.f10899c;
                                int i37 = n11.f10900d;
                                int i38 = n11.f10901e;
                                n6 = new N(i34, i35, i36, i37, i38, n11.f10903g, n11.f10904h, j17, vb2, a5Var5);
                            } else {
                                e8.k(f8);
                            }
                            n11 = n6;
                        }
                        int i39 = So.f11890a;
                        this.f16361h = n11;
                        if (w7) {
                            this.f16362i = Math.max(n11.f10899c, 6);
                            WG b7 = this.f16361h.b(bArr, this.f16360g);
                            C0965c0 c0Var = this.f16358e;
                            C1947yG yGVar = new C1947yG(b7);
                            yGVar.a("audio/flac");
                            c0Var.f(new WG(yGVar));
                            C0965c0 c0Var2 = this.f16358e;
                            this.f16361h.a();
                            c0Var2.getClass();
                            this.f16359f = 4;
                            return 0;
                        }
                        z10 = false;
                        i8 = 3;
                        i9 = 7;
                    }
                } else {
                    C1128fn fnVar7 = new C1128fn(4);
                    ((E) j5).A(fnVar7.f14189a, 0, 4, false);
                    if (fnVar7.D() == 1716281667) {
                        this.f16359f = 3;
                        return 0;
                    }
                    throw X5.a((RuntimeException) null, "Failed to read FLAC stream marker.");
                }
            } else {
                ((E) j5).B(bArr, 0, 42, false);
                ((E) j5).f9411w = 0;
                this.f16359f = 2;
                return 0;
            }
        } else {
            ((E) j5).f9411w = 0;
            E e9 = (E) j5;
            long b8 = e9.b();
            C0881a5 a7 = new S(0).a(e9, (C1712t1) null);
            if (!(a7 == null || a7.f13194a.length == 0)) {
                a5Var = a7;
            }
            e9.k((int) (e9.b() - b8));
            this.f16360g = a5Var;
            this.f16359f = 1;
            return 0;
        }
    }
}
