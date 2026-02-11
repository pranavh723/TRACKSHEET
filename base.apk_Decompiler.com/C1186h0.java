package com.google.android.gms.internal.ads;

import B2.C0044k0;
import N.C0217o;
import java.util.List;

/* renamed from: com.google.android.gms.internal.ads.h0  reason: case insensitive filesystem */
public final class C1186h0 implements I {

    /* renamed from: a  reason: collision with root package name */
    public final C1128fn f14349a = new C1128fn(12);

    /* renamed from: b  reason: collision with root package name */
    public final C0217o f14350b = new C0217o(1);

    /* renamed from: c  reason: collision with root package name */
    public final boolean f14351c = true;

    /* renamed from: d  reason: collision with root package name */
    public final C1712t1 f14352d;

    /* renamed from: e  reason: collision with root package name */
    public int f14353e;

    /* renamed from: f  reason: collision with root package name */
    public K f14354f = new C1712t1(15);

    /* renamed from: g  reason: collision with root package name */
    public C1230i0 f14355g;

    /* renamed from: h  reason: collision with root package name */
    public long f14356h = -9223372036854775807L;

    /* renamed from: i  reason: collision with root package name */
    public C1316k0[] f14357i = new C1316k0[0];
    public long j;

    /* renamed from: k  reason: collision with root package name */
    public C1316k0 f14358k;

    /* renamed from: l  reason: collision with root package name */
    public int f14359l = -1;

    /* renamed from: m  reason: collision with root package name */
    public long f14360m = -1;

    /* renamed from: n  reason: collision with root package name */
    public long f14361n = -1;

    /* renamed from: o  reason: collision with root package name */
    public int f14362o;

    /* renamed from: p  reason: collision with root package name */
    public boolean f14363p;

    public C1186h0(C1712t1 t1Var) {
        this.f14352d = t1Var;
    }

    public final boolean c(J j5) {
        C1128fn fnVar = this.f14349a;
        ((E) j5).B(fnVar.f14189a, 0, 12, false);
        fnVar.j(0);
        if (fnVar.r() == 1179011410) {
            fnVar.k(4);
            if (fnVar.r() == 541677121) {
                return true;
            }
        }
        return false;
    }

    public final void e(long j5, long j6) {
        this.j = -1;
        this.f14358k = null;
        int i6 = 0;
        for (C1316k0 k0Var : this.f14357i) {
            if (k0Var.f14775k == 0) {
                k0Var.f14774i = 0;
            } else {
                k0Var.f14774i = k0Var.f14778n[So.k(k0Var.f14777m, j5, true)];
            }
        }
        if (j5 == 0) {
            if (this.f14357i.length != 0) {
                i6 = 3;
            }
            this.f14353e = i6;
            return;
        }
        this.f14353e = 6;
    }

    public final void f(K k5) {
        this.f14353e = 0;
        if (this.f14351c) {
            k5 = new C0044k0(k5, (Q1) this.f14352d);
        }
        this.f14354f = k5;
        this.j = -1;
    }

    public final List h() {
        Ku ku = Mu.f10874s;
        return C0960bv.f13573v;
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0033 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:13:0x0034  */
    /* JADX WARNING: Removed duplicated region for block: B:182:0x03c3  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int i(com.google.android.gms.internal.ads.J r30, Q3.z r31) {
        /*
            r29 = this;
            r0 = r29
            r1 = r30
            long r2 = r0.j
            r4 = -1
            int r6 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            r7 = 1
            r8 = 0
            if (r6 == 0) goto L_0x002a
            r6 = r1
            com.google.android.gms.internal.ads.E r6 = (com.google.android.gms.internal.ads.E) r6
            long r9 = r6.f9409u
            int r6 = (r2 > r9 ? 1 : (r2 == r9 ? 0 : -1))
            if (r6 < 0) goto L_0x001f
            r11 = 262144(0x40000, double:1.295163E-318)
            long r11 = r11 + r9
            int r6 = (r2 > r11 ? 1 : (r2 == r11 ? 0 : -1))
            if (r6 <= 0) goto L_0x0022
        L_0x001f:
            r6 = r31
            goto L_0x002c
        L_0x0022:
            long r2 = r2 - r9
            int r2 = (int) r2
            r3 = r1
            com.google.android.gms.internal.ads.E r3 = (com.google.android.gms.internal.ads.E) r3
            r3.k(r2)
        L_0x002a:
            r2 = r8
            goto L_0x002f
        L_0x002c:
            r6.f5280a = r2
            r2 = r7
        L_0x002f:
            r0.j = r4
            if (r2 == 0) goto L_0x0034
            return r7
        L_0x0034:
            int r2 = r0.f14353e
            r3 = 0
            r6 = 12
            if (r2 == 0) goto L_0x0455
            r9 = 1819436136(0x6c726468, float:1.1721368E27)
            r10 = 1414744396(0x5453494c, float:3.62987127E12)
            r11 = 2
            N.o r12 = r0.f14350b
            com.google.android.gms.internal.ads.fn r13 = r0.f14349a
            if (r2 == r7) goto L_0x03fe
            r14 = 3
            if (r2 == r11) goto L_0x02ee
            r9 = 1769369453(0x69766f6d, float:1.8620122E25)
            r16 = r4
            r4 = 4
            r18 = 8
            r31 = r11
            r5 = r12
            r15 = 16
            if (r2 == r14) goto L_0x025b
            r5 = 5
            r20 = r14
            r14 = 8
            if (r2 == r4) goto L_0x0231
            if (r2 == r5) goto L_0x011f
            r2 = r1
            com.google.android.gms.internal.ads.E r2 = (com.google.android.gms.internal.ads.E) r2
            long r4 = r2.f9409u
            long r11 = r0.f14361n
            int r2 = (r4 > r11 ? 1 : (r4 == r11 ? 0 : -1))
            if (r2 < 0) goto L_0x0070
            r1 = -1
            return r1
        L_0x0070:
            com.google.android.gms.internal.ads.k0 r2 = r0.f14358k
            if (r2 == 0) goto L_0x00b6
            int r4 = r2.f14773h
            com.google.android.gms.internal.ads.c0 r5 = r2.f14767b
            int r1 = r5.c(r1, r4, r8)
            int r4 = r4 - r1
            r2.f14773h = r4
            if (r4 != 0) goto L_0x0083
            r1 = r7
            goto L_0x0084
        L_0x0083:
            r1 = r8
        L_0x0084:
            if (r1 == 0) goto L_0x00b0
            int r4 = r2.f14772g
            if (r4 <= 0) goto L_0x00ab
            int r4 = r2.f14774i
            int r5 = r2.f14771f
            long r5 = (long) r5
            long r9 = r2.f14770e
            long r11 = (long) r4
            long r9 = r9 * r11
            long r12 = r9 / r5
            int[] r5 = r2.f14778n
            int r4 = java.util.Arrays.binarySearch(r5, r4)
            if (r4 < 0) goto L_0x009f
            r14 = r7
            goto L_0x00a0
        L_0x009f:
            r14 = r8
        L_0x00a0:
            int r15 = r2.f14772g
            com.google.android.gms.internal.ads.c0 r11 = r2.f14767b
            r16 = 0
            r17 = 0
            r11.e(r12, r14, r15, r16, r17)
        L_0x00ab:
            int r4 = r2.f14774i
            int r4 = r4 + r7
            r2.f14774i = r4
        L_0x00b0:
            if (r1 != 0) goto L_0x00b3
            return r8
        L_0x00b3:
            r0.f14358k = r3
            return r8
        L_0x00b6:
            com.google.android.gms.internal.ads.E r1 = (com.google.android.gms.internal.ads.E) r1
            long r4 = r1.f9409u
            r11 = 1
            long r4 = r4 & r11
            int r2 = (r4 > r11 ? 1 : (r4 == r11 ? 0 : -1))
            if (r2 != 0) goto L_0x00c4
            r1.k(r7)
        L_0x00c4:
            byte[] r2 = r13.f14189a
            r1.B(r2, r8, r6, r8)
            r13.j(r8)
            int r2 = r13.r()
            if (r2 != r10) goto L_0x00e3
            r13.j(r14)
            int r2 = r13.r()
            if (r2 != r9) goto L_0x00dc
            goto L_0x00dd
        L_0x00dc:
            r6 = r14
        L_0x00dd:
            r1.k(r6)
            r1.f9411w = r8
            return r8
        L_0x00e3:
            int r4 = r13.r()
            r5 = 1263424842(0x4b4e554a, float:1.352225E7)
            if (r2 != r5) goto L_0x00f5
            long r2 = (long) r4
            long r4 = r1.f9409u
            long r4 = r4 + r2
            long r4 = r4 + r18
            r0.j = r4
            return r8
        L_0x00f5:
            r1.k(r14)
            r1.f9411w = r8
            com.google.android.gms.internal.ads.k0[] r5 = r0.f14357i
            int r6 = r5.length
            r7 = r8
        L_0x00fe:
            if (r7 >= r6) goto L_0x010f
            r9 = r5[r7]
            int r10 = r9.f14768c
            if (r10 == r2) goto L_0x010e
            int r10 = r9.f14769d
            if (r10 != r2) goto L_0x010b
            goto L_0x010e
        L_0x010b:
            int r7 = r7 + 1
            goto L_0x00fe
        L_0x010e:
            r3 = r9
        L_0x010f:
            if (r3 != 0) goto L_0x0118
            long r2 = (long) r4
            long r4 = r1.f9409u
            long r4 = r4 + r2
            r0.j = r4
            return r8
        L_0x0118:
            r3.f14772g = r4
            r3.f14773h = r4
            r0.f14358k = r3
            return r8
        L_0x011f:
            com.google.android.gms.internal.ads.fn r2 = new com.google.android.gms.internal.ads.fn
            int r5 = r0.f14362o
            r2.<init>((int) r5)
            byte[] r5 = r2.f14189a
            int r6 = r0.f14362o
            com.google.android.gms.internal.ads.E r1 = (com.google.android.gms.internal.ads.E) r1
            r1.A(r5, r8, r6, r8)
            int r1 = r2.o()
            if (r1 >= r15) goto L_0x0138
            r9 = 0
            goto L_0x0150
        L_0x0138:
            int r1 = r2.f14190b
            r2.k(r14)
            int r5 = r2.r()
            long r5 = (long) r5
            long r9 = r0.f14360m
            int r5 = (r5 > r9 ? 1 : (r5 == r9 ? 0 : -1))
            if (r5 <= 0) goto L_0x014b
            r9 = 0
            goto L_0x014d
        L_0x014b:
            long r9 = r9 + r18
        L_0x014d:
            r2.j(r1)
        L_0x0150:
            int r1 = r2.o()
            if (r1 < r15) goto L_0x01d0
            int r1 = r2.r()
            int r5 = r2.r()
            int r6 = r2.r()
            long r13 = (long) r6
            long r13 = r13 + r9
            r2.k(r4)
            com.google.android.gms.internal.ads.k0[] r6 = r0.f14357i
            int r3 = r6.length
            r4 = r8
        L_0x016b:
            if (r4 >= r3) goto L_0x017f
            r21 = r8
            r8 = r6[r4]
            int r11 = r8.f14768c
            if (r11 == r1) goto L_0x0182
            int r11 = r8.f14769d
            if (r11 != r1) goto L_0x017a
            goto L_0x0182
        L_0x017a:
            int r4 = r4 + 1
            r8 = r21
            goto L_0x016b
        L_0x017f:
            r21 = r8
            r8 = 0
        L_0x0182:
            if (r8 == 0) goto L_0x01cb
            r1 = r5 & 16
            if (r1 != r15) goto L_0x018a
            r1 = r7
            goto L_0x018c
        L_0x018a:
            r1 = r21
        L_0x018c:
            long r3 = r8.f14776l
            int r3 = (r3 > r16 ? 1 : (r3 == r16 ? 0 : -1))
            if (r3 != 0) goto L_0x0194
            r8.f14776l = r13
        L_0x0194:
            if (r1 == 0) goto L_0x01c6
            int r1 = r8.f14775k
            int[] r3 = r8.f14778n
            int r3 = r3.length
            if (r1 != r3) goto L_0x01b7
            long[] r1 = r8.f14777m
            int r3 = r1.length
            int r3 = r3 * 3
            int r3 = r3 / 2
            long[] r1 = java.util.Arrays.copyOf(r1, r3)
            r8.f14777m = r1
            int[] r1 = r8.f14778n
            int r3 = r1.length
            int r3 = r3 * 3
            int r3 = r3 / 2
            int[] r1 = java.util.Arrays.copyOf(r1, r3)
            r8.f14778n = r1
        L_0x01b7:
            long[] r1 = r8.f14777m
            int r3 = r8.f14775k
            r1[r3] = r13
            int[] r1 = r8.f14778n
            int r4 = r8.j
            r1[r3] = r4
            int r3 = r3 + r7
            r8.f14775k = r3
        L_0x01c6:
            int r1 = r8.j
            int r1 = r1 + r7
            r8.j = r1
        L_0x01cb:
            r8 = r21
            r3 = 0
            r4 = 4
            goto L_0x0150
        L_0x01d0:
            r21 = r8
            com.google.android.gms.internal.ads.k0[] r1 = r0.f14357i
            int r2 = r1.length
            r3 = r21
        L_0x01d7:
            if (r3 >= r2) goto L_0x0205
            r4 = r1[r3]
            long[] r5 = r4.f14777m
            int r6 = r4.f14775k
            long[] r5 = java.util.Arrays.copyOf(r5, r6)
            r4.f14777m = r5
            int[] r5 = r4.f14778n
            int r6 = r4.f14775k
            int[] r5 = java.util.Arrays.copyOf(r5, r6)
            r4.f14778n = r5
            int r5 = r4.f14768c
            r6 = 1651965952(0x62770000, float:1.13908645E21)
            r5 = r5 & r6
            if (r5 != r6) goto L_0x0202
            com.google.android.gms.internal.ads.j0 r5 = r4.f14766a
            int r5 = r5.f14640f
            if (r5 == 0) goto L_0x0202
            int r5 = r4.f14775k
            if (r5 <= 0) goto L_0x0202
            r4.f14771f = r5
        L_0x0202:
            int r3 = r3 + 1
            goto L_0x01d7
        L_0x0205:
            r0.f14363p = r7
            com.google.android.gms.internal.ads.k0[] r1 = r0.f14357i
            int r1 = r1.length
            if (r1 != 0) goto L_0x021c
            com.google.android.gms.internal.ads.K r1 = r0.f14354f
            com.google.android.gms.internal.ads.M r2 = new com.google.android.gms.internal.ads.M
            long r3 = r0.f14356h
            r5 = 0
            r2.<init>(r3, r5)
            r1.t(r2)
        L_0x021a:
            r1 = 6
            goto L_0x022a
        L_0x021c:
            com.google.android.gms.internal.ads.K r1 = r0.f14354f
            com.google.android.gms.internal.ads.M r2 = new com.google.android.gms.internal.ads.M
            long r3 = r0.f14356h
            r5 = 2
            r2.<init>(r0, r3, r5)
            r1.t(r2)
            goto L_0x021a
        L_0x022a:
            r0.f14353e = r1
            long r1 = r0.f14360m
            r0.j = r1
            return r21
        L_0x0231:
            r21 = r8
            byte[] r2 = r13.f14189a
            r3 = r1
            com.google.android.gms.internal.ads.E r3 = (com.google.android.gms.internal.ads.E) r3
            r4 = r21
            r3.A(r2, r4, r14, r4)
            r13.j(r4)
            int r2 = r13.r()
            int r3 = r13.r()
            r6 = 829973609(0x31786469, float:3.6145826E-9)
            if (r2 != r6) goto L_0x0252
            r0.f14353e = r5
            r0.f14362o = r3
            return r4
        L_0x0252:
            com.google.android.gms.internal.ads.E r1 = (com.google.android.gms.internal.ads.E) r1
            long r1 = r1.f9409u
            long r5 = (long) r3
            long r1 = r1 + r5
            r0.j = r1
            return r4
        L_0x025b:
            long r2 = r0.f14360m
            int r4 = (r2 > r16 ? 1 : (r2 == r16 ? 0 : -1))
            if (r4 == 0) goto L_0x026a
            r4 = r1
            com.google.android.gms.internal.ads.E r4 = (com.google.android.gms.internal.ads.E) r4
            long r11 = r4.f9409u
            int r4 = (r11 > r2 ? 1 : (r11 == r2 ? 0 : -1))
            if (r4 != 0) goto L_0x026c
        L_0x026a:
            r4 = 0
            goto L_0x0270
        L_0x026c:
            r0.j = r2
            r4 = 0
            return r4
        L_0x0270:
            byte[] r2 = r13.f14189a
            r3 = r1
            com.google.android.gms.internal.ads.E r3 = (com.google.android.gms.internal.ads.E) r3
            r3.B(r2, r4, r6, r4)
            com.google.android.gms.internal.ads.E r1 = (com.google.android.gms.internal.ads.E) r1
            r1.f9411w = r4
            r13.j(r4)
            r5.getClass()
            int r2 = r13.r()
            r5.f3327b = r2
            int r2 = r13.r()
            r5.f3328c = r2
            int r2 = r13.r()
            int r3 = r5.f3327b
            r4 = 1179011410(0x46464952, float:12690.33)
            if (r3 != r4) goto L_0x029f
            r1.k(r6)
            r21 = 0
            return r21
        L_0x029f:
            if (r3 != r10) goto L_0x02a3
            if (r2 == r9) goto L_0x02a5
        L_0x02a3:
            r4 = 0
            goto L_0x02e3
        L_0x02a5:
            long r2 = r1.f9409u
            r0.f14360m = r2
            int r4 = r5.f3328c
            long r4 = (long) r4
            long r2 = r2 + r4
            long r2 = r2 + r18
            r0.f14361n = r2
            boolean r4 = r0.f14363p
            if (r4 != 0) goto L_0x02cf
            com.google.android.gms.internal.ads.i0 r4 = r0.f14355g
            r4.getClass()
            int r4 = r4.f14487b
            r4 = r4 & r15
            if (r4 == r15) goto L_0x02d1
            com.google.android.gms.internal.ads.K r2 = r0.f14354f
            com.google.android.gms.internal.ads.M r3 = new com.google.android.gms.internal.ads.M
            long r4 = r0.f14356h
            r8 = 0
            r3.<init>(r4, r8)
            r2.t(r3)
            r0.f14363p = r7
        L_0x02cf:
            r4 = 0
            goto L_0x02d8
        L_0x02d1:
            r4 = 4
            r0.f14353e = r4
            r0.j = r2
            r4 = 0
            return r4
        L_0x02d8:
            long r1 = r1.f9409u
            r5 = 12
            long r1 = r1 + r5
            r0.j = r1
            r1 = 6
            r0.f14353e = r1
            return r4
        L_0x02e3:
            long r1 = r1.f9409u
            int r3 = r5.f3328c
            long r5 = (long) r3
            long r1 = r1 + r5
            long r1 = r1 + r18
            r0.j = r1
            return r4
        L_0x02ee:
            r4 = r8
            r31 = r11
            r20 = r14
            int r2 = r0.f14359l
            int r2 = r2 + -4
            com.google.android.gms.internal.ads.fn r3 = new com.google.android.gms.internal.ads.fn
            r3.<init>((int) r2)
            byte[] r5 = r3.f14189a
            com.google.android.gms.internal.ads.E r1 = (com.google.android.gms.internal.ads.E) r1
            r1.A(r5, r4, r2, r4)
            com.google.android.gms.internal.ads.l0 r1 = com.google.android.gms.internal.ads.C1360l0.c(r9, r3)
            int r2 = r1.f14944b
            if (r2 != r9) goto L_0x03ea
            java.lang.Class<com.google.android.gms.internal.ads.i0> r2 = com.google.android.gms.internal.ads.C1230i0.class
            com.google.android.gms.internal.ads.g0 r2 = r1.b(r2)
            com.google.android.gms.internal.ads.i0 r2 = (com.google.android.gms.internal.ads.C1230i0) r2
            if (r2 == 0) goto L_0x03e2
            r0.f14355g = r2
            int r3 = r2.f14488c
            long r3 = (long) r3
            int r2 = r2.f14486a
            long r5 = (long) r2
            long r3 = r3 * r5
            r0.f14356h = r3
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            com.google.android.gms.internal.ads.bv r1 = r1.f14943a
            int r3 = r1.f13575u
            r4 = 0
            r5 = 0
        L_0x032b:
            if (r4 >= r3) goto L_0x03cd
            java.lang.Object r6 = r1.get(r4)
            com.google.android.gms.internal.ads.g0 r6 = (com.google.android.gms.internal.ads.C1142g0) r6
            int r8 = r6.a()
            r9 = 1819440243(0x6c727473, float:1.17243986E27)
            if (r8 != r9) goto L_0x03c7
            com.google.android.gms.internal.ads.l0 r6 = (com.google.android.gms.internal.ads.C1360l0) r6
            int r8 = r5 + 1
            java.lang.Class<com.google.android.gms.internal.ads.j0> r9 = com.google.android.gms.internal.ads.C1272j0.class
            com.google.android.gms.internal.ads.g0 r9 = r6.b(r9)
            com.google.android.gms.internal.ads.j0 r9 = (com.google.android.gms.internal.ads.C1272j0) r9
            java.lang.Class<com.google.android.gms.internal.ads.m0> r10 = com.google.android.gms.internal.ads.C1404m0.class
            com.google.android.gms.internal.ads.g0 r10 = r6.b(r10)
            com.google.android.gms.internal.ads.m0 r10 = (com.google.android.gms.internal.ads.C1404m0) r10
            java.lang.String r11 = "AviExtractor"
            if (r9 != 0) goto L_0x035b
            java.lang.String r5 = "Missing Stream Header"
            com.google.android.gms.internal.ads.Ih.M(r11, r5)
        L_0x0359:
            r10 = 0
            goto L_0x03c1
        L_0x035b:
            if (r10 != 0) goto L_0x0363
            java.lang.String r5 = "Missing Stream Format"
            com.google.android.gms.internal.ads.Ih.M(r11, r5)
            goto L_0x0359
        L_0x0363:
            int r11 = r9.f14636b
            long r11 = (long) r11
            r13 = 1000000(0xf4240, double:4.940656E-318)
            long r24 = r11 * r13
            int r11 = r9.f14637c
            long r11 = (long) r11
            java.math.RoundingMode r28 = java.math.RoundingMode.DOWN
            int r13 = r9.f14638d
            long r13 = (long) r13
            r26 = r11
            r22 = r13
            long r11 = com.google.android.gms.internal.ads.So.v(r22, r24, r26, r28)
            com.google.android.gms.internal.ads.WG r10 = r10.f15155a
            com.google.android.gms.internal.ads.yG r13 = new com.google.android.gms.internal.ads.yG
            r13.<init>(r10)
            r13.c(r5)
            int r14 = r9.f14639e
            if (r14 == 0) goto L_0x038b
            r13.f17742m = r14
        L_0x038b:
            java.lang.Class<com.google.android.gms.internal.ads.n0> r14 = com.google.android.gms.internal.ads.C1448n0.class
            com.google.android.gms.internal.ads.g0 r6 = r6.b(r14)
            com.google.android.gms.internal.ads.n0 r6 = (com.google.android.gms.internal.ads.C1448n0) r6
            if (r6 == 0) goto L_0x0399
            java.lang.String r6 = r6.f15324a
            r13.f17732b = r6
        L_0x0399:
            java.lang.String r6 = r10.f12553m
            int r6 = com.google.android.gms.internal.ads.O5.b(r6)
            if (r6 == r7) goto L_0x03a6
            r10 = r31
            if (r6 != r10) goto L_0x0359
            r6 = 2
        L_0x03a6:
            com.google.android.gms.internal.ads.K r10 = r0.f14354f
            com.google.android.gms.internal.ads.c0 r6 = r10.r(r5, r6)
            com.google.android.gms.internal.ads.WG r10 = new com.google.android.gms.internal.ads.WG
            r10.<init>(r13)
            r6.f(r10)
            long r13 = r0.f14356h
            long r10 = java.lang.Math.max(r13, r11)
            r0.f14356h = r10
            com.google.android.gms.internal.ads.k0 r10 = new com.google.android.gms.internal.ads.k0
            r10.<init>(r5, r9, r6)
        L_0x03c1:
            if (r10 == 0) goto L_0x03c6
            r2.add(r10)
        L_0x03c6:
            r5 = r8
        L_0x03c7:
            int r4 = r4 + 1
            r31 = 2
            goto L_0x032b
        L_0x03cd:
            r4 = 0
            com.google.android.gms.internal.ads.k0[] r1 = new com.google.android.gms.internal.ads.C1316k0[r4]
            java.lang.Object[] r1 = r2.toArray(r1)
            com.google.android.gms.internal.ads.k0[] r1 = (com.google.android.gms.internal.ads.C1316k0[]) r1
            r0.f14357i = r1
            com.google.android.gms.internal.ads.K r1 = r0.f14354f
            r1.q()
            r1 = r20
            r0.f14353e = r1
            return r4
        L_0x03e2:
            java.lang.String r1 = "AviHeader not found"
            r3 = 0
            com.google.android.gms.internal.ads.X5 r1 = com.google.android.gms.internal.ads.X5.a(r3, r1)
            throw r1
        L_0x03ea:
            r3 = 0
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r4 = "Unexpected header list type "
            r1.<init>(r4)
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            com.google.android.gms.internal.ads.X5 r1 = com.google.android.gms.internal.ads.X5.a(r3, r1)
            throw r1
        L_0x03fe:
            r5 = r12
            byte[] r2 = r13.f14189a
            com.google.android.gms.internal.ads.E r1 = (com.google.android.gms.internal.ads.E) r1
            r4 = 0
            r1.A(r2, r4, r6, r4)
            r13.j(r4)
            r5.getClass()
            int r1 = r13.r()
            r5.f3327b = r1
            int r1 = r13.r()
            r5.f3328c = r1
            int r1 = r5.f3327b
            if (r1 != r10) goto L_0x0441
            int r1 = r13.r()
            if (r1 != r9) goto L_0x042d
            int r1 = r5.f3328c
            r0.f14359l = r1
            r10 = 2
            r0.f14353e = r10
            r21 = 0
            return r21
        L_0x042d:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "hdrl expected, found: "
            r2.<init>(r3)
            r2.append(r1)
            java.lang.String r1 = r2.toString()
            r3 = 0
            com.google.android.gms.internal.ads.X5 r1 = com.google.android.gms.internal.ads.X5.a(r3, r1)
            throw r1
        L_0x0441:
            r3 = 0
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r4 = "LIST expected, found: "
            r2.<init>(r4)
            r2.append(r1)
            java.lang.String r1 = r2.toString()
            com.google.android.gms.internal.ads.X5 r1 = com.google.android.gms.internal.ads.X5.a(r3, r1)
            throw r1
        L_0x0455:
            boolean r2 = r29.c(r30)
            if (r2 == 0) goto L_0x0465
            com.google.android.gms.internal.ads.E r1 = (com.google.android.gms.internal.ads.E) r1
            r1.k(r6)
            r0.f14353e = r7
            r21 = 0
            return r21
        L_0x0465:
            java.lang.String r1 = "AVI Header List not found"
            com.google.android.gms.internal.ads.X5 r1 = com.google.android.gms.internal.ads.X5.a(r3, r1)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C1186h0.i(com.google.android.gms.internal.ads.J, Q3.z):int");
    }
}
