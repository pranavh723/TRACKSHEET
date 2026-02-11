package com.google.android.gms.internal.ads;

import M1.r;
import android.view.View;

public final /* synthetic */ class Fm implements Runnable {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f9664r;

    /* renamed from: s  reason: collision with root package name */
    public final /* synthetic */ C1133fs f9665s;

    /* renamed from: t  reason: collision with root package name */
    public final /* synthetic */ View f9666t;

    public /* synthetic */ Fm(C1133fs fsVar, View view, int i6) {
        this.f9664r = i6;
        this.f9665s = fsVar;
        this.f9666t = view;
    }

    public final void run() {
        switch (this.f9664r) {
            case 0:
                if (((Boolean) r.f3035d.f3038c.a(H7.f9983Y4)).booleanValue() && C1766uB.f16902x.f19456s) {
                    C1221hs hsVar = C1221hs.f14456r;
                    C1133fs fsVar = this.f9665s;
                    if (!fsVar.f14213f) {
                        fsVar.f14209b.a(this.f9666t, hsVar);
                        return;
                    }
                    return;
                }
                return;
            default:
                if (((Boolean) r.f3035d.f3038c.a(H7.f9983Y4)).booleanValue() && C1766uB.f16902x.f19456s) {
                    this.f9665s.b(this.f9666t);
                    return;
                }
                return;
        }
    }
}
