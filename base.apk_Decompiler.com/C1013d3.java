package com.google.android.gms.internal.ads;

import B2.C0044k0;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import java.util.Collections;
import java.util.List;

/* renamed from: com.google.android.gms.internal.ads.d3  reason: case insensitive filesystem */
public final class C1013d3 implements I {

    /* renamed from: a  reason: collision with root package name */
    public final List f13796a;

    /* renamed from: b  reason: collision with root package name */
    public final C1128fn f13797b = new C1128fn(0, new byte[9400]);

    /* renamed from: c  reason: collision with root package name */
    public final SparseIntArray f13798c;

    /* renamed from: d  reason: collision with root package name */
    public final Sn f13799d;

    /* renamed from: e  reason: collision with root package name */
    public final C1712t1 f13800e;

    /* renamed from: f  reason: collision with root package name */
    public final SparseArray f13801f;

    /* renamed from: g  reason: collision with root package name */
    public final SparseBooleanArray f13802g;

    /* renamed from: h  reason: collision with root package name */
    public final SparseBooleanArray f13803h;

    /* renamed from: i  reason: collision with root package name */
    public final Y2 f13804i;
    public C1580q0 j;

    /* renamed from: k  reason: collision with root package name */
    public K f13805k;

    /* renamed from: l  reason: collision with root package name */
    public boolean f13806l;

    /* renamed from: m  reason: collision with root package name */
    public boolean f13807m;

    /* renamed from: n  reason: collision with root package name */
    public boolean f13808n;

    /* renamed from: o  reason: collision with root package name */
    public int f13809o;

    public C1013d3(C1712t1 t1Var, C1567po poVar, Sn sn) {
        this.f13799d = sn;
        this.f13800e = t1Var;
        this.f13796a = Collections.singletonList(poVar);
        SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
        this.f13802g = sparseBooleanArray;
        this.f13803h = new SparseBooleanArray();
        SparseArray sparseArray = new SparseArray();
        this.f13801f = sparseArray;
        this.f13798c = new SparseIntArray();
        this.f13804i = new Y2(1);
        this.f13805k = K.f10474d;
        this.f13809o = -1;
        sparseBooleanArray.clear();
        sparseArray.clear();
        SparseArray sparseArray2 = new SparseArray();
        int size = sparseArray2.size();
        for (int i6 = 0; i6 < size; i6++) {
            this.f13801f.put(sparseArray2.keyAt(i6), (C1101f3) sparseArray2.valueAt(i6));
        }
        this.f13801f.put(0, new C0968c3(new Xi(this)));
    }

    public final boolean c(J j5) {
        byte[] bArr = this.f13797b.f14189a;
        E e4 = (E) j5;
        e4.B(bArr, 0, 940, false);
        int i6 = 0;
        while (i6 < 188) {
            int i7 = 0;
            while (i7 < 5) {
                if (bArr[(i7 * 188) + i6] != 71) {
                    i6++;
                } else {
                    i7++;
                }
            }
            e4.k(i6);
            return true;
        }
        return false;
    }

    public final void e(long j5, long j6) {
        C1580q0 q0Var;
        long j7;
        List list = this.f13796a;
        int size = list.size();
        int i6 = 0;
        for (int i7 = 0; i7 < size; i7++) {
            C1567po poVar = (C1567po) list.get(i7);
            synchronized (poVar) {
                j7 = poVar.f15977b;
            }
            if (j7 != -9223372036854775807L) {
                long d6 = poVar.d();
                if (d6 != -9223372036854775807L) {
                    if (d6 != 0) {
                        if (d6 == j6) {
                        }
                    }
                }
            }
            poVar.e(j6);
        }
        if (!(j6 == 0 || (q0Var = this.j) == null)) {
            q0Var.b(j6);
        }
        this.f13797b.g(0);
        this.f13798c.clear();
        while (true) {
            SparseArray sparseArray = this.f13801f;
            if (i6 < sparseArray.size()) {
                ((C1101f3) sparseArray.valueAt(i6)).j();
                i6++;
            } else {
                return;
            }
        }
    }

    public final void f(K k5) {
        this.f13805k = new C0044k0(k5, (Q1) this.f13800e);
    }

    public final List h() {
        Ku ku = Mu.f10874s;
        return C0960bv.f13573v;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:148:0x028b, code lost:
        if (r4 == false) goto L_0x028d;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int i(com.google.android.gms.internal.ads.J r24, Q3.z r25) {
        /*
            r23 = this;
            r0 = r23
            r1 = r25
            r2 = r24
            com.google.android.gms.internal.ads.E r2 = (com.google.android.gms.internal.ads.E) r2
            long r12 = r2.f9408t
            boolean r2 = r0.f13806l
            r3 = 71
            r4 = 0
            r5 = 1
            r17 = -1
            if (r2 == 0) goto L_0x0194
            int r2 = (r12 > r17 ? 1 : (r12 == r17 ? 0 : -1))
            com.google.android.gms.internal.ads.Y2 r8 = r0.f13804i
            r9 = 0
            if (r2 == 0) goto L_0x0020
            boolean r2 = r8.f12790c
            if (r2 == 0) goto L_0x0029
        L_0x0020:
            r11 = r3
            r7 = r4
            r15 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            goto L_0x0117
        L_0x0029:
            int r2 = r0.f13809o
            if (r2 > 0) goto L_0x0035
            r1 = r24
            com.google.android.gms.internal.ads.E r1 = (com.google.android.gms.internal.ads.E) r1
            r8.b(r1)
            return r4
        L_0x0035:
            boolean r11 = r8.f12792e
            r12 = 112800(0x1b8a0, double:5.57306E-319)
            com.google.android.gms.internal.ads.fn r14 = r8.f12789b
            if (r11 != 0) goto L_0x0099
            r9 = r24
            com.google.android.gms.internal.ads.E r9 = (com.google.android.gms.internal.ads.E) r9
            long r10 = r9.f9408t
            long r12 = java.lang.Math.min(r12, r10)
            int r12 = (int) r12
            r15 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            long r6 = (long) r12
            long r10 = r10 - r6
            long r6 = r9.f9409u
            int r6 = (r6 > r10 ? 1 : (r6 == r10 ? 0 : -1))
            if (r6 == 0) goto L_0x0059
            r1.f5280a = r10
            return r5
        L_0x0059:
            r14.g(r12)
            r9.f9411w = r4
            byte[] r1 = r14.f14189a
            r9.B(r1, r4, r12, r4)
            int r1 = r14.f14190b
            int r6 = r14.f14191c
            int r7 = r6 + -188
        L_0x0069:
            if (r7 < r1) goto L_0x0093
            byte[] r9 = r14.f14189a
            r10 = -4
            r11 = r4
        L_0x006f:
            r12 = 4
            if (r10 > r12) goto L_0x0090
            int r12 = r10 * 188
            int r12 = r12 + r7
            if (r12 < r1) goto L_0x007d
            if (r12 >= r6) goto L_0x007d
            byte r12 = r9[r12]
            if (r12 == r3) goto L_0x007f
        L_0x007d:
            r11 = r4
            goto L_0x008d
        L_0x007f:
            int r11 = r11 + r5
            r12 = 5
            if (r11 != r12) goto L_0x008d
            long r9 = com.google.android.gms.internal.ads.C1766uB.f(r14, r7, r2)
            int r11 = (r9 > r15 ? 1 : (r9 == r15 ? 0 : -1))
            if (r11 == 0) goto L_0x0090
            r6 = r9
            goto L_0x0094
        L_0x008d:
            int r10 = r10 + 1
            goto L_0x006f
        L_0x0090:
            int r7 = r7 + -1
            goto L_0x0069
        L_0x0093:
            r6 = r15
        L_0x0094:
            r8.f12794g = r6
            r8.f12792e = r5
            return r4
        L_0x0099:
            r15 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            long r6 = r8.f12794g
            int r6 = (r6 > r15 ? 1 : (r6 == r15 ? 0 : -1))
            if (r6 != 0) goto L_0x00ac
            r1 = r24
            com.google.android.gms.internal.ads.E r1 = (com.google.android.gms.internal.ads.E) r1
            r8.b(r1)
            return r4
        L_0x00ac:
            boolean r6 = r8.f12791d
            if (r6 != 0) goto L_0x00f1
            r6 = r24
            com.google.android.gms.internal.ads.E r6 = (com.google.android.gms.internal.ads.E) r6
            long r3 = r6.f9408t
            long r3 = java.lang.Math.min(r12, r3)
            int r3 = (int) r3
            long r12 = r6.f9409u
            int r4 = (r12 > r9 ? 1 : (r12 == r9 ? 0 : -1))
            if (r4 == 0) goto L_0x00c4
            r1.f5280a = r9
            return r5
        L_0x00c4:
            r14.g(r3)
            r7 = 0
            r6.f9411w = r7
            byte[] r1 = r14.f14189a
            r6.B(r1, r7, r3, r7)
            int r1 = r14.f14190b
            int r3 = r14.f14191c
        L_0x00d3:
            if (r1 >= r3) goto L_0x00ea
            byte[] r4 = r14.f14189a
            byte r4 = r4[r1]
            r11 = 71
            if (r4 == r11) goto L_0x00de
            goto L_0x00e7
        L_0x00de:
            long r9 = com.google.android.gms.internal.ads.C1766uB.f(r14, r1, r2)
            int r4 = (r9 > r15 ? 1 : (r9 == r15 ? 0 : -1))
            if (r4 == 0) goto L_0x00e7
            goto L_0x00eb
        L_0x00e7:
            int r1 = r1 + 1
            goto L_0x00d3
        L_0x00ea:
            r9 = r15
        L_0x00eb:
            r8.f12793f = r9
            r8.f12791d = r5
            r7 = 0
            return r7
        L_0x00f1:
            r7 = r4
            long r1 = r8.f12793f
            int r3 = (r1 > r15 ? 1 : (r1 == r15 ? 0 : -1))
            if (r3 != 0) goto L_0x0100
            r1 = r24
            com.google.android.gms.internal.ads.E r1 = (com.google.android.gms.internal.ads.E) r1
            r8.b(r1)
            return r7
        L_0x0100:
            com.google.android.gms.internal.ads.po r3 = r8.f12788a
            long r1 = r3.b(r1)
            long r4 = r8.f12794g
            long r3 = r3.c(r4)
            long r3 = r3 - r1
            r8.f12795h = r3
            r1 = r24
            com.google.android.gms.internal.ads.E r1 = (com.google.android.gms.internal.ads.E) r1
            r8.b(r1)
            return r7
        L_0x0117:
            boolean r2 = r0.f13807m
            if (r2 != 0) goto L_0x0164
            r0.f13807m = r5
            r2 = r7
            long r6 = r8.f12795h
            int r3 = (r6 > r15 ? 1 : (r6 == r15 ? 0 : -1))
            if (r3 == 0) goto L_0x0158
            com.google.android.gms.internal.ads.q0 r3 = new com.google.android.gms.internal.ads.q0
            int r4 = r0.f13809o
            com.google.android.gms.internal.ads.t1 r14 = new com.google.android.gms.internal.ads.t1
            r15 = 11
            r14.<init>((int) r15)
            r15 = r5
            com.google.android.gms.internal.ads.J3 r5 = new com.google.android.gms.internal.ads.J3
            com.google.android.gms.internal.ads.po r8 = r8.f12788a
            r5.<init>((int) r4, (com.google.android.gms.internal.ads.C1567po) r8)
            r19 = 1
            long r19 = r6 + r19
            r8 = r14
            r4 = r15
            r14 = 188(0xbc, double:9.3E-322)
            r16 = 940(0x3ac, float:1.317E-42)
            r21 = r9
            r9 = r11
            r10 = 0
            r4 = r8
            r8 = r19
            r1 = r21
            r3.<init>(r4, r5, r6, r8, r10, r12, r14, r16)
            r0.j = r3
            com.google.android.gms.internal.ads.K r4 = r0.f13805k
            com.google.android.gms.internal.ads.y r3 = r3.f16019a
            r4.t(r3)
            goto L_0x0165
        L_0x0158:
            r1 = r9
            com.google.android.gms.internal.ads.K r3 = r0.f13805k
            com.google.android.gms.internal.ads.M r4 = new com.google.android.gms.internal.ads.M
            r4.<init>(r6, r1)
            r3.t(r4)
            goto L_0x0165
        L_0x0164:
            r1 = r9
        L_0x0165:
            boolean r3 = r0.f13808n
            if (r3 == 0) goto L_0x0179
            r7 = 0
            r0.f13808n = r7
            r0.e(r1, r1)
            r3 = r24
            com.google.android.gms.internal.ads.E r3 = (com.google.android.gms.internal.ads.E) r3
            long r3 = r3.f9409u
            int r3 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r3 != 0) goto L_0x017d
        L_0x0179:
            r3 = r25
            r15 = 1
            goto L_0x0183
        L_0x017d:
            r3 = r25
            r3.f5280a = r1
            r15 = 1
            return r15
        L_0x0183:
            com.google.android.gms.internal.ads.q0 r1 = r0.j
            if (r1 == 0) goto L_0x0195
            com.google.android.gms.internal.ads.z r2 = r1.f16021c
            if (r2 == 0) goto L_0x0195
            r2 = r24
            com.google.android.gms.internal.ads.E r2 = (com.google.android.gms.internal.ads.E) r2
            int r1 = r1.a(r2, r3)
            return r1
        L_0x0194:
            r15 = r5
        L_0x0195:
            com.google.android.gms.internal.ads.fn r1 = r0.f13797b
            byte[] r2 = r1.f14189a
            int r3 = r1.f14190b
            int r3 = 9400 - r3
            r4 = 188(0xbc, float:2.63E-43)
            if (r3 < r4) goto L_0x01a2
            goto L_0x01b1
        L_0x01a2:
            int r3 = r1.o()
            if (r3 <= 0) goto L_0x01ae
            int r5 = r1.f14190b
            r7 = 0
            java.lang.System.arraycopy(r2, r5, r2, r7, r3)
        L_0x01ae:
            r1.h(r3, r2)
        L_0x01b1:
            int r3 = r1.o()
            android.util.SparseArray r5 = r0.f13801f
            r6 = -1
            if (r3 >= r4) goto L_0x01f5
            int r3 = r1.f14191c
            int r7 = 9400 - r3
            r8 = r24
            com.google.android.gms.internal.ads.E r8 = (com.google.android.gms.internal.ads.E) r8
            int r7 = r8.e(r2, r3, r7)
            if (r7 != r6) goto L_0x01f0
            r4 = 0
        L_0x01c9:
            int r1 = r5.size()
            if (r4 >= r1) goto L_0x01ef
            java.lang.Object r1 = r5.valueAt(r4)
            com.google.android.gms.internal.ads.f3 r1 = (com.google.android.gms.internal.ads.C1101f3) r1
            boolean r2 = r1 instanceof com.google.android.gms.internal.ads.X2
            if (r2 == 0) goto L_0x01ec
            com.google.android.gms.internal.ads.X2 r1 = (com.google.android.gms.internal.ads.X2) r1
            int r2 = r1.f12669c
            r3 = 3
            if (r2 != r3) goto L_0x01ec
            int r2 = r1.j
            if (r2 != r6) goto L_0x01ec
            com.google.android.gms.internal.ads.fn r2 = new com.google.android.gms.internal.ads.fn
            r2.<init>()
            r1.a(r15, r2)
        L_0x01ec:
            int r4 = r4 + 1
            goto L_0x01c9
        L_0x01ef:
            return r6
        L_0x01f0:
            int r3 = r3 + r7
            r1.i(r3)
            goto L_0x01b1
        L_0x01f5:
            int r2 = r1.f14190b
            int r3 = r1.f14191c
            byte[] r7 = r1.f14189a
        L_0x01fb:
            if (r2 >= r3) goto L_0x0206
            byte r8 = r7[r2]
            r11 = 71
            if (r8 == r11) goto L_0x0206
            int r2 = r2 + 1
            goto L_0x01fb
        L_0x0206:
            r1.j(r2)
            int r2 = r2 + r4
            int r3 = r1.f14191c
            if (r2 <= r3) goto L_0x0211
            r19 = 0
            return r19
        L_0x0211:
            r19 = 0
            int r4 = r1.q()
            r7 = 8388608(0x800000, float:1.17549435E-38)
            r7 = r7 & r4
            if (r7 == 0) goto L_0x0220
            r1.j(r2)
            return r19
        L_0x0220:
            r7 = 4194304(0x400000, float:5.877472E-39)
            r7 = r7 & r4
            if (r7 == 0) goto L_0x0227
            r7 = r15
            goto L_0x0228
        L_0x0227:
            r7 = 0
        L_0x0228:
            int r8 = r4 >> 8
            r9 = r4 & 32
            r10 = r4 & 16
            r8 = r8 & 8191(0x1fff, float:1.1478E-41)
            if (r10 == 0) goto L_0x0239
            java.lang.Object r5 = r5.get(r8)
            com.google.android.gms.internal.ads.f3 r5 = (com.google.android.gms.internal.ads.C1101f3) r5
            goto L_0x023a
        L_0x0239:
            r5 = 0
        L_0x023a:
            if (r5 != 0) goto L_0x0242
            r1.j(r2)
        L_0x023f:
            r19 = 0
            return r19
        L_0x0242:
            r19 = 0
            r4 = r4 & 15
            android.util.SparseIntArray r10 = r0.f13798c
            int r11 = r4 + -1
            int r11 = r10.get(r8, r11)
            r10.put(r8, r4)
            if (r11 != r4) goto L_0x0257
            r1.j(r2)
            return r19
        L_0x0257:
            int r11 = r11 + r15
            r10 = r11 & 15
            if (r4 == r10) goto L_0x025f
            r5.j()
        L_0x025f:
            if (r9 == 0) goto L_0x0275
            int r4 = r1.v()
            int r9 = r1.v()
            r9 = r9 & 64
            if (r9 == 0) goto L_0x026f
            r9 = 2
            goto L_0x0270
        L_0x026f:
            r9 = 0
        L_0x0270:
            r7 = r7 | r9
            int r4 = r4 + r6
            r1.k(r4)
        L_0x0275:
            boolean r4 = r0.f13806l
            if (r4 != 0) goto L_0x0282
            android.util.SparseBooleanArray r6 = r0.f13803h
            r9 = 0
            boolean r6 = r6.get(r8, r9)
            if (r6 != 0) goto L_0x028d
        L_0x0282:
            r1.i(r2)
            r5.a(r7, r1)
            r1.i(r3)
            if (r4 != 0) goto L_0x0297
        L_0x028d:
            boolean r3 = r0.f13806l
            if (r3 == 0) goto L_0x0297
            int r3 = (r12 > r17 ? 1 : (r12 == r17 ? 0 : -1))
            if (r3 == 0) goto L_0x0297
            r0.f13808n = r15
        L_0x0297:
            r1.j(r2)
            goto L_0x023f
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C1013d3.i(com.google.android.gms.internal.ads.J, Q3.z):int");
    }
}
