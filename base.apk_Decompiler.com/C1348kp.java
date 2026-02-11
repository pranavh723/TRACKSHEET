package com.google.android.gms.internal.ads;

import android.os.Bundle;
import java.util.List;

/* renamed from: com.google.android.gms.internal.ads.kp  reason: case insensitive filesystem */
public final /* synthetic */ class C1348kp implements C1049dw, ZD {

    /* renamed from: r  reason: collision with root package name */
    public boolean f14859r;

    /* renamed from: s  reason: collision with root package name */
    public boolean f14860s;

    /* renamed from: t  reason: collision with root package name */
    public final Object f14861t;

    /* renamed from: u  reason: collision with root package name */
    public final Object f14862u;

    /* renamed from: v  reason: collision with root package name */
    public Object f14863v;

    /* renamed from: w  reason: collision with root package name */
    public Object f14864w;

    public /* synthetic */ C1348kp(C1392lp lpVar, String str, List list, Bundle bundle, boolean z3, boolean z6) {
        this.f14861t = lpVar;
        this.f14862u = str;
        this.f14863v = list;
        this.f14864w = bundle;
        this.f14859r = z3;
        this.f14860s = z6;
    }

    public long a() {
        if (this.f14859r) {
            return ((C1769uE) this.f14861t).a();
        }
        ZD zd = (ZD) this.f14864w;
        zd.getClass();
        return zd.a();
    }

    public void b(C1902xF xFVar) {
        ZD zd;
        ZD f02 = xFVar.f0();
        if (f02 != null && f02 != (zd = (ZD) this.f14864w)) {
            if (zd == null) {
                this.f14864w = f02;
                this.f14863v = xFVar;
                ((C0891aF) f02).c(((C1769uE) this.f14861t).f16908u);
                return;
            }
            throw new DD(2, new IllegalStateException("Multiple renderer media clocks enabled."), 1000);
        }
    }

    public void c(C1981z6 z6Var) {
        ZD zd = (ZD) this.f14864w;
        if (zd != null) {
            zd.c(z6Var);
            z6Var = ((ZD) this.f14864w).j();
        }
        ((C1769uE) this.f14861t).c(z6Var);
    }

    public boolean i() {
        if (this.f14859r) {
            return false;
        }
        ZD zd = (ZD) this.f14864w;
        zd.getClass();
        return zd.i();
    }

    public C1981z6 j() {
        ZD zd = (ZD) this.f14864w;
        if (zd != null) {
            return zd.j();
        }
        return ((C1769uE) this.f14861t).f16908u;
    }

    /* JADX WARNING: type inference failed for: r2v1, types: [com.google.android.gms.internal.ads.uE, java.lang.Object] */
    public C1348kp(UD ud) {
        this.f14862u = ud;
        ? obj = new Object();
        obj.f16908u = C1981z6.f17973d;
        this.f14861t = obj;
        this.f14859r = true;
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(7:56|57|(1:59)|61|62|63|75) */
    /* JADX WARNING: Missing exception handler attribute for start block: B:61:0x015f */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x006e  */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x00b8  */
    /* renamed from: a  reason: collision with other method in class */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public N2.c m30a() {
        /*
            r14 = this;
            java.lang.Object r0 = r14.f14861t
            r2 = r0
            com.google.android.gms.internal.ads.lp r2 = (com.google.android.gms.internal.ads.C1392lp) r2
            java.lang.Object r0 = r14.f14862u
            r4 = r0
            java.lang.String r4 = (java.lang.String) r4
            java.lang.Object r0 = r14.f14863v
            r1 = r0
            java.util.List r1 = (java.util.List) r1
            java.lang.Object r0 = r14.f14864w
            r9 = r0
            android.os.Bundle r9 = (android.os.Bundle) r9
            boolean r10 = r14.f14859r
            boolean r0 = r14.f14860s
            com.google.android.gms.internal.ads.Fd r6 = new com.google.android.gms.internal.ads.Fd
            r6.<init>()
            r3 = 0
            if (r0 == 0) goto L_0x005d
            com.google.android.gms.internal.ads.D7 r0 = com.google.android.gms.internal.ads.H7.f9864G1
            M1.r r5 = M1.r.f3035d
            com.google.android.gms.internal.ads.F7 r5 = r5.f3038c
            java.lang.Object r0 = r5.a(r0)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto L_0x005d
            com.google.android.gms.internal.ads.Vn r0 = r2.f15119f
            r0.getClass()
            com.google.android.gms.internal.ads.Kk r5 = r0.f12471b     // Catch:{ RemoteException -> 0x0043 }
            com.google.android.gms.internal.ads.mb r5 = r5.a(r4)     // Catch:{ RemoteException -> 0x0043 }
            java.util.concurrent.ConcurrentHashMap r0 = r0.f12470a     // Catch:{ RemoteException -> 0x0043 }
            r0.put(r4, r5)     // Catch:{ RemoteException -> 0x0043 }
            goto L_0x0049
        L_0x0043:
            r0 = move-exception
            java.lang.String r5 = "Couldn't create RTB adapter : "
            P1.F.n(r5, r0)
        L_0x0049:
            com.google.android.gms.internal.ads.Vn r0 = r2.f15119f
            java.util.concurrent.ConcurrentHashMap r0 = r0.f12470a
            boolean r5 = r0.containsKey(r4)
            if (r5 == 0) goto L_0x005a
            java.lang.Object r0 = r0.get(r4)
            com.google.android.gms.internal.ads.mb r0 = (com.google.android.gms.internal.ads.C1422mb) r0
            goto L_0x005b
        L_0x005a:
            r0 = r3
        L_0x005b:
            r5 = r0
            goto L_0x006b
        L_0x005d:
            com.google.android.gms.internal.ads.Kk r0 = r2.f15120g     // Catch:{ RemoteException -> 0x0064 }
            com.google.android.gms.internal.ads.mb r0 = r0.a(r4)     // Catch:{ RemoteException -> 0x0064 }
            goto L_0x005b
        L_0x0064:
            r0 = move-exception
            java.lang.String r5 = "Couldn't create RTB adapter : "
            P1.F.n(r5, r0)
            r5 = r3
        L_0x006b:
            r0 = 1
            if (r5 != 0) goto L_0x00b8
            com.google.android.gms.internal.ads.D7 r1 = com.google.android.gms.internal.ads.H7.f10135w1
            M1.r r2 = M1.r.f3035d
            com.google.android.gms.internal.ads.F7 r5 = r2.f3038c
            java.lang.Object r1 = r5.a(r1)
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            if (r1 == 0) goto L_0x00b7
            int r1 = com.google.android.gms.internal.ads.C0908ao.f13303v
            java.lang.Class<com.google.android.gms.internal.ads.ao> r1 = com.google.android.gms.internal.ads.C0908ao.class
            monitor-enter(r1)
            org.json.JSONObject r3 = new org.json.JSONObject     // Catch:{ all -> 0x00ac }
            r3.<init>()     // Catch:{ all -> 0x00ac }
            java.lang.String r5 = "name"
            r3.put(r5, r4)     // Catch:{ JSONException -> 0x00b1 }
            java.lang.String r4 = "signal_error"
            java.lang.String r5 = "Adapter failed to instantiate"
            r3.put(r4, r5)     // Catch:{ JSONException -> 0x00b1 }
            com.google.android.gms.internal.ads.D7 r4 = com.google.android.gms.internal.ads.H7.f9838C1     // Catch:{ JSONException -> 0x00b1 }
            com.google.android.gms.internal.ads.F7 r2 = r2.f3038c     // Catch:{ JSONException -> 0x00b1 }
            java.lang.Object r2 = r2.a(r4)     // Catch:{ JSONException -> 0x00b1 }
            java.lang.Boolean r2 = (java.lang.Boolean) r2     // Catch:{ JSONException -> 0x00b1 }
            boolean r2 = r2.booleanValue()     // Catch:{ JSONException -> 0x00b1 }
            if (r2 == 0) goto L_0x00ae
            java.lang.String r2 = "signal_error_code"
            r3.put(r2, r0)     // Catch:{ JSONException -> 0x00b1 }
            goto L_0x00ae
        L_0x00ac:
            r0 = move-exception
            goto L_0x00b5
        L_0x00ae:
            r6.b(r3)     // Catch:{ JSONException -> 0x00b1 }
        L_0x00b1:
            monitor-exit(r1)
            r1 = r6
            goto L_0x0169
        L_0x00b5:
            monitor-exit(r1)     // Catch:{ all -> 0x00ac }
            throw r0
        L_0x00b7:
            throw r3
        L_0x00b8:
            com.google.android.gms.internal.ads.ao r3 = new com.google.android.gms.internal.ads.ao
            L1.m r7 = L1.m.f2706B
            m2.a r7 = r7.j
            r7.getClass()
            long r7 = android.os.SystemClock.elapsedRealtime()
            r3.<init>(r4, r5, r6, r7)
            com.google.android.gms.internal.ads.D7 r4 = com.google.android.gms.internal.ads.H7.f9831B1
            M1.r r7 = M1.r.f3035d
            com.google.android.gms.internal.ads.F7 r8 = r7.f3038c
            java.lang.Object r4 = r8.a(r4)
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            boolean r4 = r4.booleanValue()
            if (r4 == 0) goto L_0x00f5
            java.util.concurrent.ScheduledExecutorService r4 = r2.f15115b
            com.google.android.gms.internal.ads.Tl r8 = new com.google.android.gms.internal.ads.Tl
            r11 = 5
            r8.<init>((int) r11, (java.lang.Object) r3)
            com.google.android.gms.internal.ads.D7 r11 = com.google.android.gms.internal.ads.H7.f10121u1
            com.google.android.gms.internal.ads.F7 r12 = r7.f3038c
            java.lang.Object r11 = r12.a(r11)
            java.lang.Long r11 = (java.lang.Long) r11
            long r11 = r11.longValue()
            java.util.concurrent.TimeUnit r13 = java.util.concurrent.TimeUnit.MILLISECONDS
            r4.schedule(r8, r11, r13)
        L_0x00f5:
            r4 = 0
            if (r10 == 0) goto L_0x013c
            com.google.android.gms.internal.ads.D7 r0 = com.google.android.gms.internal.ads.H7.f9876I1
            com.google.android.gms.internal.ads.F7 r7 = r7.f3038c
            java.lang.Object r0 = r7.a(r0)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L_0x011b
            com.google.android.gms.internal.ads.Cd r0 = r2.f15114a
            r11 = r3
            r3 = r5
            r5 = r1
            com.google.android.gms.internal.ads.jp r1 = new com.google.android.gms.internal.ads.jp
            r7 = r6
            r4 = r9
            r6 = r11
            r1.<init>(r2, r3, r4, r5, r6, r7)
            r2 = r1
            r1 = r7
            r0.a(r2)
            goto L_0x0169
        L_0x011b:
            r11 = r3
            r3 = r5
            r8 = r9
            r5 = r1
            r1 = r6
            r2.getClass()
            p2.b r6 = new p2.b
            android.content.Context r0 = r2.f15117d
            r6.<init>(r0)
            java.lang.Object r0 = r5.get(r4)
            r9 = r0
            android.os.Bundle r9 = (android.os.Bundle) r9
            com.google.android.gms.internal.ads.Dq r0 = r2.f15118e
            M1.e1 r10 = r0.f9375e
            java.lang.String r7 = r2.j
            r5 = r3
            r5.h3(r6, r7, r8, r9, r10, r11)
            goto L_0x0169
        L_0x013c:
            r11 = r3
            r1 = r6
            monitor-enter(r11)
            boolean r2 = r11.f13307u     // Catch:{ all -> 0x015d }
            if (r2 == 0) goto L_0x0145
            monitor-exit(r11)
            goto L_0x0169
        L_0x0145:
            com.google.android.gms.internal.ads.D7 r2 = com.google.android.gms.internal.ads.H7.f9838C1     // Catch:{ JSONException -> 0x015f }
            com.google.android.gms.internal.ads.F7 r3 = r7.f3038c     // Catch:{ JSONException -> 0x015f }
            java.lang.Object r2 = r3.a(r2)     // Catch:{ JSONException -> 0x015f }
            java.lang.Boolean r2 = (java.lang.Boolean) r2     // Catch:{ JSONException -> 0x015f }
            boolean r2 = r2.booleanValue()     // Catch:{ JSONException -> 0x015f }
            if (r2 == 0) goto L_0x015f
            org.json.JSONObject r2 = r11.f13305s     // Catch:{ JSONException -> 0x015f }
            java.lang.String r3 = "signal_error_code"
            r2.put(r3, r4)     // Catch:{ JSONException -> 0x015f }
            goto L_0x015f
        L_0x015d:
            r0 = move-exception
            goto L_0x016a
        L_0x015f:
            com.google.android.gms.internal.ads.Fd r2 = r11.f13304r     // Catch:{ all -> 0x015d }
            org.json.JSONObject r3 = r11.f13305s     // Catch:{ all -> 0x015d }
            r2.b(r3)     // Catch:{ all -> 0x015d }
            r11.f13307u = r0     // Catch:{ all -> 0x015d }
            monitor-exit(r11)
        L_0x0169:
            return r1
        L_0x016a:
            monitor-exit(r11)     // Catch:{ all -> 0x015d }
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C1348kp.m30a():N2.c");
    }
}
