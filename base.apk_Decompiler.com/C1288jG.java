package com.google.android.gms.internal.ads;

import java.io.IOException;

/* renamed from: com.google.android.gms.internal.ads.jG  reason: case insensitive filesystem */
public final class C1288jG implements C1639rG {

    /* renamed from: a  reason: collision with root package name */
    public final int f14681a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ C1376lG f14682b;

    public C1288jG(C1376lG lGVar, int i6) {
        this.f14682b = lGVar;
        this.f14681a = i6;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:70:0x00fb, code lost:
        if (r0 != 0) goto L_0x0105;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int a(com.google.android.gms.internal.ads.Xr r18, com.google.android.gms.internal.ads.C1856wD r19, int r20) {
        /*
            r17 = this;
            r1 = r17
            r0 = r18
            r2 = r19
            com.google.android.gms.internal.ads.lG r3 = r1.f14682b
            int r4 = r1.f14681a
            boolean r5 = r3.B()
            r6 = -3
            if (r5 == 0) goto L_0x0012
            return r6
        L_0x0012:
            r3.x(r4)
            com.google.android.gms.internal.ads.qG[] r5 = r3.f15020H
            r5 = r5[r4]
            boolean r7 = r3.f15038b0
            r5.getClass()
            r8 = r20 & 2
            r9 = 0
            r10 = 1
            if (r8 == 0) goto L_0x0026
            r8 = r10
            goto L_0x0027
        L_0x0026:
            r8 = r9
        L_0x0027:
            com.google.android.gms.internal.ads.S1 r11 = r5.f16069b
            monitor-enter(r5)
            r2.f17342f = r9     // Catch:{ all -> 0x004d }
            int r12 = r5.f16083q     // Catch:{ all -> 0x004d }
            int r13 = r5.f16080n     // Catch:{ all -> 0x004d }
            if (r12 == r13) goto L_0x0034
            r13 = r10
            goto L_0x0035
        L_0x0034:
            r13 = r9
        L_0x0035:
            r14 = 4
            r15 = -4
            r16 = -5
            if (r13 != 0) goto L_0x0065
            if (r7 != 0) goto L_0x005c
            boolean r7 = r5.f16087u     // Catch:{ all -> 0x004d }
            if (r7 == 0) goto L_0x0042
            goto L_0x005c
        L_0x0042:
            com.google.android.gms.internal.ads.WG r7 = r5.f16090x     // Catch:{ all -> 0x004d }
            if (r7 == 0) goto L_0x0058
            if (r8 != 0) goto L_0x0050
            com.google.android.gms.internal.ads.WG r8 = r5.f16073f     // Catch:{ all -> 0x004d }
            if (r7 == r8) goto L_0x0058
            goto L_0x0050
        L_0x004d:
            r0 = move-exception
            goto L_0x010b
        L_0x0050:
            r5.k(r7, r0)     // Catch:{ all -> 0x004d }
            monitor-exit(r5)
        L_0x0054:
            r0 = r16
            goto L_0x00c8
        L_0x0058:
            monitor-exit(r5)
        L_0x0059:
            r0 = r6
            goto L_0x00c8
        L_0x005c:
            r2.f17652b = r14     // Catch:{ all -> 0x004d }
            r7 = -9223372036854775808
            r2.f17343g = r7     // Catch:{ all -> 0x004d }
            monitor-exit(r5)
        L_0x0063:
            r0 = r15
            goto L_0x00c8
        L_0x0065:
            com.google.android.gms.internal.ads.J3 r13 = r5.f16070c     // Catch:{ all -> 0x004d }
            int r9 = r5.f16081o     // Catch:{ all -> 0x004d }
            int r9 = r9 + r12
            java.lang.Object r9 = r13.b(r9)     // Catch:{ all -> 0x004d }
            com.google.android.gms.internal.ads.pG r9 = (com.google.android.gms.internal.ads.C1552pG) r9     // Catch:{ all -> 0x004d }
            com.google.android.gms.internal.ads.WG r9 = r9.f15786a     // Catch:{ all -> 0x004d }
            if (r8 != 0) goto L_0x00c3
            com.google.android.gms.internal.ads.WG r8 = r5.f16073f     // Catch:{ all -> 0x004d }
            if (r9 == r8) goto L_0x0079
            goto L_0x00c3
        L_0x0079:
            int r0 = r5.f16083q     // Catch:{ all -> 0x004d }
            int r0 = r5.i(r0)     // Catch:{ all -> 0x004d }
            com.google.android.gms.internal.ads.iq r8 = r5.f16067A     // Catch:{ all -> 0x004d }
            if (r8 == 0) goto L_0x0089
            int[] r8 = r5.f16077k     // Catch:{ all -> 0x004d }
            r8 = r8[r0]     // Catch:{ all -> 0x004d }
            r9 = 0
            goto L_0x008a
        L_0x0089:
            r9 = r10
        L_0x008a:
            if (r9 != 0) goto L_0x0090
            r2.f17342f = r10     // Catch:{ all -> 0x004d }
            monitor-exit(r5)
            goto L_0x0059
        L_0x0090:
            int[] r8 = r5.f16077k     // Catch:{ all -> 0x004d }
            r8 = r8[r0]     // Catch:{ all -> 0x004d }
            r2.f17652b = r8     // Catch:{ all -> 0x004d }
            int r9 = r5.f16083q     // Catch:{ all -> 0x004d }
            int r12 = r5.f16080n     // Catch:{ all -> 0x004d }
            int r12 = r12 + -1
            if (r9 != r12) goto L_0x00a9
            if (r7 != 0) goto L_0x00a4
            boolean r7 = r5.f16087u     // Catch:{ all -> 0x004d }
            if (r7 == 0) goto L_0x00a9
        L_0x00a4:
            r7 = 536870912(0x20000000, float:1.0842022E-19)
            r7 = r7 | r8
            r2.f17652b = r7     // Catch:{ all -> 0x004d }
        L_0x00a9:
            long[] r7 = r5.f16078l     // Catch:{ all -> 0x004d }
            r8 = r7[r0]     // Catch:{ all -> 0x004d }
            r2.f17343g = r8     // Catch:{ all -> 0x004d }
            int[] r7 = r5.j     // Catch:{ all -> 0x004d }
            r7 = r7[r0]     // Catch:{ all -> 0x004d }
            r11.f11701s = r7     // Catch:{ all -> 0x004d }
            long[] r7 = r5.f16076i     // Catch:{ all -> 0x004d }
            r8 = r7[r0]     // Catch:{ all -> 0x004d }
            r11.f11702t = r8     // Catch:{ all -> 0x004d }
            com.google.android.gms.internal.ads.b0[] r7 = r5.f16079m     // Catch:{ all -> 0x004d }
            r0 = r7[r0]     // Catch:{ all -> 0x004d }
            r11.f11703u = r0     // Catch:{ all -> 0x004d }
            monitor-exit(r5)
            goto L_0x0063
        L_0x00c3:
            r5.k(r9, r0)     // Catch:{ all -> 0x004d }
            monitor-exit(r5)
            goto L_0x0054
        L_0x00c8:
            if (r0 != r15) goto L_0x0104
            boolean r0 = r2.a(r14)
            if (r0 != 0) goto L_0x0105
            r0 = r20 & 1
            r7 = r20 & 4
            if (r7 != 0) goto L_0x00fb
            if (r0 == 0) goto L_0x00e8
            com.google.android.gms.internal.ads.oG r0 = r5.f16068a
            com.google.android.gms.internal.ads.S1 r5 = r5.f16069b
            java.lang.Object r7 = r0.f15539b
            com.google.android.gms.internal.ads.fn r7 = (com.google.android.gms.internal.ads.C1128fn) r7
            java.lang.Object r0 = r0.f15541d
            B2.J1 r0 = (B2.J1) r0
            com.google.android.gms.internal.ads.C1508oG.f(r0, r2, r5, r7)
            goto L_0x0105
        L_0x00e8:
            com.google.android.gms.internal.ads.oG r0 = r5.f16068a
            com.google.android.gms.internal.ads.S1 r7 = r5.f16069b
            java.lang.Object r8 = r0.f15539b
            com.google.android.gms.internal.ads.fn r8 = (com.google.android.gms.internal.ads.C1128fn) r8
            java.lang.Object r9 = r0.f15541d
            B2.J1 r9 = (B2.J1) r9
            B2.J1 r2 = com.google.android.gms.internal.ads.C1508oG.f(r9, r2, r7, r8)
            r0.f15541d = r2
            goto L_0x00fe
        L_0x00fb:
            if (r0 == 0) goto L_0x00fe
            goto L_0x0105
        L_0x00fe:
            int r0 = r5.f16083q
            int r0 = r0 + r10
            r5.f16083q = r0
            goto L_0x0105
        L_0x0104:
            r15 = r0
        L_0x0105:
            if (r15 != r6) goto L_0x010a
            r3.y(r4)
        L_0x010a:
            return r15
        L_0x010b:
            monitor-exit(r5)     // Catch:{ all -> 0x004d }
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C1288jG.a(com.google.android.gms.internal.ads.Xr, com.google.android.gms.internal.ads.wD, int):int");
    }

    public final boolean b() {
        C1376lG lGVar = this.f14682b;
        if (lGVar.B() || !lGVar.f15020H[this.f14681a].n(lGVar.f15038b0)) {
            return false;
        }
        return true;
    }

    /* JADX INFO: finally extract failed */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x0048, code lost:
        if (r8 == -1) goto L_0x004a;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int c(long r14) {
        /*
            r13 = this;
            com.google.android.gms.internal.ads.lG r0 = r13.f14682b
            int r1 = r13.f14681a
            boolean r2 = r0.B()
            r3 = 0
            if (r2 == 0) goto L_0x000c
            return r3
        L_0x000c:
            r0.x(r1)
            com.google.android.gms.internal.ads.qG[] r2 = r0.f15020H
            r4 = r2[r1]
            boolean r2 = r0.f15038b0
            monitor-enter(r4)
            int r5 = r4.f16083q     // Catch:{ all -> 0x004c }
            r6 = r5
            int r5 = r4.i(r6)     // Catch:{ all -> 0x004c }
            int r7 = r4.f16083q     // Catch:{ all -> 0x004c }
            int r8 = r4.f16080n     // Catch:{ all -> 0x004c }
            r10 = 1
            if (r7 == r8) goto L_0x0026
            r7 = r10
            goto L_0x0027
        L_0x0026:
            r7 = r3
        L_0x0027:
            if (r7 == 0) goto L_0x004f
            long[] r7 = r4.f16078l     // Catch:{ all -> 0x004c }
            r11 = r7[r5]     // Catch:{ all -> 0x004c }
            int r7 = (r14 > r11 ? 1 : (r14 == r11 ? 0 : -1))
            if (r7 >= 0) goto L_0x0032
            goto L_0x004f
        L_0x0032:
            long r11 = r4.f16086t     // Catch:{ all -> 0x004c }
            int r7 = (r14 > r11 ? 1 : (r14 == r11 ? 0 : -1))
            if (r7 <= 0) goto L_0x003e
            if (r2 != 0) goto L_0x003b
            goto L_0x003e
        L_0x003b:
            int r8 = r8 - r6
            monitor-exit(r4)
            goto L_0x0051
        L_0x003e:
            int r6 = r8 - r6
            r9 = 1
            r7 = r14
            int r8 = r4.h(r5, r6, r7, r9)     // Catch:{ all -> 0x004c }
            r14 = -1
            monitor-exit(r4)
            if (r8 != r14) goto L_0x0051
        L_0x004a:
            r8 = r3
            goto L_0x0051
        L_0x004c:
            r0 = move-exception
            r14 = r0
            goto L_0x0073
        L_0x004f:
            monitor-exit(r4)
            goto L_0x004a
        L_0x0051:
            monitor-enter(r4)
            if (r8 < 0) goto L_0x005c
            int r14 = r4.f16083q     // Catch:{ all -> 0x005e }
            int r14 = r14 + r8
            int r15 = r4.f16080n     // Catch:{ all -> 0x005e }
            if (r14 > r15) goto L_0x005c
            goto L_0x0061
        L_0x005c:
            r10 = r3
            goto L_0x0061
        L_0x005e:
            r0 = move-exception
            r14 = r0
            goto L_0x0071
        L_0x0061:
            com.google.android.gms.internal.ads.C7.V(r10)     // Catch:{ all -> 0x005e }
            int r14 = r4.f16083q     // Catch:{ all -> 0x005e }
            int r14 = r14 + r8
            r4.f16083q = r14     // Catch:{ all -> 0x005e }
            monitor-exit(r4)
            if (r8 != 0) goto L_0x0070
            r0.y(r1)
            return r3
        L_0x0070:
            return r8
        L_0x0071:
            monitor-exit(r4)     // Catch:{ all -> 0x005e }
            throw r14
        L_0x0073:
            monitor-exit(r4)     // Catch:{ all -> 0x004c }
            throw r14
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C1288jG.c(long):int");
    }

    public final void h() {
        int i6;
        IOException iOException;
        C1376lG lGVar = this.f14682b;
        C1262iq iqVar = lGVar.f15020H[this.f14681a].f16067A;
        if (iqVar == null) {
            if (lGVar.f15029R == 7) {
                i6 = 6;
            } else {
                i6 = 3;
            }
            Kq kq = lGVar.f15049z;
            IOException iOException2 = (IOException) kq.f10600u;
            if (iOException2 == null) {
                XG xg = (XG) kq.f10599t;
                if (xg != null && (iOException = xg.f12703t) != null && xg.f12704u > i6) {
                    throw iOException;
                }
                return;
            }
            throw iOException2;
        }
        throw ((C1069eF) iqVar.f14604s);
    }
}
