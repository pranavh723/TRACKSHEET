package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.IdentityHashMap;

/* renamed from: com.google.android.gms.internal.ads.dG  reason: case insensitive filesystem */
public final class C1026dG implements VF, UF {

    /* renamed from: r  reason: collision with root package name */
    public final VF[] f13869r;

    /* renamed from: s  reason: collision with root package name */
    public final IdentityHashMap f13870s;

    /* renamed from: t  reason: collision with root package name */
    public final ArrayList f13871t = new ArrayList();

    /* renamed from: u  reason: collision with root package name */
    public final HashMap f13872u = new HashMap();

    /* renamed from: v  reason: collision with root package name */
    public UF f13873v;

    /* renamed from: w  reason: collision with root package name */
    public C1903xG f13874w;

    /* renamed from: x  reason: collision with root package name */
    public VF[] f13875x;

    /* renamed from: y  reason: collision with root package name */
    public LF f13876y;

    public C1026dG(long[] jArr, VF... vfArr) {
        this.f13869r = vfArr;
        Ku ku = Mu.f10874s;
        C0960bv bvVar = C0960bv.f13573v;
        this.f13876y = new LF(bvVar, bvVar);
        this.f13870s = new IdentityHashMap();
        this.f13875x = new VF[0];
        for (int i6 = 0; i6 < vfArr.length; i6++) {
            long j = jArr[i6];
            if (j != 0) {
                this.f13869r[i6] = new C1859wG(vfArr[i6], j);
            }
        }
    }

    public final void a(long j) {
        this.f13876y.a(j);
    }

    public final long b(long j) {
        long b6 = this.f13875x[0].b(j);
        int i6 = 1;
        while (true) {
            VF[] vfArr = this.f13875x;
            if (i6 >= vfArr.length) {
                return b6;
            }
            if (vfArr[i6].b(b6) == b6) {
                i6++;
            } else {
                throw new IllegalStateException("Unexpected child seekToUs result.");
            }
        }
    }

    public final void c(long j) {
        for (VF c2 : this.f13875x) {
            c2.c(j);
        }
    }

    public final /* bridge */ /* synthetic */ void d(C1683sG sGVar) {
        VF vf = (VF) sGVar;
        UF uf = this.f13873v;
        uf.getClass();
        uf.d(this);
    }

    public final long e() {
        return this.f13876y.e();
    }

    public final C1903xG f() {
        C1903xG xGVar = this.f13874w;
        xGVar.getClass();
        return xGVar;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v7, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v11, resolved type: java.lang.Integer} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final long g(com.google.android.gms.internal.ads.OG[] r21, boolean[] r22, com.google.android.gms.internal.ads.C1639rG[] r23, boolean[] r24, long r25) {
        /*
            r20 = this;
            r0 = r20
            r1 = r21
            r2 = r23
            int r3 = r1.length
            int[] r4 = new int[r3]
            int[] r3 = new int[r3]
            r5 = 0
            r6 = r5
        L_0x000d:
            int r7 = r1.length
            java.util.IdentityHashMap r8 = r0.f13870s
            if (r6 >= r7) goto L_0x004a
            r7 = r2[r6]
            if (r7 != 0) goto L_0x0018
            r9 = 0
            goto L_0x001f
        L_0x0018:
            java.lang.Object r7 = r8.get(r7)
            r9 = r7
            java.lang.Integer r9 = (java.lang.Integer) r9
        L_0x001f:
            r7 = -1
            if (r9 != 0) goto L_0x0024
            r8 = r7
            goto L_0x0028
        L_0x0024:
            int r8 = r9.intValue()
        L_0x0028:
            r4[r6] = r8
            r8 = r1[r6]
            if (r8 == 0) goto L_0x0045
            com.google.android.gms.internal.ads.Ca r7 = r8.f()
            java.lang.String r7 = r7.f9128b
            java.lang.String r8 = ":"
            int r8 = r7.indexOf(r8)
            java.lang.String r7 = r7.substring(r5, r8)
            int r7 = java.lang.Integer.parseInt(r7)
            r3[r6] = r7
            goto L_0x0047
        L_0x0045:
            r3[r6] = r7
        L_0x0047:
            int r6 = r6 + 1
            goto L_0x000d
        L_0x004a:
            r8.clear()
            com.google.android.gms.internal.ads.rG[] r6 = new com.google.android.gms.internal.ads.C1639rG[r7]
            com.google.android.gms.internal.ads.rG[] r13 = new com.google.android.gms.internal.ads.C1639rG[r7]
            com.google.android.gms.internal.ads.OG[] r11 = new com.google.android.gms.internal.ads.OG[r7]
            java.util.ArrayList r10 = new java.util.ArrayList
            com.google.android.gms.internal.ads.VF[] r12 = r0.f13869r
            int r14 = r12.length
            r10.<init>(r14)
            r15 = r25
            r14 = r5
            r17 = 0
        L_0x0060:
            int r9 = r12.length
            if (r14 >= r9) goto L_0x0100
            r9 = r5
        L_0x0064:
            int r5 = r1.length
            if (r9 >= r5) goto L_0x00a3
            r5 = r4[r9]
            if (r5 != r14) goto L_0x006e
            r5 = r2[r9]
            goto L_0x0070
        L_0x006e:
            r5 = r17
        L_0x0070:
            r13[r9] = r5
            r5 = r3[r9]
            if (r5 != r14) goto L_0x0096
            r5 = r1[r9]
            r5.getClass()
            r18 = r3
            com.google.android.gms.internal.ads.Ca r3 = r5.f()
            r19 = r4
            java.util.HashMap r4 = r0.f13872u
            java.lang.Object r3 = r4.get(r3)
            com.google.android.gms.internal.ads.Ca r3 = (com.google.android.gms.internal.ads.C0707Ca) r3
            r3.getClass()
            com.google.android.gms.internal.ads.cG r4 = new com.google.android.gms.internal.ads.cG
            r4.<init>(r5, r3)
            r11[r9] = r4
            goto L_0x009c
        L_0x0096:
            r18 = r3
            r19 = r4
            r11[r9] = r17
        L_0x009c:
            int r9 = r9 + 1
            r3 = r18
            r4 = r19
            goto L_0x0064
        L_0x00a3:
            r18 = r3
            r19 = r4
            r3 = r10
            r10 = r12[r14]
            r4 = r12
            r5 = r14
            r12 = r22
            r14 = r24
            long r9 = r10.g(r11, r12, r13, r14, r15)
            if (r5 != 0) goto L_0x00b8
            r15 = r9
            goto L_0x00bc
        L_0x00b8:
            int r9 = (r9 > r15 ? 1 : (r9 == r15 ? 0 : -1))
            if (r9 != 0) goto L_0x00f8
        L_0x00bc:
            r9 = 0
            r10 = 0
        L_0x00be:
            int r12 = r1.length
            if (r9 >= r12) goto L_0x00e6
            r12 = r18[r9]
            r14 = 1
            if (r12 != r5) goto L_0x00d6
            r10 = r13[r9]
            r10.getClass()
            r6[r9] = r10
            java.lang.Integer r12 = java.lang.Integer.valueOf(r5)
            r8.put(r10, r12)
            r10 = r14
            goto L_0x00e3
        L_0x00d6:
            r12 = r19[r9]
            if (r12 != r5) goto L_0x00e3
            r12 = r13[r9]
            if (r12 != 0) goto L_0x00df
            goto L_0x00e0
        L_0x00df:
            r14 = 0
        L_0x00e0:
            com.google.android.gms.internal.ads.C7.k0(r14)
        L_0x00e3:
            int r9 = r9 + 1
            goto L_0x00be
        L_0x00e6:
            if (r10 == 0) goto L_0x00ed
            r9 = r4[r5]
            r3.add(r9)
        L_0x00ed:
            int r14 = r5 + 1
            r10 = r3
            r12 = r4
            r3 = r18
            r4 = r19
            r5 = 0
            goto L_0x0060
        L_0x00f8:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "Children enabled at different positions."
            r1.<init>(r2)
            throw r1
        L_0x0100:
            r1 = r5
            r3 = r10
            java.lang.System.arraycopy(r6, r1, r2, r1, r7)
            com.google.android.gms.internal.ads.VF[] r1 = new com.google.android.gms.internal.ads.VF[r1]
            java.lang.Object[] r1 = r3.toArray(r1)
            com.google.android.gms.internal.ads.VF[] r1 = (com.google.android.gms.internal.ads.VF[]) r1
            r0.f13875x = r1
            com.google.android.gms.internal.ads.p1 r1 = new com.google.android.gms.internal.ads.p1
            r2 = 21
            r1.<init>(r2)
            java.util.AbstractList r1 = com.google.android.gms.internal.ads.C7.E(r3, r1)
            com.google.android.gms.internal.ads.LF r2 = new com.google.android.gms.internal.ads.LF
            r2.<init>(r3, r1)
            r0.f13876y = r2
            return r15
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C1026dG.g(com.google.android.gms.internal.ads.OG[], boolean[], com.google.android.gms.internal.ads.rG[], boolean[], long):long");
    }

    public final long h() {
        long j = -9223372036854775807L;
        for (VF vf : this.f13875x) {
            long h6 = vf.h();
            if (h6 != -9223372036854775807L) {
                if (j == -9223372036854775807L) {
                    VF[] vfArr = this.f13875x;
                    int length = vfArr.length;
                    int i6 = 0;
                    while (i6 < length) {
                        VF vf2 = vfArr[i6];
                        if (vf2 == vf) {
                            break;
                        } else if (vf2.b(h6) == h6) {
                            i6++;
                        } else {
                            throw new IllegalStateException("Unexpected child seekToUs result.");
                        }
                    }
                    j = h6;
                } else if (h6 != j) {
                    throw new IllegalStateException("Conflicting discontinuities.");
                }
            } else if (!(j == -9223372036854775807L || vf.b(j) == j)) {
                throw new IllegalStateException("Unexpected child seekToUs result.");
            }
        }
        return j;
    }

    public final long i(long j, C1681sE sEVar) {
        VF vf;
        VF[] vfArr = this.f13875x;
        if (vfArr.length > 0) {
            vf = vfArr[0];
        } else {
            vf = this.f13869r[0];
        }
        return vf.i(j, sEVar);
    }

    public final long j() {
        return this.f13876y.j();
    }

    public final void k() {
        int i6 = 0;
        while (true) {
            VF[] vfArr = this.f13869r;
            if (i6 < vfArr.length) {
                vfArr[i6].k();
                i6++;
            } else {
                return;
            }
        }
    }

    public final void l(UF uf, long j) {
        this.f13873v = uf;
        ArrayList arrayList = this.f13871t;
        VF[] vfArr = this.f13869r;
        Collections.addAll(arrayList, vfArr);
        for (VF l5 : vfArr) {
            l5.l(this, j);
        }
    }

    public final void m(VF vf) {
        VF[] vfArr;
        ArrayList arrayList = this.f13871t;
        arrayList.remove(vf);
        if (arrayList.isEmpty()) {
            int i6 = 0;
            int i7 = 0;
            while (true) {
                vfArr = this.f13869r;
                if (i6 >= vfArr.length) {
                    break;
                }
                i7 += vfArr[i6].f().f17567a;
                i6++;
            }
            C0707Ca[] caArr = new C0707Ca[i7];
            int i8 = 0;
            for (int i9 = 0; i9 < vfArr.length; i9++) {
                C1903xG f6 = vfArr[i9].f();
                int i10 = f6.f17567a;
                int i11 = 0;
                while (i11 < i10) {
                    C0707Ca a6 = f6.a(i11);
                    int i12 = a6.f9127a;
                    WG[] wgArr = new WG[i12];
                    for (int i13 = 0; i13 < i12; i13++) {
                        WG wg = a6.f9130d[i13];
                        wg.getClass();
                        C1947yG yGVar = new C1947yG(wg);
                        String str = wg.f12542a;
                        if (str == null) {
                            str = "";
                        }
                        yGVar.f17731a = i9 + ":" + str;
                        wgArr[i13] = new WG(yGVar);
                    }
                    C0707Ca ca = new C0707Ca(i9 + ":" + a6.f9128b, wgArr);
                    this.f13872u.put(ca, a6);
                    caArr[i8] = ca;
                    i11++;
                    i8++;
                }
            }
            this.f13874w = new C1903xG(caArr);
            UF uf = this.f13873v;
            uf.getClass();
            uf.m(this);
        }
    }

    public final boolean n(YD yd) {
        ArrayList arrayList = this.f13871t;
        if (arrayList.isEmpty()) {
            return this.f13876y.n(yd);
        }
        int size = arrayList.size();
        for (int i6 = 0; i6 < size; i6++) {
            ((VF) arrayList.get(i6)).n(yd);
        }
        return false;
    }

    public final boolean s() {
        return this.f13876y.s();
    }
}
