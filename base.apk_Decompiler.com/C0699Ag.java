package com.google.android.gms.internal.ads;

import M1.r;
import android.view.ViewParent;

/* renamed from: com.google.android.gms.internal.ads.Ag  reason: case insensitive filesystem */
public final class C0699Ag implements Dh {

    /* renamed from: r  reason: collision with root package name */
    public final C0767Ke f8873r;

    /* renamed from: s  reason: collision with root package name */
    public final Yk f8874s;

    /* renamed from: t  reason: collision with root package name */
    public final C1700sq f8875t;

    public C0699Ag(C0767Ke ke, Yk yk, C1700sq sqVar) {
        this.f8873r = ke;
        this.f8874s = yk;
        this.f8875t = sqVar;
    }

    public final void v() {
        C0767Ke ke;
        String str;
        if (((Boolean) r.f3035d.f3038c.a(H7.Ac)).booleanValue() && (ke = this.f8873r) != null) {
            ViewParent parent = ke.L().getParent();
            while (true) {
                if (parent == null) {
                    str = "0";
                    break;
                } else if (parent.getClass().getName().startsWith("androidx.compose.ui")) {
                    str = "1";
                    break;
                } else {
                    parent = parent.getParent();
                }
            }
            C0841Vb a6 = this.f8874s.a();
            a6.l("action", "hcp");
            a6.l("hcp", str);
            a6.n(this.f8875t);
            a6.s();
        }
    }
}
