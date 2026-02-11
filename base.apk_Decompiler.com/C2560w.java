package o4;

import r4.C2626b;

/* renamed from: o4.w  reason: case insensitive filesystem */
public final class C2560w implements C2626b {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f21089r;

    public /* synthetic */ C2560w(int i6) {
        this.f21089r = i6;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:36:0x0092, code lost:
        if (r10 != r1) goto L_0x0095;
     */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x0048  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0026  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.Object a(b4.C0631d r9, e5.C2250c r10) {
        /*
            r8 = this;
            boolean r0 = r10 instanceof o4.C2507A
            if (r0 == 0) goto L_0x0013
            r0 = r10
            o4.A r0 = (o4.C2507A) r0
            int r1 = r0.f20916u
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.f20916u = r1
            goto L_0x0018
        L_0x0013:
            o4.A r0 = new o4.A
            r0.<init>(r8, r10)
        L_0x0018:
            java.lang.Object r10 = r0.f20914s
            d5.a r1 = d5.a.f19221r
            int r2 = r0.f20916u
            java.lang.String r3 = ""
            java.lang.String r4 = "InstallationId"
            r5 = 2
            r6 = 1
            if (r2 == 0) goto L_0x0048
            if (r2 == r6) goto L_0x003e
            if (r2 != r5) goto L_0x0036
            java.lang.Object r9 = r0.f20913r
            java.lang.String r9 = (java.lang.String) r9
            w4.C2801C.A(r10)     // Catch:{ Exception -> 0x0033 }
            goto L_0x0095
        L_0x0033:
            r10 = move-exception
            goto L_0x009e
        L_0x0036:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L_0x003e:
            java.lang.Object r9 = r0.f20913r
            b4.e r9 = (b4.e) r9
            w4.C2801C.A(r10)     // Catch:{ Exception -> 0x0046 }
            goto L_0x0065
        L_0x0046:
            r10 = move-exception
            goto L_0x0078
        L_0x0048:
            w4.C2801C.A(r10)
            r10 = r9
            b4.d r10 = (b4.C0631d) r10     // Catch:{ Exception -> 0x0046 }
            G2.r r9 = r10.d()     // Catch:{ Exception -> 0x0046 }
            java.lang.String r2 = "firebaseInstallations.getToken(false)"
            n5.h.d(r2, r9)     // Catch:{ Exception -> 0x0076 }
            r0.f20913r = r10     // Catch:{ Exception -> 0x0076 }
            r0.f20916u = r6     // Catch:{ Exception -> 0x0076 }
            java.lang.Object r9 = Y0.P.a(r9, r0)     // Catch:{ Exception -> 0x0076 }
            if (r9 != r1) goto L_0x0062
            goto L_0x0094
        L_0x0062:
            r7 = r10
            r10 = r9
            r9 = r7
        L_0x0065:
            b4.a r10 = (b4.C0628a) r10     // Catch:{ Exception -> 0x0046 }
            java.lang.String r10 = r10.f8440a     // Catch:{ Exception -> 0x0046 }
            java.lang.String r2 = "{\n          firebaseInst…).await().token\n        }"
            n5.h.d(r2, r10)     // Catch:{ Exception -> 0x0046 }
            r7 = r10
            r10 = r9
            r9 = r7
            goto L_0x007f
        L_0x0072:
            r7 = r10
            r10 = r9
            r9 = r7
            goto L_0x0078
        L_0x0076:
            r9 = move-exception
            goto L_0x0072
        L_0x0078:
            java.lang.String r2 = "Error getting authentication token."
            android.util.Log.w(r4, r2, r10)
            r10 = r9
            r9 = r3
        L_0x007f:
            b4.d r10 = (b4.C0631d) r10     // Catch:{ Exception -> 0x0033 }
            G2.r r10 = r10.c()     // Catch:{ Exception -> 0x0033 }
            java.lang.String r2 = "firebaseInstallations.id"
            n5.h.d(r2, r10)     // Catch:{ Exception -> 0x0033 }
            r0.f20913r = r9     // Catch:{ Exception -> 0x0033 }
            r0.f20916u = r5     // Catch:{ Exception -> 0x0033 }
            java.lang.Object r10 = Y0.P.a(r10, r0)     // Catch:{ Exception -> 0x0033 }
            if (r10 != r1) goto L_0x0095
        L_0x0094:
            return r1
        L_0x0095:
            java.lang.String r0 = "{\n          firebaseInst…ions.id.await()\n        }"
            n5.h.d(r0, r10)     // Catch:{ Exception -> 0x0033 }
            java.lang.String r10 = (java.lang.String) r10     // Catch:{ Exception -> 0x0033 }
            r3 = r10
            goto L_0x00a3
        L_0x009e:
            java.lang.String r0 = "Error getting Firebase installation id ."
            android.util.Log.w(r4, r0, r10)
        L_0x00a3:
            o4.B r10 = new o4.B
            r10.<init>(r3, r9)
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: o4.C2560w.a(b4.e, e5.c):java.lang.Object");
    }

    public Object get() {
        switch (this.f21089r) {
            case 0:
                return C2541e0.f21029a;
            default:
                return C2543f0.f21035a;
        }
    }
}
