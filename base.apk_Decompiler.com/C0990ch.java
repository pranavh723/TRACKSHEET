package com.google.android.gms.internal.ads;

import M1.C0153n;
import Q1.a;
import W1.t;
import android.content.Context;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: com.google.android.gms.internal.ads.ch  reason: case insensitive filesystem */
public final class C0990ch implements Yh, Ii {

    /* renamed from: r  reason: collision with root package name */
    public C0153n f13708r;

    /* renamed from: s  reason: collision with root package name */
    public final AtomicBoolean f13709s = new AtomicBoolean();

    /* renamed from: t  reason: collision with root package name */
    public final Context f13710t;

    /* renamed from: u  reason: collision with root package name */
    public final C1789ur f13711u;

    /* renamed from: v  reason: collision with root package name */
    public final a f13712v;

    /* renamed from: w  reason: collision with root package name */
    public final C1838vw f13713w;

    /* renamed from: x  reason: collision with root package name */
    public boolean f13714x = false;

    /* renamed from: y  reason: collision with root package name */
    public boolean f13715y = false;

    public C0990ch(Context context, C1789ur urVar, a aVar, C1838vw vwVar) {
        this.f13710t = context;
        this.f13711u = urVar;
        this.f13712v = aVar;
        this.f13713w = vwVar;
    }

    public final void E(C1964yq yqVar) {
    }

    public final void E0(C1423mc mcVar) {
        c();
    }

    public final void a(String str) {
        c();
    }

    public final void b(t tVar) {
        c();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:17:0x0064, code lost:
        if (android.text.TextUtils.equals(r0, "service") != false) goto L_0x0066;
     */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x006e  */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x007e  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void c() {
        /*
            r5 = this;
            java.util.concurrent.atomic.AtomicBoolean r0 = r5.f13709s
            r1 = 1
            boolean r0 = r0.getAndSet(r1)
            if (r0 == 0) goto L_0x000b
            goto L_0x009d
        L_0x000b:
            com.google.android.gms.internal.ads.J3 r0 = com.google.android.gms.internal.ads.C1280j8.j
            java.lang.Object r0 = r0.p()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            r2 = 2
            if (r0 == 0) goto L_0x001c
        L_0x001a:
            r3 = r2
            goto L_0x0066
        L_0x001c:
            com.google.android.gms.internal.ads.J3 r0 = com.google.android.gms.internal.ads.C1280j8.f14670k
            java.lang.Object r0 = r0.p()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            r3 = 3
            if (r0 == 0) goto L_0x002c
            goto L_0x0066
        L_0x002c:
            com.google.android.gms.internal.ads.J3 r0 = com.google.android.gms.internal.ads.C1280j8.f14669i
            java.lang.Object r0 = r0.p()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto L_0x003c
        L_0x003a:
            r3 = r1
            goto L_0x0066
        L_0x003c:
            L1.m r0 = L1.m.f2706B
            com.google.android.gms.internal.ads.xd r0 = r0.f2714g
            P1.H r0 = r0.d()
            com.google.android.gms.internal.ads.vd r0 = r0.n()
            java.lang.String r0 = r0.f17214e
            org.json.JSONObject r4 = new org.json.JSONObject     // Catch:{ JSONException -> 0x003a }
            r4.<init>(r0)     // Catch:{ JSONException -> 0x003a }
            java.lang.String r0 = "local_flag_write"
            java.lang.String r0 = r4.optString(r0)     // Catch:{ JSONException -> 0x003a }
            java.lang.String r4 = "client"
            boolean r4 = android.text.TextUtils.equals(r0, r4)     // Catch:{ JSONException -> 0x003a }
            if (r4 == 0) goto L_0x005e
            goto L_0x001a
        L_0x005e:
            java.lang.String r4 = "service"
            boolean r0 = android.text.TextUtils.equals(r0, r4)     // Catch:{ JSONException -> 0x003a }
            if (r0 == 0) goto L_0x003a
        L_0x0066:
            int r3 = r3 + -1
            com.google.android.gms.internal.ads.ur r0 = r5.f13711u
            android.content.Context r4 = r5.f13710t
            if (r3 == r1) goto L_0x007e
            if (r3 == r2) goto L_0x0071
            goto L_0x009d
        L_0x0071:
            L1.m r2 = L1.m.f2706B
            com.google.firebase.messaging.u r2 = r2.f2723q
            Q1.a r3 = Q1.a.b()
            com.google.android.gms.internal.ads.xa r0 = r2.H(r4, r3, r0)
            goto L_0x008a
        L_0x007e:
            L1.m r2 = L1.m.f2706B
            com.google.firebase.messaging.u r2 = r2.f2723q
            Q1.a r3 = Q1.a.b()
            com.google.android.gms.internal.ads.xa r0 = r2.E(r4, r3, r0)
        L_0x008a:
            java.lang.String r2 = "google.afma.sdkConstants.getSdkConstants"
            com.google.android.gms.internal.ads.oa r3 = com.google.android.gms.internal.ads.C1860wa.f17355b
            L1.c r0 = r0.a(r2, r3, r3)
            M1.n r2 = new M1.n
            Q1.a r3 = r5.f13712v
            r2.<init>((android.content.Context) r4, (L1.c) r0, (Q1.a) r3)
            r5.f13708r = r2
            r5.f13714x = r1
        L_0x009d:
            boolean r0 = r5.f13714x
            if (r0 != 0) goto L_0x00a2
            goto L_0x00cd
        L_0x00a2:
            M1.n r0 = r5.f13708r
            if (r0 == 0) goto L_0x00cd
            N2.c r0 = r0.o()
            boolean r1 = r5.f13715y
            if (r1 != 0) goto L_0x00c8
            com.google.android.gms.internal.ads.J3 r1 = com.google.android.gms.internal.ads.C1018d8.f13846i
            java.lang.Object r1 = r1.p()
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            if (r1 == 0) goto L_0x00c8
            com.google.android.gms.internal.ads.O4 r1 = new com.google.android.gms.internal.ads.O4
            r2 = 23
            r1.<init>((int) r2, (java.lang.Object) r5)
            com.google.android.gms.internal.ads.vw r2 = r5.f13713w
            r0.a(r1, r2)
        L_0x00c8:
            java.lang.String r1 = "persistFlagsClient"
            com.google.android.gms.internal.ads.C7.n(r0, r1)
        L_0x00cd:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C0990ch.c():void");
    }
}
