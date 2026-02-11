package com.google.android.gms.internal.ads;

import android.util.SparseArray;
import java.util.List;

/* renamed from: com.google.android.gms.internal.ads.a3  reason: case insensitive filesystem */
public final class C0879a3 implements I {

    /* renamed from: a  reason: collision with root package name */
    public final C1567po f13184a = new C1567po();

    /* renamed from: b  reason: collision with root package name */
    public final SparseArray f13185b = new SparseArray();

    /* renamed from: c  reason: collision with root package name */
    public final C1128fn f13186c = new C1128fn(4096);

    /* renamed from: d  reason: collision with root package name */
    public final Y2 f13187d = new Y2(0);

    /* renamed from: e  reason: collision with root package name */
    public boolean f13188e;

    /* renamed from: f  reason: collision with root package name */
    public boolean f13189f;

    /* renamed from: g  reason: collision with root package name */
    public boolean f13190g;

    /* renamed from: h  reason: collision with root package name */
    public long f13191h;

    /* renamed from: i  reason: collision with root package name */
    public C1580q0 f13192i;
    public C1376lG j;

    /* renamed from: k  reason: collision with root package name */
    public boolean f13193k;

    public final boolean c(J j5) {
        byte[] bArr = new byte[14];
        E e4 = (E) j5;
        e4.B(bArr, 0, 14, false);
        if ((((bArr[0] & 255) << 24) | ((bArr[1] & 255) << 16) | ((bArr[2] & 255) << 8) | (bArr[3] & 255)) == 442 && (bArr[4] & 196) == 68 && (bArr[6] & 4) == 4 && (bArr[8] & 4) == 4 && (bArr[9] & 1) == 1 && (bArr[12] & 3) == 3) {
            e4.g(bArr[13] & 7, false);
            e4.B(bArr, 0, 3, false);
            if ((((bArr[0] & 255) << 16) | ((bArr[1] & 255) << 8) | (bArr[2] & 255)) == 1) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:12:0x001f, code lost:
        if (r0 != r7) goto L_0x0021;
     */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x0029  */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x0035 A[LOOP:0: B:18:0x002d->B:20:0x0035, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x0045 A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void e(long r5, long r7) {
        /*
            r4 = this;
            com.google.android.gms.internal.ads.po r5 = r4.f13184a
            monitor-enter(r5)
            long r0 = r5.f15977b     // Catch:{ all -> 0x0046 }
            monitor-exit(r5)
            r2 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r6 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r6 == 0) goto L_0x0021
            long r0 = r5.d()
            int r6 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r6 == 0) goto L_0x0024
            r2 = 0
            int r6 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r6 == 0) goto L_0x0024
            int r6 = (r0 > r7 ? 1 : (r0 == r7 ? 0 : -1))
            if (r6 == 0) goto L_0x0024
        L_0x0021:
            r5.e(r7)
        L_0x0024:
            com.google.android.gms.internal.ads.q0 r5 = r4.f13192i
            r6 = 0
            if (r5 == 0) goto L_0x002c
            r5.b(r7)
        L_0x002c:
            r5 = r6
        L_0x002d:
            android.util.SparseArray r7 = r4.f13185b
            int r8 = r7.size()
            if (r5 >= r8) goto L_0x0045
            java.lang.Object r7 = r7.valueAt(r5)
            com.google.android.gms.internal.ads.Z2 r7 = (com.google.android.gms.internal.ads.Z2) r7
            r7.f13010f = r6
            com.google.android.gms.internal.ads.H2 r7 = r7.f13005a
            r7.b()
            int r5 = r5 + 1
            goto L_0x002d
        L_0x0045:
            return
        L_0x0046:
            r6 = move-exception
            monitor-exit(r5)     // Catch:{ all -> 0x0046 }
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C0879a3.e(long, long):void");
    }

    public final void f(K k5) {
        this.j = (C1376lG) k5;
    }

    public final List h() {
        Ku ku = Mu.f10874s;
        return C0960bv.f13573v;
    }

    /* JADX WARNING: Removed duplicated region for block: B:98:0x0233  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int i(com.google.android.gms.internal.ads.J r26, Q3.z r27) {
        /*
            r25 = this;
            r0 = r25
            r1 = r27
            com.google.android.gms.internal.ads.lG r2 = r0.j
            com.google.android.gms.internal.ads.C7.I(r2)
            r2 = r26
            com.google.android.gms.internal.ads.E r2 = (com.google.android.gms.internal.ads.E) r2
            long r12 = r2.f9408t
            r17 = -1
            int r2 = (r12 > r17 ? 1 : (r12 == r17 ? 0 : -1))
            r3 = 1
            r4 = 0
            r5 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r7 = 442(0x1ba, float:6.2E-43)
            com.google.android.gms.internal.ads.Y2 r8 = r0.f13187d
            r9 = 0
            if (r2 == 0) goto L_0x0108
            boolean r11 = r8.f12790c
            if (r11 == 0) goto L_0x0028
            goto L_0x0108
        L_0x0028:
            boolean r2 = r8.f12792e
            com.google.android.gms.internal.ads.fn r11 = r8.f12789b
            r12 = 20000(0x4e20, double:9.8813E-320)
            if (r2 != 0) goto L_0x0077
            r2 = r26
            com.google.android.gms.internal.ads.E r2 = (com.google.android.gms.internal.ads.E) r2
            long r9 = r2.f9408t
            long r12 = java.lang.Math.min(r12, r9)
            int r12 = (int) r12
            long r13 = (long) r12
            long r9 = r9 - r13
            long r13 = r2.f9409u
            int r13 = (r13 > r9 ? 1 : (r13 == r9 ? 0 : -1))
            if (r13 == 0) goto L_0x0046
            r1.f5280a = r9
            return r3
        L_0x0046:
            r11.g(r12)
            r2.f9411w = r4
            byte[] r1 = r11.f14189a
            r2.B(r1, r4, r12, r4)
            int r1 = r11.f14190b
            int r2 = r11.f14191c
            int r2 = r2 + -4
        L_0x0056:
            if (r2 < r1) goto L_0x0072
            byte[] r9 = r11.f14189a
            int r9 = com.google.android.gms.internal.ads.Y2.c(r2, r9)
            if (r9 != r7) goto L_0x006f
            int r9 = r2 + 4
            r11.j(r9)
            long r9 = com.google.android.gms.internal.ads.Y2.a(r11)
            int r12 = (r9 > r5 ? 1 : (r9 == r5 ? 0 : -1))
            if (r12 == 0) goto L_0x006f
            r5 = r9
            goto L_0x0072
        L_0x006f:
            int r2 = r2 + -1
            goto L_0x0056
        L_0x0072:
            r8.f12794g = r5
            r8.f12792e = r3
            return r4
        L_0x0077:
            long r14 = r8.f12794g
            int r2 = (r14 > r5 ? 1 : (r14 == r5 ? 0 : -1))
            if (r2 != 0) goto L_0x008c
            r1 = r26
            com.google.android.gms.internal.ads.E r1 = (com.google.android.gms.internal.ads.E) r1
            byte[] r2 = com.google.android.gms.internal.ads.So.f11892c
            int r5 = r2.length
            r11.h(r4, r2)
            r8.f12790c = r3
            r1.f9411w = r4
            return r4
        L_0x008c:
            boolean r2 = r8.f12791d
            if (r2 != 0) goto L_0x00d5
            r2 = r26
            com.google.android.gms.internal.ads.E r2 = (com.google.android.gms.internal.ads.E) r2
            long r14 = r2.f9408t
            long r12 = java.lang.Math.min(r12, r14)
            int r12 = (int) r12
            long r13 = r2.f9409u
            int r13 = (r13 > r9 ? 1 : (r13 == r9 ? 0 : -1))
            if (r13 == 0) goto L_0x00a4
            r1.f5280a = r9
            return r3
        L_0x00a4:
            r11.g(r12)
            r2.f9411w = r4
            byte[] r1 = r11.f14189a
            r2.B(r1, r4, r12, r4)
            int r1 = r11.f14190b
            int r2 = r11.f14191c
        L_0x00b2:
            int r9 = r2 + -3
            if (r1 >= r9) goto L_0x00d0
            byte[] r9 = r11.f14189a
            int r9 = com.google.android.gms.internal.ads.Y2.c(r1, r9)
            if (r9 != r7) goto L_0x00cd
            int r9 = r1 + 4
            r11.j(r9)
            long r9 = com.google.android.gms.internal.ads.Y2.a(r11)
            int r12 = (r9 > r5 ? 1 : (r9 == r5 ? 0 : -1))
            if (r12 == 0) goto L_0x00cd
            r5 = r9
            goto L_0x00d0
        L_0x00cd:
            int r1 = r1 + 1
            goto L_0x00b2
        L_0x00d0:
            r8.f12793f = r5
            r8.f12791d = r3
            return r4
        L_0x00d5:
            long r1 = r8.f12793f
            int r5 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            if (r5 != 0) goto L_0x00ea
            r1 = r26
            com.google.android.gms.internal.ads.E r1 = (com.google.android.gms.internal.ads.E) r1
            byte[] r2 = com.google.android.gms.internal.ads.So.f11892c
            int r5 = r2.length
            r11.h(r4, r2)
            r8.f12790c = r3
            r1.f9411w = r4
            return r4
        L_0x00ea:
            com.google.android.gms.internal.ads.po r5 = r8.f12788a
            long r1 = r5.b(r1)
            long r6 = r8.f12794g
            long r5 = r5.c(r6)
            long r5 = r5 - r1
            r8.f12795h = r5
            r1 = r26
            com.google.android.gms.internal.ads.E r1 = (com.google.android.gms.internal.ads.E) r1
            byte[] r2 = com.google.android.gms.internal.ads.So.f11892c
            int r5 = r2.length
            r11.h(r4, r2)
            r8.f12790c = r3
            r1.f9411w = r4
            return r4
        L_0x0108:
            boolean r11 = r0.f13193k
            if (r11 != 0) goto L_0x015c
            r0.f13193k = r3
            r14 = r5
            r5 = r7
            long r6 = r8.f12795h
            int r11 = (r6 > r14 ? 1 : (r6 == r14 ? 0 : -1))
            if (r11 == 0) goto L_0x014e
            r11 = r3
            com.google.android.gms.internal.ads.q0 r3 = new com.google.android.gms.internal.ads.q0
            r14 = r4
            com.google.android.gms.internal.ads.t1 r4 = new com.google.android.gms.internal.ads.t1
            r15 = 11
            r4.<init>((int) r15)
            r15 = r5
            com.google.android.gms.internal.ads.Vb r5 = new com.google.android.gms.internal.ads.Vb
            com.google.android.gms.internal.ads.po r8 = r8.f12788a
            r5.<init>((com.google.android.gms.internal.ads.C1567po) r8)
            r19 = 1
            long r19 = r6 + r19
            r8 = r14
            r16 = r15
            r14 = 188(0xbc, double:9.3E-322)
            r21 = r16
            r16 = 1000(0x3e8, float:1.401E-42)
            r22 = r9
            r9 = r11
            r10 = 0
            r24 = r2
            r8 = r19
            r1 = r22
            r3.<init>(r4, r5, r6, r8, r10, r12, r14, r16)
            r0.f13192i = r3
            com.google.android.gms.internal.ads.lG r4 = r0.j
            com.google.android.gms.internal.ads.y r3 = r3.f16019a
            r4.t(r3)
            goto L_0x015f
        L_0x014e:
            r24 = r2
            r1 = r9
            com.google.android.gms.internal.ads.lG r3 = r0.j
            com.google.android.gms.internal.ads.M r4 = new com.google.android.gms.internal.ads.M
            r4.<init>(r6, r1)
            r3.t(r4)
            goto L_0x015f
        L_0x015c:
            r24 = r2
            r1 = r9
        L_0x015f:
            com.google.android.gms.internal.ads.q0 r3 = r0.f13192i
            if (r3 == 0) goto L_0x0172
            com.google.android.gms.internal.ads.z r4 = r3.f16021c
            if (r4 == 0) goto L_0x0172
            r1 = r26
            com.google.android.gms.internal.ads.E r1 = (com.google.android.gms.internal.ads.E) r1
            r2 = r27
            int r1 = r3.a(r1, r2)
            return r1
        L_0x0172:
            r3 = r26
            com.google.android.gms.internal.ads.E r3 = (com.google.android.gms.internal.ads.E) r3
            r14 = 0
            r3.f9411w = r14
            if (r24 == 0) goto L_0x0181
            long r4 = r3.b()
            long r12 = r12 - r4
            goto L_0x0183
        L_0x0181:
            r12 = r17
        L_0x0183:
            int r4 = (r12 > r17 ? 1 : (r12 == r17 ? 0 : -1))
            if (r4 == 0) goto L_0x018d
            r4 = 4
            int r4 = (r12 > r4 ? 1 : (r12 == r4 ? 0 : -1))
            if (r4 < 0) goto L_0x01a5
        L_0x018d:
            com.google.android.gms.internal.ads.fn r4 = r0.f13186c
            byte[] r5 = r4.f14189a
            r6 = 4
            r9 = 1
            boolean r5 = r3.B(r5, r14, r6, r9)
            if (r5 != 0) goto L_0x019a
            goto L_0x01a5
        L_0x019a:
            r4.j(r14)
            int r5 = r4.q()
            r7 = 441(0x1b9, float:6.18E-43)
            if (r5 != r7) goto L_0x01a7
        L_0x01a5:
            r1 = -1
            return r1
        L_0x01a7:
            r15 = 442(0x1ba, float:6.2E-43)
            if (r5 != r15) goto L_0x01c3
            byte[] r1 = r4.f14189a
            r2 = 10
            r3.B(r1, r14, r2, r14)
            r1 = 9
            r4.j(r1)
            int r1 = r4.v()
            r1 = r1 & 7
            int r1 = r1 + 14
            r3.k(r1)
            return r14
        L_0x01c3:
            r7 = 443(0x1bb, float:6.21E-43)
            r8 = 2
            r10 = 6
            if (r5 != r7) goto L_0x01da
            byte[] r1 = r4.f14189a
            r3.B(r1, r14, r8, r14)
            r4.j(r14)
            int r1 = r4.z()
            int r1 = r1 + r10
            r3.k(r1)
            return r14
        L_0x01da:
            int r7 = r5 >> 8
            if (r7 == r9) goto L_0x01e2
            r3.k(r9)
            return r14
        L_0x01e2:
            r7 = r5 & 255(0xff, float:3.57E-43)
            android.util.SparseArray r11 = r0.f13185b
            java.lang.Object r12 = r11.get(r7)
            com.google.android.gms.internal.ads.Z2 r12 = (com.google.android.gms.internal.ads.Z2) r12
            boolean r13 = r0.f13188e
            if (r13 != 0) goto L_0x026c
            if (r12 != 0) goto L_0x024c
            r13 = 0
            r15 = 189(0xbd, float:2.65E-43)
            java.lang.String r1 = "video/mp2p"
            if (r7 != r15) goto L_0x020a
            com.google.android.gms.internal.ads.C2 r2 = new com.google.android.gms.internal.ads.C2
            r5 = 0
            r2.<init>(r14, r5, r13, r1)
            r0.f13189f = r9
            r26 = r10
            r15 = r11
            long r10 = r3.f9409u
            r0.f13191h = r10
        L_0x0208:
            r13 = r2
            goto L_0x0231
        L_0x020a:
            r26 = r10
            r15 = r11
            r2 = r5 & 224(0xe0, float:3.14E-43)
            r10 = 192(0xc0, float:2.69E-43)
            if (r2 != r10) goto L_0x021f
            com.google.android.gms.internal.ads.T2 r2 = new com.google.android.gms.internal.ads.T2
            r2.<init>(r13, r14, r1)
            r0.f13189f = r9
            long r10 = r3.f9409u
            r0.f13191h = r10
            goto L_0x0208
        L_0x021f:
            r2 = r5 & 240(0xf0, float:3.36E-43)
            r5 = 224(0xe0, float:3.14E-43)
            if (r2 != r5) goto L_0x0231
            com.google.android.gms.internal.ads.K2 r2 = new com.google.android.gms.internal.ads.K2
            r2.<init>(r13, r1)
            r0.f13190g = r9
            long r10 = r3.f9409u
            r0.f13191h = r10
            goto L_0x0208
        L_0x0231:
            if (r13 == 0) goto L_0x024e
            F1.u r1 = new F1.u
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = 256(0x100, float:3.59E-43)
            r1.<init>(r2, r7, r5)
            com.google.android.gms.internal.ads.lG r2 = r0.j
            r13.e(r2, r1)
            com.google.android.gms.internal.ads.Z2 r12 = new com.google.android.gms.internal.ads.Z2
            com.google.android.gms.internal.ads.po r1 = r0.f13184a
            r12.<init>(r13, r1)
            r15.put(r7, r12)
            goto L_0x024e
        L_0x024c:
            r26 = r10
        L_0x024e:
            boolean r1 = r0.f13189f
            r10 = 1048576(0x100000, double:5.180654E-318)
            if (r1 == 0) goto L_0x025e
            boolean r1 = r0.f13190g
            if (r1 == 0) goto L_0x025e
            long r1 = r0.f13191h
            r10 = 8192(0x2000, double:4.0474E-320)
            long r10 = r10 + r1
        L_0x025e:
            long r1 = r3.f9409u
            int r1 = (r1 > r10 ? 1 : (r1 == r10 ? 0 : -1))
            if (r1 <= 0) goto L_0x026e
            r0.f13188e = r9
            com.google.android.gms.internal.ads.lG r1 = r0.j
            r1.q()
            goto L_0x026e
        L_0x026c:
            r26 = r10
        L_0x026e:
            byte[] r1 = r4.f14189a
            r3.B(r1, r14, r8, r14)
            r4.j(r14)
            int r1 = r4.z()
            int r1 = r1 + 6
            if (r12 != 0) goto L_0x0282
            r3.k(r1)
            return r14
        L_0x0282:
            r4.g(r1)
            byte[] r2 = r4.f14189a
            r3.A(r2, r14, r1, r14)
            r1 = r26
            r4.j(r1)
            com.google.android.gms.internal.ads.e0 r1 = r12.f13007c
            byte[] r2 = r1.f13975b
            r3 = 3
            r4.f(r2, r14, r3)
            r1.s(r14)
            r2 = 8
            r1.u(r2)
            boolean r5 = r1.w()
            r12.f13008d = r5
            boolean r5 = r1.w()
            r12.f13009e = r5
            r5 = 6
            r1.u(r5)
            int r2 = r1.f(r2)
            byte[] r5 = r1.f13975b
            r4.f(r5, r14, r2)
            r1.s(r14)
            boolean r2 = r12.f13008d
            if (r2 == 0) goto L_0x031e
            r1.u(r6)
            int r2 = r1.f(r3)
            long r7 = (long) r2
            r1.u(r9)
            r2 = 15
            int r5 = r1.f(r2)
            int r5 = r5 << r2
            r1.u(r9)
            int r10 = r1.f(r2)
            long r10 = (long) r10
            r1.u(r9)
            boolean r13 = r12.f13010f
            com.google.android.gms.internal.ads.po r15 = r12.f13006b
            r16 = 30
            if (r13 != 0) goto L_0x0311
            boolean r13 = r12.f13009e
            if (r13 == 0) goto L_0x0311
            r1.u(r6)
            int r3 = r1.f(r3)
            r17 = r7
            long r6 = (long) r3
            long r6 = r6 << r16
            r1.u(r9)
            int r3 = r1.f(r2)
            int r3 = r3 << r2
            r1.u(r9)
            int r2 = r1.f(r2)
            r13 = r15
            long r14 = (long) r2
            r1.u(r9)
            long r1 = (long) r3
            long r1 = r1 | r6
            long r1 = r1 | r14
            r13.b(r1)
            r12.f13010f = r9
            goto L_0x0314
        L_0x0311:
            r17 = r7
            r13 = r15
        L_0x0314:
            long r1 = r17 << r16
            long r5 = (long) r5
            long r1 = r1 | r5
            long r1 = r1 | r10
            long r9 = r13.b(r1)
            goto L_0x0320
        L_0x031e:
            r9 = 0
        L_0x0320:
            com.google.android.gms.internal.ads.H2 r1 = r12.f13005a
            r2 = 4
            r1.f(r9, r2)
            r1.c(r4)
            r14 = 0
            r1.d(r14)
            byte[] r1 = r4.f14189a
            int r1 = r1.length
            r4.i(r1)
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C0879a3.i(com.google.android.gms.internal.ads.J, Q3.z):int");
    }
}
