package com.google.android.gms.internal.ads;

/* renamed from: com.google.android.gms.internal.ads.zp  reason: case insensitive filesystem */
public final /* synthetic */ class C2007zp implements Pt {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f18080a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Ap f18081b;

    public /* synthetic */ C2007zp(Ap ap, int i6) {
        this.f18080a = i6;
        this.f18081b = ap;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:11:0x004b, code lost:
        if (((java.lang.Boolean) M1.r.f3035d.f3038c.a(com.google.android.gms.internal.ads.H7.f10027f3)).booleanValue() == false) goto L_0x004d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0061, code lost:
        if (((java.lang.Boolean) M1.r.f3035d.f3038c.a(com.google.android.gms.internal.ads.H7.f10034g3)).booleanValue() != false) goto L_0x0063;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:?, code lost:
        r2 = com.google.android.gms.internal.ads.C1616qt.f(r0.f8896a);
        java.util.Objects.requireNonNull(r9);
        r3 = r9.f2485a;
        java.util.Objects.requireNonNull(r3);
        r4 = r0.f8896a.getPackageName();
        r5 = ((java.lang.Long) M1.r.f3035d.f3038c.a(com.google.android.gms.internal.ads.H7.f10065l3)).longValue();
        r7 = r0.f8900e;
        r2.getClass();
        r1 = com.google.android.gms.internal.ads.C1616qt.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x008e, code lost:
        monitor-enter(r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:?, code lost:
        r0 = r2.a(r3, r4, r5, r7);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0093, code lost:
        monitor-exit(r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x0094, code lost:
        r1 = r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x0099, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:0x009c, code lost:
        L1.m.f2706B.f2714g.h("AdIdInfoSignalSource.getPaidV1", r0);
        r1 = new B2.V(11);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object apply(java.lang.Object r9) {
        /*
            r8 = this;
            int r0 = r8.f18080a
            switch(r0) {
                case 0: goto L_0x002c;
                default: goto L_0x0005;
            }
        L_0x0005:
            java.lang.Throwable r9 = (java.lang.Throwable) r9
            M1.q r9 = M1.C0159q.f3029f
            Q1.e r9 = r9.f3030a
            com.google.android.gms.internal.ads.Ap r9 = r8.f18081b
            android.content.Context r9 = r9.f8896a
            android.content.ContentResolver r9 = r9.getContentResolver()
            r0 = 0
            if (r9 != 0) goto L_0x0018
            r9 = r0
            goto L_0x001e
        L_0x0018:
            java.lang.String r1 = "android_id"
            java.lang.String r9 = android.provider.Settings.Secure.getString(r9, r1)
        L_0x001e:
            com.google.android.gms.internal.ads.to r1 = new com.google.android.gms.internal.ads.to
            B2.V r2 = new B2.V
            r3 = 11
            r2.<init>((int) r3)
            r3 = 3
            r1.<init>(r0, r9, r2, r3)
            return r1
        L_0x002c:
            com.google.android.gms.internal.ads.Ap r0 = r8.f18081b
            J1.a r9 = (J1.a) r9
            B2.V r1 = new B2.V
            r2 = 11
            r1.<init>((int) r2)
            boolean r2 = r0.f8899d
            if (r2 != 0) goto L_0x004d
            com.google.android.gms.internal.ads.D7 r2 = com.google.android.gms.internal.ads.H7.f10027f3
            M1.r r3 = M1.r.f3035d
            com.google.android.gms.internal.ads.F7 r3 = r3.f3038c
            java.lang.Object r2 = r3.a(r2)
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            if (r2 != 0) goto L_0x0063
        L_0x004d:
            boolean r2 = r0.f8899d
            if (r2 == 0) goto L_0x00ac
            com.google.android.gms.internal.ads.D7 r2 = com.google.android.gms.internal.ads.H7.f10034g3
            M1.r r3 = M1.r.f3035d
            com.google.android.gms.internal.ads.F7 r3 = r3.f3038c
            java.lang.Object r2 = r3.a(r2)
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            if (r2 == 0) goto L_0x00ac
        L_0x0063:
            android.content.Context r1 = r0.f8896a     // Catch:{ IOException -> 0x009b, IllegalArgumentException -> 0x0099 }
            com.google.android.gms.internal.ads.qt r2 = com.google.android.gms.internal.ads.C1616qt.f(r1)     // Catch:{ IOException -> 0x009b, IllegalArgumentException -> 0x0099 }
            java.util.Objects.requireNonNull(r9)     // Catch:{ IOException -> 0x009b, IllegalArgumentException -> 0x0099 }
            java.lang.String r3 = r9.f2485a     // Catch:{ IOException -> 0x009b, IllegalArgumentException -> 0x0099 }
            java.util.Objects.requireNonNull(r3)     // Catch:{ IOException -> 0x009b, IllegalArgumentException -> 0x0099 }
            android.content.Context r1 = r0.f8896a     // Catch:{ IOException -> 0x009b, IllegalArgumentException -> 0x0099 }
            java.lang.String r4 = r1.getPackageName()     // Catch:{ IOException -> 0x009b, IllegalArgumentException -> 0x0099 }
            com.google.android.gms.internal.ads.D7 r1 = com.google.android.gms.internal.ads.H7.f10065l3     // Catch:{ IOException -> 0x009b, IllegalArgumentException -> 0x0099 }
            M1.r r5 = M1.r.f3035d     // Catch:{ IOException -> 0x009b, IllegalArgumentException -> 0x0099 }
            com.google.android.gms.internal.ads.F7 r5 = r5.f3038c     // Catch:{ IOException -> 0x009b, IllegalArgumentException -> 0x0099 }
            java.lang.Object r1 = r5.a(r1)     // Catch:{ IOException -> 0x009b, IllegalArgumentException -> 0x0099 }
            java.lang.Long r1 = (java.lang.Long) r1     // Catch:{ IOException -> 0x009b, IllegalArgumentException -> 0x0099 }
            long r5 = r1.longValue()     // Catch:{ IOException -> 0x009b, IllegalArgumentException -> 0x0099 }
            boolean r7 = r0.f8900e     // Catch:{ IOException -> 0x009b, IllegalArgumentException -> 0x0099 }
            r2.getClass()     // Catch:{ IOException -> 0x009b, IllegalArgumentException -> 0x0099 }
            java.lang.Class<com.google.android.gms.internal.ads.qt> r1 = com.google.android.gms.internal.ads.C1616qt.class
            monitor-enter(r1)     // Catch:{ IOException -> 0x009b, IllegalArgumentException -> 0x0099 }
            B2.V r0 = r2.a(r3, r4, r5, r7)     // Catch:{ all -> 0x0096 }
            monitor-exit(r1)     // Catch:{ all -> 0x0096 }
            r1 = r0
            goto L_0x00ac
        L_0x0096:
            r0 = move-exception
            monitor-exit(r1)     // Catch:{ all -> 0x0096 }
            throw r0     // Catch:{ IOException -> 0x009b, IllegalArgumentException -> 0x0099 }
        L_0x0099:
            r0 = move-exception
            goto L_0x009c
        L_0x009b:
            r0 = move-exception
        L_0x009c:
            java.lang.String r1 = "AdIdInfoSignalSource.getPaidV1"
            L1.m r2 = L1.m.f2706B
            com.google.android.gms.internal.ads.xd r2 = r2.f2714g
            r2.h(r1, r0)
            B2.V r1 = new B2.V
            r0 = 11
            r1.<init>((int) r0)
        L_0x00ac:
            com.google.android.gms.internal.ads.to r0 = new com.google.android.gms.internal.ads.to
            r2 = 0
            r3 = 3
            r0.<init>(r9, r2, r1, r3)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C2007zp.apply(java.lang.Object):java.lang.Object");
    }
}
