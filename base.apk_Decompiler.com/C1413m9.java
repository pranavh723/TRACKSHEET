package com.google.android.gms.internal.ads;

/* renamed from: com.google.android.gms.internal.ads.m9  reason: case insensitive filesystem */
public final class C1413m9 extends E5 implements C1151g9 {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f15179r;

    /* renamed from: s  reason: collision with root package name */
    public final Object f15180s;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C1413m9(int i6, Object obj) {
        super("com.google.android.gms.ads.internal.formats.client.IOnUnifiedNativeAdLoadedListener");
        this.f15179r = i6;
        this.f15180s = obj;
    }

    /* JADX WARNING: type inference failed for: r2v0, types: [android.os.IInterface] */
    /* JADX WARNING: type inference failed for: r2v1, types: [com.google.android.gms.internal.ads.D5] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean b4(int r5, android.os.Parcel r6, android.os.Parcel r7) {
        /*
            r4 = this;
            r0 = 1
            if (r5 != r0) goto L_0x002a
            android.os.IBinder r5 = r6.readStrongBinder()
            if (r5 != 0) goto L_0x000b
            r5 = 0
            goto L_0x0020
        L_0x000b:
            java.lang.String r1 = "com.google.android.gms.ads.internal.formats.client.IUnifiedNativeAd"
            android.os.IInterface r2 = r5.queryLocalInterface(r1)
            boolean r3 = r2 instanceof com.google.android.gms.internal.ads.C1281j9
            if (r3 == 0) goto L_0x0019
            r5 = r2
            com.google.android.gms.internal.ads.j9 r5 = (com.google.android.gms.internal.ads.C1281j9) r5
            goto L_0x0020
        L_0x0019:
            com.google.android.gms.internal.ads.i9 r2 = new com.google.android.gms.internal.ads.i9
            r3 = 0
            r2.<init>(r5, r1, r3)
            r5 = r2
        L_0x0020:
            com.google.android.gms.internal.ads.F5.b(r6)
            r4.u3(r5)
            r7.writeNoException()
            return r0
        L_0x002a:
            r5 = 0
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C1413m9.b4(int, android.os.Parcel, android.os.Parcel):boolean");
    }

    /* JADX WARNING: type inference failed for: r1v0, types: [java.lang.Object, com.google.ads.mediation.a] */
    /* JADX WARNING: Removed duplicated region for block: B:46:0x00a3 A[Catch:{ RemoteException -> 0x00a8 }] */
    /* JADX WARNING: Removed duplicated region for block: B:53:0x00bd A[Catch:{ RemoteException -> 0x00c5 }] */
    /* JADX WARNING: Removed duplicated region for block: B:58:0x00eb  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void u3(com.google.android.gms.internal.ads.C1281j9 r10) {
        /*
            r9 = this;
            int r0 = r9.f15179r
            switch(r0) {
                case 0: goto L_0x0012;
                default: goto L_0x0005;
            }
        L_0x0005:
            com.google.android.gms.internal.ads.Bb r0 = new com.google.android.gms.internal.ads.Bb
            r0.<init>(r10)
            java.lang.Object r10 = r9.f15180s
            V1.b r10 = (V1.b) r10
            r10.onNativeAdLoaded(r0)
            return
        L_0x0012:
            M1.n r0 = new M1.n
            r0.<init>((com.google.android.gms.internal.ads.C1281j9) r10)
            java.lang.Object r10 = r9.f15180s
            com.google.ads.mediation.e r10 = (com.google.ads.mediation.e) r10
            r10.getClass()
            com.google.ads.mediation.a r1 = new com.google.ads.mediation.a
            java.lang.String r2 = ""
            r1.<init>()
            android.os.Bundle r3 = new android.os.Bundle
            r3.<init>()
            r1.f8605l = r3
            java.lang.Object r3 = r0.f3022s
            com.google.android.gms.internal.ads.j9 r3 = (com.google.android.gms.internal.ads.C1281j9) r3
            r4 = 0
            java.lang.String r5 = r3.o()     // Catch:{ RemoteException -> 0x0036 }
            goto L_0x003b
        L_0x0036:
            r5 = move-exception
            Q1.j.g(r2, r5)
            r5 = r4
        L_0x003b:
            r1.f8595a = r5
            java.lang.Object r5 = r0.f3023t
            java.util.ArrayList r5 = (java.util.ArrayList) r5
            r1.f8596b = r5
            java.lang.String r5 = r3.a()     // Catch:{ RemoteException -> 0x0048 }
            goto L_0x004d
        L_0x0048:
            r5 = move-exception
            Q1.j.g(r2, r5)
            r5 = r4
        L_0x004d:
            r1.f8597c = r5
            java.lang.Object r5 = r0.f3024u
            com.google.android.gms.internal.ads.M8 r5 = (com.google.android.gms.internal.ads.M8) r5
            r1.f8598d = r5
            java.lang.String r5 = r3.s()     // Catch:{ RemoteException -> 0x005a }
            goto L_0x005f
        L_0x005a:
            r5 = move-exception
            Q1.j.g(r2, r5)
            r5 = r4
        L_0x005f:
            r1.f8599e = r5
            java.lang.String r5 = r3.n()     // Catch:{ RemoteException -> 0x0066 }
            goto L_0x006b
        L_0x0066:
            r5 = move-exception
            Q1.j.g(r2, r5)
            r5 = r4
        L_0x006b:
            r1.f8600f = r5
            double r5 = r3.b()     // Catch:{ RemoteException -> 0x007e }
            r7 = -4616189618054758400(0xbff0000000000000, double:-1.0)
            int r7 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r7 != 0) goto L_0x0079
        L_0x0077:
            r5 = r4
            goto L_0x0083
        L_0x0079:
            java.lang.Double r5 = java.lang.Double.valueOf(r5)     // Catch:{ RemoteException -> 0x007e }
            goto L_0x0083
        L_0x007e:
            r5 = move-exception
            Q1.j.g(r2, r5)
            goto L_0x0077
        L_0x0083:
            r1.f8601g = r5
            java.lang.String r5 = r3.t()     // Catch:{ RemoteException -> 0x008a }
            goto L_0x008f
        L_0x008a:
            r5 = move-exception
            Q1.j.g(r2, r5)
            r5 = r4
        L_0x008f:
            r1.f8602h = r5
            java.lang.String r5 = r3.B()     // Catch:{ RemoteException -> 0x0096 }
            goto L_0x009b
        L_0x0096:
            r5 = move-exception
            Q1.j.g(r2, r5)
            r5 = r4
        L_0x009b:
            r1.f8603i = r5
            p2.a r5 = r3.l()     // Catch:{ RemoteException -> 0x00a8 }
            if (r5 == 0) goto L_0x00ac
            java.lang.Object r4 = p2.C2574b.j2(r5)     // Catch:{ RemoteException -> 0x00a8 }
            goto L_0x00ac
        L_0x00a8:
            r5 = move-exception
            Q1.j.g(r2, r5)
        L_0x00ac:
            r1.f8604k = r4
            r2 = 1
            r1.f8606m = r2
            r1.f8607n = r2
            java.lang.Object r0 = r0.f3025v
            F1.y r0 = (F1.y) r0
            M1.x0 r2 = r3.g()     // Catch:{ RemoteException -> 0x00c5 }
            if (r2 == 0) goto L_0x00cb
            M1.x0 r2 = r3.g()     // Catch:{ RemoteException -> 0x00c5 }
            r0.a(r2)     // Catch:{ RemoteException -> 0x00c5 }
            goto L_0x00cb
        L_0x00c5:
            r2 = move-exception
            java.lang.String r3 = "Exception occurred while getting video controller"
            Q1.j.g(r3, r2)
        L_0x00cb:
            r1.j = r0
            java.lang.Object r0 = r10.f8614t
            S1.l r0 = (S1.l) r0
            com.google.android.gms.internal.ads.Kq r0 = (com.google.android.gms.internal.ads.Kq) r0
            r0.getClass()
            java.lang.String r2 = "#008 Must be called on the main UI thread."
            i2.y.d(r2)
            java.lang.String r2 = "Adapter called onAdLoaded."
            Q1.j.d(r2)
            r0.f10599t = r1
            java.lang.Object r10 = r10.f8613s
            com.google.ads.mediation.AbstractAdViewAdapter r10 = (com.google.ads.mediation.AbstractAdViewAdapter) r10
            boolean r10 = r10 instanceof com.google.ads.mediation.admob.AdMobAdapter
            if (r10 == 0) goto L_0x00eb
            goto L_0x00f7
        L_0x00eb:
            java.lang.Object r10 = new java.lang.Object
            r10.<init>()
            com.google.android.gms.internal.ads.Ua r1 = new com.google.android.gms.internal.ads.Ua
            r1.<init>()
            monitor-enter(r10)
            monitor-exit(r10)     // Catch:{ all -> 0x0106 }
        L_0x00f7:
            java.lang.Object r10 = r0.f10598s     // Catch:{ RemoteException -> 0x00ff }
            com.google.android.gms.internal.ads.Oa r10 = (com.google.android.gms.internal.ads.C0791Oa) r10     // Catch:{ RemoteException -> 0x00ff }
            r10.a()     // Catch:{ RemoteException -> 0x00ff }
            goto L_0x0105
        L_0x00ff:
            r10 = move-exception
            java.lang.String r0 = "#007 Could not call remote method."
            Q1.j.k(r0, r10)
        L_0x0105:
            return
        L_0x0106:
            r0 = move-exception
            monitor-exit(r10)     // Catch:{ all -> 0x0106 }
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C1413m9.u3(com.google.android.gms.internal.ads.j9):void");
    }
}
