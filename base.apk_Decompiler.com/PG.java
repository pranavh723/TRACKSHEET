package com.google.android.gms.internal.ads;

import F1.u;
import M1.C0153n;
import android.util.SparseArray;
import android.util.SparseIntArray;
import f3.C2269b;
import java.util.ArrayDeque;
import java.util.Objects;

public final class PG implements C0924b3 {

    /* renamed from: r  reason: collision with root package name */
    public int f11366r;

    /* renamed from: s  reason: collision with root package name */
    public final Object f11367s;

    /* renamed from: t  reason: collision with root package name */
    public final Object f11368t;

    /* renamed from: u  reason: collision with root package name */
    public final Object f11369u;

    /* renamed from: v  reason: collision with root package name */
    public Object f11370v;

    public PG(U u6, Sn sn, byte[] bArr, C2269b[] bVarArr, int i6) {
        this.f11367s = u6;
        this.f11368t = sn;
        this.f11369u = bArr;
        this.f11370v = bVarArr;
        this.f11366r = i6;
    }

    public boolean a(PG pg, int i6) {
        if (pg == null) {
            return false;
        }
        C1637rE rEVar = ((C1637rE[]) this.f11367s)[i6];
        C1637rE rEVar2 = ((C1637rE[]) pg.f11367s)[i6];
        int i7 = So.f11890a;
        if (!Objects.equals(rEVar, rEVar2) || !Objects.equals(((OG[]) this.f11368t)[i6], ((OG[]) pg.f11368t)[i6])) {
            return false;
        }
        return true;
    }

    /* JADX WARNING: Removed duplicated region for block: B:118:0x032d  */
    /* JADX WARNING: Removed duplicated region for block: B:67:0x01c4  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void c(com.google.android.gms.internal.ads.C1128fn r32) {
        /*
            r31 = this;
            r0 = r31
            r1 = r32
            int r2 = r1.v()
            r3 = 2
            if (r2 == r3) goto L_0x000e
        L_0x000b:
            r3 = r0
            goto L_0x0383
        L_0x000e:
            java.lang.Object r2 = r0.f11370v
            com.google.android.gms.internal.ads.d3 r2 = (com.google.android.gms.internal.ads.C1013d3) r2
            java.util.List r4 = r2.f13796a
            r5 = 0
            java.lang.Object r4 = r4.get(r5)
            com.google.android.gms.internal.ads.po r4 = (com.google.android.gms.internal.ads.C1567po) r4
            int r6 = r1.v()
            r7 = 128(0x80, float:1.794E-43)
            r6 = r6 & r7
            if (r6 == 0) goto L_0x000b
            r6 = 1
            r1.k(r6)
            int r8 = r1.z()
            r9 = 3
            r1.k(r9)
            java.lang.Object r10 = r0.f11367s
            com.google.android.gms.internal.ads.e0 r10 = (com.google.android.gms.internal.ads.C1054e0) r10
            byte[] r11 = r10.f13975b
            r1.f(r11, r5, r3)
            r10.s(r5)
            r10.u(r9)
            r11 = 13
            int r12 = r10.f(r11)
            r2.f13809o = r12
            byte[] r12 = r10.f13975b
            r1.f(r12, r5, r3)
            r10.s(r5)
            r12 = 4
            r10.u(r12)
            r13 = 12
            int r14 = r10.f(r13)
            r1.k(r14)
            java.lang.Object r14 = r0.f11368t
            android.util.SparseArray r14 = (android.util.SparseArray) r14
            r14.clear()
            java.lang.Object r15 = r0.f11369u
            android.util.SparseIntArray r15 = (android.util.SparseIntArray) r15
            r15.clear()
            int r16 = r1.o()
        L_0x006e:
            android.util.SparseBooleanArray r6 = r2.f13802g
            if (r16 <= 0) goto L_0x0340
            byte[] r7 = r10.f13975b
            r3 = 5
            r1.f(r7, r5, r3)
            r10.s(r5)
            r7 = 8
            int r7 = r10.f(r7)
            r10.u(r9)
            int r5 = r10.f(r11)
            r10.u(r12)
            int r17 = r10.f(r13)
            int r11 = r1.f14190b
            int r13 = r11 + r17
            r18 = 0
            r19 = -1
            r22 = r18
            r24 = r22
            r21 = r19
            r23 = 0
        L_0x009f:
            int r12 = r1.f14190b
            if (r12 >= r13) goto L_0x00b1
            int r12 = r1.v()
            int r20 = r1.v()
            int r9 = r1.f14190b
            int r9 = r9 + r20
            if (r9 <= r13) goto L_0x00b5
        L_0x00b1:
            r30 = r10
            goto L_0x01a0
        L_0x00b5:
            r20 = 135(0x87, float:1.89E-43)
            if (r12 != r3) goto L_0x00f9
            long r26 = r1.D()
            r28 = 1094921523(0x41432d33, double:5.409631094E-315)
            int r12 = (r26 > r28 ? 1 : (r26 == r28 ? 0 : -1))
            if (r12 != 0) goto L_0x00cc
        L_0x00c4:
            r20 = r9
            r30 = r10
            r21 = 129(0x81, float:1.81E-43)
            goto L_0x0191
        L_0x00cc:
            r28 = 1161904947(0x45414333, double:5.74057318E-315)
            int r12 = (r26 > r28 ? 1 : (r26 == r28 ? 0 : -1))
            if (r12 != 0) goto L_0x00db
        L_0x00d3:
            r30 = r10
            r21 = r20
            r20 = r9
            goto L_0x0191
        L_0x00db:
            r28 = 1094921524(0x41432d34, double:5.4096311E-315)
            int r12 = (r26 > r28 ? 1 : (r26 == r28 ? 0 : -1))
            if (r12 != 0) goto L_0x00ea
        L_0x00e2:
            r20 = r9
            r30 = r10
            r21 = 172(0xac, float:2.41E-43)
            goto L_0x0191
        L_0x00ea:
            r28 = 1212503619(0x48455643, double:5.990563836E-315)
            int r12 = (r26 > r28 ? 1 : (r26 == r28 ? 0 : -1))
            if (r12 != 0) goto L_0x0118
            r20 = r9
            r30 = r10
            r21 = 36
            goto L_0x0191
        L_0x00f9:
            r3 = 106(0x6a, float:1.49E-43)
            if (r12 != r3) goto L_0x00fe
            goto L_0x00c4
        L_0x00fe:
            r3 = 122(0x7a, float:1.71E-43)
            if (r12 != r3) goto L_0x0103
            goto L_0x00d3
        L_0x0103:
            r3 = 127(0x7f, float:1.78E-43)
            if (r12 != r3) goto L_0x012a
            int r3 = r1.v()
            r12 = 21
            if (r3 != r12) goto L_0x0110
            goto L_0x00e2
        L_0x0110:
            r12 = 14
            if (r3 != r12) goto L_0x011e
            r3 = 136(0x88, float:1.9E-43)
            r21 = r3
        L_0x0118:
            r20 = r9
            r30 = r10
            goto L_0x0191
        L_0x011e:
            r12 = 33
            if (r3 != r12) goto L_0x0118
            r20 = r9
            r30 = r10
            r21 = 139(0x8b, float:1.95E-43)
            goto L_0x0191
        L_0x012a:
            r3 = 123(0x7b, float:1.72E-43)
            if (r12 != r3) goto L_0x0135
            r20 = r9
            r30 = r10
            r21 = 138(0x8a, float:1.93E-43)
            goto L_0x0191
        L_0x0135:
            r3 = 10
            if (r12 != r3) goto L_0x0149
            java.nio.charset.Charset r3 = java.nio.charset.StandardCharsets.UTF_8
            r12 = 3
            java.lang.String r3 = r1.b(r12, r3)
            java.lang.String r22 = r3.trim()
            int r23 = r1.v()
            goto L_0x0118
        L_0x0149:
            r3 = 89
            if (r12 != r3) goto L_0x0187
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
        L_0x0152:
            int r12 = r1.f14190b
            if (r12 >= r9) goto L_0x017e
            java.nio.charset.Charset r12 = java.nio.charset.StandardCharsets.UTF_8
            r20 = r9
            r9 = 3
            java.lang.String r12 = r1.b(r9, r12)
            java.lang.String r9 = r12.trim()
            r1.v()
            r30 = r10
            r12 = 4
            byte[] r10 = new byte[r12]
            r0 = 0
            r1.f(r10, r0, r12)
            com.google.android.gms.internal.ads.e3 r0 = new com.google.android.gms.internal.ads.e3
            r0.<init>(r9, r10)
            r3.add(r0)
            r0 = r31
            r9 = r20
            r10 = r30
            goto L_0x0152
        L_0x017e:
            r20 = r9
            r30 = r10
            r24 = r3
            r21 = 89
            goto L_0x0191
        L_0x0187:
            r20 = r9
            r30 = r10
            r0 = 111(0x6f, float:1.56E-43)
            if (r12 != r0) goto L_0x0191
            r21 = 257(0x101, float:3.6E-43)
        L_0x0191:
            int r0 = r1.f14190b
            int r9 = r20 - r0
            r1.k(r9)
            r3 = 5
            r9 = 3
            r0 = r31
            r10 = r30
            goto L_0x009f
        L_0x01a0:
            r1.j(r13)
            com.google.android.gms.internal.ads.J3 r20 = new com.google.android.gms.internal.ads.J3
            byte[] r0 = r1.f14189a
            byte[] r25 = java.util.Arrays.copyOfRange(r0, r11, r13)
            r20.<init>(r21, r22, r23, r24, r25)
            r3 = r20
            r0 = r22
            r9 = 6
            if (r7 == r9) goto L_0x01b8
            r9 = 5
            if (r7 != r9) goto L_0x01ba
        L_0x01b8:
            r7 = r21
        L_0x01ba:
            int r17 = r17 + 5
            int r16 = r16 - r17
            boolean r6 = r6.get(r5)
            if (r6 != 0) goto L_0x032d
            com.google.android.gms.internal.ads.Sn r6 = r2.f13799d
            java.lang.String r9 = "video/mp2t"
            r10 = 2
            if (r7 == r10) goto L_0x030f
            r12 = 3
            r11 = 4
            if (r7 == r12) goto L_0x02fd
            if (r7 == r11) goto L_0x02fd
            r13 = 21
            if (r7 == r13) goto L_0x02f0
            r13 = 27
            if (r7 == r13) goto L_0x02da
            r13 = 36
            if (r7 == r13) goto L_0x02c4
            r13 = 45
            if (r7 == r13) goto L_0x02b7
            r13 = 89
            if (r7 == r13) goto L_0x02a6
            r13 = 172(0xac, float:2.41E-43)
            if (r7 == r13) goto L_0x0294
            r13 = 257(0x101, float:3.6E-43)
            if (r7 == r13) goto L_0x0283
            r13 = 128(0x80, float:1.794E-43)
            if (r7 == r13) goto L_0x0313
            r10 = 129(0x81, float:1.81E-43)
            if (r7 == r10) goto L_0x0209
            r10 = 138(0x8a, float:1.93E-43)
            if (r7 == r10) goto L_0x0207
            r10 = 139(0x8b, float:1.95E-43)
            if (r7 == r10) goto L_0x0250
            switch(r7) {
                case 15: goto L_0x0240;
                case 16: goto L_0x022b;
                case 17: goto L_0x021a;
                default: goto L_0x0200;
            }
        L_0x0200:
            switch(r7) {
                case 134: goto L_0x020b;
                case 135: goto L_0x0209;
                case 136: goto L_0x0207;
                default: goto L_0x0203;
            }
        L_0x0203:
            r0 = r18
            goto L_0x0326
        L_0x0207:
            r10 = 0
            goto L_0x0262
        L_0x0209:
            r10 = 0
            goto L_0x0273
        L_0x020b:
            com.google.android.gms.internal.ads.c3 r0 = new com.google.android.gms.internal.ads.c3
            com.google.android.gms.internal.ads.Kq r3 = new com.google.android.gms.internal.ads.Kq
            java.lang.String r6 = "application/x-scte35"
            r7 = 3
            r3.<init>((java.lang.String) r6, (int) r7)
            r0.<init>(r3)
            goto L_0x0326
        L_0x021a:
            com.google.android.gms.internal.ads.X2 r6 = new com.google.android.gms.internal.ads.X2
            com.google.android.gms.internal.ads.S2 r7 = new com.google.android.gms.internal.ads.S2
            int r3 = r3.a()
            r7.<init>(r0, r3)
            r6.<init>(r7)
        L_0x0228:
            r0 = r6
            goto L_0x0326
        L_0x022b:
            com.google.android.gms.internal.ads.X2 r0 = new com.google.android.gms.internal.ads.X2
            com.google.android.gms.internal.ads.N2 r7 = new com.google.android.gms.internal.ads.N2
            com.google.android.gms.internal.ads.Vb r9 = new com.google.android.gms.internal.ads.Vb
            java.util.List r3 = r6.b(r3)
            r9.<init>((java.util.List) r3)
            r7.<init>(r9)
            r0.<init>(r7)
            goto L_0x0326
        L_0x0240:
            com.google.android.gms.internal.ads.X2 r6 = new com.google.android.gms.internal.ads.X2
            com.google.android.gms.internal.ads.E2 r7 = new com.google.android.gms.internal.ads.E2
            int r3 = r3.a()
            r10 = 0
            r7.<init>(r0, r3, r9, r10)
            r6.<init>(r7)
            goto L_0x0228
        L_0x0250:
            r10 = 0
            com.google.android.gms.internal.ads.X2 r6 = new com.google.android.gms.internal.ads.X2
            com.google.android.gms.internal.ads.F2 r7 = new com.google.android.gms.internal.ads.F2
            int r3 = r3.a()
            r9 = 5408(0x1520, float:7.578E-42)
            r7.<init>(r0, r3, r9)
            r6.<init>(r7)
            goto L_0x0228
        L_0x0262:
            com.google.android.gms.internal.ads.X2 r6 = new com.google.android.gms.internal.ads.X2
            com.google.android.gms.internal.ads.F2 r7 = new com.google.android.gms.internal.ads.F2
            int r3 = r3.a()
            r9 = 4096(0x1000, float:5.74E-42)
            r7.<init>(r0, r3, r9)
            r6.<init>(r7)
            goto L_0x0228
        L_0x0273:
            com.google.android.gms.internal.ads.X2 r6 = new com.google.android.gms.internal.ads.X2
            com.google.android.gms.internal.ads.C2 r7 = new com.google.android.gms.internal.ads.C2
            int r3 = r3.a()
            r10 = 0
            r7.<init>(r3, r10, r0, r9)
            r6.<init>(r7)
            goto L_0x0228
        L_0x0283:
            r13 = 128(0x80, float:1.794E-43)
            com.google.android.gms.internal.ads.c3 r0 = new com.google.android.gms.internal.ads.c3
            com.google.android.gms.internal.ads.Kq r3 = new com.google.android.gms.internal.ads.Kq
            java.lang.String r6 = "application/vnd.dvb.ait"
            r7 = 3
            r3.<init>((java.lang.String) r6, (int) r7)
            r0.<init>(r3)
            goto L_0x0326
        L_0x0294:
            r13 = 128(0x80, float:1.794E-43)
            com.google.android.gms.internal.ads.X2 r6 = new com.google.android.gms.internal.ads.X2
            com.google.android.gms.internal.ads.C2 r7 = new com.google.android.gms.internal.ads.C2
            int r3 = r3.a()
            r10 = 1
            r7.<init>(r3, r10, r0, r9)
            r6.<init>(r7)
            goto L_0x0228
        L_0x02a6:
            r13 = 128(0x80, float:1.794E-43)
            com.google.android.gms.internal.ads.X2 r0 = new com.google.android.gms.internal.ads.X2
            com.google.android.gms.internal.ads.G2 r6 = new com.google.android.gms.internal.ads.G2
            java.lang.Object r3 = r3.f10389t
            java.util.List r3 = (java.util.List) r3
            r6.<init>(r3)
            r0.<init>(r6)
            goto L_0x0326
        L_0x02b7:
            r13 = 128(0x80, float:1.794E-43)
            com.google.android.gms.internal.ads.X2 r0 = new com.google.android.gms.internal.ads.X2
            com.google.android.gms.internal.ads.U2 r3 = new com.google.android.gms.internal.ads.U2
            r3.<init>()
            r0.<init>(r3)
            goto L_0x0326
        L_0x02c4:
            r13 = 128(0x80, float:1.794E-43)
            com.google.android.gms.internal.ads.X2 r0 = new com.google.android.gms.internal.ads.X2
            com.google.android.gms.internal.ads.R2 r7 = new com.google.android.gms.internal.ads.R2
            com.google.android.gms.internal.ads.Kq r9 = new com.google.android.gms.internal.ads.Kq
            java.util.List r3 = r6.b(r3)
            r9.<init>((java.util.List) r3)
            r7.<init>(r9)
            r0.<init>(r7)
            goto L_0x0326
        L_0x02da:
            r13 = 128(0x80, float:1.794E-43)
            com.google.android.gms.internal.ads.X2 r0 = new com.google.android.gms.internal.ads.X2
            com.google.android.gms.internal.ads.P2 r7 = new com.google.android.gms.internal.ads.P2
            com.google.android.gms.internal.ads.Kq r9 = new com.google.android.gms.internal.ads.Kq
            java.util.List r3 = r6.b(r3)
            r9.<init>((java.util.List) r3)
            r7.<init>(r9)
            r0.<init>(r7)
            goto L_0x0326
        L_0x02f0:
            r13 = 128(0x80, float:1.794E-43)
            com.google.android.gms.internal.ads.X2 r0 = new com.google.android.gms.internal.ads.X2
            com.google.android.gms.internal.ads.G2 r3 = new com.google.android.gms.internal.ads.G2
            r3.<init>()
            r0.<init>(r3)
            goto L_0x0326
        L_0x02fd:
            r13 = 128(0x80, float:1.794E-43)
            com.google.android.gms.internal.ads.X2 r6 = new com.google.android.gms.internal.ads.X2
            com.google.android.gms.internal.ads.T2 r7 = new com.google.android.gms.internal.ads.T2
            int r3 = r3.a()
            r7.<init>(r0, r3, r9)
            r6.<init>(r7)
            goto L_0x0228
        L_0x030f:
            r11 = 4
            r12 = 3
            r13 = 128(0x80, float:1.794E-43)
        L_0x0313:
            com.google.android.gms.internal.ads.X2 r0 = new com.google.android.gms.internal.ads.X2
            com.google.android.gms.internal.ads.K2 r7 = new com.google.android.gms.internal.ads.K2
            com.google.android.gms.internal.ads.Vb r10 = new com.google.android.gms.internal.ads.Vb
            java.util.List r3 = r6.b(r3)
            r10.<init>((java.util.List) r3)
            r7.<init>(r10, r9)
            r0.<init>(r7)
        L_0x0326:
            r15.put(r5, r5)
            r14.put(r5, r0)
            goto L_0x0331
        L_0x032d:
            r11 = 4
            r12 = 3
            r13 = 128(0x80, float:1.794E-43)
        L_0x0331:
            r3 = 2
            r5 = 0
            r0 = r31
            r9 = r12
            r7 = r13
            r10 = r30
            r13 = 12
            r12 = r11
            r11 = 13
            goto L_0x006e
        L_0x0340:
            int r0 = r15.size()
            r5 = 0
        L_0x0345:
            android.util.SparseArray r1 = r2.f13801f
            if (r5 >= r0) goto L_0x0374
            int r3 = r15.keyAt(r5)
            int r7 = r15.valueAt(r5)
            r9 = 1
            r6.put(r3, r9)
            android.util.SparseBooleanArray r10 = r2.f13803h
            r10.put(r7, r9)
            java.lang.Object r9 = r14.valueAt(r5)
            com.google.android.gms.internal.ads.f3 r9 = (com.google.android.gms.internal.ads.C1101f3) r9
            if (r9 == 0) goto L_0x0371
            com.google.android.gms.internal.ads.K r10 = r2.f13805k
            F1.u r11 = new F1.u
            r12 = 8192(0x2000, float:1.14794E-41)
            r11.<init>(r8, r3, r12)
            r9.b(r4, r10, r11)
            r1.put(r7, r9)
        L_0x0371:
            int r5 = r5 + 1
            goto L_0x0345
        L_0x0374:
            r3 = r31
            int r0 = r3.f11366r
            r1.remove(r0)
            com.google.android.gms.internal.ads.K r0 = r2.f13805k
            r0.q()
            r9 = 1
            r2.f13806l = r9
        L_0x0383:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.PG.c(com.google.android.gms.internal.ads.fn):void");
    }

    public boolean d(int i6) {
        if (((C1637rE[]) this.f11367s)[i6] != null) {
            return true;
        }
        return false;
    }

    /*  JADX ERROR: IndexOutOfBoundsException in pass: RegionMakerVisitor
        java.lang.IndexOutOfBoundsException: Index: 0, Size: 0
        	at java.util.ArrayList.rangeCheck(ArrayList.java:659)
        	at java.util.ArrayList.get(ArrayList.java:435)
        	at jadx.core.dex.nodes.InsnNode.getArg(InsnNode.java:101)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:611)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.processMonitorEnter(RegionMaker.java:561)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:133)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
        	at jadx.core.dex.visitors.regions.RegionMaker.processMonitorEnter(RegionMaker.java:598)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:133)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:49)
        */
    /* JADX WARNING: CFG modification limit reached, blocks count: 171 */
    public synchronized void e() {
        /*
            r6 = this;
            monitor-enter(r6)
            com.google.android.gms.internal.ads.D7 r0 = com.google.android.gms.internal.ads.H7.X5     // Catch:{ all -> 0x002d }
            M1.r r1 = M1.r.f3035d     // Catch:{ all -> 0x002d }
            com.google.android.gms.internal.ads.F7 r1 = r1.f3038c     // Catch:{ all -> 0x002d }
            java.lang.Object r0 = r1.a(r0)     // Catch:{ all -> 0x002d }
            java.lang.Boolean r0 = (java.lang.Boolean) r0     // Catch:{ all -> 0x002d }
            boolean r0 = r0.booleanValue()     // Catch:{ all -> 0x002d }
            if (r0 == 0) goto L_0x0030
            L1.m r0 = L1.m.f2706B     // Catch:{ all -> 0x002d }
            com.google.android.gms.internal.ads.xd r0 = r0.f2714g     // Catch:{ all -> 0x002d }
            P1.H r0 = r0.d()     // Catch:{ all -> 0x002d }
            com.google.android.gms.internal.ads.vd r0 = r0.n()     // Catch:{ all -> 0x002d }
            boolean r0 = r0.j     // Catch:{ all -> 0x002d }
            if (r0 == 0) goto L_0x0024
            goto L_0x0030
        L_0x0024:
            java.lang.Object r0 = r6.f11369u     // Catch:{ all -> 0x002d }
            java.util.ArrayDeque r0 = (java.util.ArrayDeque) r0     // Catch:{ all -> 0x002d }
            r0.clear()     // Catch:{ all -> 0x002d }
            monitor-exit(r6)
            return
        L_0x002d:
            r0 = move-exception
            goto L_0x00be
        L_0x0030:
            monitor-enter(r6)     // Catch:{ all -> 0x002d }
            java.lang.Object r0 = r6.f11370v     // Catch:{ all -> 0x00bc }
            com.google.android.gms.internal.ads.ls r0 = (com.google.android.gms.internal.ads.C1395ls) r0     // Catch:{ all -> 0x00bc }
            if (r0 != 0) goto L_0x003a
            monitor-exit(r6)     // Catch:{ all -> 0x002d }
            r0 = 1
            goto L_0x003c
        L_0x003a:
            monitor-exit(r6)     // Catch:{ all -> 0x002d }
            r0 = 0
        L_0x003c:
            if (r0 == 0) goto L_0x00b8
        L_0x003e:
            java.lang.Object r0 = r6.f11369u     // Catch:{ all -> 0x002d }
            java.util.ArrayDeque r0 = (java.util.ArrayDeque) r0     // Catch:{ all -> 0x002d }
            boolean r0 = r0.isEmpty()     // Catch:{ all -> 0x002d }
            if (r0 != 0) goto L_0x00b8
            java.lang.Object r0 = r6.f11369u     // Catch:{ all -> 0x002d }
            java.util.ArrayDeque r0 = (java.util.ArrayDeque) r0     // Catch:{ all -> 0x002d }
            java.lang.Object r0 = r0.pollFirst()     // Catch:{ all -> 0x002d }
            com.google.android.gms.internal.ads.Rp r0 = (com.google.android.gms.internal.ads.Rp) r0     // Catch:{ all -> 0x002d }
            if (r0 == 0) goto L_0x0081
            com.google.android.gms.internal.ads.Vq r1 = r0.f11676g     // Catch:{ all -> 0x002d }
            if (r1 == 0) goto L_0x003e
            java.lang.Object r2 = r6.f11367s     // Catch:{ all -> 0x002d }
            com.google.android.gms.internal.ads.Kq r2 = (com.google.android.gms.internal.ads.Kq) r2     // Catch:{ all -> 0x002d }
            monitor-enter(r2)     // Catch:{ all -> 0x002d }
            java.lang.Object r3 = r2.f10598s     // Catch:{ all -> 0x007e }
            java.util.concurrent.ConcurrentHashMap r3 = (java.util.concurrent.ConcurrentHashMap) r3     // Catch:{ all -> 0x007e }
            java.lang.Object r1 = r3.get(r1)     // Catch:{ all -> 0x007e }
            com.google.android.gms.internal.ads.Pq r1 = (com.google.android.gms.internal.ads.Pq) r1     // Catch:{ all -> 0x007e }
            if (r1 == 0) goto L_0x007a
            java.lang.Object r3 = r2.f10599t     // Catch:{ all -> 0x007e }
            com.google.android.gms.internal.ads.Tq r3 = (com.google.android.gms.internal.ads.Tq) r3     // Catch:{ all -> 0x007e }
            r1.a()     // Catch:{ all -> 0x007e }
            java.util.LinkedList r1 = r1.f11428a     // Catch:{ all -> 0x007e }
            int r1 = r1.size()     // Catch:{ all -> 0x007e }
            int r3 = r3.f12029v     // Catch:{ all -> 0x007e }
            if (r1 >= r3) goto L_0x007c
        L_0x007a:
            monitor-exit(r2)     // Catch:{ all -> 0x002d }
            goto L_0x0081
        L_0x007c:
            monitor-exit(r2)     // Catch:{ all -> 0x002d }
            goto L_0x003e
        L_0x007e:
            r0 = move-exception
            monitor-exit(r2)     // Catch:{ all -> 0x007e }
            throw r0     // Catch:{ all -> 0x002d }
        L_0x0081:
            java.lang.Object r1 = r6.f11367s     // Catch:{ all -> 0x002d }
            com.google.android.gms.internal.ads.Kq r1 = (com.google.android.gms.internal.ads.Kq) r1     // Catch:{ all -> 0x002d }
            java.lang.Object r2 = r6.f11368t     // Catch:{ all -> 0x002d }
            com.google.android.gms.internal.ads.Sn r2 = (com.google.android.gms.internal.ads.Sn) r2     // Catch:{ all -> 0x002d }
            com.google.android.gms.internal.ads.ls r3 = new com.google.android.gms.internal.ads.ls     // Catch:{ all -> 0x002d }
            r3.<init>(r1, r2, r0)     // Catch:{ all -> 0x002d }
            r6.f11370v = r3     // Catch:{ all -> 0x002d }
            com.google.android.gms.internal.ads.br r1 = new com.google.android.gms.internal.ads.br     // Catch:{ all -> 0x002d }
            r1.<init>((com.google.android.gms.internal.ads.PG) r6, (com.google.android.gms.internal.ads.Rp) r0)     // Catch:{ all -> 0x002d }
            monitor-enter(r3)     // Catch:{ all -> 0x002d }
            com.google.android.gms.internal.ads.Nf r2 = new com.google.android.gms.internal.ads.Nf     // Catch:{ all -> 0x00b5 }
            r4 = 13
            r2.<init>(r4)     // Catch:{ all -> 0x00b5 }
            com.google.android.gms.internal.ads.vw r4 = r0.f11674e     // Catch:{ all -> 0x00b5 }
            java.lang.Object r5 = r3.f15130d     // Catch:{ all -> 0x00b5 }
            com.google.android.gms.internal.ads.Ev r5 = (com.google.android.gms.internal.ads.Ev) r5     // Catch:{ all -> 0x00b5 }
            com.google.android.gms.internal.ads.Wv r2 = com.google.android.gms.internal.ads.C7.E0(r5, r2, r4)     // Catch:{ all -> 0x00b5 }
            com.google.android.gms.internal.ads.vw r0 = r0.f11674e     // Catch:{ all -> 0x00b5 }
            com.google.android.gms.internal.ads.pw r4 = new com.google.android.gms.internal.ads.pw     // Catch:{ all -> 0x00b5 }
            r5 = 0
            r4.<init>(r5, r2, r1)     // Catch:{ all -> 0x00b5 }
            r2.a(r4, r0)     // Catch:{ all -> 0x00b5 }
            monitor-exit(r3)     // Catch:{ all -> 0x002d }
            monitor-exit(r6)
            return
        L_0x00b5:
            r0 = move-exception
            monitor-exit(r3)     // Catch:{ all -> 0x00b5 }
            throw r0     // Catch:{ all -> 0x002d }
        L_0x00b8:
            monitor-exit(r6)
            return
        L_0x00ba:
            monitor-exit(r6)     // Catch:{ all -> 0x00bc }
            throw r0     // Catch:{ all -> 0x002d }
        L_0x00bc:
            r0 = move-exception
            goto L_0x00ba
        L_0x00be:
            monitor-exit(r6)     // Catch:{ all -> 0x002d }
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.PG.e():void");
    }

    public PG(C1013d3 d3Var, int i6) {
        this.f11370v = d3Var;
        this.f11367s = new C1054e0(5, new byte[5]);
        this.f11368t = new SparseArray();
        this.f11369u = new SparseIntArray();
        this.f11366r = i6;
    }

    public PG(Kq kq, Oq oq, Sn sn) {
        this.f11366r = 1;
        this.f11367s = kq;
        this.f11368t = sn;
        this.f11369u = new ArrayDeque();
        oq.f11255a = new Sn(29, this);
    }

    public PG(C1637rE[] rEVarArr, OG[] ogArr, C1730tc tcVar, C0153n nVar) {
        int length = rEVarArr.length;
        C7.V(length == ogArr.length);
        this.f11367s = rEVarArr;
        this.f11368t = (OG[]) ogArr.clone();
        this.f11369u = tcVar;
        this.f11370v = nVar;
        this.f11366r = length;
    }

    public void b(C1567po poVar, K k5, u uVar) {
    }
}
