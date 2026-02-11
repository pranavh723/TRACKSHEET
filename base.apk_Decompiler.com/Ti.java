package com.google.android.gms.internal.ads;

import M1.C0153n;
import M1.r;
import O1.m;
import Q1.a;
import android.content.Context;
import android.view.View;
import android.webkit.WebView;
import java.util.Iterator;
import s.j;

public final class Ti implements Lh, m, Dh {

    /* renamed from: r  reason: collision with root package name */
    public final Context f11984r;

    /* renamed from: s  reason: collision with root package name */
    public final C0767Ke f11985s;

    /* renamed from: t  reason: collision with root package name */
    public final C1700sq f11986t;

    /* renamed from: u  reason: collision with root package name */
    public final a f11987u;

    /* renamed from: v  reason: collision with root package name */
    public final Lm f11988v;

    /* renamed from: w  reason: collision with root package name */
    public Mm f11989w;

    public Ti(Context context, C0767Ke ke, C1700sq sqVar, a aVar, Lm lm) {
        this.f11984r = context;
        this.f11985s = ke;
        this.f11986t = sqVar;
        this.f11987u = aVar;
        this.f11988v = lm;
    }

    public final void F3() {
    }

    public final void L1() {
    }

    public final void R(int i6) {
        this.f11989w = null;
    }

    public final boolean a() {
        C0153n nVar;
        if (!((Boolean) r.f3035d.f3038c.a(H7.f10003b5)).booleanValue()) {
            return false;
        }
        Lm lm = this.f11988v;
        synchronized (lm) {
            nVar = lm.f10721f;
        }
        if (nVar != null) {
            return true;
        }
        return false;
    }

    /* JADX WARNING: type inference failed for: r0v6, types: [java.util.Map, s.j] */
    public final void j0() {
        C0767Ke ke;
        String str;
        C1700sq sqVar = this.f11986t;
        if (sqVar.f16589T && (ke = this.f11985s) != null) {
            L1.m mVar = L1.m.f2706B;
            Fi fi = mVar.f2729w;
            Context context = this.f11984r;
            fi.getClass();
            if (!Fi.o(context)) {
                return;
            }
            if (a()) {
                this.f11988v.b();
                return;
            }
            a aVar = this.f11987u;
            String str2 = aVar.f5012s + "." + aVar.f5013t;
            C1437mq mqVar = sqVar.f16590V;
            int i6 = 1;
            if (mqVar.f() - 1 != 1) {
                str = "javascript";
            } else {
                str = null;
            }
            String str3 = str;
            int i7 = 2;
            if (mqVar.f() == 1) {
                i6 = 3;
            } else if (sqVar.f16593Y == 2) {
                i7 = 4;
            } else {
                i7 = 1;
            }
            int i8 = i7;
            int i9 = i6;
            WebView q6 = ke.q();
            Fi fi2 = mVar.f2729w;
            fi2.getClass();
            this.f11989w = Fi.f(i8, i9, q6, str2, str3, sqVar.f16616l0);
            View L6 = ke.L();
            Mm mm = this.f11989w;
            if (mm != null) {
                boolean booleanValue = ((Boolean) r.f3035d.f3038c.a(H7.f9996a5)).booleanValue();
                C1133fs fsVar = mm.f10849a;
                if (booleanValue) {
                    WebView q7 = ke.q();
                    fi2.getClass();
                    Fi.m(fsVar, q7);
                    Iterator it = ke.Q0().iterator();
                    while (it.hasNext()) {
                        L1.m.f2706B.f2729w.getClass();
                        Fi.u(new Fm(fsVar, (View) it.next(), 0));
                    }
                } else {
                    fi2.getClass();
                    Fi.m(fsVar, L6);
                }
                ke.v0(this.f11989w);
                L1.m.f2706B.f2729w.getClass();
                Fi.n(fsVar);
                ke.a("onSdkLoaded", new j(0));
            }
        }
    }

    public final void j2() {
    }

    /* JADX WARNING: type inference failed for: r1v4, types: [java.util.Map, s.j] */
    public final void p3() {
        C0767Ke ke;
        if (!((Boolean) r.f3035d.f3038c.a(H7.f10022e5)).booleanValue() && (ke = this.f11985s) != null) {
            if (this.f11989w == null && !a()) {
                return;
            }
            if (this.f11989w != null) {
                ke.a("onSdkImpression", new j(0));
            } else {
                this.f11988v.a();
            }
        }
    }

    public final void q1() {
    }

    /* JADX WARNING: type inference failed for: r1v4, types: [java.util.Map, s.j] */
    public final void v() {
        C0767Ke ke;
        if (a()) {
            this.f11988v.a();
        } else if (this.f11989w != null && (ke = this.f11985s) != null) {
            if (((Boolean) r.f3035d.f3038c.a(H7.f10022e5)).booleanValue()) {
                ke.a("onSdkImpression", new j(0));
            }
        }
    }
}
