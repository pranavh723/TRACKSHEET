package com.google.android.gms.internal.ads;

import L1.m;
import M1.r;
import N2.c;
import P1.H;
import Q1.a;
import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* renamed from: com.google.android.gms.internal.ads.rl  reason: case insensitive filesystem */
public final class C1651rl {

    /* renamed from: a  reason: collision with root package name */
    public boolean f16283a = false;

    /* renamed from: b  reason: collision with root package name */
    public boolean f16284b = false;

    /* renamed from: c  reason: collision with root package name */
    public boolean f16285c = false;

    /* renamed from: d  reason: collision with root package name */
    public final long f16286d;

    /* renamed from: e  reason: collision with root package name */
    public final C0731Fd f16287e = new C0731Fd();

    /* renamed from: f  reason: collision with root package name */
    public final Context f16288f;

    /* renamed from: g  reason: collision with root package name */
    public final WeakReference f16289g;

    /* renamed from: h  reason: collision with root package name */
    public final Kk f16290h;

    /* renamed from: i  reason: collision with root package name */
    public final C1838vw f16291i;
    public final Executor j;

    /* renamed from: k  reason: collision with root package name */
    public final ScheduledExecutorService f16292k;

    /* renamed from: l  reason: collision with root package name */
    public final C1039dl f16293l;

    /* renamed from: m  reason: collision with root package name */
    public final a f16294m;

    /* renamed from: n  reason: collision with root package name */
    public final ConcurrentHashMap f16295n = new ConcurrentHashMap();

    /* renamed from: o  reason: collision with root package name */
    public final C1648ri f16296o;

    /* renamed from: p  reason: collision with root package name */
    public final C1789ur f16297p;

    /* renamed from: q  reason: collision with root package name */
    public boolean f16298q = true;

    public C1651rl(Executor executor, Context context, WeakReference weakReference, C1838vw vwVar, Kk kk, ScheduledExecutorService scheduledExecutorService, C1039dl dlVar, a aVar, C1648ri riVar, C1789ur urVar) {
        this.f16290h = kk;
        this.f16288f = context;
        this.f16289g = weakReference;
        this.f16291i = vwVar;
        this.f16292k = scheduledExecutorService;
        this.j = executor;
        this.f16293l = dlVar;
        this.f16294m = aVar;
        this.f16296o = riVar;
        this.f16297p = urVar;
        m.f2706B.j.getClass();
        this.f16286d = SystemClock.elapsedRealtime();
        d("com.google.android.gms.ads.MobileAds", 0, "", false);
    }

    public final ArrayList a() {
        ArrayList arrayList = new ArrayList();
        ConcurrentHashMap concurrentHashMap = this.f16295n;
        for (String str : concurrentHashMap.keySet()) {
            O9 o9 = (O9) concurrentHashMap.get(str);
            arrayList.add(new O9(str, o9.f11202t, o9.f11203u, o9.f11201s));
        }
        return arrayList;
    }

    public final void b() {
        if (!((Boolean) C1544p8.f15759a.p()).booleanValue()) {
            int i6 = this.f16294m.f5013t;
            D7 d7 = H7.f9922P1;
            r rVar = r.f3035d;
            if (i6 >= ((Integer) rVar.f3038c.a(d7)).intValue() && this.f16298q) {
                if (!this.f16283a) {
                    synchronized (this) {
                        try {
                            if (!this.f16283a) {
                                this.f16293l.d();
                                this.f16296o.c();
                                C0731Fd fd = this.f16287e;
                                fd.f9630r.a(new C1520ol(this, 1), this.f16291i);
                                this.f16283a = true;
                                c c2 = c();
                                this.f16292k.schedule(new C1520ol(this, 0), ((Long) rVar.f3038c.a(H7.f9936R1)).longValue(), TimeUnit.SECONDS);
                                C1747tt ttVar = new C1747tt(22, this);
                                c2.a(new C1575pw(0, c2, ttVar), this.f16291i);
                                return;
                            }
                            return;
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                } else {
                    return;
                }
            }
        }
        if (!this.f16283a) {
            d("com.google.android.gms.ads.MobileAds", 0, "", true);
            this.f16287e.b(Boolean.FALSE);
            this.f16283a = true;
            this.f16284b = true;
        }
    }

    public final synchronized c c() {
        m mVar = m.f2706B;
        String str = mVar.f2714g.d().n().f17214e;
        if (!TextUtils.isEmpty(str)) {
            return C7.t0(str);
        }
        C0731Fd fd = new C0731Fd();
        H d6 = mVar.f2714g.d();
        d6.f4493c.add(new C1575pw(23, this, fd));
        return fd;
    }

    public final void d(String str, int i6, String str2, boolean z3) {
        this.f16295n.put(str, new O9(str, i6, str2, z3));
    }
}
