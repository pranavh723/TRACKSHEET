package com.google.android.gms.internal.ads;

import P1.F;
import P1.K;
import android.content.Context;
import android.net.Uri;
import java.util.concurrent.atomic.AtomicBoolean;
import n.C2477s;

/* renamed from: com.google.android.gms.internal.ads.Ee  reason: case insensitive filesystem */
public final class C0725Ee extends C0787Nd {

    /* renamed from: t  reason: collision with root package name */
    public final C0850Wd f9488t;

    /* renamed from: u  reason: collision with root package name */
    public Sn f9489u;

    /* renamed from: v  reason: collision with root package name */
    public C0808Qd f9490v;

    /* renamed from: w  reason: collision with root package name */
    public boolean f9491w = false;

    /* renamed from: x  reason: collision with root package name */
    public int f9492x = 1;

    public C0725Ee(Context context, C0850Wd wd) {
        super(context);
        this.f9488t = wd;
        wd.a(this);
    }

    public final boolean E() {
        int i6 = this.f9492x;
        if (i6 == 1 || i6 == 2 || this.f9489u == null) {
            return false;
        }
        return true;
    }

    public final void F(int i6) {
        C0864Yd yd = this.f11122s;
        C0850Wd wd = this.f9488t;
        if (i6 == 4) {
            wd.b();
            yd.f12887d = true;
            yd.a();
        } else if (this.f9492x == 4) {
            wd.f12584m = false;
            yd.f12887d = false;
            yd.a();
        }
        this.f9492x = i6;
    }

    public final int i() {
        return 0;
    }

    public final int j() {
        return E() ? 0 : -1;
    }

    public final int k() {
        return E() ? 0 : -1;
    }

    public final int l() {
        return 0;
    }

    public final int m() {
        return 0;
    }

    public final void n() {
        if (this.f9489u != null) {
            this.f11122s.getClass();
        }
    }

    public final long o() {
        return 0;
    }

    public final long p() {
        return 0;
    }

    public final long q() {
        return 0;
    }

    public final String r() {
        return "ImmersivePlayer";
    }

    public final void s() {
        F.m("AdImmersivePlayerView pause");
        if (E() && ((AtomicBoolean) this.f9489u.f11889s).get()) {
            ((AtomicBoolean) this.f9489u.f11889s).set(false);
            F(5);
            K.f4520l.post(new C0718De(this, 2));
        }
    }

    public final void t() {
        F.m("AdImmersivePlayerView play");
        if (E()) {
            ((AtomicBoolean) this.f9489u.f11889s).set(true);
            F(4);
            this.f11121r.f11836c = true;
            K.f4520l.post(new C0718De(this, 1));
        }
    }

    public final String toString() {
        return C2477s.e(C0725Ee.class.getName(), "@", Integer.toHexString(hashCode()));
    }

    public final void u(int i6) {
        F.m("AdImmersivePlayerView seek " + i6);
    }

    public final void v(C0808Qd qd) {
        this.f9490v = qd;
    }

    public final void w(String str) {
        if (str != null) {
            Uri.parse(str).toString();
            this.f9489u = new Sn(12);
            F(3);
            K.f4520l.post(new C0718De(this, 0));
        }
    }

    public final void x() {
        F.m("AdImmersivePlayerView stop");
        Sn sn = this.f9489u;
        if (sn != null) {
            ((AtomicBoolean) sn.f11889s).set(false);
            this.f9489u = null;
            F(1);
        }
        this.f9488t.c();
    }

    public final void y(float f6, float f7) {
    }
}
