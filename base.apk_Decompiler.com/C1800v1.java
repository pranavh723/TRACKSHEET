package com.google.android.gms.internal.ads;

import B2.C0044k0;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.google.android.gms.internal.ads.v1  reason: case insensitive filesystem */
public final class C1800v1 implements I, W {

    /* renamed from: A  reason: collision with root package name */
    public int f17125A;

    /* renamed from: a  reason: collision with root package name */
    public final Q1 f17126a;

    /* renamed from: b  reason: collision with root package name */
    public final int f17127b;

    /* renamed from: c  reason: collision with root package name */
    public final C1128fn f17128c;

    /* renamed from: d  reason: collision with root package name */
    public final C1128fn f17129d;

    /* renamed from: e  reason: collision with root package name */
    public final C1128fn f17130e;

    /* renamed from: f  reason: collision with root package name */
    public final C1128fn f17131f;

    /* renamed from: g  reason: collision with root package name */
    public final ArrayDeque f17132g;

    /* renamed from: h  reason: collision with root package name */
    public final C1888x1 f17133h;

    /* renamed from: i  reason: collision with root package name */
    public final ArrayList f17134i;
    public C0960bv j;

    /* renamed from: k  reason: collision with root package name */
    public int f17135k;

    /* renamed from: l  reason: collision with root package name */
    public int f17136l;

    /* renamed from: m  reason: collision with root package name */
    public long f17137m;

    /* renamed from: n  reason: collision with root package name */
    public int f17138n;

    /* renamed from: o  reason: collision with root package name */
    public C1128fn f17139o;

    /* renamed from: p  reason: collision with root package name */
    public int f17140p;

    /* renamed from: q  reason: collision with root package name */
    public int f17141q;

    /* renamed from: r  reason: collision with root package name */
    public int f17142r;

    /* renamed from: s  reason: collision with root package name */
    public int f17143s;

    /* renamed from: t  reason: collision with root package name */
    public boolean f17144t;

    /* renamed from: u  reason: collision with root package name */
    public boolean f17145u;

    /* renamed from: v  reason: collision with root package name */
    public K f17146v;

    /* renamed from: w  reason: collision with root package name */
    public C1756u1[] f17147w;

    /* renamed from: x  reason: collision with root package name */
    public long[][] f17148x;

    /* renamed from: y  reason: collision with root package name */
    public int f17149y;

    /* renamed from: z  reason: collision with root package name */
    public long f17150z;

    public C1800v1() {
        this(Q1.f11464e, 16);
    }

    public final long a() {
        return this.f17150z;
    }

    public final boolean c(J j5) {
        C0960bv bvVar;
        C0876a0 u6 = Ih.u(j5, false, false);
        if (u6 != null) {
            bvVar = Mu.r(u6);
        } else {
            Ku ku = Mu.f10874s;
            bvVar = C0960bv.f13573v;
        }
        this.j = bvVar;
        if (u6 == null) {
            return true;
        }
        return false;
    }

    /* JADX WARNING: Removed duplicated region for block: B:30:0x006e  */
    /* JADX WARNING: Removed duplicated region for block: B:66:0x00fb  */
    /* JADX WARNING: Removed duplicated region for block: B:68:0x0101  */
    /* JADX WARNING: Removed duplicated region for block: B:72:0x00ec A[EDGE_INSN: B:72:0x00ec->B:64:0x00ec ?: BREAK  , SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.google.android.gms.internal.ads.V d(long r22) {
        /*
            r21 = this;
            r0 = r21
            r1 = r22
            com.google.android.gms.internal.ads.u1[] r3 = r0.f17147w
            int r4 = r3.length
            com.google.android.gms.internal.ads.X r5 = com.google.android.gms.internal.ads.X.f12659c
            if (r4 != 0) goto L_0x0011
            com.google.android.gms.internal.ads.V r1 = new com.google.android.gms.internal.ads.V
            r1.<init>(r5, r5)
            return r1
        L_0x0011:
            int r4 = r0.f17149y
            r6 = 0
            r7 = -1
            if (r4 == r7) goto L_0x005a
            r3 = r3[r4]
            com.google.android.gms.internal.ads.B1 r3 = r3.f16851b
            long[] r4 = r3.f8936f
            int r12 = com.google.android.gms.internal.ads.So.k(r4, r1, r6)
        L_0x0021:
            if (r12 < 0) goto L_0x002f
            int[] r13 = r3.f8937g
            r13 = r13[r12]
            r13 = r13 & 1
            if (r13 == 0) goto L_0x002c
            goto L_0x0030
        L_0x002c:
            int r12 = r12 + -1
            goto L_0x0021
        L_0x002f:
            r12 = r7
        L_0x0030:
            if (r12 != r7) goto L_0x0036
            int r12 = r3.a(r1)
        L_0x0036:
            if (r12 != r7) goto L_0x003e
            com.google.android.gms.internal.ads.V r1 = new com.google.android.gms.internal.ads.V
            r1.<init>(r5, r5)
            return r1
        L_0x003e:
            r13 = r4[r12]
            long[] r5 = r3.f8933c
            r15 = r5[r12]
            int r17 = (r13 > r1 ? 1 : (r13 == r1 ? 0 : -1))
            if (r17 >= 0) goto L_0x0060
            int r8 = r3.f8932b
            int r8 = r8 + r7
            if (r12 >= r8) goto L_0x0060
            int r1 = r3.a(r1)
            if (r1 == r7) goto L_0x0060
            if (r1 == r12) goto L_0x0060
            r2 = r4[r1]
            r8 = r5[r1]
            goto L_0x0067
        L_0x005a:
            r15 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            r13 = r1
        L_0x0060:
            r2 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r8 = -1
        L_0x0067:
            r1 = r6
            r4 = r15
        L_0x0069:
            com.google.android.gms.internal.ads.u1[] r12 = r0.f17147w
            int r15 = r12.length
            if (r1 >= r15) goto L_0x00ec
            int r15 = r0.f17149y
            if (r1 == r15) goto L_0x00d8
            r12 = r12[r1]
            com.google.android.gms.internal.ads.B1 r12 = r12.f16851b
            long[] r15 = r12.f8936f
            int r16 = com.google.android.gms.internal.ads.So.k(r15, r13, r6)
            r17 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
        L_0x0081:
            int[] r10 = r12.f8937g
            if (r16 < 0) goto L_0x0091
            r11 = r10[r16]
            r11 = r11 & 1
            if (r11 == 0) goto L_0x008e
            r11 = r16
            goto L_0x0092
        L_0x008e:
            int r16 = r16 + -1
            goto L_0x0081
        L_0x0091:
            r11 = r7
        L_0x0092:
            if (r11 != r7) goto L_0x0098
            int r11 = r12.a(r13)
        L_0x0098:
            long[] r6 = r12.f8933c
            if (r11 != r7) goto L_0x009f
            r22 = r8
            goto L_0x00a7
        L_0x009f:
            r22 = r8
            r7 = r6[r11]
            long r4 = java.lang.Math.min(r7, r4)
        L_0x00a7:
            int r7 = (r2 > r17 ? 1 : (r2 == r17 ? 0 : -1))
            if (r7 == 0) goto L_0x00d4
            r7 = 0
            int r8 = com.google.android.gms.internal.ads.So.k(r15, r2, r7)
        L_0x00b0:
            if (r8 < 0) goto L_0x00bd
            r9 = r10[r8]
            r9 = r9 & 1
            if (r9 == 0) goto L_0x00ba
        L_0x00b8:
            r9 = -1
            goto L_0x00bf
        L_0x00ba:
            int r8 = r8 + -1
            goto L_0x00b0
        L_0x00bd:
            r8 = -1
            goto L_0x00b8
        L_0x00bf:
            if (r8 != r9) goto L_0x00c5
            int r8 = r12.a(r2)
        L_0x00c5:
            if (r8 != r9) goto L_0x00ca
            r6 = r22
            goto L_0x00d2
        L_0x00ca:
            r10 = r6[r8]
            r7 = r22
            long r6 = java.lang.Math.min(r10, r7)
        L_0x00d2:
            r7 = r6
            goto L_0x00e2
        L_0x00d4:
            r7 = r22
            r9 = -1
            goto L_0x00e2
        L_0x00d8:
            r17 = r8
            r9 = r7
            r7 = r17
            r17 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
        L_0x00e2:
            int r1 = r1 + 1
            r19 = r7
            r7 = r9
            r8 = r19
            r6 = 0
            goto L_0x0069
        L_0x00ec:
            r7 = r8
            r17 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            com.google.android.gms.internal.ads.X r1 = new com.google.android.gms.internal.ads.X
            r1.<init>(r13, r4)
            int r4 = (r2 > r17 ? 1 : (r2 == r17 ? 0 : -1))
            if (r4 != 0) goto L_0x0101
            com.google.android.gms.internal.ads.V r2 = new com.google.android.gms.internal.ads.V
            r2.<init>(r1, r1)
            return r2
        L_0x0101:
            com.google.android.gms.internal.ads.X r4 = new com.google.android.gms.internal.ads.X
            r4.<init>(r2, r7)
            com.google.android.gms.internal.ads.V r2 = new com.google.android.gms.internal.ads.V
            r2.<init>(r1, r4)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C1800v1.d(long):com.google.android.gms.internal.ads.V");
    }

    public final void e(long j5, long j6) {
        this.f17132g.clear();
        this.f17138n = 0;
        this.f17140p = -1;
        this.f17141q = 0;
        this.f17142r = 0;
        this.f17143s = 0;
        this.f17144t = false;
        if (j5 != 0) {
            for (C1756u1 u1Var : this.f17147w) {
                B1 b12 = u1Var.f16851b;
                int k5 = So.k(b12.f8936f, j6, false);
                while (true) {
                    if (k5 < 0) {
                        k5 = -1;
                        break;
                    } else if ((b12.f8937g[k5] & 1) != 0) {
                        break;
                    } else {
                        k5--;
                    }
                }
                if (k5 == -1) {
                    k5 = b12.a(j6);
                }
                u1Var.f16854e = k5;
                C1010d0 d0Var = u1Var.f16853d;
                if (d0Var != null) {
                    d0Var.f13772b = false;
                    d0Var.f13773c = 0;
                }
            }
        } else if (this.f17135k != 3) {
            k();
        } else {
            C1888x1 x1Var = this.f17133h;
            x1Var.f17467a.clear();
            x1Var.f17468b = 0;
            this.f17134i.clear();
        }
    }

    public final void f(K k5) {
        if ((this.f17127b & 16) == 0) {
            k5 = new C0044k0(k5, this.f17126a);
        }
        this.f17146v = k5;
    }

    public final boolean g() {
        return true;
    }

    public final /* synthetic */ List h() {
        return this.j;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:100:0x0218, code lost:
        r2.f5280a = 0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:101:0x021d, code lost:
        r2.f5280a = r0.c() - ((long) (r7.f17469c - 12));
        r7.f17468b = 2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:102:0x022d, code lost:
        r29 = r6;
        r3 = r0.h();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:103:0x0235, code lost:
        if (r3 == -1) goto L_0x023b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:105:0x0239, code lost:
        if (r3 >= 8) goto L_0x023e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:106:0x023b, code lost:
        r3 = 0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:107:0x023e, code lost:
        r3 = r3 - 8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:108:0x0241, code lost:
        r2.f5280a = r3;
        r0 = r29;
        r7.f17468b = r0 ? 1 : 0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:10:0x0027, code lost:
        if (r8 == r6) goto L_0x01f9;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:110:0x024d, code lost:
        if (r2.f5280a != 0) goto L_0x0253;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:111:0x024f, code lost:
        k();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:112:0x0252, code lost:
        return r0 ? 1 : 0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:114:0x0256, code lost:
        r6 = r0.c();
        r4 = r1.f17140p;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:115:0x0260, code lost:
        if (r4 != -1) goto L_0x02da;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:116:0x0262, code lost:
        r4 = -1;
        r10 = -1;
        r11 = 0;
        r12 = true;
        r13 = true;
        r15 = Long.MAX_VALUE;
        r17 = Long.MAX_VALUE;
        r31 = Long.MAX_VALUE;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:117:0x027b, code lost:
        r8 = r1.f17147w;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:118:0x027e, code lost:
        if (r11 >= r8.length) goto L_0x02c4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:119:0x0280, code lost:
        r8 = r8[r11];
        r9 = r8.f16854e;
        r8 = r8.f16851b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:11:0x0029, code lost:
        r14 = r7.f17467a;
        r24 = 8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:120:0x0288, code lost:
        if (r9 != r8.f8932b) goto L_0x028d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:122:0x028d, code lost:
        r35 = r8.f8933c[r9];
        r3 = r1.f17148x;
        r8 = com.google.android.gms.internal.ads.So.f11890a;
        r8 = r3[r11][r9];
        r35 = r35 - r6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:123:0x029f, code lost:
        if (r35 < 0) goto L_0x02a5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:125:0x02a3, code lost:
        if (r35 < 262144) goto L_0x02a7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:126:0x02a5, code lost:
        r3 = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:127:0x02a7, code lost:
        r3 = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:128:0x02a8, code lost:
        if (r3 != false) goto L_0x02ad;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:129:0x02aa, code lost:
        if (r12 != false) goto L_0x02b3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0032, code lost:
        if (r8 == 2) goto L_0x0164;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:130:0x02ac, code lost:
        r12 = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:131:0x02ad, code lost:
        if (r3 != r12) goto L_0x02b9;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:133:0x02b1, code lost:
        if (r35 >= r31) goto L_0x02b9;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:134:0x02b3, code lost:
        r12 = r3;
        r17 = r8;
        r10 = r11;
        r31 = r35;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:136:0x02bb, code lost:
        if (r8 >= r15) goto L_0x028a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:137:0x02bd, code lost:
        r13 = r3;
        r15 = r8;
        r4 = r11;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:138:0x02c1, code lost:
        r11 = r11 + 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0034, code lost:
        r18 = r0.c();
        r7 = (int) ((r0.h() - r0.c()) - ((long) r7.f17469c));
        r11 = new com.google.android.gms.internal.ads.C1128fn(r7);
        r0.y(r11.f14189a, 0, r7);
        r0 = 0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:140:0x02c6, code lost:
        if (r15 == Long.MAX_VALUE) goto L_0x02d3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:141:0x02c8, code lost:
        if (r13 == false) goto L_0x02d3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:143:0x02d0, code lost:
        if (r17 < (r15 + 10485760)) goto L_0x02d3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:144:0x02d3, code lost:
        r4 = r10;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:145:0x02d4, code lost:
        r1.f17140p = r4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:146:0x02d7, code lost:
        if (r4 != -1) goto L_0x02da;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:147:0x02d9, code lost:
        return -1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:148:0x02da, code lost:
        r3 = r1.f17147w[r4];
        r4 = r3.f16852c;
        r8 = r3.f16854e;
        r9 = r3.f16851b;
        r11 = r9.f8933c[r8];
        r10 = r9.f8934d;
        r13 = r10[r8];
        r31 = r5;
        r6 = (r11 - r6) + ((long) r1.f17141q);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:149:0x02fb, code lost:
        if (r6 < 0) goto L_0x0301;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:151:0x02ff, code lost:
        if (r6 < 262144) goto L_0x0305;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:153:0x0305, code lost:
        r2 = r3.f16850a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:154:0x030a, code lost:
        if (r2.f17694h != 1) goto L_0x0310;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:155:0x030c, code lost:
        r6 = r6 + 8;
        r13 = r13 - 8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:156:0x0310, code lost:
        r0.x((int) r6);
        r5 = r2.f17693g;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:157:0x031e, code lost:
        if (java.util.Objects.equals(r5.f12553m, "video/avc") != false) goto L_0x0327;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:158:0x0320, code lost:
        java.util.Objects.equals(r5.f12553m, "video/hevc");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:159:0x0327, code lost:
        r1.f17144t = true;
        r2 = r2.f17696k;
        r6 = r3.f16853d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0057, code lost:
        if (r0 >= r14.size()) goto L_0x015d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:160:0x032e, code lost:
        if (r2 == 0) goto L_0x03c7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:161:0x0330, code lost:
        r7 = r1.f17129d;
        r12 = r7.f14189a;
        r12[0] = 0;
        r12[1] = 0;
        r12[2] = 0;
        r11 = 4 - r2;
        r13 = r13 + r11;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:163:0x0343, code lost:
        if (r1.f17142r >= r13) goto L_0x03c4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:164:0x0345, code lost:
        r14 = r1.f17143s;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:165:0x0347, code lost:
        if (r14 != 0) goto L_0x03ad;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:167:0x034b, code lost:
        if (r1.f17144t != false) goto L_0x0366;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:168:0x034d, code lost:
        r16 = r2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:169:0x0359, code lost:
        if ((com.google.android.gms.internal.ads.Ih.m(r5) + r2) > (r10[r8] - r1.f17141q)) goto L_0x0362;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0059, code lost:
        r7 = (com.google.android.gms.internal.ads.C1844w1) r14.get(r0);
        r11.j((int) (r7.f17326a - r18));
        r11.k(r5);
        r12 = r11.r();
        r13 = java.nio.charset.StandardCharsets.UTF_8;
        r8 = r11.b(r12, r13);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:170:0x035b, code lost:
        r2 = com.google.android.gms.internal.ads.Ih.m(r5);
        r14 = r16 + r2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:171:0x0362, code lost:
        r14 = r16;
        r2 = 0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:172:0x0366, code lost:
        r16 = r2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:173:0x0369, code lost:
        r0.y(r12, r11, r14);
        r1.f17141q += r14;
        r7.j(0);
        r15 = r7.q();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:174:0x0379, code lost:
        if (r15 < 0) goto L_0x03a5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:175:0x037b, code lost:
        r1.f17143s = r15 - r2;
        r15 = r1.f17128c;
        r15.j(0);
        r14 = r31;
        r4.d(r14, r15);
        r1.f17142r += r14;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:176:0x038d, code lost:
        if (r2 <= 0) goto L_0x03a0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:177:0x038f, code lost:
        r4.d(r2, r7);
        r1.f17142r += r2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:178:0x039b, code lost:
        if (com.google.android.gms.internal.ads.Ih.T(r12, r2, r5) == false) goto L_0x03a0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:179:0x039d, code lost:
        r1.f17144t = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x0078, code lost:
        switch(r8.hashCode()) {
            case -1711564334: goto L_0x00a4;
            case -1332107749: goto L_0x009a;
            case -1251387154: goto L_0x0090;
            case -830665521: goto L_0x0086;
            case 1760745220: goto L_0x007c;
            default: goto L_0x007b;
        };
     */
    /* JADX WARNING: Code restructure failed: missing block: B:180:0x03a0, code lost:
        r2 = r16;
        r31 = 4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:182:0x03ac, code lost:
        throw com.google.android.gms.internal.ads.X5.a((java.lang.RuntimeException) null, "Invalid NAL length");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:183:0x03ad, code lost:
        r16 = r2;
        r14 = r4.c(r0, r14, false);
        r1.f17141q += r14;
        r1.f17142r += r14;
        r1.f17143s -= r14;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:184:0x03c4, code lost:
        r39 = r13;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:186:0x03cf, code lost:
        if ("audio/ac4".equals(r5.f12553m) == false) goto L_0x03e5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:188:0x03d3, code lost:
        if (r1.f17142r != 0) goto L_0x03e2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:189:0x03d5, code lost:
        com.google.android.gms.internal.ads.C1766uB.o(r13, r14);
        r5 = 7;
        r4.d(7, r14);
        r1.f17142r += 7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:190:0x03e2, code lost:
        r5 = 7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:191:0x03e3, code lost:
        r13 = r13 + r5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:192:0x03e5, code lost:
        if (r6 == null) goto L_0x03ea;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:193:0x03e7, code lost:
        r6.c(r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:194:0x03ea, code lost:
        r2 = r1.f17142r;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:195:0x03ec, code lost:
        if (r2 >= r13) goto L_0x03c4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:196:0x03ee, code lost:
        r2 = r4.c(r0, r13 - r2, false);
        r1.f17141q += r2;
        r1.f17142r += r2;
        r1.f17143s -= r2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:197:0x0405, code lost:
        r36 = r9.f8936f[r8];
        r0 = r9.f8937g[r8];
     */
    /* JADX WARNING: Code restructure failed: missing block: B:198:0x040f, code lost:
        if (r1.f17144t != false) goto L_0x0414;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:199:0x0411, code lost:
        r0 = r0 | 67108864;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0082, code lost:
        if (r8.equals("Super_SlowMotion_BGM") == false) goto L_0x00ae;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:200:0x0414, code lost:
        r38 = r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:201:0x0416, code lost:
        if (r6 == null) goto L_0x043a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:202:0x0418, code lost:
        r35 = r6;
        r37 = r36;
        r36 = r4;
        r35.b(r36, r37, r38, r39, 0, (com.google.android.gms.internal.ads.C0921b0) null);
        r2 = r35;
        r0 = r36;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:203:0x0433, code lost:
        if ((r8 + 1) != r9.f8932b) goto L_0x0446;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:204:0x0435, code lost:
        r2.a(r0, (com.google.android.gms.internal.ads.C0921b0) null);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:205:0x043a, code lost:
        r4.e(r36, r38, r39, 0, (com.google.android.gms.internal.ads.C0921b0) null);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:206:0x0446, code lost:
        r3.f16854e++;
        r1.f17140p = -1;
        r1.f17141q = 0;
        r1.f17142r = 0;
        r1.f17143s = 0;
        r1.f17144t = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:207:0x0458, code lost:
        return 0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:208:0x0459, code lost:
        r2.f5280a = r11;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:209:0x045b, code lost:
        return 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x0084, code lost:
        r8 = 2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:210:0x045c, code lost:
        r3 = r1.f17137m - ((long) r1.f17138n);
        r6 = r0.c() + r3;
        r9 = r1.f17139o;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:211:0x046a, code lost:
        if (r9 == null) goto L_0x04d1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:212:0x046c, code lost:
        r0.y(r9.f14189a, r1.f17138n, (int) r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:213:0x0479, code lost:
        if (r1.f17136l != 1718909296) goto L_0x04b8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:214:0x047b, code lost:
        r1.f17145u = true;
        r9.j(8);
        r3 = r9.q();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:215:0x048d, code lost:
        if (r3 == 1751476579) goto L_0x0495;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:216:0x048f, code lost:
        if (r3 == 1903435808) goto L_0x0493;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:217:0x0491, code lost:
        r3 = 0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:218:0x0493, code lost:
        r3 = 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:219:0x0495, code lost:
        r3 = 2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:220:0x0496, code lost:
        if (r3 == 0) goto L_0x0499;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:221:0x0499, code lost:
        r9.k(4);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:223:0x04a1, code lost:
        if (r9.o() <= 0) goto L_0x04b3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:224:0x04a3, code lost:
        r3 = r9.q();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:225:0x04a7, code lost:
        if (r3 == 1751476579) goto L_0x04af;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:226:0x04a9, code lost:
        if (r3 == 1903435808) goto L_0x04ad;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:227:0x04ab, code lost:
        r3 = 0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:228:0x04ad, code lost:
        r3 = 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:229:0x04af, code lost:
        r3 = 2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x008c, code lost:
        if (r8.equals("Super_SlowMotion_Deflickering_On") == false) goto L_0x00ae;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:230:0x04b0, code lost:
        if (r3 == 0) goto L_0x049d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:231:0x04b3, code lost:
        r3 = 0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:232:0x04b4, code lost:
        r1.f17125A = r3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:233:0x04b6, code lost:
        r9 = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:235:0x04bc, code lost:
        if (r8.isEmpty() != false) goto L_0x04b6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:236:0x04be, code lost:
        ((com.google.android.gms.internal.ads.C0909ap) r8.peek()).f13309d.add(new com.google.android.gms.internal.ads.C1174gp(r1.f17136l, r9));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:238:0x04d3, code lost:
        if (r1.f17145u != false) goto L_0x04df;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x008e, code lost:
        r8 = r5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:240:0x04da, code lost:
        if (r1.f17136l != 1835295092) goto L_0x04df;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:241:0x04dc, code lost:
        r1.f17125A = 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:243:0x04e1, code lost:
        if (r3 >= 262144) goto L_0x04e8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:244:0x04e3, code lost:
        r0.x((int) r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:245:0x04e8, code lost:
        r2.f5280a = r0.c() + r3;
        r9 = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:246:0x04f0, code lost:
        l(r6);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:247:0x04f3, code lost:
        if (r9 == false) goto L_0x0006;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:249:0x04f8, code lost:
        if (r1.f17135k == 2) goto L_0x0006;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:250:0x04fa, code lost:
        return 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x0096, code lost:
        if (r8.equals("Super_SlowMotion_Data") == false) goto L_0x00ae;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x0098, code lost:
        r8 = r6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:0x00a0, code lost:
        if (r8.equals("Super_SlowMotion_Edit_Data") == false) goto L_0x00ae;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:0x00a2, code lost:
        r8 = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:31:0x00aa, code lost:
        if (r8.equals("SlowMotion_Data") == false) goto L_0x00ae;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:32:0x00ac, code lost:
        r8 = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:33:0x00ae, code lost:
        r8 = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:34:0x00b0, code lost:
        if (r8 == false) goto L_0x00ce;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:35:0x00b2, code lost:
        if (r8 == r6) goto L_0x00cb;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:36:0x00b4, code lost:
        if (r8 == true) goto L_0x00c8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:37:0x00b6, code lost:
        if (r8 == true) goto L_0x00c5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:38:0x00b8, code lost:
        if (r8 != r5) goto L_0x00bd;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:392:?, code lost:
        return r0 ? 1 : 0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:39:0x00ba, code lost:
        r9 = 2820;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:41:0x00c4, code lost:
        throw com.google.android.gms.internal.ads.X5.a((java.lang.RuntimeException) null, "Invalid SEF name");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:42:0x00c5, code lost:
        r9 = 2819;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:43:0x00c8, code lost:
        r9 = 2817;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:44:0x00cb, code lost:
        r9 = 2816;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:45:0x00ce, code lost:
        r9 = 2192;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:46:0x00cf, code lost:
        r7 = r7.f17327b - (r12 + 8);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:47:0x00d4, code lost:
        if (r9 == 2192) goto L_0x00ed;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:49:0x00d8, code lost:
        if (r9 == 2816) goto L_0x0159;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:4:0x0015, code lost:
        r10 = 2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:51:0x00dc, code lost:
        if (r9 == 2817) goto L_0x0159;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:53:0x00e0, code lost:
        if (r9 == 2819) goto L_0x0159;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:55:0x00e4, code lost:
        if (r9 != 2820) goto L_0x00e7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:57:0x00ec, code lost:
        throw new java.lang.IllegalStateException();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:58:0x00ed, code lost:
        r9 = new java.util.ArrayList();
        r7 = com.google.android.gms.internal.ads.C1888x1.f17466e.g(r11.b(r7, r13));
        r12 = 0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:5:0x0019, code lost:
        if (r7 == r6) goto L_0x045c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:60:0x0101, code lost:
        if (r12 >= r7.size()) goto L_0x0151;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:61:0x0103, code lost:
        r8 = com.google.android.gms.internal.ads.C1888x1.f17465d.g((java.lang.CharSequence) r7.get(r12));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:62:0x0113, code lost:
        if (r8.size() != 3) goto L_0x014b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:65:?, code lost:
        r9.add(new com.google.android.gms.internal.ads.U0(r6 << (java.lang.Integer.parseInt((java.lang.String) r8.get(2)) - 1), java.lang.Long.parseLong((java.lang.String) r8.get(0)), java.lang.Long.parseLong((java.lang.String) r8.get(r6))));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:66:0x0142, code lost:
        r12 = r12 + r6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:67:0x0144, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:69:0x014a, code lost:
        throw com.google.android.gms.internal.ads.X5.a(r0, (java.lang.String) null);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:71:0x0150, code lost:
        throw com.google.android.gms.internal.ads.X5.a((java.lang.RuntimeException) null, (java.lang.String) null);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:72:0x0151, code lost:
        r3.add(new com.google.android.gms.internal.ads.V0(r9));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:73:0x0159, code lost:
        r0 = r0 + (r6 ? 1 : 0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:74:0x015d, code lost:
        r2.f5280a = 0;
        r0 = r6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:75:0x0164, code lost:
        r8 = r0.h();
        r3 = r7.f17469c - 20;
        r5 = new com.google.android.gms.internal.ads.C1128fn(r3);
        r0.y(r5.f14189a, 0, r3);
        r0 = 0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:77:0x017a, code lost:
        if (r0 >= (r3 / 12)) goto L_0x01dc;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:78:0x017c, code lost:
        r5.k(r10);
        r11 = r5.f14189a;
        r12 = r5.f14190b;
        r13 = r12 + 1;
        r5.f14190b = r13;
        r29 = r6;
        r5.f14190b = r12 + r10;
        r6 = (short) ((r11[r12] & 255) | ((r11[r13] & 255) << 8));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:79:0x0198, code lost:
        if (r6 == 2192) goto L_0x01b5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:7:0x001d, code lost:
        if (r7 == 2) goto L_0x0256;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:81:0x019c, code lost:
        if (r6 == 2816) goto L_0x01b5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:83:0x01a0, code lost:
        if (r6 == 2817) goto L_0x01b0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:85:0x01a6, code lost:
        if (r6 == 2819) goto L_0x01ba;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:86:0x01a8, code lost:
        if (r6 == 2820) goto L_0x01ba;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:87:0x01aa, code lost:
        r5.k(r24);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x001f, code lost:
        r3 = r1.f17134i;
        r7 = r1.f17133h;
        r8 = r7.f17468b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:91:0x01ba, code lost:
        r14.add(new com.google.android.gms.internal.ads.C1844w1((r8 - ((long) r7.f17469c)) - ((long) r5.r()), r5.r()));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:92:0x01d4, code lost:
        r0 = r0 + 1;
        r6 = r29;
        r10 = 2;
        r24 = 8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:93:0x01dc, code lost:
        r29 = r6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:94:0x01e2, code lost:
        if (r14.isEmpty() == false) goto L_0x01eb;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:95:0x01e4, code lost:
        r2.f5280a = 0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:96:0x01e8, code lost:
        r0 = r29;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:97:0x01eb, code lost:
        r7.f17468b = 3;
        r2.f5280a = ((com.google.android.gms.internal.ads.C1844w1) r14.get(0)).f17326a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:98:0x01f9, code lost:
        r29 = r6;
        r3 = new com.google.android.gms.internal.ads.C1128fn(8);
        r0.y(r3.f14189a, 0, 8);
        r7.f17469c = r3.r() + 8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:99:0x0216, code lost:
        if (r3.q() == 1397048916) goto L_0x021d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0025, code lost:
        if (r8 == 0) goto L_0x022d;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int i(com.google.android.gms.internal.ads.J r44, Q3.z r45) {
        /*
            r43 = this;
            r1 = r43
            r0 = r44
            r2 = r45
        L_0x0006:
            r5 = 4
            r6 = 1
        L_0x0008:
            int r7 = r1.f17135k
            java.util.ArrayDeque r8 = r1.f17132g
            r9 = 0
            com.google.android.gms.internal.ads.fn r14 = r1.f17130e
            r15 = -1
            r17 = r15
            if (r7 == 0) goto L_0x04fc
            r10 = 2
            r19 = 262144(0x40000, double:1.295163E-318)
            if (r7 == r6) goto L_0x045c
            r21 = 8
            if (r7 == r10) goto L_0x0256
            java.util.ArrayList r3 = r1.f17134i
            com.google.android.gms.internal.ads.x1 r7 = r1.f17133h
            int r8 = r7.f17468b
            if (r8 == 0) goto L_0x022d
            if (r8 == r6) goto L_0x01f9
            java.util.ArrayList r14 = r7.f17467a
            r23 = -1
            r24 = 8
            r15 = 2192(0x890, float:3.072E-42)
            r4 = 3
            if (r8 == r10) goto L_0x0164
            long r18 = r0.c()
            long r20 = r0.h()
            long r27 = r0.c()
            long r20 = r20 - r27
            int r7 = r7.f17469c
            long r7 = (long) r7
            com.google.android.gms.internal.ads.fn r11 = new com.google.android.gms.internal.ads.fn
            long r7 = r20 - r7
            int r7 = (int) r7
            r11.<init>((int) r7)
            byte[] r8 = r11.f14189a
            r0.y(r8, r9, r7)
            r0 = r9
        L_0x0053:
            int r7 = r14.size()
            if (r0 >= r7) goto L_0x015d
            java.lang.Object r7 = r14.get(r0)
            com.google.android.gms.internal.ads.w1 r7 = (com.google.android.gms.internal.ads.C1844w1) r7
            long r12 = r7.f17326a
            long r12 = r12 - r18
            int r12 = (int) r12
            r11.j(r12)
            r11.k(r5)
            int r12 = r11.r()
            java.nio.charset.Charset r13 = java.nio.charset.StandardCharsets.UTF_8
            java.lang.String r8 = r11.b(r12, r13)
            int r20 = r8.hashCode()
            switch(r20) {
                case -1711564334: goto L_0x00a4;
                case -1332107749: goto L_0x009a;
                case -1251387154: goto L_0x0090;
                case -830665521: goto L_0x0086;
                case 1760745220: goto L_0x007c;
                default: goto L_0x007b;
            }
        L_0x007b:
            goto L_0x00ae
        L_0x007c:
            java.lang.String r9 = "Super_SlowMotion_BGM"
            boolean r8 = r8.equals(r9)
            if (r8 == 0) goto L_0x00ae
            r8 = r10
            goto L_0x00b0
        L_0x0086:
            java.lang.String r9 = "Super_SlowMotion_Deflickering_On"
            boolean r8 = r8.equals(r9)
            if (r8 == 0) goto L_0x00ae
            r8 = r5
            goto L_0x00b0
        L_0x0090:
            java.lang.String r9 = "Super_SlowMotion_Data"
            boolean r8 = r8.equals(r9)
            if (r8 == 0) goto L_0x00ae
            r8 = r6
            goto L_0x00b0
        L_0x009a:
            java.lang.String r9 = "Super_SlowMotion_Edit_Data"
            boolean r8 = r8.equals(r9)
            if (r8 == 0) goto L_0x00ae
            r8 = r4
            goto L_0x00b0
        L_0x00a4:
            java.lang.String r9 = "SlowMotion_Data"
            boolean r8 = r8.equals(r9)
            if (r8 == 0) goto L_0x00ae
            r8 = 0
            goto L_0x00b0
        L_0x00ae:
            r8 = r23
        L_0x00b0:
            if (r8 == 0) goto L_0x00ce
            if (r8 == r6) goto L_0x00cb
            if (r8 == r10) goto L_0x00c8
            if (r8 == r4) goto L_0x00c5
            if (r8 != r5) goto L_0x00bd
            r9 = 2820(0xb04, float:3.952E-42)
            goto L_0x00cf
        L_0x00bd:
            java.lang.String r0 = "Invalid SEF name"
            r2 = 0
            com.google.android.gms.internal.ads.X5 r0 = com.google.android.gms.internal.ads.X5.a(r2, r0)
            throw r0
        L_0x00c5:
            r9 = 2819(0xb03, float:3.95E-42)
            goto L_0x00cf
        L_0x00c8:
            r9 = 2817(0xb01, float:3.947E-42)
            goto L_0x00cf
        L_0x00cb:
            r9 = 2816(0xb00, float:3.946E-42)
            goto L_0x00cf
        L_0x00ce:
            r9 = r15
        L_0x00cf:
            int r12 = r12 + 8
            int r7 = r7.f17327b
            int r7 = r7 - r12
            if (r9 == r15) goto L_0x00ed
            r8 = 2816(0xb00, float:3.946E-42)
            if (r9 == r8) goto L_0x0159
            r7 = 2817(0xb01, float:3.947E-42)
            if (r9 == r7) goto L_0x0159
            r7 = 2819(0xb03, float:3.95E-42)
            if (r9 == r7) goto L_0x0159
            r7 = 2820(0xb04, float:3.952E-42)
            if (r9 != r7) goto L_0x00e7
            goto L_0x0159
        L_0x00e7:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            r0.<init>()
            throw r0
        L_0x00ed:
            java.util.ArrayList r9 = new java.util.ArrayList
            r9.<init>()
            java.lang.String r7 = r11.b(r7, r13)
            com.google.android.gms.internal.ads.iq r12 = com.google.android.gms.internal.ads.C1888x1.f17466e
            java.util.List r7 = r12.g(r7)
            r12 = 0
        L_0x00fd:
            int r13 = r7.size()
            if (r12 >= r13) goto L_0x0151
            java.lang.Object r13 = r7.get(r12)
            java.lang.CharSequence r13 = (java.lang.CharSequence) r13
            com.google.android.gms.internal.ads.iq r8 = com.google.android.gms.internal.ads.C1888x1.f17465d
            java.util.List r8 = r8.g(r13)
            int r13 = r8.size()
            if (r13 != r4) goto L_0x014b
            r13 = 0
            java.lang.Object r21 = r8.get(r13)     // Catch:{ NumberFormatException -> 0x0144 }
            java.lang.String r21 = (java.lang.String) r21     // Catch:{ NumberFormatException -> 0x0144 }
            long r31 = java.lang.Long.parseLong(r21)     // Catch:{ NumberFormatException -> 0x0144 }
            java.lang.Object r13 = r8.get(r6)     // Catch:{ NumberFormatException -> 0x0144 }
            java.lang.String r13 = (java.lang.String) r13     // Catch:{ NumberFormatException -> 0x0144 }
            long r33 = java.lang.Long.parseLong(r13)     // Catch:{ NumberFormatException -> 0x0144 }
            java.lang.Object r8 = r8.get(r10)     // Catch:{ NumberFormatException -> 0x0144 }
            java.lang.String r8 = (java.lang.String) r8     // Catch:{ NumberFormatException -> 0x0144 }
            int r8 = java.lang.Integer.parseInt(r8)     // Catch:{ NumberFormatException -> 0x0144 }
            int r8 = r8 + -1
            int r30 = r6 << r8
            com.google.android.gms.internal.ads.U0 r29 = new com.google.android.gms.internal.ads.U0     // Catch:{ NumberFormatException -> 0x0144 }
            r29.<init>(r30, r31, r33)     // Catch:{ NumberFormatException -> 0x0144 }
            r8 = r29
            r9.add(r8)     // Catch:{ NumberFormatException -> 0x0144 }
            int r12 = r12 + r6
            goto L_0x00fd
        L_0x0144:
            r0 = move-exception
            r2 = 0
            com.google.android.gms.internal.ads.X5 r0 = com.google.android.gms.internal.ads.X5.a(r0, r2)
            throw r0
        L_0x014b:
            r2 = 0
            com.google.android.gms.internal.ads.X5 r0 = com.google.android.gms.internal.ads.X5.a(r2, r2)
            throw r0
        L_0x0151:
            com.google.android.gms.internal.ads.V0 r7 = new com.google.android.gms.internal.ads.V0
            r7.<init>(r9)
            r3.add(r7)
        L_0x0159:
            int r0 = r0 + r6
            r9 = 0
            goto L_0x0053
        L_0x015d:
            r7 = 0
            r2.f5280a = r7
            r0 = r6
            goto L_0x0247
        L_0x0164:
            long r8 = r0.h()
            int r3 = r7.f17469c
            int r3 = r3 + -20
            com.google.android.gms.internal.ads.fn r5 = new com.google.android.gms.internal.ads.fn
            r5.<init>((int) r3)
            byte[] r11 = r5.f14189a
            r13 = 0
            r0.y(r11, r13, r3)
            r0 = 0
        L_0x0178:
            int r11 = r3 / 12
            if (r0 >= r11) goto L_0x01dc
            r5.k(r10)
            byte[] r11 = r5.f14189a
            int r12 = r5.f14190b
            int r13 = r12 + 1
            r5.f14190b = r13
            r29 = r6
            byte r6 = r11[r12]
            r6 = r6 & 255(0xff, float:3.57E-43)
            int r12 = r12 + r10
            r5.f14190b = r12
            byte r11 = r11[r13]
            r11 = r11 & 255(0xff, float:3.57E-43)
            int r11 = r11 << 8
            r6 = r6 | r11
            short r6 = (short) r6
            if (r6 == r15) goto L_0x01b5
            r11 = 2816(0xb00, float:3.946E-42)
            if (r6 == r11) goto L_0x01b5
            r12 = 2817(0xb01, float:3.947E-42)
            if (r6 == r12) goto L_0x01b0
            r13 = 2819(0xb03, float:3.95E-42)
            r11 = 2820(0xb04, float:3.952E-42)
            if (r6 == r13) goto L_0x01ba
            if (r6 == r11) goto L_0x01ba
            r6 = r24
            r5.k(r6)
            goto L_0x01d4
        L_0x01b0:
            r11 = 2820(0xb04, float:3.952E-42)
        L_0x01b2:
            r13 = 2819(0xb03, float:3.95E-42)
            goto L_0x01ba
        L_0x01b5:
            r11 = 2820(0xb04, float:3.952E-42)
            r12 = 2817(0xb01, float:3.947E-42)
            goto L_0x01b2
        L_0x01ba:
            int r6 = r7.f17469c
            long r11 = (long) r6
            long r11 = r8 - r11
            int r6 = r5.r()
            r17 = r11
            long r10 = (long) r6
            int r6 = r5.r()
            com.google.android.gms.internal.ads.w1 r12 = new com.google.android.gms.internal.ads.w1
            long r10 = r17 - r10
            r12.<init>(r10, r6)
            r14.add(r12)
        L_0x01d4:
            int r0 = r0 + 1
            r6 = r29
            r10 = 2
            r24 = 8
            goto L_0x0178
        L_0x01dc:
            r29 = r6
            boolean r0 = r14.isEmpty()
            if (r0 == 0) goto L_0x01eb
            r5 = 0
            r2.f5280a = r5
        L_0x01e8:
            r0 = r29
            goto L_0x0247
        L_0x01eb:
            r7.f17468b = r4
            r13 = 0
            java.lang.Object r0 = r14.get(r13)
            com.google.android.gms.internal.ads.w1 r0 = (com.google.android.gms.internal.ads.C1844w1) r0
            long r3 = r0.f17326a
            r2.f5280a = r3
            goto L_0x01e8
        L_0x01f9:
            r29 = r6
            r13 = r9
            com.google.android.gms.internal.ads.fn r3 = new com.google.android.gms.internal.ads.fn
            r6 = 8
            r3.<init>((int) r6)
            byte[] r4 = r3.f14189a
            r0.y(r4, r13, r6)
            int r4 = r3.r()
            int r4 = r4 + r6
            r7.f17469c = r4
            int r3 = r3.q()
            r4 = 1397048916(0x53454654, float:8.4728847E11)
            if (r3 == r4) goto L_0x021d
            r5 = 0
            r2.f5280a = r5
            goto L_0x01e8
        L_0x021d:
            long r3 = r0.c()
            int r0 = r7.f17469c
            int r0 = r0 + -12
            long r5 = (long) r0
            long r3 = r3 - r5
            r2.f5280a = r3
            r0 = 2
            r7.f17468b = r0
            goto L_0x01e8
        L_0x022d:
            r29 = r6
            long r3 = r0.h()
            int r0 = (r3 > r17 ? 1 : (r3 == r17 ? 0 : -1))
            if (r0 == 0) goto L_0x023b
            int r0 = (r3 > r21 ? 1 : (r3 == r21 ? 0 : -1))
            if (r0 >= 0) goto L_0x023e
        L_0x023b:
            r3 = 0
            goto L_0x0241
        L_0x023e:
            r5 = -8
            long r3 = r3 + r5
        L_0x0241:
            r2.f5280a = r3
            r0 = r29
            r7.f17468b = r0
        L_0x0247:
            long r2 = r2.f5280a
            r25 = 0
            int r2 = (r2 > r25 ? 1 : (r2 == r25 ? 0 : -1))
            if (r2 != 0) goto L_0x0253
            r1.k()
            return r0
        L_0x0253:
            r11 = r0
            goto L_0x04fb
        L_0x0256:
            r23 = -1
            long r6 = r0.c()
            int r4 = r1.f17140p
            r8 = r23
            if (r4 != r8) goto L_0x02da
            r4 = -1
            r10 = -1
            r11 = 0
            r12 = 1
            r13 = 1
            r15 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            r17 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            r31 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            r33 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
        L_0x027b:
            com.google.android.gms.internal.ads.u1[] r8 = r1.f17147w
            int r9 = r8.length
            if (r11 >= r9) goto L_0x02c4
            r8 = r8[r11]
            int r9 = r8.f16854e
            com.google.android.gms.internal.ads.B1 r8 = r8.f16851b
            int r3 = r8.f8932b
            if (r9 != r3) goto L_0x028d
        L_0x028a:
            r29 = 1
            goto L_0x02c1
        L_0x028d:
            long[] r3 = r8.f8933c
            r35 = r3[r9]
            long[][] r3 = r1.f17148x
            int r8 = com.google.android.gms.internal.ads.So.f11890a
            r3 = r3[r11]
            r8 = r3[r9]
            long r35 = r35 - r6
            r25 = 0
            int r3 = (r35 > r25 ? 1 : (r35 == r25 ? 0 : -1))
            if (r3 < 0) goto L_0x02a5
            int r3 = (r35 > r19 ? 1 : (r35 == r19 ? 0 : -1))
            if (r3 < 0) goto L_0x02a7
        L_0x02a5:
            r3 = 1
            goto L_0x02a8
        L_0x02a7:
            r3 = 0
        L_0x02a8:
            if (r3 != 0) goto L_0x02ad
            if (r12 != 0) goto L_0x02b3
            r12 = 0
        L_0x02ad:
            if (r3 != r12) goto L_0x02b9
            int r24 = (r35 > r31 ? 1 : (r35 == r31 ? 0 : -1))
            if (r24 >= 0) goto L_0x02b9
        L_0x02b3:
            r12 = r3
            r17 = r8
            r10 = r11
            r31 = r35
        L_0x02b9:
            int r24 = (r8 > r15 ? 1 : (r8 == r15 ? 0 : -1))
            if (r24 >= 0) goto L_0x028a
            r13 = r3
            r15 = r8
            r4 = r11
            goto L_0x028a
        L_0x02c1:
            int r11 = r11 + 1
            goto L_0x027b
        L_0x02c4:
            int r3 = (r15 > r33 ? 1 : (r15 == r33 ? 0 : -1))
            if (r3 == 0) goto L_0x02d3
            if (r13 == 0) goto L_0x02d3
            r8 = 10485760(0xa00000, double:5.180654E-317)
            long r15 = r15 + r8
            int r3 = (r17 > r15 ? 1 : (r17 == r15 ? 0 : -1))
            if (r3 < 0) goto L_0x02d3
            goto L_0x02d4
        L_0x02d3:
            r4 = r10
        L_0x02d4:
            r1.f17140p = r4
            r8 = -1
            if (r4 != r8) goto L_0x02da
            return r8
        L_0x02da:
            com.google.android.gms.internal.ads.u1[] r3 = r1.f17147w
            r3 = r3[r4]
            com.google.android.gms.internal.ads.c0 r4 = r3.f16852c
            int r8 = r3.f16854e
            com.google.android.gms.internal.ads.B1 r9 = r3.f16851b
            long[] r10 = r9.f8933c
            r11 = r10[r8]
            int[] r10 = r9.f8934d
            r13 = r10[r8]
            long r6 = r11 - r6
            int r15 = r1.f17141q
            r31 = r5
            r16 = r6
            long r5 = (long) r15
            long r6 = r16 + r5
            r25 = 0
            int r5 = (r6 > r25 ? 1 : (r6 == r25 ? 0 : -1))
            if (r5 < 0) goto L_0x0301
            int r5 = (r6 > r19 ? 1 : (r6 == r19 ? 0 : -1))
            if (r5 < 0) goto L_0x0305
        L_0x0301:
            r29 = 1
            goto L_0x0459
        L_0x0305:
            com.google.android.gms.internal.ads.y1 r2 = r3.f16850a
            int r5 = r2.f17694h
            r11 = 1
            if (r5 != r11) goto L_0x0310
            long r6 = r6 + r21
            int r13 = r13 + -8
        L_0x0310:
            int r5 = (int) r6
            r0.x(r5)
            com.google.android.gms.internal.ads.WG r5 = r2.f17693g
            java.lang.String r6 = r5.f12553m
            java.lang.String r7 = "video/avc"
            boolean r6 = java.util.Objects.equals(r6, r7)
            if (r6 != 0) goto L_0x0327
            java.lang.String r6 = r5.f12553m
            java.lang.String r7 = "video/hevc"
            java.util.Objects.equals(r6, r7)
        L_0x0327:
            r11 = 1
            r1.f17144t = r11
            int r2 = r2.f17696k
            com.google.android.gms.internal.ads.d0 r6 = r3.f16853d
            if (r2 == 0) goto L_0x03c7
            com.google.android.gms.internal.ads.fn r7 = r1.f17129d
            byte[] r12 = r7.f14189a
            r28 = 0
            r12[r28] = r28
            r12[r11] = r28
            r30 = 2
            r12[r30] = r28
            int r11 = 4 - r2
            int r13 = r13 + r11
        L_0x0341:
            int r14 = r1.f17142r
            if (r14 >= r13) goto L_0x03c4
            int r14 = r1.f17143s
            if (r14 != 0) goto L_0x03ad
            boolean r14 = r1.f17144t
            if (r14 != 0) goto L_0x0366
            int r14 = com.google.android.gms.internal.ads.Ih.m(r5)
            int r14 = r14 + r2
            r15 = r10[r8]
            r16 = r2
            int r2 = r1.f17141q
            int r15 = r15 - r2
            if (r14 > r15) goto L_0x0362
            int r2 = com.google.android.gms.internal.ads.Ih.m(r5)
            int r14 = r16 + r2
            goto L_0x0369
        L_0x0362:
            r14 = r16
            r2 = 0
            goto L_0x0369
        L_0x0366:
            r16 = r2
            goto L_0x0362
        L_0x0369:
            r0.y(r12, r11, r14)
            int r15 = r1.f17141q
            int r15 = r15 + r14
            r1.f17141q = r15
            r14 = 0
            r7.j(r14)
            int r15 = r7.q()
            if (r15 < 0) goto L_0x03a5
            int r15 = r15 - r2
            r1.f17143s = r15
            com.google.android.gms.internal.ads.fn r15 = r1.f17128c
            r15.j(r14)
            r14 = r31
            r4.d(r14, r15)
            int r15 = r1.f17142r
            int r15 = r15 + r14
            r1.f17142r = r15
            if (r2 <= 0) goto L_0x03a0
            r4.d(r2, r7)
            int r14 = r1.f17142r
            int r14 = r14 + r2
            r1.f17142r = r14
            boolean r2 = com.google.android.gms.internal.ads.Ih.T(r12, r2, r5)
            if (r2 == 0) goto L_0x03a0
            r2 = 1
            r1.f17144t = r2
        L_0x03a0:
            r2 = r16
            r31 = 4
            goto L_0x0341
        L_0x03a5:
            java.lang.String r0 = "Invalid NAL length"
            r2 = 0
            com.google.android.gms.internal.ads.X5 r0 = com.google.android.gms.internal.ads.X5.a(r2, r0)
            throw r0
        L_0x03ad:
            r16 = r2
            r2 = 0
            int r14 = r4.c(r0, r14, r2)
            int r2 = r1.f17141q
            int r2 = r2 + r14
            r1.f17141q = r2
            int r2 = r1.f17142r
            int r2 = r2 + r14
            r1.f17142r = r2
            int r2 = r1.f17143s
            int r2 = r2 - r14
            r1.f17143s = r2
            goto L_0x03a0
        L_0x03c4:
            r39 = r13
            goto L_0x0405
        L_0x03c7:
            java.lang.String r2 = "audio/ac4"
            java.lang.String r5 = r5.f12553m
            boolean r2 = r2.equals(r5)
            if (r2 == 0) goto L_0x03e5
            int r2 = r1.f17142r
            if (r2 != 0) goto L_0x03e2
            com.google.android.gms.internal.ads.C1766uB.o(r13, r14)
            r5 = 7
            r4.d(r5, r14)
            int r2 = r1.f17142r
            int r2 = r2 + r5
            r1.f17142r = r2
            goto L_0x03e3
        L_0x03e2:
            r5 = 7
        L_0x03e3:
            int r13 = r13 + r5
            goto L_0x03ea
        L_0x03e5:
            if (r6 == 0) goto L_0x03ea
            r6.c(r0)
        L_0x03ea:
            int r2 = r1.f17142r
            if (r2 >= r13) goto L_0x03c4
            int r2 = r13 - r2
            r14 = 0
            int r2 = r4.c(r0, r2, r14)
            int r5 = r1.f17141q
            int r5 = r5 + r2
            r1.f17141q = r5
            int r5 = r1.f17142r
            int r5 = r5 + r2
            r1.f17142r = r5
            int r5 = r1.f17143s
            int r5 = r5 - r2
            r1.f17143s = r5
            goto L_0x03ea
        L_0x0405:
            long[] r0 = r9.f8936f
            r36 = r0[r8]
            int[] r0 = r9.f8937g
            r0 = r0[r8]
            boolean r2 = r1.f17144t
            if (r2 != 0) goto L_0x0414
            r2 = 67108864(0x4000000, float:1.5046328E-36)
            r0 = r0 | r2
        L_0x0414:
            r38 = r0
            if (r6 == 0) goto L_0x043a
            r41 = 0
            r42 = 0
            r35 = r6
            r40 = r39
            r39 = r38
            r37 = r36
            r36 = r4
            r35.b(r36, r37, r39, r40, r41, r42)
            r2 = r35
            r0 = r36
            r29 = 1
            int r8 = r8 + 1
            int r4 = r9.f8932b
            if (r8 != r4) goto L_0x0446
            r4 = 0
            r2.a(r0, r4)
            goto L_0x0446
        L_0x043a:
            r0 = r4
            r29 = 1
            r40 = 0
            r41 = 0
            r35 = r0
            r35.e(r36, r38, r39, r40, r41)
        L_0x0446:
            int r0 = r3.f16854e
            int r0 = r0 + 1
            r3.f16854e = r0
            r8 = -1
            r1.f17140p = r8
            r13 = 0
            r1.f17141q = r13
            r1.f17142r = r13
            r1.f17143s = r13
            r1.f17144t = r13
            return r13
        L_0x0459:
            r2.f5280a = r11
            return r29
        L_0x045c:
            r5 = 7
            long r3 = r1.f17137m
            int r6 = r1.f17138n
            long r6 = (long) r6
            long r3 = r3 - r6
            long r6 = r0.c()
            long r6 = r6 + r3
            com.google.android.gms.internal.ads.fn r9 = r1.f17139o
            if (r9 == 0) goto L_0x04d1
            byte[] r10 = r9.f14189a
            int r11 = r1.f17138n
            int r3 = (int) r3
            r0.y(r10, r11, r3)
            int r3 = r1.f17136l
            r4 = 1718909296(0x66747970, float:2.8862439E23)
            if (r3 != r4) goto L_0x04b8
            r11 = 1
            r1.f17145u = r11
            r3 = 8
            r9.j(r3)
            int r3 = r9.q()
            r4 = 1903435808(0x71742020, float:1.2088509E30)
            r8 = 1751476579(0x68656963, float:4.333464E24)
            if (r3 == r8) goto L_0x0495
            if (r3 == r4) goto L_0x0493
            r3 = 0
            goto L_0x0496
        L_0x0493:
            r3 = 1
            goto L_0x0496
        L_0x0495:
            r3 = 2
        L_0x0496:
            if (r3 == 0) goto L_0x0499
            goto L_0x04b4
        L_0x0499:
            r14 = 4
            r9.k(r14)
        L_0x049d:
            int r3 = r9.o()
            if (r3 <= 0) goto L_0x04b3
            int r3 = r9.q()
            if (r3 == r8) goto L_0x04af
            if (r3 == r4) goto L_0x04ad
            r3 = 0
            goto L_0x04b0
        L_0x04ad:
            r3 = 1
            goto L_0x04b0
        L_0x04af:
            r3 = 2
        L_0x04b0:
            if (r3 == 0) goto L_0x049d
            goto L_0x04b4
        L_0x04b3:
            r3 = 0
        L_0x04b4:
            r1.f17125A = r3
        L_0x04b6:
            r9 = 0
            goto L_0x04f0
        L_0x04b8:
            boolean r3 = r8.isEmpty()
            if (r3 != 0) goto L_0x04b6
            java.lang.Object r3 = r8.peek()
            com.google.android.gms.internal.ads.ap r3 = (com.google.android.gms.internal.ads.C0909ap) r3
            com.google.android.gms.internal.ads.gp r4 = new com.google.android.gms.internal.ads.gp
            int r8 = r1.f17136l
            r4.<init>(r8, r9)
            java.util.ArrayList r3 = r3.f13309d
            r3.add(r4)
            goto L_0x04b6
        L_0x04d1:
            boolean r8 = r1.f17145u
            if (r8 != 0) goto L_0x04df
            int r8 = r1.f17136l
            r9 = 1835295092(0x6d646174, float:4.4175247E27)
            if (r8 != r9) goto L_0x04df
            r11 = 1
            r1.f17125A = r11
        L_0x04df:
            int r8 = (r3 > r19 ? 1 : (r3 == r19 ? 0 : -1))
            if (r8 >= 0) goto L_0x04e8
            int r3 = (int) r3
            r0.x(r3)
            goto L_0x04b6
        L_0x04e8:
            long r8 = r0.c()
            long r8 = r8 + r3
            r2.f5280a = r8
            r9 = 1
        L_0x04f0:
            r1.l(r6)
            if (r9 == 0) goto L_0x0006
            int r3 = r1.f17135k
            r4 = 2
            if (r3 == r4) goto L_0x0006
            r11 = 1
        L_0x04fb:
            return r11
        L_0x04fc:
            r11 = r6
            r5 = 7
            int r3 = r1.f17138n
            com.google.android.gms.internal.ads.fn r4 = r1.f17131f
            if (r3 != 0) goto L_0x0523
            byte[] r3 = r4.f14189a
            r6 = 8
            r13 = 0
            boolean r3 = r0.A(r3, r13, r6, r11)
            if (r3 != 0) goto L_0x0512
            r23 = -1
            return r23
        L_0x0512:
            r1.f17138n = r6
            r4.j(r13)
            long r6 = r4.D()
            r1.f17137m = r6
            int r3 = r4.q()
            r1.f17136l = r3
        L_0x0523:
            long r6 = r1.f17137m
            r9 = 1
            int r3 = (r6 > r9 ? 1 : (r6 == r9 ? 0 : -1))
            if (r3 != 0) goto L_0x053e
            byte[] r3 = r4.f14189a
            r6 = 8
            r0.y(r3, r6, r6)
            int r3 = r1.f17138n
            int r3 = r3 + r6
            r1.f17138n = r3
            long r6 = r4.E()
            r1.f17137m = r6
            goto L_0x0568
        L_0x053e:
            r25 = 0
            int r3 = (r6 > r25 ? 1 : (r6 == r25 ? 0 : -1))
            if (r3 != 0) goto L_0x0568
            long r6 = r0.h()
            int r3 = (r6 > r17 ? 1 : (r6 == r17 ? 0 : -1))
            if (r3 != 0) goto L_0x0559
            java.lang.Object r3 = r8.peek()
            com.google.android.gms.internal.ads.ap r3 = (com.google.android.gms.internal.ads.C0909ap) r3
            if (r3 == 0) goto L_0x0557
            long r6 = r3.f13308c
            goto L_0x0559
        L_0x0557:
            r6 = r17
        L_0x0559:
            int r3 = (r6 > r17 ? 1 : (r6 == r17 ? 0 : -1))
            if (r3 == 0) goto L_0x0568
            long r9 = r0.c()
            long r6 = r6 - r9
            int r3 = r1.f17138n
            long r9 = (long) r3
            long r6 = r6 + r9
            r1.f17137m = r6
        L_0x0568:
            long r6 = r1.f17137m
            int r3 = r1.f17138n
            long r9 = (long) r3
            int r6 = (r6 > r9 ? 1 : (r6 == r9 ? 0 : -1))
            if (r6 < 0) goto L_0x06b0
            int r6 = r1.f17136l
            r7 = 1836019574(0x6d6f6f76, float:4.631354E27)
            r9 = 1751411826(0x68646c72, float:4.3148E24)
            r10 = 1835365473(0x6d657461, float:4.4382975E27)
            if (r6 == r7) goto L_0x059e
            r7 = 1953653099(0x7472616b, float:7.681346E31)
            if (r6 == r7) goto L_0x059e
            r7 = 1835297121(0x6d646961, float:4.4181236E27)
            if (r6 == r7) goto L_0x059e
            r7 = 1835626086(0x6d696e66, float:4.515217E27)
            if (r6 == r7) goto L_0x059e
            r7 = 1937007212(0x7374626c, float:1.9362132E31)
            if (r6 == r7) goto L_0x059e
            r7 = 1701082227(0x65647473, float:6.742798E22)
            if (r6 == r7) goto L_0x059e
            if (r6 == r10) goto L_0x059e
            r7 = 1635284069(0x61787465, float:2.8644873E20)
            if (r6 != r7) goto L_0x05a1
        L_0x059e:
            r11 = 1
            goto L_0x0656
        L_0x05a1:
            r7 = 1835296868(0x6d646864, float:4.418049E27)
            if (r6 == r7) goto L_0x05f8
            r7 = 1836476516(0x6d766864, float:4.7662196E27)
            if (r6 == r7) goto L_0x05f8
            if (r6 == r9) goto L_0x05f8
            r7 = 1937011556(0x73747364, float:1.9367383E31)
            if (r6 == r7) goto L_0x05f8
            r7 = 1937011827(0x73747473, float:1.9367711E31)
            if (r6 == r7) goto L_0x05f8
            r7 = 1937011571(0x73747373, float:1.9367401E31)
            if (r6 == r7) goto L_0x05f8
            r7 = 1668576371(0x63747473, float:4.5093966E21)
            if (r6 == r7) goto L_0x05f8
            r7 = 1701606260(0x656c7374, float:6.9788014E22)
            if (r6 == r7) goto L_0x05f8
            r7 = 1937011555(0x73747363, float:1.9367382E31)
            if (r6 == r7) goto L_0x05f8
            r7 = 1937011578(0x7374737a, float:1.936741E31)
            if (r6 == r7) goto L_0x05f8
            r7 = 1937013298(0x73747a32, float:1.9369489E31)
            if (r6 == r7) goto L_0x05f8
            r7 = 1937007471(0x7374636f, float:1.9362445E31)
            if (r6 == r7) goto L_0x05f8
            r7 = 1668232756(0x636f3634, float:4.4126776E21)
            if (r6 == r7) goto L_0x05f8
            r7 = 1953196132(0x746b6864, float:7.46037E31)
            if (r6 == r7) goto L_0x05f8
            r7 = 1718909296(0x66747970, float:2.8862439E23)
            if (r6 == r7) goto L_0x05f8
            r7 = 1969517665(0x75647461, float:2.8960062E32)
            if (r6 == r7) goto L_0x05f8
            r7 = 1801812339(0x6b657973, float:2.7741754E26)
            if (r6 == r7) goto L_0x05f8
            r7 = 1768715124(0x696c7374, float:1.7865732E25)
            if (r6 != r7) goto L_0x05fb
        L_0x05f8:
            r6 = 8
            goto L_0x0627
        L_0x05fb:
            long r3 = r0.c()
            int r6 = r1.f17138n
            long r6 = (long) r6
            long r11 = r3 - r6
            int r3 = r1.f17136l
            r4 = 1836086884(0x6d707664, float:4.6512205E27)
            if (r3 != r4) goto L_0x061d
            long r15 = r11 + r6
            com.google.android.gms.internal.ads.T0 r8 = new com.google.android.gms.internal.ads.T0
            long r3 = r1.f17137m
            long r17 = r3 - r6
            r9 = 0
            r13 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r8.<init>(r9, r11, r13, r15, r17)
        L_0x061d:
            r4 = 0
            r1.f17139o = r4
            r11 = 1
            r1.f17135k = r11
        L_0x0623:
            r6 = r11
            r5 = 4
            goto L_0x0008
        L_0x0627:
            if (r3 != r6) goto L_0x062b
            r3 = 1
            goto L_0x062c
        L_0x062b:
            r3 = 0
        L_0x062c:
            com.google.android.gms.internal.ads.C7.k0(r3)
            long r6 = r1.f17137m
            r8 = 2147483647(0x7fffffff, double:1.060997895E-314)
            int r3 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r3 > 0) goto L_0x063a
            r3 = 1
            goto L_0x063b
        L_0x063a:
            r3 = 0
        L_0x063b:
            com.google.android.gms.internal.ads.C7.k0(r3)
            com.google.android.gms.internal.ads.fn r3 = new com.google.android.gms.internal.ads.fn
            long r6 = r1.f17137m
            int r6 = (int) r6
            r3.<init>((int) r6)
            byte[] r4 = r4.f14189a
            byte[] r6 = r3.f14189a
            r7 = 8
            r13 = 0
            java.lang.System.arraycopy(r4, r13, r6, r13, r7)
            r1.f17139o = r3
            r11 = 1
            r1.f17135k = r11
            goto L_0x0623
        L_0x0656:
            long r3 = r0.c()
            long r6 = r1.f17137m
            long r3 = r3 + r6
            int r12 = r1.f17138n
            long r12 = (long) r12
            int r6 = (r6 > r12 ? 1 : (r6 == r12 ? 0 : -1))
            if (r6 == 0) goto L_0x068e
            int r6 = r1.f17136l
            if (r6 != r10) goto L_0x068e
            r6 = 8
            r14.g(r6)
            byte[] r7 = r14.f14189a
            r10 = 0
            r0.z(r7, r10, r6)
            byte[] r7 = com.google.android.gms.internal.ads.C1449n1.f15325a
            int r7 = r14.f14190b
            r10 = 4
            r14.k(r10)
            int r15 = r14.q()
            if (r15 == r9) goto L_0x0682
            int r7 = r7 + r10
        L_0x0682:
            r14.j(r7)
            int r7 = r14.f14190b
            r0.x(r7)
            r0.i()
            goto L_0x0691
        L_0x068e:
            r6 = 8
            r10 = 4
        L_0x0691:
            long r3 = r3 - r12
            com.google.android.gms.internal.ads.ap r7 = new com.google.android.gms.internal.ads.ap
            int r9 = r1.f17136l
            r7.<init>(r3, r9)
            r8.push(r7)
            long r7 = r1.f17137m
            int r9 = r1.f17138n
            long r12 = (long) r9
            int r7 = (r7 > r12 ? 1 : (r7 == r12 ? 0 : -1))
            if (r7 != 0) goto L_0x06ac
            r1.l(r3)
        L_0x06a8:
            r5 = r10
            r6 = r11
            goto L_0x0008
        L_0x06ac:
            r1.k()
            goto L_0x06a8
        L_0x06b0:
            java.lang.String r0 = "Atom size less than header length (unsupported)."
            com.google.android.gms.internal.ads.X5 r0 = com.google.android.gms.internal.ads.X5.b(r0)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C1800v1.i(com.google.android.gms.internal.ads.J, Q3.z):int");
    }

    public final void k() {
        this.f17135k = 0;
        this.f17138n = 0;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r29v0, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v2, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r29v4, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r29v5, resolved type: int} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:206:0x0431  */
    /* JADX WARNING: Removed duplicated region for block: B:263:0x0530  */
    /* JADX WARNING: Removed duplicated region for block: B:283:0x05d9  */
    /* JADX WARNING: Removed duplicated region for block: B:287:0x062a  */
    /* JADX WARNING: Removed duplicated region for block: B:363:0x07ab A[LOOP:13: B:361:0x07a8->B:363:0x07ab, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:367:0x07cd  */
    /* JADX WARNING: Removed duplicated region for block: B:407:0x0434 A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:417:0x078b A[EDGE_INSN: B:417:0x078b->B:360:0x078b ?: BREAK  , SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:43:0x0118  */
    /* JADX WARNING: Removed duplicated region for block: B:44:0x011a  */
    /* JADX WARNING: Removed duplicated region for block: B:47:0x0129  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void l(long r36) {
        /*
            r35 = this;
            r1 = r35
            r0 = 4
            r2 = 16
            r3 = 0
            r4 = 1
        L_0x0007:
            java.util.ArrayDeque r5 = r1.f17132g
            boolean r6 = r5.isEmpty()
            if (r6 != 0) goto L_0x0847
            java.lang.Object r6 = r5.peek()
            com.google.android.gms.internal.ads.ap r6 = (com.google.android.gms.internal.ads.C0909ap) r6
            long r8 = r6.f13308c
            int r6 = (r8 > r36 ? 1 : (r8 == r36 ? 0 : -1))
            if (r6 != 0) goto L_0x0847
            java.lang.Object r6 = r5.pop()
            r8 = r6
            com.google.android.gms.internal.ads.ap r8 = (com.google.android.gms.internal.ads.C0909ap) r8
            int r6 = r8.f17652b
            r9 = 1836019574(0x6d6f6f76, float:4.631354E27)
            if (r6 != r9) goto L_0x082d
            r6 = 1835365473(0x6d657461, float:4.4382975E27)
            com.google.android.gms.internal.ads.ap r9 = r8.d(r6)
            java.util.ArrayList r10 = new java.util.ArrayList
            r10.<init>()
            r10 = 1751411826(0x68646c72, float:4.3148E24)
            r12 = 8
            r13 = 1684108385(0x64617461, float:1.6635614E22)
            r14 = 12
            r15 = 1768715124(0x696c7374, float:1.7865732E25)
            if (r9 == 0) goto L_0x010c
            byte[] r16 = com.google.android.gms.internal.ads.C1449n1.f15325a
            r16 = -1
            com.google.android.gms.internal.ads.gp r11 = r9.e(r10)
            r7 = 1801812339(0x6b657973, float:2.7741754E26)
            com.google.android.gms.internal.ads.gp r7 = r9.e(r7)
            com.google.android.gms.internal.ads.gp r9 = r9.e(r15)
            if (r11 == 0) goto L_0x010e
            if (r7 == 0) goto L_0x010e
            if (r9 == 0) goto L_0x010e
            com.google.android.gms.internal.ads.fn r11 = r11.f14311c
            r11.j(r2)
            int r11 = r11.q()
            r2 = 1835299937(0x6d647461, float:4.4189547E27)
            if (r11 == r2) goto L_0x006d
            goto L_0x010e
        L_0x006d:
            com.google.android.gms.internal.ads.fn r2 = r7.f14311c
            r2.j(r14)
            int r7 = r2.q()
            java.lang.String[] r11 = new java.lang.String[r7]
            r14 = r3
        L_0x0079:
            if (r14 >= r7) goto L_0x0094
            int r19 = r2.q()
            r2.k(r0)
            int r15 = r19 + -8
            java.nio.charset.Charset r10 = java.nio.charset.StandardCharsets.UTF_8
            java.lang.String r10 = r2.b(r15, r10)
            r11[r14] = r10
            int r14 = r14 + r4
            r10 = 1751411826(0x68646c72, float:4.3148E24)
            r15 = 1768715124(0x696c7374, float:1.7865732E25)
            goto L_0x0079
        L_0x0094:
            com.google.android.gms.internal.ads.fn r2 = r9.f14311c
            r2.j(r12)
            java.util.ArrayList r9 = new java.util.ArrayList
            r9.<init>()
        L_0x009e:
            int r10 = r2.o()
            if (r10 <= r12) goto L_0x0100
            int r10 = r2.f14190b
            int r14 = r2.q()
            int r14 = r14 + r10
            int r10 = r2.q()
            int r10 = r10 + -1
            if (r10 < 0) goto L_0x00ee
            if (r10 >= r7) goto L_0x00ee
            r10 = r11[r10]
        L_0x00b7:
            int r15 = r2.f14190b
            if (r15 >= r14) goto L_0x00e7
            int r21 = r2.q()
            int r0 = r2.q()
            if (r0 != r13) goto L_0x00da
            int r0 = r2.q()
            int r15 = r2.q()
            int r13 = r21 + -16
            byte[] r6 = new byte[r13]
            r2.f(r6, r3, r13)
            com.google.android.gms.internal.ads.Yo r13 = new com.google.android.gms.internal.ads.Yo
            r13.<init>(r10, r6, r15, r0)
            goto L_0x00e8
        L_0x00da:
            int r15 = r15 + r21
            r2.j(r15)
            r0 = 4
            r6 = 1835365473(0x6d657461, float:4.4382975E27)
            r13 = 1684108385(0x64617461, float:1.6635614E22)
            goto L_0x00b7
        L_0x00e7:
            r13 = 0
        L_0x00e8:
            if (r13 == 0) goto L_0x00f5
            r9.add(r13)
            goto L_0x00f5
        L_0x00ee:
            java.lang.String r0 = "Skipped metadata with unknown key index: "
            java.lang.String r6 = "BoxParsers"
            androidx.fragment.app.C0564w.o(r10, r0, r6)
        L_0x00f5:
            r2.j(r14)
            r0 = 4
            r6 = 1835365473(0x6d657461, float:4.4382975E27)
            r13 = 1684108385(0x64617461, float:1.6635614E22)
            goto L_0x009e
        L_0x0100:
            boolean r0 = r9.isEmpty()
            if (r0 != 0) goto L_0x010e
            com.google.android.gms.internal.ads.a5 r0 = new com.google.android.gms.internal.ads.a5
            r0.<init>((java.util.List) r9)
            goto L_0x010f
        L_0x010c:
            r16 = -1
        L_0x010e:
            r0 = 0
        L_0x010f:
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            int r6 = r1.f17125A
            if (r6 != r4) goto L_0x011a
            r14 = r4
            goto L_0x011b
        L_0x011a:
            r14 = r3
        L_0x011b:
            com.google.android.gms.internal.ads.P r9 = new com.google.android.gms.internal.ads.P
            r9.<init>()
            r6 = 1969517665(0x75647461, float:2.8960062E32)
            com.google.android.gms.internal.ads.gp r6 = r8.e(r6)
            if (r6 == 0) goto L_0x05d9
            byte[] r10 = com.google.android.gms.internal.ads.C1449n1.f15325a
            com.google.android.gms.internal.ads.fn r6 = r6.f14311c
            r6.j(r12)
            com.google.android.gms.internal.ads.a5 r10 = new com.google.android.gms.internal.ads.a5
            com.google.android.gms.internal.ads.M4[] r11 = new com.google.android.gms.internal.ads.M4[r3]
            r10.<init>((com.google.android.gms.internal.ads.M4[]) r11)
        L_0x0137:
            int r11 = r6.o()
            if (r11 < r12) goto L_0x05ca
            int r11 = r6.f14190b
            int r13 = r6.q()
            int r13 = r13 + r11
            int r15 = r6.q()
            r7 = 1835365473(0x6d657461, float:4.4382975E27)
            if (r15 != r7) goto L_0x0495
            r6.j(r11)
            r6.k(r12)
            int r11 = r6.f14190b
            r15 = 4
            r6.k(r15)
            int r7 = r6.q()
            r3 = 1751411826(0x68646c72, float:4.3148E24)
            if (r7 == r3) goto L_0x0163
            int r11 = r11 + r15
        L_0x0163:
            r6.j(r11)
        L_0x0166:
            int r7 = r6.f14190b
            if (r7 >= r13) goto L_0x047b
            int r11 = r6.q()
            int r11 = r11 + r7
            int r15 = r6.q()
            r3 = 1768715124(0x696c7374, float:1.7865732E25)
            if (r15 != r3) goto L_0x0463
            r6.j(r7)
            r6.k(r12)
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
        L_0x0183:
            int r15 = r6.f14190b
            if (r15 >= r11) goto L_0x044a
            java.lang.String r3 = "Skipped unknown metadata entry: "
            java.lang.String r12 = "Unrecognized cover art flags: "
            int r27 = r6.q()
            int r15 = r27 + r15
            int r4 = r6.q()
            r28 = r5
            int r5 = r4 >> 24
            r5 = r5 & 255(0xff, float:3.57E-43)
            r29 = r14
            r14 = 169(0xa9, float:2.37E-43)
            r30 = 16777215(0xffffff, float:2.3509886E-38)
            r31 = r2
            java.lang.String r2 = "TCON"
            r32 = r0
            java.lang.String r0 = "MetadataUtil"
            if (r5 == r14) goto L_0x0363
            r14 = 253(0xfd, float:3.55E-43)
            if (r5 != r14) goto L_0x01b2
            goto L_0x0363
        L_0x01b2:
            r5 = 1735291493(0x676e7265, float:1.1260334E24)
            if (r4 != r5) goto L_0x01dc
            int r3 = com.google.android.gms.internal.ads.C1766uB.e(r6)     // Catch:{ all -> 0x01d2 }
            int r3 = r3 + -1
            java.lang.String r3 = com.google.android.gms.internal.ads.N0.a(r3)     // Catch:{ all -> 0x01d2 }
            if (r3 == 0) goto L_0x01d5
            com.google.android.gms.internal.ads.R0 r0 = new com.google.android.gms.internal.ads.R0     // Catch:{ all -> 0x01d2 }
            com.google.android.gms.internal.ads.bv r3 = com.google.android.gms.internal.ads.Mu.r(r3)     // Catch:{ all -> 0x01d2 }
            r4 = 0
            r0.<init>(r2, r4, r3)     // Catch:{ all -> 0x01d2 }
        L_0x01cd:
            r12 = 1684108385(0x64617461, float:1.6635614E22)
            goto L_0x042c
        L_0x01d2:
            r0 = move-exception
            goto L_0x0446
        L_0x01d5:
            java.lang.String r2 = "Failed to parse standard genre code"
            com.google.android.gms.internal.ads.Ih.M(r0, r2)     // Catch:{ all -> 0x01d2 }
        L_0x01da:
            r0 = 0
            goto L_0x01cd
        L_0x01dc:
            r2 = 1684632427(0x6469736b, float:1.7225632E22)
            if (r4 != r2) goto L_0x01e8
            java.lang.String r0 = "TPOS"
            com.google.android.gms.internal.ads.R0 r0 = com.google.android.gms.internal.ads.C1766uB.p(r2, r0, r6)     // Catch:{ all -> 0x01d2 }
            goto L_0x01cd
        L_0x01e8:
            r2 = 1953655662(0x74726b6e, float:7.6825853E31)
            if (r4 != r2) goto L_0x01f4
            java.lang.String r0 = "TRCK"
            com.google.android.gms.internal.ads.R0 r0 = com.google.android.gms.internal.ads.C1766uB.p(r2, r0, r6)     // Catch:{ all -> 0x01d2 }
            goto L_0x01cd
        L_0x01f4:
            r2 = 1953329263(0x746d706f, float:7.5247484E31)
            if (r4 != r2) goto L_0x0202
            java.lang.String r0 = "TBPM"
            r3 = 0
            r5 = 1
            com.google.android.gms.internal.ads.M0 r0 = com.google.android.gms.internal.ads.C1766uB.n(r2, r0, r6, r5, r3)     // Catch:{ all -> 0x01d2 }
            goto L_0x01cd
        L_0x0202:
            r5 = 1
            r2 = 1668311404(0x6370696c, float:4.434815E21)
            if (r4 != r2) goto L_0x020f
            java.lang.String r0 = "TCMP"
            com.google.android.gms.internal.ads.M0 r0 = com.google.android.gms.internal.ads.C1766uB.n(r2, r0, r6, r5, r5)     // Catch:{ all -> 0x01d2 }
            goto L_0x01cd
        L_0x020f:
            r2 = 1668249202(0x636f7672, float:4.4173067E21)
            if (r4 != r2) goto L_0x026c
            int r2 = r6.q()     // Catch:{ all -> 0x01d2 }
            int r3 = r6.q()     // Catch:{ all -> 0x01d2 }
            r4 = 1684108385(0x64617461, float:1.6635614E22)
            if (r3 != r4) goto L_0x0263
            int r3 = r6.q()     // Catch:{ all -> 0x01d2 }
            r3 = r3 & r30
            r4 = 13
            if (r3 != r4) goto L_0x022e
            java.lang.String r4 = "image/jpeg"
            goto L_0x023b
        L_0x022e:
            r4 = 14
            if (r3 != r4) goto L_0x023a
            java.lang.String r3 = "image/png"
            r34 = r4
            r4 = r3
            r3 = r34
            goto L_0x023b
        L_0x023a:
            r4 = 0
        L_0x023b:
            if (r4 != 0) goto L_0x024d
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ all -> 0x01d2 }
            r2.<init>(r12)     // Catch:{ all -> 0x01d2 }
            r2.append(r3)     // Catch:{ all -> 0x01d2 }
            java.lang.String r2 = r2.toString()     // Catch:{ all -> 0x01d2 }
            com.google.android.gms.internal.ads.Ih.M(r0, r2)     // Catch:{ all -> 0x01d2 }
            goto L_0x01da
        L_0x024d:
            r0 = 4
            r6.k(r0)     // Catch:{ all -> 0x01d2 }
            int r2 = r2 + -16
            byte[] r0 = new byte[r2]     // Catch:{ all -> 0x01d2 }
            r3 = 0
            r6.f(r0, r3, r2)     // Catch:{ all -> 0x01d2 }
            com.google.android.gms.internal.ads.E0 r2 = new com.google.android.gms.internal.ads.E0     // Catch:{ all -> 0x01d2 }
            r3 = 3
            r5 = 0
            r2.<init>(r4, r5, r3, r0)     // Catch:{ all -> 0x01d2 }
            r0 = r2
            goto L_0x01cd
        L_0x0263:
            r5 = 0
            java.lang.String r2 = "Failed to parse cover art attribute"
            com.google.android.gms.internal.ads.Ih.M(r0, r2)     // Catch:{ all -> 0x01d2 }
            r0 = r5
            goto L_0x01cd
        L_0x026c:
            r5 = 0
            r2 = 1631670868(0x61415254, float:2.2288462E20)
            if (r4 != r2) goto L_0x027a
            java.lang.String r0 = "TPE2"
            com.google.android.gms.internal.ads.R0 r0 = com.google.android.gms.internal.ads.C1766uB.t(r2, r0, r6)     // Catch:{ all -> 0x01d2 }
            goto L_0x01cd
        L_0x027a:
            r2 = 1936682605(0x736f6e6d, float:1.8969706E31)
            if (r4 != r2) goto L_0x0287
            java.lang.String r0 = "TSOT"
            com.google.android.gms.internal.ads.R0 r0 = com.google.android.gms.internal.ads.C1766uB.t(r2, r0, r6)     // Catch:{ all -> 0x01d2 }
            goto L_0x01cd
        L_0x0287:
            r2 = 1936679276(0x736f616c, float:1.8965681E31)
            if (r4 != r2) goto L_0x0294
            java.lang.String r0 = "TSOA"
            com.google.android.gms.internal.ads.R0 r0 = com.google.android.gms.internal.ads.C1766uB.t(r2, r0, r6)     // Catch:{ all -> 0x01d2 }
            goto L_0x01cd
        L_0x0294:
            r2 = 1936679282(0x736f6172, float:1.8965689E31)
            if (r4 != r2) goto L_0x02a1
            java.lang.String r0 = "TSOP"
            com.google.android.gms.internal.ads.R0 r0 = com.google.android.gms.internal.ads.C1766uB.t(r2, r0, r6)     // Catch:{ all -> 0x01d2 }
            goto L_0x01cd
        L_0x02a1:
            r2 = 1936679265(0x736f6161, float:1.8965668E31)
            if (r4 != r2) goto L_0x02ae
            java.lang.String r0 = "TSO2"
            com.google.android.gms.internal.ads.R0 r0 = com.google.android.gms.internal.ads.C1766uB.t(r2, r0, r6)     // Catch:{ all -> 0x01d2 }
            goto L_0x01cd
        L_0x02ae:
            r2 = 1936679791(0x736f636f, float:1.8966304E31)
            if (r4 != r2) goto L_0x02bb
            java.lang.String r0 = "TSOC"
            com.google.android.gms.internal.ads.R0 r0 = com.google.android.gms.internal.ads.C1766uB.t(r2, r0, r6)     // Catch:{ all -> 0x01d2 }
            goto L_0x01cd
        L_0x02bb:
            r2 = 1920233063(0x72746e67, float:4.84146E30)
            if (r4 != r2) goto L_0x02c9
            java.lang.String r0 = "ITUNESADVISORY"
            r12 = 0
            com.google.android.gms.internal.ads.M0 r0 = com.google.android.gms.internal.ads.C1766uB.n(r2, r0, r6, r12, r12)     // Catch:{ all -> 0x01d2 }
            goto L_0x01cd
        L_0x02c9:
            r12 = 0
            r2 = 1885823344(0x70676170, float:2.8643533E29)
            if (r4 != r2) goto L_0x02d8
            java.lang.String r0 = "ITUNESGAPLESS"
            r3 = 1
            com.google.android.gms.internal.ads.M0 r0 = com.google.android.gms.internal.ads.C1766uB.n(r2, r0, r6, r12, r3)     // Catch:{ all -> 0x01d2 }
            goto L_0x01cd
        L_0x02d8:
            r2 = 1936683886(0x736f736e, float:1.8971255E31)
            if (r4 != r2) goto L_0x02e5
            java.lang.String r0 = "TVSHOWSORT"
            com.google.android.gms.internal.ads.R0 r0 = com.google.android.gms.internal.ads.C1766uB.t(r2, r0, r6)     // Catch:{ all -> 0x01d2 }
            goto L_0x01cd
        L_0x02e5:
            r2 = 1953919848(0x74767368, float:7.810338E31)
            if (r4 != r2) goto L_0x02f2
            java.lang.String r0 = "TVSHOW"
            com.google.android.gms.internal.ads.R0 r0 = com.google.android.gms.internal.ads.C1766uB.t(r2, r0, r6)     // Catch:{ all -> 0x01d2 }
            goto L_0x01cd
        L_0x02f2:
            r2 = 757935405(0x2d2d2d2d, float:9.8439425E-12)
            if (r4 != r2) goto L_0x035e
            r0 = r5
            r4 = r0
            r2 = r16
            r3 = r2
        L_0x02fc:
            int r12 = r6.f14190b     // Catch:{ all -> 0x01d2 }
            if (r12 >= r15) goto L_0x033c
            int r14 = r6.q()     // Catch:{ all -> 0x01d2 }
            int r5 = r6.q()     // Catch:{ all -> 0x01d2 }
            r30 = r3
            r3 = 4
            r6.k(r3)     // Catch:{ all -> 0x01d2 }
            r3 = 1835360622(0x6d65616e, float:4.4368658E27)
            if (r5 != r3) goto L_0x031d
            int r14 = r14 + -12
            java.lang.String r4 = r6.a(r14)     // Catch:{ all -> 0x01d2 }
        L_0x0319:
            r3 = r30
        L_0x031b:
            r5 = 0
            goto L_0x02fc
        L_0x031d:
            int r3 = r14 + -12
            r33 = r12
            r12 = 1851878757(0x6e616d65, float:1.7441594E28)
            if (r5 != r12) goto L_0x032b
            java.lang.String r0 = r6.a(r3)     // Catch:{ all -> 0x01d2 }
            goto L_0x0319
        L_0x032b:
            r12 = 1684108385(0x64617461, float:1.6635614E22)
            if (r5 != r12) goto L_0x0331
            goto L_0x0333
        L_0x0331:
            r14 = r30
        L_0x0333:
            if (r5 != r12) goto L_0x0337
            r2 = r33
        L_0x0337:
            r6.k(r3)     // Catch:{ all -> 0x01d2 }
            r3 = r14
            goto L_0x031b
        L_0x033c:
            r30 = r3
            if (r4 == 0) goto L_0x01da
            if (r0 == 0) goto L_0x01da
            r3 = r16
            if (r2 != r3) goto L_0x0348
            goto L_0x01da
        L_0x0348:
            r6.j(r2)     // Catch:{ all -> 0x01d2 }
            r2 = 16
            r6.k(r2)     // Catch:{ all -> 0x01d2 }
            int r3 = r30 + -16
            java.lang.String r2 = r6.a(r3)     // Catch:{ all -> 0x01d2 }
            com.google.android.gms.internal.ads.O0 r3 = new com.google.android.gms.internal.ads.O0     // Catch:{ all -> 0x01d2 }
            r3.<init>(r4, r0, r2)     // Catch:{ all -> 0x01d2 }
            r0 = r3
            goto L_0x01cd
        L_0x035e:
            r12 = 1684108385(0x64617461, float:1.6635614E22)
            goto L_0x040a
        L_0x0363:
            r5 = r4 & r30
            r12 = 6516084(0x636d74, float:9.130979E-39)
            if (r5 != r12) goto L_0x039c
            int r2 = r6.q()     // Catch:{ all -> 0x01d2 }
            int r3 = r6.q()     // Catch:{ all -> 0x01d2 }
            r12 = 1684108385(0x64617461, float:1.6635614E22)
            if (r3 != r12) goto L_0x038c
            r3 = 8
            r6.k(r3)     // Catch:{ all -> 0x01d2 }
            int r2 = r2 + -16
            java.lang.String r0 = r6.a(r2)     // Catch:{ all -> 0x01d2 }
            com.google.android.gms.internal.ads.J0 r2 = new com.google.android.gms.internal.ads.J0     // Catch:{ all -> 0x01d2 }
            java.lang.String r3 = "und"
            r2.<init>(r3, r0, r0)     // Catch:{ all -> 0x01d2 }
            r0 = r2
            goto L_0x042c
        L_0x038c:
            java.lang.String r2 = com.google.android.gms.internal.ads.C1919xp.b(r4)     // Catch:{ all -> 0x01d2 }
            java.lang.String r3 = "Failed to parse comment attribute: "
            java.lang.String r2 = r3.concat(r2)     // Catch:{ all -> 0x01d2 }
            com.google.android.gms.internal.ads.Ih.M(r0, r2)     // Catch:{ all -> 0x01d2 }
        L_0x0399:
            r0 = 0
            goto L_0x042c
        L_0x039c:
            r12 = 1684108385(0x64617461, float:1.6635614E22)
            r14 = 7233901(0x6e616d, float:1.0136854E-38)
            if (r5 == r14) goto L_0x0426
            r14 = 7631467(0x74726b, float:1.0693963E-38)
            if (r5 != r14) goto L_0x03ab
            goto L_0x0426
        L_0x03ab:
            r14 = 6516589(0x636f6d, float:9.131686E-39)
            if (r5 == r14) goto L_0x041f
            r14 = 7828084(0x777274, float:1.0969482E-38)
            if (r5 != r14) goto L_0x03b7
            goto L_0x041f
        L_0x03b7:
            r14 = 6578553(0x646179, float:9.218516E-39)
            if (r5 != r14) goto L_0x03c4
            java.lang.String r0 = "TDRC"
            com.google.android.gms.internal.ads.R0 r0 = com.google.android.gms.internal.ads.C1766uB.t(r4, r0, r6)     // Catch:{ all -> 0x01d2 }
            goto L_0x042c
        L_0x03c4:
            r14 = 4280916(0x415254, float:5.998841E-39)
            if (r5 != r14) goto L_0x03d0
            java.lang.String r0 = "TPE1"
            com.google.android.gms.internal.ads.R0 r0 = com.google.android.gms.internal.ads.C1766uB.t(r4, r0, r6)     // Catch:{ all -> 0x01d2 }
            goto L_0x042c
        L_0x03d0:
            r14 = 7630703(0x746f6f, float:1.0692892E-38)
            if (r5 != r14) goto L_0x03dc
            java.lang.String r0 = "TSSE"
            com.google.android.gms.internal.ads.R0 r0 = com.google.android.gms.internal.ads.C1766uB.t(r4, r0, r6)     // Catch:{ all -> 0x01d2 }
            goto L_0x042c
        L_0x03dc:
            r14 = 6384738(0x616c62, float:8.946924E-39)
            if (r5 != r14) goto L_0x03e8
            java.lang.String r0 = "TALB"
            com.google.android.gms.internal.ads.R0 r0 = com.google.android.gms.internal.ads.C1766uB.t(r4, r0, r6)     // Catch:{ all -> 0x01d2 }
            goto L_0x042c
        L_0x03e8:
            r14 = 7108978(0x6c7972, float:9.9618E-39)
            if (r5 != r14) goto L_0x03f4
            java.lang.String r0 = "USLT"
            com.google.android.gms.internal.ads.R0 r0 = com.google.android.gms.internal.ads.C1766uB.t(r4, r0, r6)     // Catch:{ all -> 0x01d2 }
            goto L_0x042c
        L_0x03f4:
            r14 = 6776174(0x67656e, float:9.495442E-39)
            if (r5 != r14) goto L_0x03fe
            com.google.android.gms.internal.ads.R0 r0 = com.google.android.gms.internal.ads.C1766uB.t(r4, r2, r6)     // Catch:{ all -> 0x01d2 }
            goto L_0x042c
        L_0x03fe:
            r2 = 6779504(0x677270, float:9.500109E-39)
            if (r5 != r2) goto L_0x040a
            java.lang.String r0 = "TIT1"
            com.google.android.gms.internal.ads.R0 r0 = com.google.android.gms.internal.ads.C1766uB.t(r4, r0, r6)     // Catch:{ all -> 0x01d2 }
            goto L_0x042c
        L_0x040a:
            java.lang.String r2 = com.google.android.gms.internal.ads.C1919xp.b(r4)     // Catch:{ all -> 0x01d2 }
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ all -> 0x01d2 }
            r4.<init>(r3)     // Catch:{ all -> 0x01d2 }
            r4.append(r2)     // Catch:{ all -> 0x01d2 }
            java.lang.String r2 = r4.toString()     // Catch:{ all -> 0x01d2 }
            com.google.android.gms.internal.ads.Ih.o(r0, r2)     // Catch:{ all -> 0x01d2 }
            goto L_0x0399
        L_0x041f:
            java.lang.String r0 = "TCOM"
            com.google.android.gms.internal.ads.R0 r0 = com.google.android.gms.internal.ads.C1766uB.t(r4, r0, r6)     // Catch:{ all -> 0x01d2 }
            goto L_0x042c
        L_0x0426:
            java.lang.String r0 = "TIT2"
            com.google.android.gms.internal.ads.R0 r0 = com.google.android.gms.internal.ads.C1766uB.t(r4, r0, r6)     // Catch:{ all -> 0x01d2 }
        L_0x042c:
            r6.j(r15)
            if (r0 == 0) goto L_0x0434
            r7.add(r0)
        L_0x0434:
            r5 = r28
            r14 = r29
            r2 = r31
            r0 = r32
            r3 = 1768715124(0x696c7374, float:1.7865732E25)
            r4 = 1
            r12 = 8
            r16 = -1
            goto L_0x0183
        L_0x0446:
            r6.j(r15)
            throw r0
        L_0x044a:
            r32 = r0
            r31 = r2
            r28 = r5
            r29 = r14
            r12 = 1684108385(0x64617461, float:1.6635614E22)
            boolean r0 = r7.isEmpty()
            if (r0 == 0) goto L_0x045d
        L_0x045b:
            r4 = 0
            goto L_0x0487
        L_0x045d:
            com.google.android.gms.internal.ads.a5 r4 = new com.google.android.gms.internal.ads.a5
            r4.<init>((java.util.List) r7)
            goto L_0x0487
        L_0x0463:
            r32 = r0
            r31 = r2
            r28 = r5
            r29 = r14
            r12 = 1684108385(0x64617461, float:1.6635614E22)
            r6.j(r11)
            r3 = 1751411826(0x68646c72, float:4.3148E24)
            r4 = 1
            r12 = 8
            r16 = -1
            goto L_0x0166
        L_0x047b:
            r32 = r0
            r31 = r2
            r28 = r5
            r29 = r14
            r12 = 1684108385(0x64617461, float:1.6635614E22)
            goto L_0x045b
        L_0x0487:
            com.google.android.gms.internal.ads.a5 r0 = r10.b(r4)
            r10 = r0
            r3 = 4
            r7 = 8
            r11 = 12
        L_0x0491:
            r16 = -1
            goto L_0x05ba
        L_0x0495:
            r32 = r0
            r31 = r2
            r28 = r5
            r29 = r14
            r12 = 1684108385(0x64617461, float:1.6635614E22)
            r0 = 1936553057(0x736d7461, float:1.8813092E31)
            if (r15 != r0) goto L_0x055e
            r6.j(r11)
            r0 = 12
            r6.k(r0)
        L_0x04ad:
            int r0 = r6.f14190b
            if (r0 >= r13) goto L_0x0551
            int r2 = r6.q()
            int r3 = r6.q()
            r4 = 1935766900(0x73617574, float:1.7862687E31)
            if (r3 != r4) goto L_0x0544
            r3 = 16
            if (r2 >= r3) goto L_0x04ca
            r3 = 4
            r4 = 0
            r7 = 8
            r11 = 12
            goto L_0x0557
        L_0x04ca:
            r3 = 4
            r6.k(r3)
            r0 = -1
            r2 = 0
            r4 = 0
        L_0x04d1:
            r5 = 2
            if (r2 >= r5) goto L_0x04e7
            int r5 = r6.v()
            int r7 = r6.v()
            if (r5 != 0) goto L_0x04e1
            r0 = r7
            r11 = 1
            goto L_0x04e5
        L_0x04e1:
            r11 = 1
            if (r5 != r11) goto L_0x04e5
            r4 = r7
        L_0x04e5:
            int r2 = r2 + r11
            goto L_0x04d1
        L_0x04e7:
            r2 = -2147483647(0xffffffff80000001, float:-1.4E-45)
            r5 = 12
            if (r0 != r5) goto L_0x04f5
            r0 = 240(0xf0, float:3.36E-43)
        L_0x04f0:
            r7 = 8
        L_0x04f2:
            r11 = 12
            goto L_0x052c
        L_0x04f5:
            r5 = 13
            if (r0 != r5) goto L_0x04fc
            r0 = 120(0x78, float:1.68E-43)
            goto L_0x04f0
        L_0x04fc:
            r5 = 21
            if (r0 == r5) goto L_0x0502
            r0 = r2
            goto L_0x04f0
        L_0x0502:
            int r0 = r6.o()
            r7 = 8
            if (r0 < r7) goto L_0x0529
            int r0 = r6.f14190b
            int r0 = r0 + r7
            if (r0 <= r13) goto L_0x0511
            r0 = r2
            goto L_0x04f2
        L_0x0511:
            int r0 = r6.q()
            int r5 = r6.q()
            r11 = 12
            if (r0 < r11) goto L_0x0522
            r0 = 1936877170(0x73726672, float:1.9204921E31)
            if (r5 == r0) goto L_0x0524
        L_0x0522:
            r0 = r2
            goto L_0x052c
        L_0x0524:
            int r0 = r6.w()
            goto L_0x052c
        L_0x0529:
            r11 = 12
            goto L_0x0522
        L_0x052c:
            if (r0 != r2) goto L_0x0530
        L_0x052e:
            r4 = 0
            goto L_0x0557
        L_0x0530:
            com.google.android.gms.internal.ads.a5 r2 = new com.google.android.gms.internal.ads.a5
            com.google.android.gms.internal.ads.W0 r5 = new com.google.android.gms.internal.ads.W0
            float r0 = (float) r0
            r5.<init>(r0, r4)
            r0 = 1
            com.google.android.gms.internal.ads.M4[] r4 = new com.google.android.gms.internal.ads.M4[r0]
            r25 = 0
            r4[r25] = r5
            r2.<init>((com.google.android.gms.internal.ads.M4[]) r4)
            r4 = r2
            goto L_0x0557
        L_0x0544:
            r3 = 4
            r5 = 13
            r7 = 8
            r11 = 12
            int r0 = r0 + r2
            r6.j(r0)
            goto L_0x04ad
        L_0x0551:
            r3 = 4
            r7 = 8
            r11 = 12
            goto L_0x052e
        L_0x0557:
            com.google.android.gms.internal.ads.a5 r0 = r10.b(r4)
            r10 = r0
            goto L_0x0491
        L_0x055e:
            r3 = 4
            r7 = 8
            r11 = 12
            r0 = -1451722374(0xffffffffa978797a, float:-5.5172426E-14)
            if (r15 != r0) goto L_0x0491
            short r0 = r6.d()
            r5 = 2
            r6.k(r5)
            java.nio.charset.Charset r2 = java.nio.charset.StandardCharsets.UTF_8
            java.lang.String r0 = r6.b(r0, r2)
            r2 = 43
            int r2 = r0.lastIndexOf(r2)
            r4 = 45
            int r4 = r0.lastIndexOf(r4)
            int r2 = java.lang.Math.max(r2, r4)
            r4 = 0
            java.lang.String r5 = r0.substring(r4, r2)     // Catch:{ IndexOutOfBoundsException | NumberFormatException -> 0x05b2 }
            float r4 = java.lang.Float.parseFloat(r5)     // Catch:{ IndexOutOfBoundsException | NumberFormatException -> 0x05b2 }
            int r5 = r0.length()     // Catch:{ IndexOutOfBoundsException | NumberFormatException -> 0x05b2 }
            r16 = -1
            int r5 = r5 + -1
            java.lang.String r0 = r0.substring(r2, r5)     // Catch:{ IndexOutOfBoundsException | NumberFormatException -> 0x05b4 }
            float r0 = java.lang.Float.parseFloat(r0)     // Catch:{ IndexOutOfBoundsException | NumberFormatException -> 0x05b4 }
            com.google.android.gms.internal.ads.a5 r2 = new com.google.android.gms.internal.ads.a5     // Catch:{ IndexOutOfBoundsException | NumberFormatException -> 0x05b4 }
            com.google.android.gms.internal.ads.Cp r5 = new com.google.android.gms.internal.ads.Cp     // Catch:{ IndexOutOfBoundsException | NumberFormatException -> 0x05b4 }
            r5.<init>(r4, r0)     // Catch:{ IndexOutOfBoundsException | NumberFormatException -> 0x05b4 }
            r0 = 1
            com.google.android.gms.internal.ads.M4[] r4 = new com.google.android.gms.internal.ads.M4[r0]     // Catch:{ IndexOutOfBoundsException | NumberFormatException -> 0x05b4 }
            r25 = 0
            r4[r25] = r5     // Catch:{ IndexOutOfBoundsException | NumberFormatException -> 0x05b4 }
            r2.<init>((com.google.android.gms.internal.ads.M4[]) r4)     // Catch:{ IndexOutOfBoundsException | NumberFormatException -> 0x05b4 }
            r4 = r2
            goto L_0x05b5
        L_0x05b2:
            r16 = -1
        L_0x05b4:
            r4 = 0
        L_0x05b5:
            com.google.android.gms.internal.ads.a5 r0 = r10.b(r4)
            r10 = r0
        L_0x05ba:
            r6.j(r13)
            r12 = r7
            r5 = r28
            r14 = r29
            r2 = r31
            r0 = r32
            r3 = 0
            r4 = 1
            goto L_0x0137
        L_0x05ca:
            r32 = r0
            r31 = r2
            r28 = r5
            r7 = r12
            r29 = r14
            r3 = 4
            r9.a(r10)
            r0 = r10
            goto L_0x05e4
        L_0x05d9:
            r32 = r0
            r31 = r2
            r28 = r5
            r7 = r12
            r29 = r14
            r3 = 4
            r0 = 0
        L_0x05e4:
            com.google.android.gms.internal.ads.a5 r2 = new com.google.android.gms.internal.ads.a5
            r4 = 1836476516(0x6d766864, float:4.7662196E27)
            com.google.android.gms.internal.ads.gp r4 = r8.e(r4)
            r4.getClass()
            com.google.android.gms.internal.ads.fn r4 = r4.f14311c
            com.google.android.gms.internal.ads.Ip r4 = com.google.android.gms.internal.ads.C1449n1.b(r4)
            r5 = 1
            com.google.android.gms.internal.ads.M4[] r6 = new com.google.android.gms.internal.ads.M4[r5]
            r25 = 0
            r6[r25] = r4
            r2.<init>((com.google.android.gms.internal.ads.M4[]) r6)
            com.google.android.gms.internal.ads.p1 r15 = new com.google.android.gms.internal.ads.p1
            r15.<init>(r5)
            r10 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r12 = 0
            r13 = 0
            r26 = r7
            r4 = r16
            r14 = r29
            java.util.ArrayList r5 = com.google.android.gms.internal.ads.C1449n1.d(r8, r9, r10, r12, r13, r14, r15)
            java.lang.String r6 = com.google.android.gms.internal.ads.C1554pb.c(r5)
            r11 = r4
            r10 = 0
            r12 = 0
            r13 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
        L_0x0622:
            int r15 = r5.size()
            r18 = 0
            if (r10 >= r15) goto L_0x078b
            java.lang.Object r15 = r5.get(r10)
            com.google.android.gms.internal.ads.B1 r15 = (com.google.android.gms.internal.ads.B1) r15
            int r3 = r15.f8932b
            if (r3 != 0) goto L_0x064c
            r30 = r0
            r20 = r5
            r24 = r10
            r29 = r12
            r0 = r31
            r12 = r32
            r15 = 3
            r17 = 16
            r22 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
        L_0x0648:
            r27 = 1
            goto L_0x077c
        L_0x064c:
            com.google.android.gms.internal.ads.u1 r3 = new com.google.android.gms.internal.ads.u1
            r22 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            com.google.android.gms.internal.ads.K r7 = r1.f17146v
            r27 = 1
            int r8 = r12 + 1
            com.google.android.gms.internal.ads.y1 r4 = r15.f8931a
            r20 = r5
            int r5 = r4.f17688b
            com.google.android.gms.internal.ads.c0 r5 = r7.r(r12, r5)
            r3.<init>(r4, r15, r5)
            r12 = r8
            long r7 = r4.f17691e
            int r24 = (r7 > r22 ? 1 : (r7 == r22 ? 0 : -1))
            if (r24 == 0) goto L_0x066e
            goto L_0x0670
        L_0x066e:
            long r7 = r15.f8938h
        L_0x0670:
            r5.getClass()
            long r13 = java.lang.Math.max(r13, r7)
            com.google.android.gms.internal.ads.WG r5 = r4.f17693g
            r24 = r10
            java.lang.String r10 = r5.f12553m
            r29 = r12
            java.lang.String r12 = "audio/true-hd"
            boolean r10 = r12.equals(r10)
            int r12 = r15.f8935e
            if (r10 == 0) goto L_0x068e
            r17 = 16
            int r12 = r12 * 16
            goto L_0x0692
        L_0x068e:
            r17 = 16
            int r12 = r12 + 30
        L_0x0692:
            com.google.android.gms.internal.ads.yG r10 = new com.google.android.gms.internal.ads.yG
            r10.<init>(r5)
            r10.f17742m = r12
            int r4 = r4.f17688b
            r12 = 2
            if (r4 != r12) goto L_0x06d0
            int r12 = r1.f17127b
            r12 = r12 & 8
            r30 = r12
            int r12 = r5.f12547f
            if (r30 == 0) goto L_0x06b3
            r30 = r12
            r12 = -1
            if (r11 != r12) goto L_0x06af
            r12 = 1
            goto L_0x06b0
        L_0x06af:
            r12 = 2
        L_0x06b0:
            r12 = r30 | r12
            goto L_0x06b5
        L_0x06b3:
            r30 = r12
        L_0x06b5:
            float r5 = r5.f12562v
            r30 = -1082130432(0xffffffffbf800000, float:-1.0)
            int r5 = (r5 > r30 ? 1 : (r5 == r30 ? 0 : -1))
            if (r5 != 0) goto L_0x06ce
            int r5 = (r7 > r18 ? 1 : (r7 == r18 ? 0 : -1))
            if (r5 <= 0) goto L_0x06ce
            int r5 = r15.f8932b
            if (r5 <= 0) goto L_0x06ce
            float r7 = (float) r7
            float r5 = (float) r5
            r8 = 1232348160(0x49742400, float:1000000.0)
            float r7 = r7 / r8
            float r5 = r5 / r7
            r10.f17750u = r5
        L_0x06ce:
            r10.f17736f = r12
        L_0x06d0:
            r5 = 1
            if (r4 != r5) goto L_0x06e0
            int r5 = r9.f11274a
            r12 = -1
            if (r5 == r12) goto L_0x06e0
            int r7 = r9.f11275b
            if (r7 == r12) goto L_0x06e0
            r10.E = r5
            r10.f17728F = r7
        L_0x06e0:
            java.util.ArrayList r5 = r1.f17134i
            boolean r7 = r5.isEmpty()
            if (r7 == 0) goto L_0x06ea
            r7 = 0
            goto L_0x06ef
        L_0x06ea:
            com.google.android.gms.internal.ads.a5 r7 = new com.google.android.gms.internal.ads.a5
            r7.<init>((java.util.List) r5)
        L_0x06ef:
            com.google.android.gms.internal.ads.a5[] r5 = new com.google.android.gms.internal.ads.C0881a5[]{r7, r0, r2}
            com.google.android.gms.internal.ads.a5 r7 = new com.google.android.gms.internal.ads.a5
            r12 = 0
            com.google.android.gms.internal.ads.M4[] r8 = new com.google.android.gms.internal.ads.M4[r12]
            r7.<init>((com.google.android.gms.internal.ads.M4[]) r8)
            if (r32 == 0) goto L_0x073f
            r12 = r32
            r8 = 0
        L_0x0700:
            com.google.android.gms.internal.ads.M4[] r15 = r12.f13194a
            r30 = r0
            int r0 = r15.length
            if (r8 >= r0) goto L_0x073d
            r0 = r15[r8]
            boolean r15 = r0 instanceof com.google.android.gms.internal.ads.Yo
            if (r15 == 0) goto L_0x072c
            com.google.android.gms.internal.ads.Yo r0 = (com.google.android.gms.internal.ads.Yo) r0
            java.lang.String r15 = r0.f12949a
            r18 = r0
            java.lang.String r0 = "com.android.capture.fps"
            boolean r0 = r15.equals(r0)
            if (r0 == 0) goto L_0x072e
            r0 = 2
            if (r4 != r0) goto L_0x072a
            r0 = 1
            com.google.android.gms.internal.ads.M4[] r15 = new com.google.android.gms.internal.ads.M4[r0]
            r25 = 0
            r15[r25] = r18
            com.google.android.gms.internal.ads.a5 r7 = r7.a(r15)
            goto L_0x0739
        L_0x072a:
            r25 = 0
        L_0x072c:
            r0 = 1
            goto L_0x0739
        L_0x072e:
            r0 = 1
            r25 = 0
            com.google.android.gms.internal.ads.M4[] r15 = new com.google.android.gms.internal.ads.M4[r0]
            r15[r25] = r18
            com.google.android.gms.internal.ads.a5 r7 = r7.a(r15)
        L_0x0739:
            int r8 = r8 + r0
            r0 = r30
            goto L_0x0700
        L_0x073d:
            r0 = 1
            goto L_0x0744
        L_0x073f:
            r30 = r0
            r12 = r32
            goto L_0x073d
        L_0x0744:
            r8 = 0
            r15 = 3
        L_0x0746:
            if (r8 >= r15) goto L_0x0754
            r27 = r0
            r0 = r5[r8]
            com.google.android.gms.internal.ads.a5 r7 = r7.b(r0)
            int r8 = r8 + 1
            r0 = 1
            goto L_0x0746
        L_0x0754:
            com.google.android.gms.internal.ads.M4[] r0 = r7.f13194a
            int r0 = r0.length
            if (r0 <= 0) goto L_0x075b
            r10.j = r7
        L_0x075b:
            r10.a(r6)
            com.google.android.gms.internal.ads.WG r0 = new com.google.android.gms.internal.ads.WG
            r0.<init>(r10)
            com.google.android.gms.internal.ads.c0 r5 = r3.f16852c
            r5.f(r0)
            r5 = 2
            if (r4 != r5) goto L_0x0775
            r4 = -1
            if (r11 != r4) goto L_0x0772
            int r11 = r31.size()
        L_0x0772:
            r0 = r31
            goto L_0x0777
        L_0x0775:
            r4 = -1
            goto L_0x0772
        L_0x0777:
            r0.add(r3)
            goto L_0x0648
        L_0x077c:
            int r10 = r24 + 1
            r31 = r0
            r32 = r12
            r5 = r20
            r12 = r29
            r0 = r30
            r3 = 4
            goto L_0x0622
        L_0x078b:
            r0 = r31
            r17 = 16
            r1.f17149y = r11
            r1.f17150z = r13
            r3 = 0
            com.google.android.gms.internal.ads.u1[] r2 = new com.google.android.gms.internal.ads.C1756u1[r3]
            java.lang.Object[] r0 = r0.toArray(r2)
            com.google.android.gms.internal.ads.u1[] r0 = (com.google.android.gms.internal.ads.C1756u1[]) r0
            r1.f17147w = r0
            int r2 = r0.length
            long[][] r3 = new long[r2][]
            int[] r5 = new int[r2]
            long[] r6 = new long[r2]
            boolean[] r2 = new boolean[r2]
            r7 = 0
        L_0x07a8:
            int r8 = r0.length
            if (r7 >= r8) goto L_0x07c6
            r8 = r0[r7]
            com.google.android.gms.internal.ads.B1 r8 = r8.f16851b
            int r8 = r8.f8932b
            long[] r8 = new long[r8]
            r3[r7] = r8
            r8 = r0[r7]
            com.google.android.gms.internal.ads.B1 r8 = r8.f16851b
            long[] r8 = r8.f8936f
            r25 = 0
            r9 = r8[r25]
            r6[r7] = r9
            r27 = 1
            int r7 = r7 + 1
            goto L_0x07a8
        L_0x07c6:
            r25 = 0
            r7 = r25
        L_0x07ca:
            int r8 = r0.length
            if (r7 >= r8) goto L_0x0810
            r8 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            r11 = r4
            r9 = r8
            r8 = r25
        L_0x07d6:
            int r12 = r0.length
            if (r8 >= r12) goto L_0x07ea
            boolean r12 = r2[r8]
            if (r12 != 0) goto L_0x07e5
            r12 = r6[r8]
            int r14 = (r12 > r9 ? 1 : (r12 == r9 ? 0 : -1))
            if (r14 > 0) goto L_0x07e5
            r11 = r8
            r9 = r12
        L_0x07e5:
            r27 = 1
            int r8 = r8 + 1
            goto L_0x07d6
        L_0x07ea:
            r27 = 1
            r8 = r5[r11]
            r9 = r3[r11]
            r9[r8] = r18
            r10 = r0[r11]
            com.google.android.gms.internal.ads.B1 r10 = r10.f16851b
            int[] r12 = r10.f8934d
            r12 = r12[r8]
            long r12 = (long) r12
            long r18 = r18 + r12
            int r8 = r8 + 1
            r5[r11] = r8
            int r9 = r9.length
            if (r8 >= r9) goto L_0x080b
            long[] r9 = r10.f8936f
            r8 = r9[r8]
            r6[r11] = r8
            goto L_0x07ca
        L_0x080b:
            r2[r11] = r27
            int r7 = r7 + 1
            goto L_0x07ca
        L_0x0810:
            r27 = 1
            r1.f17148x = r3
            com.google.android.gms.internal.ads.K r0 = r1.f17146v
            r0.q()
            com.google.android.gms.internal.ads.K r0 = r1.f17146v
            r0.t(r1)
            r28.clear()
            r5 = 2
            r1.f17135k = r5
        L_0x0824:
            r2 = r17
            r3 = r25
            r4 = r27
            r0 = 4
            goto L_0x0007
        L_0x082d:
            r17 = r2
            r25 = r3
            r27 = r4
            r28 = r5
            boolean r0 = r28.isEmpty()
            if (r0 != 0) goto L_0x0824
            java.lang.Object r0 = r28.peek()
            com.google.android.gms.internal.ads.ap r0 = (com.google.android.gms.internal.ads.C0909ap) r0
            java.util.ArrayList r0 = r0.f13310e
            r0.add(r8)
            goto L_0x0824
        L_0x0847:
            int r0 = r1.f17135k
            r5 = 2
            if (r0 == r5) goto L_0x084f
            r1.k()
        L_0x084f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C1800v1.l(long):void");
    }

    public C1800v1(Q1 q12, int i6) {
        this.f17126a = q12;
        this.f17127b = i6;
        Ku ku = Mu.f10874s;
        this.j = C0960bv.f13573v;
        this.f17135k = 0;
        this.f17133h = new C1888x1();
        this.f17134i = new ArrayList();
        this.f17131f = new C1128fn(16);
        this.f17132g = new ArrayDeque();
        this.f17128c = new C1128fn(Ih.f10311Z);
        this.f17129d = new C1128fn(6);
        this.f17130e = new C1128fn();
        this.f17140p = -1;
        this.f17146v = K.f10474d;
        this.f17147w = new C1756u1[0];
    }
}
