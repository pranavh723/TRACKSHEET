package com.google.android.gms.internal.ads;

import L1.a;
import L1.m;
import android.content.Context;
import java.util.HashMap;
import java.util.concurrent.Executor;

/* renamed from: com.google.android.gms.internal.ads.bk  reason: case insensitive filesystem */
public final class C0949bk {

    /* renamed from: a  reason: collision with root package name */
    public final Dq f13537a;

    /* renamed from: b  reason: collision with root package name */
    public final Executor f13538b;

    /* renamed from: c  reason: collision with root package name */
    public final Dk f13539c;

    /* renamed from: d  reason: collision with root package name */
    public final C1694sk f13540d;

    /* renamed from: e  reason: collision with root package name */
    public final Context f13541e;

    /* renamed from: f  reason: collision with root package name */
    public final Yk f13542f;

    /* renamed from: g  reason: collision with root package name */
    public final Qr f13543g;

    /* renamed from: h  reason: collision with root package name */
    public final C2004zm f13544h;

    public C0949bk(Dq dq, Executor executor, Dk dk, Context context, Yk yk, Qr qr, C2004zm zmVar, C1694sk skVar) {
        this.f13537a = dq;
        this.f13538b = executor;
        this.f13539c = dk;
        this.f13541e = context;
        this.f13542f = yk;
        this.f13543g = qr;
        this.f13544h = zmVar;
        this.f13540d = skVar;
    }

    public static final void b(C0767Ke ke) {
        ke.l0("/videoClicked", C1808v9.f17171h);
        C0865Ye I = ke.I();
        synchronized (I.f12915u) {
            I.I = true;
        }
        ke.l0("/getNativeAdViewSignals", C1808v9.f17181s);
        ke.l0("/getNativeClickMeta", C1808v9.f17182t);
    }

    public final void a(C0767Ke ke) {
        b(ke);
        ke.l0("/video", C1808v9.f17174l);
        ke.l0("/videoMeta", C1808v9.f17175m);
        ke.l0("/precache", new C1676s9(26));
        ke.l0("/delayPageLoaded", C1808v9.f17178p);
        ke.l0("/instrument", C1808v9.f17176n);
        ke.l0("/log", C1808v9.f17170g);
        ke.l0("/click", new C1720t9(0, (Object) null, (Object) null));
        if (this.f13537a.f9372b != null) {
            C0865Ye I = ke.I();
            synchronized (I.f12915u) {
                try {
                    I.f12899K = true;
                } catch (Throwable th) {
                    while (true) {
                        throw th;
                    }
                }
            }
            ke.l0("/open", new C9((a) null, (C1905xb) null, (C2004zm) null, (Yk) null, (C0852Wf) null));
        } else {
            C0865Ye I2 = ke.I();
            synchronized (I2.f12915u) {
                try {
                    I2.f12899K = false;
                } catch (Throwable th2) {
                    while (true) {
                        throw th2;
                    }
                }
            }
        }
        if (m.f2706B.f2730x.e(ke.getContext())) {
            HashMap hashMap = new HashMap();
            if (ke.D0() != null) {
                hashMap = ke.D0().f16637w0;
            }
            ke.l0("/logScionEvent", new C1720t9(1, ke.getContext(), hashMap));
        }
    }
}
