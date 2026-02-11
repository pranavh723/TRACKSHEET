package com.google.android.gms.internal.ads;

import M1.r;
import N2.c;
import P3.d;
import android.os.SystemClock;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import m2.C2399a;

public final class Cn {

    /* renamed from: a  reason: collision with root package name */
    public final C2399a f9219a;

    /* renamed from: b  reason: collision with root package name */
    public final Kq f9220b;

    /* renamed from: c  reason: collision with root package name */
    public final Qr f9221c;

    /* renamed from: d  reason: collision with root package name */
    public final LinkedHashMap f9222d = new LinkedHashMap();

    /* renamed from: e  reason: collision with root package name */
    public final boolean f9223e;

    /* renamed from: f  reason: collision with root package name */
    public final Tm f9224f;

    /* renamed from: g  reason: collision with root package name */
    public boolean f9225g;

    /* renamed from: h  reason: collision with root package name */
    public long f9226h;

    /* renamed from: i  reason: collision with root package name */
    public long f9227i;

    public Cn(C2399a aVar, Kq kq, Tm tm, Qr qr) {
        this.f9219a = aVar;
        this.f9220b = kq;
        this.f9223e = ((Boolean) r.f3035d.f3038c.a(H7.z6)).booleanValue();
        this.f9224f = tm;
        this.f9221c = qr;
    }

    public final synchronized void a(C1964yq yqVar, C1700sq sqVar, c cVar, Or or) {
        C1700sq sqVar2 = sqVar;
        c cVar2 = cVar;
        synchronized (this) {
            C1964yq yqVar2 = yqVar;
            C1788uq uqVar = (C1788uq) yqVar2.f17901b.f13672t;
            this.f9219a.getClass();
            long elapsedRealtime = SystemClock.elapsedRealtime();
            String str = sqVar2.f16636w;
            if (str != null) {
                this.f9222d.put(sqVar2, new Bn(str, sqVar2.f16606f0, 9, 0, (Integer) null));
                d dVar = new d(this, elapsedRealtime, uqVar, sqVar2, str, or, yqVar2);
                cVar2.a(new C1575pw(0, cVar2, dVar), C0724Ed.f9487g);
            }
        }
    }

    public final synchronized String b() {
        ArrayList arrayList;
        try {
            arrayList = new ArrayList();
            for (Map.Entry value : this.f9222d.entrySet()) {
                Bn bn = (Bn) value.getValue();
                if (bn.f9009c != Integer.MAX_VALUE) {
                    arrayList.add(bn.toString());
                }
            }
        } finally {
            while (true) {
            }
        }
        return TextUtils.join("_", arrayList);
    }

    public final synchronized void c(List list) {
        try {
            this.f9219a.getClass();
            this.f9227i = SystemClock.elapsedRealtime();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                C1700sq sqVar = (C1700sq) it.next();
                if (!TextUtils.isEmpty(sqVar.f16636w)) {
                    this.f9222d.put(sqVar, new Bn(sqVar.f16636w, sqVar.f16606f0, Integer.MAX_VALUE, 0, (Integer) null));
                }
            }
        } catch (Throwable th) {
            while (true) {
                throw th;
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:11:0x0018, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized void d(com.google.android.gms.internal.ads.C1700sq r2) {
        /*
            r1 = this;
            monitor-enter(r1)
            java.util.LinkedHashMap r0 = r1.f9222d     // Catch:{ all -> 0x0015 }
            java.lang.Object r2 = r0.get(r2)     // Catch:{ all -> 0x0015 }
            com.google.android.gms.internal.ads.Bn r2 = (com.google.android.gms.internal.ads.Bn) r2     // Catch:{ all -> 0x0015 }
            if (r2 == 0) goto L_0x0017
            boolean r0 = r1.f9225g     // Catch:{ all -> 0x0015 }
            if (r0 != 0) goto L_0x0017
            r0 = 8
            r2.f9009c = r0     // Catch:{ all -> 0x0015 }
            monitor-exit(r1)
            return
        L_0x0015:
            r2 = move-exception
            goto L_0x0019
        L_0x0017:
            monitor-exit(r1)
            return
        L_0x0019:
            monitor-exit(r1)     // Catch:{ all -> 0x0015 }
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.Cn.d(com.google.android.gms.internal.ads.sq):void");
    }
}
