package com.google.android.gms.internal.ads;

import L1.m;
import M1.C0171w0;
import M1.r;
import Q1.e;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.IBinder;
import android.os.SystemClock;
import android.text.TextUtils;
import java.util.Iterator;
import java.util.List;

/* renamed from: com.google.android.gms.internal.ads.qr  reason: case insensitive filesystem */
public final class C1614qr implements C1570pr {

    /* renamed from: a  reason: collision with root package name */
    public final Context f16161a;

    /* renamed from: b  reason: collision with root package name */
    public long f16162b = 0;

    /* renamed from: c  reason: collision with root package name */
    public long f16163c = -1;

    /* renamed from: d  reason: collision with root package name */
    public boolean f16164d = false;

    /* renamed from: e  reason: collision with root package name */
    public int f16165e = 0;

    /* renamed from: f  reason: collision with root package name */
    public String f16166f = "";

    /* renamed from: g  reason: collision with root package name */
    public String f16167g = "";

    /* renamed from: h  reason: collision with root package name */
    public String f16168h = "";

    /* renamed from: i  reason: collision with root package name */
    public String f16169i = "";
    public int j = 2;

    /* renamed from: k  reason: collision with root package name */
    public String f16170k = "";

    /* renamed from: l  reason: collision with root package name */
    public String f16171l = "";

    /* renamed from: m  reason: collision with root package name */
    public String f16172m = "";

    /* renamed from: n  reason: collision with root package name */
    public boolean f16173n = false;

    /* renamed from: o  reason: collision with root package name */
    public boolean f16174o = false;

    /* renamed from: p  reason: collision with root package name */
    public final int f16175p;

    /* renamed from: q  reason: collision with root package name */
    public int f16176q = 2;

    /* renamed from: r  reason: collision with root package name */
    public int f16177r = 2;

    public C1614qr(Context context, int i6) {
        this.f16161a = context;
        this.f16175p = i6;
    }

    public final C1570pr C(String str) {
        synchronized (this) {
            if (((Boolean) r.f3035d.f3038c.a(H7.B8)).booleanValue()) {
                this.f16172m = str;
            }
        }
        return this;
    }

    public final C1570pr H(String str) {
        synchronized (this) {
            this.f16168h = str;
        }
        return this;
    }

    public final C1570pr Z(String str) {
        synchronized (this) {
            this.f16169i = str;
        }
        return this;
    }

    public final synchronized void a() {
        m.f2706B.j.getClass();
        this.f16163c = SystemClock.elapsedRealtime();
    }

    public final synchronized void b() {
        m mVar = m.f2706B;
        this.f16165e = mVar.f2712e.v(this.f16161a);
        Resources resources = this.f16161a.getResources();
        int i6 = 2;
        if (resources != null) {
            Configuration configuration = resources.getConfiguration();
            if (configuration != null) {
                i6 = configuration.orientation == 2 ? 4 : 3;
            }
        }
        this.f16177r = i6;
        mVar.j.getClass();
        this.f16162b = SystemClock.elapsedRealtime();
        this.f16174o = true;
    }

    public final /* bridge */ /* synthetic */ C1570pr d() {
        b();
        return this;
    }

    public final C1570pr e(int i6) {
        synchronized (this) {
            this.j = i6;
        }
        return this;
    }

    public final C1570pr f(int i6) {
        synchronized (this) {
            this.f16176q = i6;
        }
        return this;
    }

    public final C1570pr f0(boolean z3) {
        synchronized (this) {
            this.f16164d = z3;
        }
        return this;
    }

    public final C1570pr g(Throwable th) {
        synchronized (this) {
            if (((Boolean) r.f3035d.f3038c.a(H7.B8)).booleanValue()) {
                String a6 = e.a(C0862Yb.f(th), "SHA-256");
                if (a6 == null) {
                    a6 = "";
                }
                this.f16171l = a6;
                String f6 = C0862Yb.f(th);
                C1262iq d6 = C1262iq.d(new Ot(10));
                f6.getClass();
                this.f16170k = (String) ((Zt) ((C0914au) d6.f14604s).b(d6, f6)).next();
            }
        }
        return this;
    }

    public final C1570pr h(C0986cd cdVar) {
        synchronized (this) {
            try {
                if (!TextUtils.isEmpty(((C1788uq) cdVar.f13672t).f17077b)) {
                    this.f16166f = ((C1788uq) cdVar.f13672t).f17077b;
                }
                Iterator it = ((List) cdVar.f13671s).iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    C1700sq sqVar = (C1700sq) it.next();
                    if (!TextUtils.isEmpty(sqVar.f16598b0)) {
                        this.f16167g = sqVar.f16598b0;
                        break;
                    }
                }
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
        return this;
    }

    public final /* bridge */ /* synthetic */ C1570pr i() {
        a();
        return this;
    }

    public final C1570pr j(C0171w0 w0Var) {
        synchronized (this) {
            try {
                IBinder iBinder = w0Var.f3044v;
                if (iBinder != null) {
                    C1647rh rhVar = (C1647rh) iBinder;
                    String str = rhVar.f16267u;
                    if (!TextUtils.isEmpty(str)) {
                        this.f16166f = str;
                    }
                    String str2 = rhVar.f16265s;
                    if (!TextUtils.isEmpty(str2)) {
                        this.f16167g = str2;
                    }
                }
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
        return this;
    }

    public final synchronized boolean k() {
        return this.f16174o;
    }

    public final boolean l() {
        if (!TextUtils.isEmpty(this.f16168h)) {
            return true;
        }
        return false;
    }

    public final synchronized C1657rr m() {
        try {
            if (this.f16173n) {
                return null;
            }
            this.f16173n = true;
            if (!this.f16174o) {
                b();
            }
            if (this.f16163c < 0) {
                a();
            }
            return new C1657rr(this);
        } catch (Throwable th) {
            while (true) {
                throw th;
            }
        }
    }
}
