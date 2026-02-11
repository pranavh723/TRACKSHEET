package com.google.android.gms.internal.ads;

import android.os.SystemClock;
import java.util.concurrent.ConcurrentHashMap;
import m2.C2399a;

/* renamed from: com.google.android.gms.internal.ads.ah  reason: case insensitive filesystem */
public final class C0901ah implements C1341ki, Lh {

    /* renamed from: r  reason: collision with root package name */
    public final C2399a f13256r;

    /* renamed from: s  reason: collision with root package name */
    public final C0946bh f13257s;

    /* renamed from: t  reason: collision with root package name */
    public final Dq f13258t;

    /* renamed from: u  reason: collision with root package name */
    public final String f13259u;

    public C0901ah(C2399a aVar, C0946bh bhVar, Dq dq, String str) {
        this.f13256r = aVar;
        this.f13257s = bhVar;
        this.f13258t = dq;
        this.f13259u = str;
    }

    public final void a() {
        this.f13256r.getClass();
        this.f13257s.f13515c.put(this.f13259u, Long.valueOf(SystemClock.elapsedRealtime()));
    }

    public final void j0() {
        this.f13256r.getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        String str = this.f13258t.f9376f;
        C0946bh bhVar = this.f13257s;
        ConcurrentHashMap concurrentHashMap = bhVar.f13515c;
        String str2 = this.f13259u;
        Long l5 = (Long) concurrentHashMap.get(str2);
        if (l5 != null) {
            concurrentHashMap.remove(str2);
            bhVar.f13516d.put(str, Long.valueOf(elapsedRealtime - l5.longValue()));
        }
    }
}
