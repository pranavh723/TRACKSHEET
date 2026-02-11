package com.google.android.gms.internal.ads;

import F1.c;
import M1.V0;
import M1.r;
import android.content.Context;
import android.net.ConnectivityManager;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import m2.C2399a;
import n.C2477s;

public final class Yr {

    /* renamed from: a  reason: collision with root package name */
    public final ConcurrentHashMap f12963a = new ConcurrentHashMap();

    /* renamed from: b  reason: collision with root package name */
    public final ConcurrentHashMap f12964b = new ConcurrentHashMap();

    /* renamed from: c  reason: collision with root package name */
    public final C1001cs f12965c;

    /* renamed from: d  reason: collision with root package name */
    public final Xr f12966d;

    /* renamed from: e  reason: collision with root package name */
    public final Context f12967e;

    /* renamed from: f  reason: collision with root package name */
    public volatile ConnectivityManager f12968f;

    /* renamed from: g  reason: collision with root package name */
    public final C2399a f12969g;

    /* renamed from: h  reason: collision with root package name */
    public AtomicInteger f12970h;

    public Yr(C1001cs csVar, Xr xr, Context context, C2399a aVar) {
        this.f12965c = csVar;
        this.f12966d = xr;
        this.f12967e = context;
        this.f12969g = aVar;
    }

    public static String a(String str, c cVar) {
        String str2;
        if (cVar == null) {
            str2 = "NULL";
        } else {
            str2 = cVar.name();
        }
        return C2477s.e(str, "#", str2);
    }

    public static void b(Yr yr, boolean z3) {
        synchronized (yr) {
            if (((Boolean) r.f3035d.f3038c.a(H7.f10119u)).booleanValue()) {
                yr.f(z3);
            }
        }
    }

    public final synchronized Tr c(String str, c cVar) {
        return (Tr) this.f12963a.get(a(str, cVar));
    }

    /* JADX WARNING: Code restructure failed: missing block: B:20:0x0052, code lost:
        return r0;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized java.lang.Object d(java.lang.Class r17, java.lang.String r18, F1.c r19) {
        /*
            r16 = this;
            r1 = r16
            monitor-enter(r16)
            m2.a r0 = r1.f12969g     // Catch:{ all -> 0x004d }
            r0.getClass()     // Catch:{ all -> 0x004d }
            long r6 = java.lang.System.currentTimeMillis()     // Catch:{ all -> 0x004d }
            com.google.android.gms.internal.ads.Xr r2 = r1.f12966d     // Catch:{ all -> 0x004d }
            java.lang.String r5 = "ppac_ts"
            java.lang.String r4 = "poll_ad"
            r8 = 0
            r3 = r19
            r2.l(r3, r4, r5, r6, r8)     // Catch:{ all -> 0x004d }
            r0 = r18
            com.google.android.gms.internal.ads.Tr r0 = r1.c(r0, r3)     // Catch:{ all -> 0x004d }
            r2 = 0
            if (r0 != 0) goto L_0x0023
            monitor-exit(r16)
            return r2
        L_0x0023:
            java.lang.String r15 = r0.g()     // Catch:{ ClassCastException -> 0x0053 }
            java.lang.Object r0 = r0.f()     // Catch:{ ClassCastException -> 0x0053 }
            if (r0 != 0) goto L_0x0031
            r4 = r17
            r0 = r2
            goto L_0x0037
        L_0x0031:
            r4 = r17
            java.lang.Object r0 = r4.cast(r0)     // Catch:{ ClassCastException -> 0x004f }
        L_0x0037:
            if (r0 == 0) goto L_0x0051
            com.google.android.gms.internal.ads.Xr r9 = r1.f12966d     // Catch:{ ClassCastException -> 0x004f }
            m2.a r5 = r1.f12969g     // Catch:{ ClassCastException -> 0x004f }
            r5.getClass()     // Catch:{ ClassCastException -> 0x004f }
            long r13 = java.lang.System.currentTimeMillis()     // Catch:{ ClassCastException -> 0x004f }
            java.lang.String r11 = "poll_ad"
            java.lang.String r12 = "ppla_ts"
            r10 = r3
            r9.l(r10, r11, r12, r13, r15)     // Catch:{ ClassCastException -> 0x004f }
            goto L_0x0051
        L_0x004d:
            r0 = move-exception
            goto L_0x006e
        L_0x004f:
            r0 = move-exception
            goto L_0x0056
        L_0x0051:
            monitor-exit(r16)
            return r0
        L_0x0053:
            r0 = move-exception
            r4 = r17
        L_0x0056:
            java.lang.String r3 = "PreloadAdManager.pollAd"
            L1.m r5 = L1.m.f2706B     // Catch:{ all -> 0x004d }
            com.google.android.gms.internal.ads.xd r5 = r5.f2714g     // Catch:{ all -> 0x004d }
            r5.h(r3, r0)     // Catch:{ all -> 0x004d }
            java.lang.String r3 = r4.getName()     // Catch:{ all -> 0x004d }
            java.lang.String r4 = "Unable to cast ad to the requested type:"
            java.lang.String r3 = r4.concat(r3)     // Catch:{ all -> 0x004d }
            P1.F.n(r3, r0)     // Catch:{ all -> 0x004d }
            monitor-exit(r16)
            return r2
        L_0x006e:
            monitor-exit(r16)     // Catch:{ all -> 0x004d }
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.Yr.d(java.lang.Class, java.lang.String, F1.c):java.lang.Object");
    }

    public final synchronized ArrayList e(ArrayList arrayList) {
        ArrayList arrayList2;
        try {
            HashSet hashSet = new HashSet();
            arrayList2 = new ArrayList();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                V0 v02 = (V0) it.next();
                String a6 = a(v02.f2915r, c.a(v02.f2916s));
                hashSet.add(a6);
                Tr tr = (Tr) this.f12963a.get(a6);
                if (tr != null) {
                    if (!tr.f12038e.equals(v02)) {
                        this.f12964b.put(a6, tr);
                        this.f12963a.remove(a6);
                    } else {
                        tr.k(v02.f2918u);
                    }
                } else if (this.f12964b.containsKey(a6)) {
                    Tr tr2 = (Tr) this.f12964b.get(a6);
                    if (tr2.f12038e.equals(v02)) {
                        tr2.k(v02.f2918u);
                        tr2.j();
                        this.f12963a.put(a6, tr2);
                        this.f12964b.remove(a6);
                    }
                } else {
                    arrayList2.add(v02);
                }
            }
            Iterator it2 = this.f12963a.entrySet().iterator();
            while (it2.hasNext()) {
                Map.Entry entry = (Map.Entry) it2.next();
                if (!hashSet.contains((String) entry.getKey())) {
                    this.f12964b.put((String) entry.getKey(), (Tr) entry.getValue());
                    it2.remove();
                }
            }
            Iterator it3 = this.f12964b.entrySet().iterator();
            while (it3.hasNext()) {
                Tr tr3 = (Tr) ((Map.Entry) it3.next()).getValue();
                boolean z3 = false;
                tr3.f12039f.set(false);
                tr3.f12044l.set(false);
                if (((Boolean) r.f3035d.f3038c.a(H7.f10133w)).booleanValue()) {
                    tr3.f12041h.clear();
                }
                synchronized (tr3) {
                    tr3.b();
                    if (!tr3.f12041h.isEmpty()) {
                        z3 = true;
                    }
                }
                if (!z3) {
                    it3.remove();
                }
            }
        } catch (Throwable th) {
            while (true) {
                throw th;
            }
        }
        return arrayList2;
    }

    public final synchronized void f(boolean z3) {
        if (z3) {
            try {
                for (Tr j : this.f12963a.values()) {
                    j.j();
                }
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        } else {
            for (Tr tr : this.f12963a.values()) {
                tr.f12039f.set(false);
            }
        }
    }

    /* JADX INFO: finally extract failed */
    public final synchronized boolean g(String str, c cVar) {
        boolean z3;
        Long l5;
        String str2;
        String g6;
        boolean z6;
        try {
            this.f12969g.getClass();
            long currentTimeMillis = System.currentTimeMillis();
            Tr c2 = c(str, cVar);
            z3 = false;
            if (c2 != null) {
                synchronized (c2) {
                    c2.b();
                    if (!c2.f12041h.isEmpty()) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                }
                if (z6) {
                    z3 = true;
                }
            }
            if (z3) {
                this.f12969g.getClass();
                l5 = Long.valueOf(System.currentTimeMillis());
                str2 = null;
            } else {
                str2 = null;
                l5 = null;
            }
            Xr xr = this.f12966d;
            if (c2 == null) {
                g6 = str2;
            } else {
                g6 = c2.g();
            }
            xr.c(cVar, currentTimeMillis, l5, g6);
        } catch (Throwable th) {
            while (true) {
                throw th;
            }
        }
        return z3;
    }
}
