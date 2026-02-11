package com.google.android.gms.internal.ads;

import android.os.SystemClock;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import m2.C2399a;

/* renamed from: com.google.android.gms.internal.ads.al  reason: case insensitive filesystem */
public final class C0905al implements C1482nr {

    /* renamed from: r  reason: collision with root package name */
    public final HashMap f13293r = new HashMap();

    /* renamed from: s  reason: collision with root package name */
    public final Wk f13294s;

    /* renamed from: t  reason: collision with root package name */
    public final C2399a f13295t;

    /* renamed from: u  reason: collision with root package name */
    public final HashMap f13296u = new HashMap();

    public C0905al(Wk wk, Set set, C2399a aVar) {
        this.f13294s = wk;
        Iterator it = set.iterator();
        while (it.hasNext()) {
            Zk zk = (Zk) it.next();
            HashMap hashMap = this.f13296u;
            zk.getClass();
            hashMap.put(C1350kr.RENDERER, zk);
        }
        this.f13295t = aVar;
    }

    public final void A(C1350kr krVar, String str) {
        this.f13295t.getClass();
        this.f13293r.put(krVar, Long.valueOf(SystemClock.elapsedRealtime()));
    }

    public final void a(C1350kr krVar, boolean z3) {
        String str;
        Zk zk = (Zk) this.f13296u.get(krVar);
        if (zk != null) {
            if (true != z3) {
                str = "f.";
            } else {
                str = "s.";
            }
            HashMap hashMap = this.f13293r;
            C1350kr krVar2 = zk.f13094b;
            if (hashMap.containsKey(krVar2)) {
                this.f13295t.getClass();
                long elapsedRealtime = SystemClock.elapsedRealtime() - ((Long) hashMap.get(krVar2)).longValue();
                ConcurrentHashMap concurrentHashMap = this.f13294s.f12631a;
                concurrentHashMap.put("label.".concat(zk.f13093a), str + elapsedRealtime);
            }
        }
    }

    public final void h(C1350kr krVar, String str) {
        HashMap hashMap = this.f13293r;
        if (hashMap.containsKey(krVar)) {
            this.f13295t.getClass();
            String valueOf = String.valueOf(str);
            this.f13294s.f12631a.put("task.".concat(valueOf), "s.".concat(String.valueOf(Long.toString(SystemClock.elapsedRealtime() - ((Long) hashMap.get(krVar)).longValue()))));
        }
        if (this.f13296u.containsKey(krVar)) {
            a(krVar, true);
        }
    }

    public final void j(C1350kr krVar, String str, Throwable th) {
        HashMap hashMap = this.f13293r;
        if (hashMap.containsKey(krVar)) {
            this.f13295t.getClass();
            String valueOf = String.valueOf(str);
            this.f13294s.f12631a.put("task.".concat(valueOf), "f.".concat(String.valueOf(Long.toString(SystemClock.elapsedRealtime() - ((Long) hashMap.get(krVar)).longValue()))));
        }
        if (this.f13296u.containsKey(krVar)) {
            a(krVar, false);
        }
    }

    public final void u(String str) {
    }
}
