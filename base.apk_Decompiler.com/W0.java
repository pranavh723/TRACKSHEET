package B2;

import java.util.Objects;

public final class W0 implements Runnable {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f880r;

    /* renamed from: s  reason: collision with root package name */
    public final /* synthetic */ boolean f881s;

    /* renamed from: t  reason: collision with root package name */
    public final /* synthetic */ Object f882t;

    public /* synthetic */ W0(int i6, Object obj, boolean z3) {
        this.f880r = i6;
        this.f882t = obj;
        this.f881s = z3;
    }

    /* JADX WARNING: type inference failed for: r1v10, types: [com.google.android.gms.internal.ads.Ij, com.google.android.gms.internal.ads.E5] */
    /* JADX WARNING: type inference failed for: r1v11, types: [com.google.android.gms.internal.ads.Ij, com.google.android.gms.internal.ads.E5] */
    /* JADX WARNING: type inference failed for: r1v12, types: [com.google.android.gms.internal.ads.Ij, com.google.android.gms.internal.ads.E5] */
    /* JADX WARNING: Code restructure failed: missing block: B:41:0x00ff, code lost:
        if (r5 != r0) goto L_0x0101;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void run() {
        /*
            r9 = this;
            r0 = 0
            r1 = 1
            int r2 = r9.f880r
            switch(r2) {
                case 0: goto L_0x00b3;
                case 1: goto L_0x008c;
                case 2: goto L_0x006c;
                case 3: goto L_0x0062;
                case 4: goto L_0x0058;
                case 5: goto L_0x002c;
                default: goto L_0x0007;
            }
        L_0x0007:
            int r0 = com.google.android.gms.internal.ads.So.f11890a
            java.lang.Object r0 = r9.f882t
            com.google.android.gms.internal.ads.br r0 = (com.google.android.gms.internal.ads.C0956br) r0
            java.lang.Object r0 = r0.f13569t
            com.google.android.gms.internal.ads.MD r0 = (com.google.android.gms.internal.ads.MD) r0
            com.google.android.gms.internal.ads.PD r0 = r0.f10801r
            boolean r2 = r0.f11342g0
            boolean r3 = r9.f881s
            if (r2 != r3) goto L_0x001a
            goto L_0x002b
        L_0x001a:
            r0.f11342g0 = r3
            com.google.android.gms.internal.ads.KD r2 = new com.google.android.gms.internal.ads.KD
            r2.<init>(r1)
            r1 = 23
            com.google.android.gms.internal.ads.Nk r0 = r0.f11316D
            r0.c(r1, r2)
            r0.b()
        L_0x002b:
            return
        L_0x002c:
            java.lang.Object r0 = r9.f882t
            com.google.android.gms.internal.ads.lj r0 = (com.google.android.gms.internal.ads.C1386lj) r0
            com.google.android.gms.internal.ads.E5 r1 = r0.f15095u
            if (r1 != 0) goto L_0x003a
            java.lang.String r0 = "Ad should be associated with an ad view before calling recordCustomClickGesture()"
            Q1.j.d(r0)
            goto L_0x0057
        L_0x003a:
            android.view.View r3 = r1.c()
            com.google.android.gms.internal.ads.E5 r1 = r0.f15095u
            java.util.Map r4 = r1.l()
            com.google.android.gms.internal.ads.E5 r1 = r0.f15095u
            java.util.Map r5 = r1.m()
            android.widget.ImageView$ScaleType r7 = r0.j()
            boolean r6 = r9.f881s
            r8 = 0
            com.google.android.gms.internal.ads.sj r1 = r0.f15086l
            r2 = 0
            r1.t(r2, r3, r4, r5, r6, r7, r8)
        L_0x0057:
            return
        L_0x0058:
            java.lang.Object r0 = r9.f882t
            com.google.android.gms.internal.ads.xb r0 = (com.google.android.gms.internal.ads.C1905xb) r0
            boolean r1 = r9.f881s
            r0.z(r1)
            return
        L_0x0062:
            java.lang.Object r1 = r9.f882t
            W1.D r1 = (W1.D) r1
            boolean r2 = r9.f881s
            r1.e(r2, r0)
            return
        L_0x006c:
            java.lang.Object r2 = r9.f882t
            O4.D r2 = (O4.D) r2
            boolean r3 = r9.f881s
            java.lang.Object r2 = r2.f3668s
            O4.S r2 = (O4.S) r2
            if (r3 == 0) goto L_0x0089
            r2.f3942o = r1
            r3 = 0
            long r5 = r2.f3939l
            int r1 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r1 <= 0) goto L_0x0089
            J2.j r1 = r2.f3941n
            r1.f2510b = r0
            r1.b()
        L_0x0089:
            r2.f3947t = r0
            return
        L_0x008c:
            java.lang.Object r0 = r9.f882t
            r1 = r0
            L1.e r1 = (L1.e) r1
            boolean r0 = r9.f881s
            long r2 = java.lang.System.currentTimeMillis()
            android.content.Context r4 = r1.f2662A     // Catch:{ NullPointerException -> 0x00a5 }
            Q1.a r5 = r1.f2664C     // Catch:{ NullPointerException -> 0x00a5 }
            boolean r6 = r1.f2665D     // Catch:{ NullPointerException -> 0x00a5 }
            com.google.android.gms.internal.ads.P4 r0 = L1.e.p(r4, r5, r0, r6)     // Catch:{ NullPointerException -> 0x00a5 }
            r0.l()     // Catch:{ NullPointerException -> 0x00a5 }
            goto L_0x00b2
        L_0x00a5:
            r0 = move-exception
            long r4 = java.lang.System.currentTimeMillis()
            long r4 = r4 - r2
            r2 = 2027(0x7eb, float:2.84E-42)
            B2.k0 r1 = r1.f2674y
            r1.m(r2, r4, r0)
        L_0x00b2:
            return
        L_0x00b3:
            java.lang.Object r2 = r9.f882t
            B2.g1 r2 = (B2.C0033g1) r2
            java.lang.Object r3 = r2.f768s
            B2.z0 r3 = (B2.C0088z0) r3
            boolean r4 = r3.b()
            java.lang.Boolean r5 = r3.f1404P
            if (r5 == 0) goto L_0x00cd
            java.lang.Boolean r5 = r3.f1404P
            boolean r5 = r5.booleanValue()
            if (r5 == 0) goto L_0x00cd
            r5 = r1
            goto L_0x00ce
        L_0x00cd:
            r5 = r0
        L_0x00ce:
            boolean r6 = r9.f881s
            java.lang.Boolean r7 = java.lang.Boolean.valueOf(r6)
            r3.f1404P = r7
            if (r5 != r6) goto L_0x00e8
            B2.Z r5 = r3.f1414w
            B2.C0088z0.l(r5)
            B2.X r5 = r5.f906F
            java.lang.Boolean r7 = java.lang.Boolean.valueOf(r6)
            java.lang.String r8 = "Default data collection state already set to"
            r5.g(r8, r7)
        L_0x00e8:
            boolean r5 = r3.b()
            if (r5 == r4) goto L_0x0101
            boolean r5 = r3.b()
            java.lang.Boolean r7 = r3.f1404P
            if (r7 == 0) goto L_0x00ff
            java.lang.Boolean r7 = r3.f1404P
            boolean r7 = r7.booleanValue()
            if (r7 == 0) goto L_0x00ff
            r0 = r1
        L_0x00ff:
            if (r5 == r0) goto L_0x0115
        L_0x0101:
            B2.Z r0 = r3.f1414w
            B2.C0088z0.l(r0)
            B2.X r0 = r0.f904C
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r6)
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r4)
            java.lang.String r4 = "Default data collection is different than actual status"
            r0.h(r1, r3, r4)
        L_0x0115:
            r2.I()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: B2.W0.run():void");
    }

    public W0(C0033g1 g1Var, boolean z3) {
        this.f880r = 0;
        this.f881s = z3;
        Objects.requireNonNull(g1Var);
        this.f882t = g1Var;
    }
}
