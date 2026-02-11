package com.google.android.gms.internal.ads;

import M1.r;

public final /* synthetic */ class Hm implements Runnable {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f10202r;

    /* renamed from: s  reason: collision with root package name */
    public final /* synthetic */ C1133fs f10203s;

    public /* synthetic */ Hm(C1133fs fsVar, int i6) {
        this.f10202r = i6;
        this.f10203s = fsVar;
    }

    public final void run() {
        switch (this.f10202r) {
            case 0:
                this.f10203s.c();
                return;
            default:
                if (((Boolean) r.f3035d.f3038c.a(H7.f9983Y4)).booleanValue() && C1766uB.f16902x.f19456s) {
                    this.f10203s.a();
                    return;
                }
                return;
        }
    }
}
