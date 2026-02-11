package com.google.android.gms.internal.ads;

import java.io.EOFException;
import java.util.List;

/* renamed from: com.google.android.gms.internal.ads.f1  reason: case insensitive filesystem */
public final class C1099f1 implements I {

    /* renamed from: a  reason: collision with root package name */
    public final C1128fn f14087a = new C1128fn(10);

    /* renamed from: b  reason: collision with root package name */
    public final U f14088b = new Object();

    /* renamed from: c  reason: collision with root package name */
    public final P f14089c = new P();

    /* renamed from: d  reason: collision with root package name */
    public final S f14090d = new S(0);

    /* renamed from: e  reason: collision with root package name */
    public C1376lG f14091e;

    /* renamed from: f  reason: collision with root package name */
    public C0965c0 f14092f;

    /* renamed from: g  reason: collision with root package name */
    public C0965c0 f14093g = new H();

    /* renamed from: h  reason: collision with root package name */
    public int f14094h;

    /* renamed from: i  reason: collision with root package name */
    public C0881a5 f14095i;
    public long j = -9223372036854775807L;

    /* renamed from: k  reason: collision with root package name */
    public long f14096k;

    /* renamed from: l  reason: collision with root package name */
    public long f14097l;

    /* renamed from: m  reason: collision with root package name */
    public long f14098m = -1;

    /* renamed from: n  reason: collision with root package name */
    public int f14099n;

    /* renamed from: o  reason: collision with root package name */
    public C1187h1 f14100o;

    /* renamed from: p  reason: collision with root package name */
    public boolean f14101p;

    public final void a() {
        C1187h1 h1Var = this.f14100o;
        if ((h1Var instanceof C1011d1) && ((C1011d1) h1Var).g()) {
            long j5 = this.f14098m;
            if (j5 != -1 && j5 != this.f14100o.h()) {
                C1011d1 d1Var = (C1011d1) this.f14100o;
                this.f14100o = new C1011d1(d1Var.f13785h, d1Var.f13786i, this.f14098m, d1Var.f13784g);
                C1376lG lGVar = this.f14091e;
                lGVar.getClass();
                lGVar.t(this.f14100o);
                this.f14092f.getClass();
                this.f14100o.a();
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:5:0x0018, code lost:
        if (r9.b() > (r2 - 4)) goto L_0x0028;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean b(com.google.android.gms.internal.ads.E r9) {
        /*
            r8 = this;
            com.google.android.gms.internal.ads.h1 r0 = r8.f14100o
            r1 = 1
            if (r0 == 0) goto L_0x001a
            long r2 = r0.h()
            r4 = -1
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 == 0) goto L_0x001a
            long r4 = r9.b()
            r6 = -4
            long r2 = r2 + r6
            int r0 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r0 > 0) goto L_0x0028
        L_0x001a:
            com.google.android.gms.internal.ads.fn r0 = r8.f14087a     // Catch:{ EOFException -> 0x0028 }
            byte[] r0 = r0.f14189a     // Catch:{ EOFException -> 0x0028 }
            r2 = 4
            r3 = 0
            boolean r9 = r9.B(r0, r3, r2, r1)     // Catch:{ EOFException -> 0x0028 }
            if (r9 != 0) goto L_0x0027
            goto L_0x0028
        L_0x0027:
            return r3
        L_0x0028:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C1099f1.b(com.google.android.gms.internal.ads.E):boolean");
    }

    public final boolean c(J j5) {
        return d((E) j5, true);
    }

    public final boolean d(E e4, boolean z3) {
        int i6;
        int i7;
        int i8;
        int l5;
        e4.f9411w = 0;
        if (e4.f9409u == 0) {
            C0881a5 a6 = this.f14090d.a(e4, (C1712t1) null);
            this.f14095i = a6;
            if (a6 != null) {
                this.f14089c.a(a6);
            }
            i6 = (int) e4.b();
            if (!z3) {
                e4.k(i6);
            }
            i7 = 0;
        } else {
            i6 = 0;
            i7 = 0;
        }
        int i9 = i7;
        int i10 = i9;
        while (true) {
            if (!b(e4)) {
                C1128fn fnVar = this.f14087a;
                fnVar.j(0);
                int q6 = fnVar.q();
                if ((i7 == 0 || ((long) (-128000 & q6)) == (((long) i7) & -128000)) && (l5 = Ih.l(q6)) != -1) {
                    i9++;
                    if (i9 != 1) {
                        if (i9 == 4) {
                            break;
                        }
                    } else {
                        this.f14088b.a(q6);
                        i7 = q6;
                    }
                    e4.g(l5 - 4, false);
                } else {
                    if (true != z3) {
                        i8 = 131072;
                    } else {
                        i8 = 32768;
                    }
                    int i11 = i10 + 1;
                    if (i10 != i8) {
                        if (z3) {
                            e4.f9411w = 0;
                            e4.g(i6 + i11, false);
                        } else {
                            e4.k(1);
                        }
                        i7 = 0;
                        i10 = i11;
                        i9 = 0;
                    } else if (z3) {
                        return false;
                    } else {
                        a();
                        throw new EOFException();
                    }
                }
            } else if (i9 <= 0) {
                a();
                throw new EOFException();
            }
        }
        if (z3) {
            e4.k(i6 + i10);
        } else {
            e4.f9411w = 0;
        }
        this.f14094h = i7;
        return true;
    }

    public final void e(long j5, long j6) {
        this.f14094h = 0;
        this.j = -9223372036854775807L;
        this.f14096k = 0;
        this.f14099n = 0;
    }

    public final void f(K k5) {
        C1376lG lGVar = (C1376lG) k5;
        this.f14091e = lGVar;
        C0965c0 r6 = lGVar.r(0, 1);
        this.f14092f = r6;
        this.f14093g = r6;
        this.f14091e.q();
    }

    public final List h() {
        Ku ku = Mu.f10874s;
        return C0960bv.f13573v;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v18, resolved type: com.google.android.gms.internal.ads.d1} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v21, resolved type: com.google.android.gms.internal.ads.d1} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v25, resolved type: com.google.android.gms.internal.ads.d1} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v26, resolved type: com.google.android.gms.internal.ads.d1} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v49, resolved type: com.google.android.gms.internal.ads.d1} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v50, resolved type: com.google.android.gms.internal.ads.d1} */
    /* JADX WARNING: type inference failed for: r1v27, types: [com.google.android.gms.internal.ads.M] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:102:0x0227  */
    /* JADX WARNING: Removed duplicated region for block: B:105:0x0249  */
    /* JADX WARNING: Removed duplicated region for block: B:108:0x0255  */
    /* JADX WARNING: Removed duplicated region for block: B:121:0x0295  */
    /* JADX WARNING: Removed duplicated region for block: B:139:0x02f8  */
    /* JADX WARNING: Removed duplicated region for block: B:161:0x0381  */
    /* JADX WARNING: Removed duplicated region for block: B:162:0x038b  */
    /* JADX WARNING: Removed duplicated region for block: B:173:0x0407  */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x0062  */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x0075  */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x0087  */
    /* JADX WARNING: Removed duplicated region for block: B:69:0x01a4  */
    /* JADX WARNING: Removed duplicated region for block: B:71:0x01ab  */
    /* JADX WARNING: Removed duplicated region for block: B:74:0x01b1  */
    /* JADX WARNING: Removed duplicated region for block: B:76:0x01b9  */
    /* JADX WARNING: Removed duplicated region for block: B:79:0x01c0  */
    /* JADX WARNING: Removed duplicated region for block: B:83:0x01d6  */
    /* JADX WARNING: Removed duplicated region for block: B:86:0x01dc  */
    /* JADX WARNING: Removed duplicated region for block: B:89:0x01e8  */
    /* JADX WARNING: Removed duplicated region for block: B:90:0x01f6  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int i(com.google.android.gms.internal.ads.J r50, Q3.z r51) {
        /*
            r49 = this;
            r0 = r49
            r4 = 4
            r5 = 1
            com.google.android.gms.internal.ads.c0 r6 = r0.f14092f
            com.google.android.gms.internal.ads.C7.I(r6)
            int r6 = com.google.android.gms.internal.ads.So.f11890a
            int r6 = r0.f14094h
            r7 = 0
            if (r6 != 0) goto L_0x001b
            r6 = r50
            com.google.android.gms.internal.ads.E r6 = (com.google.android.gms.internal.ads.E) r6     // Catch:{ EOFException -> 0x0018 }
            r0.d(r6, r7)     // Catch:{ EOFException -> 0x0018 }
            goto L_0x001b
        L_0x0018:
            r14 = -1
            goto L_0x04a8
        L_0x001b:
            com.google.android.gms.internal.ads.h1 r6 = r0.f14100o
            com.google.android.gms.internal.ads.U r8 = r0.f14088b
            com.google.android.gms.internal.ads.fn r9 = r0.f14087a
            if (r6 != 0) goto L_0x041e
            com.google.android.gms.internal.ads.fn r6 = new com.google.android.gms.internal.ads.fn
            int r14 = r8.f12063b
            r6.<init>((int) r14)
            byte[] r14 = r6.f14189a
            int r15 = r8.f12063b
            r16 = 0
            r10 = r50
            com.google.android.gms.internal.ads.E r10 = (com.google.android.gms.internal.ads.E) r10
            r10.B(r14, r7, r15, r7)
            int r10 = r8.f12062a
            r10 = r10 & r5
            r11 = 36
            if (r10 == 0) goto L_0x0047
            int r10 = r8.f12065d
            if (r10 == r5) goto L_0x0044
            r10 = r11
            goto L_0x004e
        L_0x0044:
            r10 = 21
            goto L_0x004e
        L_0x0047:
            int r10 = r8.f12065d
            if (r10 == r5) goto L_0x004c
            goto L_0x0044
        L_0x004c:
            r10 = 13
        L_0x004e:
            int r15 = r6.f14191c
            r18 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r12 = r10 + 4
            r13 = 1447187017(0x56425249, float:5.3414667E13)
            r3 = 1231971951(0x496e666f, float:976486.94)
            r14 = 1483304551(0x58696e67, float:1.02664153E15)
            if (r15 < r12) goto L_0x006f
            r6.j(r10)
            int r10 = r6.q()
            if (r10 == r14) goto L_0x0081
            if (r10 != r3) goto L_0x006f
            r10 = r3
            goto L_0x0081
        L_0x006f:
            int r10 = r6.f14191c
            r12 = 40
            if (r10 < r12) goto L_0x0080
            r6.j(r11)
            int r10 = r6.q()
            if (r10 != r13) goto L_0x0080
            r10 = r13
            goto L_0x0081
        L_0x0080:
            r10 = r7
        L_0x0081:
            com.google.android.gms.internal.ads.P r11 = r0.f14089c
            r21 = -1
            if (r10 == r3) goto L_0x019b
            if (r10 == r13) goto L_0x0095
            if (r10 == r14) goto L_0x019b
            r2 = r50
            com.google.android.gms.internal.ads.E r2 = (com.google.android.gms.internal.ads.E) r2
            r2.f9411w = r7
        L_0x0091:
            r29 = 0
            goto L_0x02ee
        L_0x0095:
            r3 = r50
            com.google.android.gms.internal.ads.E r3 = (com.google.android.gms.internal.ads.E) r3
            long r13 = r3.f9409u
            r10 = 6
            r6.k(r10)
            int r10 = r6.q()
            int r15 = r8.f12063b
            r23 = r13
            long r12 = (long) r15
            long r14 = (long) r10
            int r10 = r6.q()
            if (r10 > 0) goto L_0x00b2
            r20 = r3
            goto L_0x0102
        L_0x00b2:
            int r7 = r8.f12064c
            int r4 = r8.f12067f
            r20 = r3
            long r2 = (long) r4
            r28 = r6
            long r5 = (long) r10
            long r5 = r5 * r2
            long r5 = r5 + r21
            long r32 = com.google.android.gms.internal.ads.So.u(r5, r7)
            int r2 = r28.z()
            int r3 = r28.z()
            int r5 = r28.z()
            r6 = r28
            r7 = 2
            r6.k(r7)
            int r7 = r8.f12063b
            r28 = r5
            long r4 = (long) r7
            long r4 = r23 + r4
            long[] r7 = new long[r2]
            long[] r10 = new long[r2]
            r30 = r4
            r4 = 0
        L_0x00e3:
            if (r4 >= r2) goto L_0x0139
            r34 = r12
            long r12 = (long) r4
            long r12 = r12 * r32
            r36 = r4
            long r4 = (long) r2
            long r12 = r12 / r4
            r7[r36] = r12
            r10[r36] = r30
            r5 = r28
            r4 = 1
            if (r5 == r4) goto L_0x0119
            r12 = r30
            r4 = 2
            if (r5 == r4) goto L_0x0114
            r4 = 3
            if (r5 == r4) goto L_0x010f
            r4 = 4
            if (r5 == r4) goto L_0x0108
        L_0x0102:
            r5 = r20
            r29 = 0
            goto L_0x0194
        L_0x0108:
            int r4 = r6.y()
        L_0x010c:
            r30 = r14
            goto L_0x0120
        L_0x010f:
            int r4 = r6.x()
            goto L_0x010c
        L_0x0114:
            int r4 = r6.z()
            goto L_0x010c
        L_0x0119:
            r12 = r30
            int r4 = r6.v()
            goto L_0x010c
        L_0x0120:
            long r14 = (long) r3
            r28 = r2
            r37 = r3
            long r2 = (long) r4
            long r2 = r2 * r14
            long r2 = r2 + r12
            r4 = 1
            int r12 = r36 + 1
            r4 = r12
            r14 = r30
            r12 = r34
            r30 = r2
            r2 = r28
            r3 = r37
            r28 = r5
            goto L_0x00e3
        L_0x0139:
            r34 = r12
            r12 = r30
            r30 = r14
            long r2 = r23 + r34
            long r2 = r2 + r30
            r5 = r20
            long r14 = r5.f9408t
            int r6 = (r14 > r21 ? 1 : (r14 == r21 ? 0 : -1))
            java.lang.String r4 = "VbriSeeker"
            r20 = r6
            java.lang.String r6 = ", "
            if (r20 == 0) goto L_0x0168
            int r20 = (r14 > r2 ? 1 : (r14 == r2 ? 0 : -1))
            if (r20 == 0) goto L_0x0168
            r30 = r7
            java.lang.String r7 = "VBRI data size mismatch: "
            java.lang.StringBuilder r7 = n.C2477s.j(r14, r7, r6)
            r7.append(r2)
            java.lang.String r7 = r7.toString()
            com.google.android.gms.internal.ads.Ih.M(r4, r7)
            goto L_0x016a
        L_0x0168:
            r30 = r7
        L_0x016a:
            int r7 = (r2 > r12 ? 1 : (r2 == r12 ? 0 : -1))
            if (r7 == 0) goto L_0x0187
            java.lang.String r7 = "VBRI bytes and ToC mismatch (using max): "
            java.lang.StringBuilder r6 = n.C2477s.j(r2, r7, r6)
            r6.append(r12)
            java.lang.String r7 = "\nSeeking will be inaccurate."
            r6.append(r7)
            java.lang.String r6 = r6.toString()
            com.google.android.gms.internal.ads.Ih.M(r4, r6)
            long r2 = java.lang.Math.max(r2, r12)
        L_0x0187:
            r34 = r2
            com.google.android.gms.internal.ads.i1 r29 = new com.google.android.gms.internal.ads.i1
            int r2 = r8.f12066e
            r36 = r2
            r31 = r10
            r29.<init>(r30, r31, r32, r34, r36)
        L_0x0194:
            int r2 = r8.f12063b
            r5.k(r2)
            goto L_0x02ee
        L_0x019b:
            int r2 = r6.q()
            r4 = 1
            r3 = r2 & 1
            if (r3 == 0) goto L_0x01ab
            int r3 = r6.y()
        L_0x01a8:
            r27 = 2
            goto L_0x01ad
        L_0x01ab:
            r3 = -1
            goto L_0x01a8
        L_0x01ad:
            r5 = r2 & 2
            if (r5 == 0) goto L_0x01b9
            long r12 = r6.D()
            r34 = r12
        L_0x01b7:
            r5 = 4
            goto L_0x01bc
        L_0x01b9:
            r34 = r21
            goto L_0x01b7
        L_0x01bc:
            r7 = r2 & 4
            if (r7 != r5) goto L_0x01d6
            r5 = 100
            long[] r7 = new long[r5]
            r12 = 0
        L_0x01c5:
            if (r12 >= r5) goto L_0x01d3
            int r13 = r6.v()
            long r4 = (long) r13
            r7[r12] = r4
            r4 = 1
            int r12 = r12 + r4
            r5 = 100
            goto L_0x01c5
        L_0x01d3:
            r36 = r7
            goto L_0x01d8
        L_0x01d6:
            r36 = 0
        L_0x01d8:
            r2 = r2 & 8
            if (r2 == 0) goto L_0x01e0
            r5 = 4
            r6.k(r5)
        L_0x01e0:
            int r2 = r6.o()
            r5 = 24
            if (r2 < r5) goto L_0x01f6
            r2 = 21
            r6.k(r2)
            int r2 = r6.x()
            int r5 = r2 >> 12
            r2 = r2 & 4095(0xfff, float:5.738E-42)
            goto L_0x01f8
        L_0x01f6:
            r2 = -1
            r5 = -1
        L_0x01f8:
            long r6 = (long) r3
            int r3 = r8.f12063b
            int r12 = r8.f12064c
            int r13 = r8.f12066e
            int r15 = r8.f12067f
            int r4 = r11.f11274a
            r14 = -1
            if (r4 == r14) goto L_0x020b
            int r4 = r11.f11275b
            if (r4 == r14) goto L_0x020b
            goto L_0x0213
        L_0x020b:
            if (r5 == r14) goto L_0x0213
            if (r2 == r14) goto L_0x0213
            r11.f11274a = r5
            r11.f11275b = r2
        L_0x0213:
            r2 = r50
            com.google.android.gms.internal.ads.E r2 = (com.google.android.gms.internal.ads.E) r2
            long r4 = r2.f9409u
            r30 = r3
            r28 = r4
            long r3 = r2.f9408t
            int r5 = (r3 > r21 ? 1 : (r3 == r21 ? 0 : -1))
            if (r5 == 0) goto L_0x0249
            int r5 = (r34 > r21 ? 1 : (r34 == r21 ? 0 : -1))
            if (r5 == 0) goto L_0x0249
            r33 = r13
            long r13 = r28 + r34
            int r5 = (r3 > r13 ? 1 : (r3 == r13 ? 0 : -1))
            if (r5 == 0) goto L_0x024b
            java.lang.String r5 = "Data size mismatch between stream ("
            java.lang.String r1 = ") and Xing frame ("
            java.lang.StringBuilder r1 = n.C2477s.j(r3, r5, r1)
            r1.append(r13)
            java.lang.String r5 = "), using Xing value."
            r1.append(r5)
            java.lang.String r1 = r1.toString()
            java.lang.String r5 = "Mp3Extractor"
            com.google.android.gms.internal.ads.Ih.I(r5, r1)
            goto L_0x024b
        L_0x0249:
            r33 = r13
        L_0x024b:
            int r1 = r8.f12063b
            r2.k(r1)
            r1 = 1483304551(0x58696e67, float:1.02664153E15)
            if (r10 != r1) goto L_0x0295
            int r1 = (r6 > r21 ? 1 : (r6 == r21 ? 0 : -1))
            if (r1 == 0) goto L_0x0269
            int r1 = (r6 > r16 ? 1 : (r6 == r16 ? 0 : -1))
            if (r1 != 0) goto L_0x025e
            goto L_0x0269
        L_0x025e:
            long r1 = (long) r15
            long r6 = r6 * r1
            long r6 = r6 + r21
            long r1 = com.google.android.gms.internal.ads.So.u(r6, r12)
            r31 = r1
            goto L_0x026b
        L_0x0269:
            r31 = r18
        L_0x026b:
            int r1 = (r31 > r18 ? 1 : (r31 == r18 ? 0 : -1))
            if (r1 != 0) goto L_0x0271
            goto L_0x0091
        L_0x0271:
            int r1 = (r34 > r21 ? 1 : (r34 == r21 ? 0 : -1))
            if (r1 == 0) goto L_0x0281
            if (r36 != 0) goto L_0x0278
            goto L_0x0281
        L_0x0278:
            com.google.android.gms.internal.ads.j1 r27 = new com.google.android.gms.internal.ads.j1
            r27.<init>(r28, r30, r31, r33, r34, r36)
            r29 = r27
            goto L_0x02ee
        L_0x0281:
            com.google.android.gms.internal.ads.j1 r37 = new com.google.android.gms.internal.ads.j1
            r44 = -1
            r46 = 0
            r38 = r28
            r40 = r30
            r41 = r31
            r43 = r33
            r37.<init>(r38, r40, r41, r43, r44, r46)
            r29 = r37
            goto L_0x02ee
        L_0x0295:
            r1 = r30
            int r2 = (r6 > r21 ? 1 : (r6 == r21 ? 0 : -1))
            if (r2 == 0) goto L_0x02ab
            int r2 = (r6 > r16 ? 1 : (r6 == r16 ? 0 : -1))
            if (r2 != 0) goto L_0x02a0
            goto L_0x02ab
        L_0x02a0:
            long r13 = (long) r15
            long r13 = r13 * r6
            long r13 = r13 + r21
            long r12 = com.google.android.gms.internal.ads.So.u(r13, r12)
            r40 = r12
            goto L_0x02ad
        L_0x02ab:
            r40 = r18
        L_0x02ad:
            int r2 = (r40 > r18 ? 1 : (r40 == r18 ? 0 : -1))
            if (r2 != 0) goto L_0x02b3
            goto L_0x0091
        L_0x02b3:
            int r2 = (r34 > r21 ? 1 : (r34 == r21 ? 0 : -1))
            if (r2 == 0) goto L_0x02c1
            long r3 = r28 + r34
            long r12 = (long) r1
            long r34 = r34 - r12
        L_0x02bc:
            r45 = r3
            r36 = r34
            goto L_0x02cb
        L_0x02c1:
            int r2 = (r3 > r21 ? 1 : (r3 == r21 ? 0 : -1))
            if (r2 == 0) goto L_0x0091
            long r12 = r3 - r28
            long r14 = (long) r1
            long r34 = r12 - r14
            goto L_0x02bc
        L_0x02cb:
            java.math.RoundingMode r42 = java.math.RoundingMode.HALF_UP
            r38 = 8000000(0x7a1200, double:3.952525E-317)
            long r2 = com.google.android.gms.internal.ads.So.v(r36, r38, r40, r42)
            r4 = r36
            r10 = r42
            int r43 = com.google.android.gms.internal.ads.J7.u(r2)
            long r2 = com.google.android.gms.internal.ads.C7.A(r4, r6, r10)
            int r44 = com.google.android.gms.internal.ads.J7.u(r2)
            com.google.android.gms.internal.ads.d1 r42 = new com.google.android.gms.internal.ads.d1
            long r1 = (long) r1
            long r47 = r28 + r1
            r42.<init>(r43, r44, r45, r47)
            r29 = r42
        L_0x02ee:
            com.google.android.gms.internal.ads.a5 r1 = r0.f14095i
            r2 = r50
            com.google.android.gms.internal.ads.E r2 = (com.google.android.gms.internal.ads.E) r2
            long r5 = r2.f9409u
            if (r1 == 0) goto L_0x037c
            com.google.android.gms.internal.ads.M4[] r1 = r1.f13194a
            int r3 = r1.length
            r4 = 0
        L_0x02fc:
            if (r4 >= r3) goto L_0x037c
            r7 = r1[r4]
            boolean r10 = r7 instanceof com.google.android.gms.internal.ads.P0
            if (r10 == 0) goto L_0x0376
            com.google.android.gms.internal.ads.P0 r7 = (com.google.android.gms.internal.ads.P0) r7
            int r3 = r1.length
            r4 = 0
        L_0x0308:
            if (r4 >= r3) goto L_0x0336
            r10 = r1[r4]
            boolean r12 = r10 instanceof com.google.android.gms.internal.ads.R0
            if (r12 == 0) goto L_0x0331
            com.google.android.gms.internal.ads.R0 r10 = (com.google.android.gms.internal.ads.R0) r10
            java.lang.String r12 = r10.f10762a
            java.lang.String r13 = "TLEN"
            boolean r12 = r12.equals(r13)
            if (r12 == 0) goto L_0x0331
            com.google.android.gms.internal.ads.Mu r1 = r10.f11580c
            r3 = 0
            java.lang.Object r1 = r1.get(r3)
            java.lang.String r1 = (java.lang.String) r1
            long r3 = java.lang.Long.parseLong(r1)
            long r3 = com.google.android.gms.internal.ads.So.t(r3)
            r12 = r3
        L_0x032e:
            r23 = 1
            goto L_0x0339
        L_0x0331:
            r23 = 1
            int r4 = r4 + 1
            goto L_0x0308
        L_0x0336:
            r12 = r18
            goto L_0x032e
        L_0x0339:
            int[] r1 = r7.f11279e
            int r1 = r1.length
            int r3 = r1 + 1
            long[] r10 = new long[r3]
            long[] r3 = new long[r3]
            r25 = 0
            r10[r25] = r5
            r3[r25] = r16
            r14 = r5
            r20 = r16
            r5 = 1
        L_0x034c:
            if (r5 > r1) goto L_0x036e
            r6 = -1
            int r22 = r5 + -1
            int[] r6 = r7.f11279e
            r6 = r6[r22]
            int r4 = r7.f11277c
            int r4 = r4 + r6
            r6 = r5
            long r4 = (long) r4
            long r14 = r14 + r4
            int[] r4 = r7.f11280f
            r4 = r4[r22]
            int r5 = r7.f11278d
            int r5 = r5 + r4
            long r4 = (long) r5
            long r20 = r20 + r4
            r10[r6] = r14
            r3[r6] = r20
            r23 = 1
            int r5 = r6 + 1
            goto L_0x034c
        L_0x036e:
            r23 = 1
            com.google.android.gms.internal.ads.e1 r1 = new com.google.android.gms.internal.ads.e1
            r1.<init>(r12, r10, r3)
            goto L_0x037d
        L_0x0376:
            r23 = 1
            int r7 = r4 + 1
            r4 = r7
            goto L_0x02fc
        L_0x037c:
            r1 = 0
        L_0x037d:
            boolean r3 = r0.f14101p
            if (r3 == 0) goto L_0x038b
            com.google.android.gms.internal.ads.g1 r1 = new com.google.android.gms.internal.ads.g1
            r5 = r16
            r12 = r18
            r1.<init>(r12, r5)
            goto L_0x03cc
        L_0x038b:
            if (r1 == 0) goto L_0x038f
            r12 = r1
            goto L_0x0395
        L_0x038f:
            if (r29 != 0) goto L_0x0393
            r12 = 0
            goto L_0x0395
        L_0x0393:
            r12 = r29
        L_0x0395:
            if (r12 == 0) goto L_0x039c
            r12.g()
            r1 = r12
            goto L_0x03c4
        L_0x039c:
            byte[] r1 = r9.f14189a
            r3 = 0
            r5 = 4
            r2.B(r1, r3, r5, r3)
            r9.j(r3)
            int r1 = r9.q()
            r8.a(r1)
            com.google.android.gms.internal.ads.d1 r26 = new com.google.android.gms.internal.ads.d1
            long r5 = r2.f9409u
            int r1 = r8.f12066e
            int r3 = r8.f12063b
            long r12 = r2.f9408t
            r27 = r1
            r28 = r3
            r31 = r5
            r29 = r12
            r26.<init>(r27, r28, r29, r31)
            r1 = r26
        L_0x03c4:
            com.google.android.gms.internal.ads.c0 r3 = r0.f14092f
            r1.a()
            r3.getClass()
        L_0x03cc:
            r0.f14100o = r1
            com.google.android.gms.internal.ads.lG r3 = r0.f14091e
            r3.t(r1)
            com.google.android.gms.internal.ads.yG r1 = new com.google.android.gms.internal.ads.yG
            r1.<init>()
            java.lang.String r3 = "audio/mpeg"
            r1.a(r3)
            java.io.Serializable r3 = r8.f12068g
            java.lang.String r3 = (java.lang.String) r3
            r1.d(r3)
            r3 = 4096(0x1000, float:5.74E-42)
            r1.f17742m = r3
            int r3 = r8.f12065d
            r1.f17725B = r3
            int r3 = r8.f12064c
            r1.f17726C = r3
            int r3 = r11.f11274a
            r1.E = r3
            int r3 = r11.f11275b
            r1.f17728F = r3
            com.google.android.gms.internal.ads.a5 r3 = r0.f14095i
            r1.j = r3
            com.google.android.gms.internal.ads.h1 r3 = r0.f14100o
            int r3 = r3.j()
            r5 = -2147483647(0xffffffff80000001, float:-1.4E-45)
            if (r3 == r5) goto L_0x040f
            com.google.android.gms.internal.ads.h1 r3 = r0.f14100o
            int r3 = r3.j()
            r1.f17737g = r3
        L_0x040f:
            com.google.android.gms.internal.ads.c0 r3 = r0.f14093g
            com.google.android.gms.internal.ads.WG r5 = new com.google.android.gms.internal.ads.WG
            r5.<init>(r1)
            r3.f(r5)
            long r1 = r2.f9409u
            r0.f14097l = r1
            goto L_0x0439
        L_0x041e:
            long r1 = r0.f14097l
            r16 = 0
            int r3 = (r1 > r16 ? 1 : (r1 == r16 ? 0 : -1))
            if (r3 == 0) goto L_0x0439
            r3 = r50
            com.google.android.gms.internal.ads.E r3 = (com.google.android.gms.internal.ads.E) r3
            long r5 = r3.f9409u
            int r3 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            if (r3 >= 0) goto L_0x0439
            long r1 = r1 - r5
            int r1 = (int) r1
            r2 = r50
            com.google.android.gms.internal.ads.E r2 = (com.google.android.gms.internal.ads.E) r2
            r2.k(r1)
        L_0x0439:
            int r1 = r0.f14099n
            if (r1 != 0) goto L_0x0493
            r1 = r50
            com.google.android.gms.internal.ads.E r1 = (com.google.android.gms.internal.ads.E) r1
            r3 = 0
            r1.f9411w = r3
            r1 = r50
            com.google.android.gms.internal.ads.E r1 = (com.google.android.gms.internal.ads.E) r1
            boolean r2 = r0.b(r1)
            if (r2 == 0) goto L_0x0450
            goto L_0x0018
        L_0x0450:
            r9.j(r3)
            int r2 = r9.q()
            int r3 = r0.f14094h
            long r5 = (long) r3
            r3 = -128000(0xfffffffffffe0c00, float:NaN)
            r3 = r3 & r2
            long r9 = (long) r3
            r11 = -128000(0xfffffffffffe0c00, double:NaN)
            long r5 = r5 & r11
            int r3 = (r9 > r5 ? 1 : (r9 == r5 ? 0 : -1))
            if (r3 != 0) goto L_0x046e
            int r3 = com.google.android.gms.internal.ads.Ih.l(r2)
            r14 = -1
            if (r3 != r14) goto L_0x0470
        L_0x046e:
            r4 = 1
            goto L_0x0496
        L_0x0470:
            r8.a(r2)
            long r2 = r0.j
            r18 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r2 = (r2 > r18 ? 1 : (r2 == r18 ? 0 : -1))
            if (r2 != 0) goto L_0x0488
            com.google.android.gms.internal.ads.h1 r2 = r0.f14100o
            long r5 = r1.f9409u
            long r2 = r2.b(r5)
            r0.j = r2
        L_0x0488:
            int r2 = r8.f12063b
            r0.f14099n = r2
            long r5 = r1.f9409u
            long r9 = (long) r2
            long r5 = r5 + r9
            r0.f14098m = r5
            r1 = r2
        L_0x0493:
            r3 = 0
            r4 = 1
            goto L_0x049d
        L_0x0496:
            r1.k(r4)
            r3 = 0
            r0.f14094h = r3
            return r3
        L_0x049d:
            com.google.android.gms.internal.ads.c0 r2 = r0.f14093g
            r5 = r50
            int r1 = r2.c(r5, r1, r4)
            r14 = -1
            if (r1 != r14) goto L_0x04a9
        L_0x04a8:
            return r14
        L_0x04a9:
            int r2 = r0.f14099n
            int r2 = r2 - r1
            r0.f14099n = r2
            if (r2 <= 0) goto L_0x04b1
            return r3
        L_0x04b1:
            com.google.android.gms.internal.ads.c0 r9 = r0.f14093g
            long r1 = r0.f14096k
            long r3 = r0.j
            int r5 = r8.f12064c
            long r5 = (long) r5
            r10 = 1000000(0xf4240, double:4.940656E-318)
            long r1 = r1 * r10
            long r1 = r1 / r5
            long r10 = r1 + r3
            int r13 = r8.f12063b
            r12 = 1
            r14 = 0
            r15 = 0
            r9.e(r10, r12, r13, r14, r15)
            long r1 = r0.f14096k
            int r3 = r8.f12067f
            long r3 = (long) r3
            long r1 = r1 + r3
            r0.f14096k = r1
            r3 = 0
            r0.f14099n = r3
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C1099f1.i(com.google.android.gms.internal.ads.J, Q3.z):int");
    }
}
