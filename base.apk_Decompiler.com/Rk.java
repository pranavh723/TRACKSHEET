package com.google.android.gms.internal.ads;

import L1.m;
import M1.C0127a;
import M1.b1;
import M1.r;
import P1.K;
import android.content.Context;
import android.os.RemoteException;
import android.text.TextUtils;
import com.google.android.gms.internal.measurement.E1;
import io.flutter.plugins.firebase.crashlytics.Constants;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Pattern;

public final class Rk implements C1036di, C0127a, Dh, C1955yh {

    /* renamed from: r  reason: collision with root package name */
    public final Context f11646r;

    /* renamed from: s  reason: collision with root package name */
    public final Iq f11647s;

    /* renamed from: t  reason: collision with root package name */
    public final Yk f11648t;

    /* renamed from: u  reason: collision with root package name */
    public final C1964yq f11649u;

    /* renamed from: v  reason: collision with root package name */
    public final C1700sq f11650v;

    /* renamed from: w  reason: collision with root package name */
    public final C2004zm f11651w;

    /* renamed from: x  reason: collision with root package name */
    public final String f11652x;

    /* renamed from: y  reason: collision with root package name */
    public Boolean f11653y;

    /* renamed from: z  reason: collision with root package name */
    public final boolean f11654z = ((Boolean) r.f3035d.f3038c.a(H7.y6)).booleanValue();

    public Rk(Context context, Iq iq, Yk yk, C1964yq yqVar, C1700sq sqVar, C2004zm zmVar, String str) {
        this.f11646r = context;
        this.f11647s = iq;
        this.f11648t = yk;
        this.f11649u = yqVar;
        this.f11650v = sqVar;
        this.f11651w = zmVar;
        this.f11652x = str;
    }

    public final C0841Vb a(String str) {
        String str2;
        C1964yq yqVar = this.f11649u;
        C0986cd cdVar = yqVar.f17901b;
        C0841Vb a6 = this.f11648t.a();
        a6.l("gqi", ((C1788uq) cdVar.f13672t).f17077b);
        C1700sq sqVar = this.f11650v;
        a6.n(sqVar);
        a6.l("action", str);
        a6.l("ad_format", this.f11652x.toUpperCase(Locale.ROOT));
        List list = sqVar.f16630t;
        boolean z3 = false;
        if (!list.isEmpty()) {
            a6.l("ancn", (String) list.get(0));
        }
        if (sqVar.b()) {
            m mVar = m.f2706B;
            if (true != mVar.f2714g.a(this.f11646r)) {
                str2 = "offline";
            } else {
                str2 = "online";
            }
            a6.l("device_connectivity", str2);
            mVar.j.getClass();
            a6.l("event_timestamp", String.valueOf(System.currentTimeMillis()));
            a6.l("offline_ad", "1");
        }
        if (((Boolean) r.f3035d.f3038c.a(H7.F6)).booleanValue()) {
            C1262iq iqVar = yqVar.f17900a;
            if (E1.X((Dq) iqVar.f14604s) != 1) {
                z3 = true;
            }
            a6.l("scar", String.valueOf(z3));
            if (z3) {
                b1 b1Var = ((Dq) iqVar.f14604s).f9374d;
                a6.l("ragent", b1Var.f2936G);
                a6.l("rtype", E1.S(E1.U(b1Var)));
            }
        }
        return a6;
    }

    public final void b(C0841Vb vb) {
        if (this.f11650v.b()) {
            String a6 = ((Yk) vb.f12406t).f12929a.f13550f.a((ConcurrentHashMap) vb.f12405s);
            m.f2706B.j.getClass();
            N3 n32 = new N3(2, System.currentTimeMillis(), ((C1788uq) this.f11649u.f17901b.f13672t).f17077b, a6);
            C2004zm zmVar = this.f11651w;
            zmVar.getClass();
            zmVar.b(new Xi(25, (Object) zmVar, (Object) n32));
            return;
        }
        vb.s();
    }

    public final void c0(Qi qi) {
        if (this.f11654z) {
            C0841Vb a6 = a("ifts");
            a6.l(Constants.REASON, Constants.EXCEPTION);
            if (!TextUtils.isEmpty(qi.getMessage())) {
                a6.l("msg", qi.getMessage());
            }
            a6.s();
        }
    }

    public final void d() {
        if (e()) {
            a("adapter_shown").s();
        }
    }

    public final boolean e() {
        String str;
        if (this.f11653y == null) {
            synchronized (this) {
                if (this.f11653y == null) {
                    String str2 = (String) r.f3035d.f3038c.a(H7.f10128v1);
                    K k5 = m.f2706B.f2710c;
                    try {
                        str = K.F(this.f11646r);
                    } catch (RemoteException unused) {
                        str = null;
                    }
                    boolean z3 = false;
                    if (!(str2 == null || str == null)) {
                        try {
                            z3 = Pattern.matches(str2, str);
                        } catch (RuntimeException e4) {
                            m.f2706B.f2714g.h("CsiActionsListener.isPatternMatched", e4);
                        }
                    }
                    this.f11653y = Boolean.valueOf(z3);
                }
            }
        }
        return this.f11653y.booleanValue();
    }

    public final void i() {
        if (e()) {
            a("adapter_impression").s();
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:21:0x0056  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void j(M1.C0171w0 r5) {
        /*
            r4 = this;
            boolean r0 = r4.f11654z
            if (r0 != 0) goto L_0x0005
            return
        L_0x0005:
            java.lang.String r0 = "ifts"
            com.google.android.gms.internal.ads.Vb r0 = r4.a(r0)
            java.lang.String r1 = "reason"
            java.lang.String r2 = "adapter"
            r0.l(r1, r2)
            int r1 = r5.f3040r
            java.lang.String r2 = r5.f3042t
            java.lang.String r3 = "com.google.android.gms.ads"
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L_0x002e
            M1.w0 r2 = r5.f3043u
            if (r2 == 0) goto L_0x002e
            java.lang.String r2 = r2.f3042t
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto L_0x002e
            M1.w0 r5 = r5.f3043u
            int r1 = r5.f3040r
        L_0x002e:
            java.lang.String r5 = r5.f3041s
            if (r1 < 0) goto L_0x003b
            java.lang.String r2 = "arec"
            java.lang.String r1 = java.lang.String.valueOf(r1)
            r0.l(r2, r1)
        L_0x003b:
            com.google.android.gms.internal.ads.Iq r1 = r4.f11647s
            java.util.regex.Pattern r1 = r1.f10363a
            if (r1 == 0) goto L_0x0053
            if (r5 != 0) goto L_0x0044
            goto L_0x0053
        L_0x0044:
            java.util.regex.Matcher r5 = r1.matcher(r5)
            boolean r1 = r5.find()
            if (r1 == 0) goto L_0x0053
            java.lang.String r5 = r5.group()
            goto L_0x0054
        L_0x0053:
            r5 = 0
        L_0x0054:
            if (r5 == 0) goto L_0x005b
            java.lang.String r1 = "areec"
            r0.l(r1, r5)
        L_0x005b:
            r0.s()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.Rk.j(M1.w0):void");
    }

    public final void onAdClicked() {
        if (this.f11650v.b()) {
            b(a("click"));
        }
    }

    public final void r() {
        if (this.f11654z) {
            C0841Vb a6 = a("ifts");
            a6.l(Constants.REASON, "blocked");
            a6.s();
        }
    }

    public final void v() {
        if (e() || this.f11650v.b()) {
            b(a("impression"));
        }
    }
}
