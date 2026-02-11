package B2;

import java.util.Objects;

public final class G1 implements Runnable {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f644r;

    /* renamed from: s  reason: collision with root package name */
    public final /* synthetic */ long f645s;

    /* renamed from: t  reason: collision with root package name */
    public final /* synthetic */ K1 f646t;

    public G1(K1 k12, long j, int i6) {
        this.f644r = i6;
        switch (i6) {
            case 1:
                this.f645s = j;
                Objects.requireNonNull(k12);
                this.f646t = k12;
                return;
            default:
                this.f645s = j;
                Objects.requireNonNull(k12);
                this.f646t = k12;
                return;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:15:0x00af, code lost:
        if (r1.f1214K.c() != false) goto L_0x00b1;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void run() {
        /*
            r9 = this;
            int r0 = r9.f644r
            switch(r0) {
                case 0: goto L_0x0056;
                default: goto L_0x0005;
            }
        L_0x0005:
            B2.K1 r0 = r9.f646t
            r0.r()
            r0.v()
            java.lang.Object r1 = r0.f768s
            B2.z0 r1 = (B2.C0088z0) r1
            B2.Z r2 = r1.f1414w
            B2.C0088z0.l(r2)
            long r7 = r9.f645s
            java.lang.Long r3 = java.lang.Long.valueOf(r7)
            B2.X r2 = r2.f906F
            java.lang.String r4 = "Activity paused, time"
            r2.g(r4, r3)
            B2.H1 r3 = new B2.H1
            A.j r4 = r0.f778y
            java.lang.Object r2 = r4.f100t
            B2.K1 r2 = (B2.K1) r2
            java.lang.Object r5 = r2.f768s
            B2.z0 r5 = (B2.C0088z0) r5
            m2.a r5 = r5.f1392B
            r5.getClass()
            long r5 = java.lang.System.currentTimeMillis()
            r3.<init>(r4, r5, r7)
            r4.f99s = r3
            com.google.android.gms.internal.ads.mt r2 = r2.f774u
            r4 = 2000(0x7d0, double:9.88E-321)
            r2.postDelayed(r3, r4)
            B2.h r1 = r1.f1412u
            boolean r1 = r1.F()
            if (r1 == 0) goto L_0x0055
            B2.J1 r0 = r0.f777x
            java.lang.Object r0 = r0.f771t
            B2.I1 r0 = (B2.I1) r0
            r0.c()
        L_0x0055:
            return
        L_0x0056:
            B2.K1 r0 = r9.f646t
            r0.r()
            r0.v()
            java.lang.Object r1 = r0.f768s
            B2.z0 r1 = (B2.C0088z0) r1
            B2.Z r2 = r1.f1414w
            B2.C0088z0.l(r2)
            long r3 = r9.f645s
            java.lang.Long r5 = java.lang.Long.valueOf(r3)
            B2.X r2 = r2.f906F
            java.lang.String r6 = "Activity resumed, time"
            r2.g(r6, r5)
            B2.G r2 = B2.H.f684U0
            B2.h r5 = r1.f1412u
            r6 = 0
            boolean r2 = r5.B(r6, r2)
            B2.J1 r7 = r0.f777x
            if (r2 == 0) goto L_0x009e
            boolean r1 = r5.F()
            if (r1 != 0) goto L_0x008b
            boolean r1 = r0.f775v
            if (r1 == 0) goto L_0x00c3
        L_0x008b:
            java.lang.Object r1 = r7.f772u
            B2.K1 r1 = (B2.K1) r1
            r1.r()
            java.lang.Object r1 = r7.f771t
            B2.I1 r1 = (B2.I1) r1
            r1.c()
            r7.f769r = r3
            r7.f770s = r3
            goto L_0x00c3
        L_0x009e:
            boolean r2 = r5.F()
            if (r2 != 0) goto L_0x00b1
            B2.l0 r1 = r1.f1413v
            B2.C0088z0.j(r1)
            B2.h0 r1 = r1.f1214K
            boolean r1 = r1.c()
            if (r1 == 0) goto L_0x00c3
        L_0x00b1:
            java.lang.Object r1 = r7.f772u
            B2.K1 r1 = (B2.K1) r1
            r1.r()
            java.lang.Object r1 = r7.f771t
            B2.I1 r1 = (B2.I1) r1
            r1.c()
            r7.f769r = r3
            r7.f770s = r3
        L_0x00c3:
            A.j r1 = r0.f778y
            java.lang.Object r2 = r1.f100t
            B2.K1 r2 = (B2.K1) r2
            r2.r()
            java.lang.Object r1 = r1.f99s
            B2.H1 r1 = (B2.H1) r1
            if (r1 == 0) goto L_0x00d7
            com.google.android.gms.internal.ads.mt r3 = r2.f774u
            r3.removeCallbacks(r1)
        L_0x00d7:
            java.lang.Object r1 = r2.f768s
            B2.z0 r1 = (B2.C0088z0) r1
            B2.l0 r3 = r1.f1413v
            B2.C0088z0.j(r3)
            B2.h0 r3 = r3.f1214K
            r4 = 0
            r3.d(r4)
            r2.r()
            r2.f775v = r4
            B2.G r2 = B2.H.f683T0
            B2.h r3 = r1.f1412u
            boolean r2 = r3.B(r6, r2)
            if (r2 == 0) goto L_0x0110
            B2.g1 r2 = r1.f1394D
            B2.C0088z0.k(r2)
            boolean r3 = r2.f1097F
            if (r3 == 0) goto L_0x0110
            B2.Z r1 = r1.f1414w
            B2.C0088z0.l(r1)
            java.lang.String r3 = "Retrying trigger URI registration in foreground"
            B2.X r1 = r1.f906F
            r1.f(r3)
            B2.C0088z0.k(r2)
            r2.P()
        L_0x0110:
            N0.h r0 = r0.f776w
            java.lang.Object r1 = r0.f3354r
            B2.K1 r1 = (B2.K1) r1
            r1.r()
            java.lang.Object r1 = r1.f768s
            B2.z0 r1 = (B2.C0088z0) r1
            boolean r2 = r1.b()
            if (r2 != 0) goto L_0x0124
            goto L_0x0130
        L_0x0124:
            m2.a r1 = r1.f1392B
            r1.getClass()
            long r1 = java.lang.System.currentTimeMillis()
            r0.v(r1)
        L_0x0130:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: B2.G1.run():void");
    }
}
