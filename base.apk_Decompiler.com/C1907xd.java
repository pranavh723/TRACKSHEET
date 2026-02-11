package com.google.android.gms.internal.ads;

import C3.f;
import L1.m;
import M1.C0159q;
import M1.r;
import N2.c;
import O1.i;
import P1.F;
import P1.H;
import Q1.a;
import Q1.j;
import Q1.k;
import android.content.Context;
import android.content.res.Resources;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import m2.b;

/* renamed from: com.google.android.gms.internal.ads.xd  reason: case insensitive filesystem */
public final class C1907xd {

    /* renamed from: a  reason: collision with root package name */
    public final Object f17588a = new Object();

    /* renamed from: b  reason: collision with root package name */
    public final H f17589b;

    /* renamed from: c  reason: collision with root package name */
    public final C1995zd f17590c;

    /* renamed from: d  reason: collision with root package name */
    public boolean f17591d;

    /* renamed from: e  reason: collision with root package name */
    public Context f17592e;

    /* renamed from: f  reason: collision with root package name */
    public a f17593f;

    /* renamed from: g  reason: collision with root package name */
    public String f17594g;

    /* renamed from: h  reason: collision with root package name */
    public f f17595h;

    /* renamed from: i  reason: collision with root package name */
    public Boolean f17596i;
    public final AtomicInteger j;

    /* renamed from: k  reason: collision with root package name */
    public final AtomicInteger f17597k;

    /* renamed from: l  reason: collision with root package name */
    public final C1863wd f17598l;

    /* renamed from: m  reason: collision with root package name */
    public final Object f17599m;

    /* renamed from: n  reason: collision with root package name */
    public c f17600n;

    /* renamed from: o  reason: collision with root package name */
    public final AtomicBoolean f17601o;

    public C1907xd() {
        H h6 = new H();
        this.f17589b = h6;
        this.f17590c = new C1995zd(C0159q.f3029f.f3032c, h6);
        this.f17591d = false;
        this.f17595h = null;
        this.f17596i = null;
        this.j = new AtomicInteger(0);
        this.f17597k = new AtomicInteger(0);
        this.f17598l = new C1863wd();
        this.f17599m = new Object();
        this.f17601o = new AtomicBoolean();
    }

    public final boolean a(Context context) {
        if (b.h()) {
            if (((Boolean) r.f3035d.f3038c.a(H7.f8)).booleanValue()) {
                return this.f17601o.get();
            }
        }
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
        if (activeNetworkInfo == null || !activeNetworkInfo.isConnected()) {
            return false;
        }
        return true;
    }

    public final Resources b() {
        if (this.f17593f.f5014u) {
            return this.f17592e.getResources();
        }
        try {
            if (((Boolean) r.f3035d.f3038c.a(H7.Da)).booleanValue()) {
                return j.b(this.f17592e).f21209a.getResources();
            }
            j.b(this.f17592e).f21209a.getResources();
            return null;
        } catch (k e4) {
            j.j("Cannot load resource from dynamite apk or local jar", e4);
            return null;
        }
    }

    public final f c() {
        f fVar;
        synchronized (this.f17588a) {
            fVar = this.f17595h;
        }
        return fVar;
    }

    public final H d() {
        H h6;
        synchronized (this.f17588a) {
            h6 = this.f17589b;
        }
        return h6;
    }

    public final c e() {
        if (this.f17592e != null) {
            if (!((Boolean) r.f3035d.f3038c.a(H7.f9944S2)).booleanValue()) {
                synchronized (this.f17599m) {
                    try {
                        c cVar = this.f17600n;
                        if (cVar != null) {
                            return cVar;
                        }
                        c b6 = C0724Ed.f9481a.b(new V4(1, this));
                        this.f17600n = b6;
                        return b6;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }
        return C7.t0(new ArrayList());
    }

    public final void f(Context context, a aVar) {
        f fVar;
        synchronized (this.f17588a) {
            try {
                if (!this.f17591d) {
                    this.f17592e = context.getApplicationContext();
                    this.f17593f = aVar;
                    m.f2706B.f2713f.u(this.f17590c);
                    this.f17589b.p(this.f17592e);
                    C0862Yb.d(this.f17592e, this.f17593f);
                    D7 d7 = H7.f9986Z1;
                    r rVar = r.f3035d;
                    if (!((Boolean) rVar.f3038c.a(d7)).booleanValue()) {
                        F.m("CsiReporterFactory: CSI is not enabled. No CSI reporter created.");
                        fVar = null;
                    } else {
                        fVar = new f();
                    }
                    this.f17595h = fVar;
                    if (fVar != null) {
                        C7.n(new i(2, this).q(), "AppState.registerCsiReporter");
                    }
                    Context context2 = this.f17592e;
                    if (b.h()) {
                        if (((Boolean) rVar.f3038c.a(H7.f8)).booleanValue()) {
                            ((ConnectivityManager) context2.getSystemService("connectivity")).registerDefaultNetworkCallback(new N4.a(4, this));
                        }
                    }
                    this.f17591d = true;
                    e();
                }
            } catch (RuntimeException e4) {
                j.j("Failed to register network callback", e4);
                this.f17601o.set(true);
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
        m.f2706B.f2710c.x(context, aVar.f5011r);
    }

    public final void g(String str, Throwable th) {
        C0862Yb.d(this.f17592e, this.f17593f).c(th, str, ((Double) C1675s8.f16432f.p()).floatValue());
    }

    public final void h(String str, Throwable th) {
        C0862Yb.d(this.f17592e, this.f17593f).b(str, th);
    }

    public final void i(String str, Throwable th) {
        Context context = this.f17592e;
        a aVar = this.f17593f;
        synchronized (C0862Yb.f12867B) {
            try {
                if (C0862Yb.f12869D == null) {
                    D7 d7 = H7.v7;
                    r rVar = r.f3035d;
                    if (((Boolean) rVar.f3038c.a(d7)).booleanValue()) {
                        if (!((Boolean) rVar.f3038c.a(H7.u7)).booleanValue()) {
                            C0862Yb.f12869D = new C0862Yb(context, aVar);
                        }
                    }
                    C0862Yb.f12869D = new C1509oa(10);
                }
            } catch (Throwable th2) {
                while (true) {
                    throw th2;
                }
            }
        }
        C0862Yb.f12869D.b(str, th);
    }
}
