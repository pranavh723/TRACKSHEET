package com.google.android.gms.internal.ads;

import L1.m;
import android.os.SystemClock;

/* renamed from: com.google.android.gms.internal.ads.pl  reason: case insensitive filesystem */
public final /* synthetic */ class C1564pl implements Runnable {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ C1651rl f15967r;

    /* renamed from: s  reason: collision with root package name */
    public final /* synthetic */ Object f15968s;

    /* renamed from: t  reason: collision with root package name */
    public final /* synthetic */ C0731Fd f15969t;

    /* renamed from: u  reason: collision with root package name */
    public final /* synthetic */ String f15970u;

    /* renamed from: v  reason: collision with root package name */
    public final /* synthetic */ long f15971v;

    /* renamed from: w  reason: collision with root package name */
    public final /* synthetic */ C1570pr f15972w;

    public /* synthetic */ C1564pl(long j, C0731Fd fd, C1651rl rlVar, C1570pr prVar, Object obj, String str) {
        this.f15967r = rlVar;
        this.f15968s = obj;
        this.f15969t = fd;
        this.f15970u = str;
        this.f15971v = j;
        this.f15972w = prVar;
    }

    public final void run() {
        C1651rl rlVar = this.f15967r;
        Object obj = this.f15968s;
        C0731Fd fd = this.f15969t;
        String str = this.f15970u;
        long j = this.f15971v;
        C1570pr prVar = this.f15972w;
        synchronized (obj) {
            try {
                if (!fd.f9630r.isDone()) {
                    m.f2706B.j.getClass();
                    rlVar.d(str, (int) (SystemClock.elapsedRealtime() - j), "Timeout.", false);
                    rlVar.f16293l.a(str, "timeout");
                    rlVar.f16296o.h(str, "timeout");
                    C1789ur urVar = rlVar.f16297p;
                    prVar.C("Timeout");
                    prVar.f0(false);
                    urVar.b(prVar.m());
                    fd.b(Boolean.FALSE);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
