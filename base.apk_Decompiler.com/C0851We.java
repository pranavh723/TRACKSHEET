package com.google.android.gms.internal.ads;

import M1.C0169v0;
import M1.C0175y0;
import M1.Y0;
import M1.r;
import Q1.j;
import android.os.RemoteException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.google.android.gms.internal.ads.We  reason: case insensitive filesystem */
public final class C0851We extends C0169v0 {

    /* renamed from: A  reason: collision with root package name */
    public float f12589A;

    /* renamed from: B  reason: collision with root package name */
    public float f12590B;

    /* renamed from: C  reason: collision with root package name */
    public boolean f12591C;

    /* renamed from: D  reason: collision with root package name */
    public boolean f12592D;
    public C1019d9 E;

    /* renamed from: r  reason: collision with root package name */
    public final C0767Ke f12593r;

    /* renamed from: s  reason: collision with root package name */
    public final Object f12594s = new Object();

    /* renamed from: t  reason: collision with root package name */
    public final boolean f12595t;

    /* renamed from: u  reason: collision with root package name */
    public final boolean f12596u;

    /* renamed from: v  reason: collision with root package name */
    public int f12597v;

    /* renamed from: w  reason: collision with root package name */
    public C0175y0 f12598w;

    /* renamed from: x  reason: collision with root package name */
    public boolean f12599x;

    /* renamed from: y  reason: collision with root package name */
    public boolean f12600y = true;

    /* renamed from: z  reason: collision with root package name */
    public float f12601z;

    public C0851We(C0767Ke ke, float f6, boolean z3, boolean z6) {
        this.f12593r = ke;
        this.f12601z = f6;
        this.f12595t = z3;
        this.f12596u = z6;
    }

    public final void V(boolean z3) {
        String str;
        if (true != z3) {
            str = "unmute";
        } else {
            str = "mute";
        }
        f4(str, (Map) null);
    }

    public final boolean a() {
        boolean z3;
        Object obj = this.f12594s;
        boolean s6 = s();
        synchronized (obj) {
            z3 = false;
            if (!s6) {
                try {
                    if (this.f12592D && this.f12596u) {
                        z3 = true;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return z3;
    }

    public final float b() {
        float f6;
        synchronized (this.f12594s) {
            f6 = this.f12590B;
        }
        return f6;
    }

    public final float c() {
        float f6;
        synchronized (this.f12594s) {
            f6 = this.f12589A;
        }
        return f6;
    }

    public final void c3(C0175y0 y0Var) {
        synchronized (this.f12594s) {
            this.f12598w = y0Var;
        }
    }

    public final C0175y0 d() {
        C0175y0 y0Var;
        synchronized (this.f12594s) {
            y0Var = this.f12598w;
        }
        return y0Var;
    }

    public final void d4(float f6, float f7, int i6, boolean z3, float f8) {
        boolean z6;
        boolean z7;
        int i7;
        synchronized (this.f12594s) {
            try {
                z6 = true;
                if (f7 == this.f12601z) {
                    if (f8 == this.f12590B) {
                        z6 = false;
                    }
                }
                this.f12601z = f7;
                if (!((Boolean) r.f3035d.f3038c.a(H7.vc)).booleanValue()) {
                    this.f12589A = f6;
                }
                z7 = this.f12600y;
                this.f12600y = z3;
                i7 = this.f12597v;
                this.f12597v = i6;
                float f9 = this.f12590B;
                this.f12590B = f8;
                if (Math.abs(f8 - f9) > 1.0E-4f) {
                    this.f12593r.L().invalidate();
                }
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
        if (z6) {
            try {
                C1019d9 d9Var = this.E;
                if (d9Var != null) {
                    d9Var.U2(d9Var.R(), 2);
                }
            } catch (RemoteException e4) {
                j.k("#007 Could not call remote method.", e4);
            }
        }
        C0724Ed.f9486f.execute(new C0844Ve(this, i7, i6, z7, z3));
    }

    /* JADX WARNING: type inference failed for: r6v0, types: [java.util.Map, s.j] */
    public final void e4(Y0 y02) {
        String str;
        String str2;
        String str3;
        Object obj = this.f12594s;
        boolean z3 = y02.f2922r;
        boolean z6 = y02.f2923s;
        boolean z7 = y02.f2924t;
        synchronized (obj) {
            this.f12591C = z6;
            this.f12592D = z7;
        }
        if (true != z3) {
            str = "0";
        } else {
            str = "1";
        }
        if (true != z6) {
            str2 = "0";
        } else {
            str2 = "1";
        }
        if (true != z7) {
            str3 = "0";
        } else {
            str3 = "1";
        }
        ? jVar = new s.j(3);
        jVar.put("muteStart", str);
        jVar.put("customControlsRequested", str2);
        jVar.put("clickToExpandRequested", str3);
        f4("initialState", Collections.unmodifiableMap(jVar));
    }

    public final float f() {
        float f6;
        synchronized (this.f12594s) {
            f6 = this.f12601z;
        }
        return f6;
    }

    public final void f4(String str, Map map) {
        HashMap hashMap;
        if (map == null) {
            hashMap = new HashMap();
        } else {
            hashMap = new HashMap(map);
        }
        hashMap.put("action", str);
        C0724Ed.f9486f.execute(new C1575pw(16, this, hashMap));
    }

    public final int g() {
        int i6;
        synchronized (this.f12594s) {
            i6 = this.f12597v;
        }
        return i6;
    }

    public final void k() {
        f4("pause", (Map) null);
    }

    public final void l() {
        f4("play", (Map) null);
    }

    public final void n() {
        f4("stop", (Map) null);
    }

    public final boolean o() {
        boolean z3;
        synchronized (this.f12594s) {
            z3 = this.f12600y;
        }
        return z3;
    }

    public final boolean s() {
        boolean z3;
        synchronized (this.f12594s) {
            try {
                z3 = false;
                if (this.f12595t && this.f12591C) {
                    z3 = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return z3;
    }
}
