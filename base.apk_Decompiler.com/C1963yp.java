package com.google.android.gms.internal.ads;

import P1.H;
import Q1.a;
import android.content.Context;
import java.util.concurrent.ScheduledExecutorService;

/* renamed from: com.google.android.gms.internal.ads.yp  reason: case insensitive filesystem */
public final class C1963yp implements C1655rp {

    /* renamed from: a  reason: collision with root package name */
    public final H f17893a;

    /* renamed from: b  reason: collision with root package name */
    public final Context f17894b;

    /* renamed from: c  reason: collision with root package name */
    public final C0710Cd f17895c;

    /* renamed from: d  reason: collision with root package name */
    public final ScheduledExecutorService f17896d;

    /* renamed from: e  reason: collision with root package name */
    public final B7 f17897e;

    /* renamed from: f  reason: collision with root package name */
    public final Dq f17898f;

    /* renamed from: g  reason: collision with root package name */
    public final a f17899g;

    public C1963yp(H h6, Context context, C0710Cd cd, ScheduledExecutorService scheduledExecutorService, B7 b7, Dq dq, a aVar) {
        this.f17893a = h6;
        this.f17894b = context;
        this.f17895c = cd;
        this.f17896d = scheduledExecutorService;
        this.f17897e = b7;
        this.f17898f = dq;
        this.f17899g = aVar;
    }

    public final int a() {
        return 56;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:36:0x00c0, code lost:
        if (java.util.Arrays.asList(r0.split(",")).contains(r9.f17894b.getPackageName()) == false) goto L_0x0121;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final N2.c e() {
        /*
            r9 = this;
            com.google.android.gms.internal.ads.D7 r0 = com.google.android.gms.internal.ads.H7.ea
            M1.r r1 = M1.r.f3035d
            com.google.android.gms.internal.ads.F7 r2 = r1.f3038c
            java.lang.Object r0 = r2.a(r0)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L_0x0121
            P1.H r0 = r9.f17893a
            r0.l()
            java.lang.Object r2 = r0.f4491a
            monitor-enter(r2)
            android.content.SharedPreferences r3 = r0.f4496f     // Catch:{ all -> 0x0022 }
            r4 = 0
            if (r3 != 0) goto L_0x0025
            monitor-exit(r2)     // Catch:{ all -> 0x0022 }
        L_0x0020:
            r0 = r4
            goto L_0x0049
        L_0x0022:
            r0 = move-exception
            goto L_0x011f
        L_0x0025:
            java.lang.String r5 = "topics_consent_expiry_time_ms"
            r6 = 0
            long r5 = r3.getLong(r5, r6)     // Catch:{ all -> 0x0022 }
            long r7 = java.lang.System.currentTimeMillis()     // Catch:{ all -> 0x0022 }
            int r3 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r3 >= 0) goto L_0x0037
            monitor-exit(r2)     // Catch:{ all -> 0x0022 }
            goto L_0x0020
        L_0x0037:
            android.content.SharedPreferences r3 = r0.f4496f     // Catch:{ all -> 0x0022 }
            java.lang.String r5 = "is_topics_ad_personalization_allowed"
            boolean r3 = r3.getBoolean(r5, r4)     // Catch:{ all -> 0x0022 }
            if (r3 == 0) goto L_0x0047
            boolean r0 = r0.f4500k     // Catch:{ all -> 0x0022 }
            if (r0 != 0) goto L_0x0047
            r0 = 1
            goto L_0x0048
        L_0x0047:
            r0 = r4
        L_0x0048:
            monitor-exit(r2)     // Catch:{ all -> 0x0022 }
        L_0x0049:
            if (r0 == 0) goto L_0x0121
            com.google.android.gms.internal.ads.D7 r0 = com.google.android.gms.internal.ads.H7.ia
            com.google.android.gms.internal.ads.F7 r2 = r1.f3038c
            java.lang.Object r0 = r2.a(r0)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L_0x0064
            com.google.android.gms.internal.ads.Dq r0 = r9.f17898f
            M1.b1 r0 = r0.f9374d
            int r0 = r0.f2944P
            r2 = 2
            if (r0 == r2) goto L_0x0121
        L_0x0064:
            Q1.a r0 = r9.f17899g
            int r0 = r0.f5013t
            com.google.android.gms.internal.ads.D7 r2 = com.google.android.gms.internal.ads.H7.ca
            com.google.android.gms.internal.ads.F7 r3 = r1.f3038c
            java.lang.Object r2 = r3.a(r2)
            java.lang.Integer r2 = (java.lang.Integer) r2
            int r2 = r2.intValue()
            if (r0 < r2) goto L_0x0121
            int r0 = android.os.Build.VERSION.SDK_INT
            com.google.android.gms.internal.ads.D7 r2 = com.google.android.gms.internal.ads.H7.da
            com.google.android.gms.internal.ads.F7 r3 = r1.f3038c
            java.lang.Object r2 = r3.a(r2)
            java.lang.Integer r2 = (java.lang.Integer) r2
            int r2 = r2.intValue()
            if (r0 < r2) goto L_0x0121
            com.google.android.gms.internal.ads.D7 r0 = com.google.android.gms.internal.ads.H7.aa
            com.google.android.gms.internal.ads.F7 r2 = r1.f3038c
            java.lang.Object r0 = r2.a(r0)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto L_0x009b
            goto L_0x00c2
        L_0x009b:
            com.google.android.gms.internal.ads.D7 r0 = com.google.android.gms.internal.ads.H7.ba
            com.google.android.gms.internal.ads.F7 r2 = r1.f3038c
            java.lang.Object r0 = r2.a(r0)
            java.lang.String r0 = (java.lang.String) r0
            boolean r2 = android.text.TextUtils.isEmpty(r0)
            if (r2 == 0) goto L_0x00ac
            goto L_0x0121
        L_0x00ac:
            java.lang.String r2 = ","
            java.lang.String[] r0 = r0.split(r2)
            java.util.List r0 = java.util.Arrays.asList(r0)
            android.content.Context r2 = r9.f17894b
            java.lang.String r2 = r2.getPackageName()
            boolean r0 = r0.contains(r2)
            if (r0 == 0) goto L_0x0121
        L_0x00c2:
            com.google.android.gms.internal.ads.B7 r0 = r9.f17897e     // Catch:{ Exception -> 0x00e0 }
            N2.c r0 = r0.b(r4)     // Catch:{ Exception -> 0x00e0 }
            com.google.android.gms.internal.ads.D7 r2 = com.google.android.gms.internal.ads.H7.ga     // Catch:{ Exception -> 0x00e0 }
            com.google.android.gms.internal.ads.F7 r1 = r1.f3038c     // Catch:{ Exception -> 0x00e0 }
            java.lang.Object r1 = r1.a(r2)     // Catch:{ Exception -> 0x00e0 }
            java.lang.Integer r1 = (java.lang.Integer) r1     // Catch:{ Exception -> 0x00e0 }
            int r1 = r1.intValue()     // Catch:{ Exception -> 0x00e0 }
            long r1 = (long) r1     // Catch:{ Exception -> 0x00e0 }
            java.util.concurrent.TimeUnit r3 = java.util.concurrent.TimeUnit.MILLISECONDS     // Catch:{ Exception -> 0x00e0 }
            java.util.concurrent.ScheduledExecutorService r4 = r9.f17896d     // Catch:{ Exception -> 0x00e0 }
            N2.c r0 = com.google.android.gms.internal.ads.C7.F0(r0, r1, r3, r4)     // Catch:{ Exception -> 0x00e0 }
            goto L_0x00e5
        L_0x00e0:
            r0 = move-exception
            com.google.android.gms.internal.ads.qw r0 = com.google.android.gms.internal.ads.C7.o0(r0)
        L_0x00e5:
            com.google.android.gms.internal.ads.mw r0 = com.google.android.gms.internal.ads.C1443mw.r(r0)
            com.google.android.gms.internal.ads.Nf r1 = new com.google.android.gms.internal.ads.Nf
            r2 = 11
            r1.<init>(r2)
            com.google.android.gms.internal.ads.Cd r2 = r9.f17895c
            com.google.android.gms.internal.ads.Wv r0 = com.google.android.gms.internal.ads.C7.E0(r0, r1, r2)
            com.google.android.gms.internal.ads.M9 r1 = new com.google.android.gms.internal.ads.M9
            r2 = 12
            r1.<init>((int) r2, (java.lang.Object) r9)
            com.google.android.gms.internal.ads.Cd r2 = r9.f17895c
            java.lang.Class<java.lang.Throwable> r3 = java.lang.Throwable.class
            com.google.android.gms.internal.ads.Ev r0 = com.google.android.gms.internal.ads.C7.j0(r0, r3, r1, r2)
            com.google.android.gms.internal.ads.D7 r1 = com.google.android.gms.internal.ads.H7.ga
            M1.r r2 = M1.r.f3035d
            com.google.android.gms.internal.ads.F7 r2 = r2.f3038c
            java.lang.Object r1 = r2.a(r1)
            java.lang.Integer r1 = (java.lang.Integer) r1
            int r1 = r1.intValue()
            long r1 = (long) r1
            java.util.concurrent.ScheduledExecutorService r3 = r9.f17896d
            java.util.concurrent.TimeUnit r4 = java.util.concurrent.TimeUnit.MILLISECONDS
            N2.c r0 = com.google.android.gms.internal.ads.C7.F0(r0, r1, r4, r3)
            return r0
        L_0x011f:
            monitor-exit(r2)     // Catch:{ all -> 0x0022 }
            throw r0
        L_0x0121:
            com.google.android.gms.internal.ads.Io r0 = new com.google.android.gms.internal.ads.Io
            java.lang.String r1 = ""
            r2 = -1
            r3 = 2
            r0.<init>(r1, r2, r3)
            com.google.android.gms.internal.ads.rw r0 = com.google.android.gms.internal.ads.C7.t0(r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C1963yp.e():N2.c");
    }
}
