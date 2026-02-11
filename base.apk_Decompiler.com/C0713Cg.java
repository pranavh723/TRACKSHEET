package com.google.android.gms.internal.ads;

import s.j;

/* renamed from: com.google.android.gms.internal.ads.Cg  reason: case insensitive filesystem */
public final /* synthetic */ class C0713Cg implements Runnable {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f9170r;

    /* renamed from: s  reason: collision with root package name */
    public final /* synthetic */ C0767Ke f9171s;

    public /* synthetic */ C0713Cg(C0767Ke ke, int i6) {
        this.f9170r = i6;
        this.f9171s = ke;
    }

    /* JADX WARNING: type inference failed for: r0v4, types: [java.util.Map, s.j] */
    public final void run() {
        switch (this.f9170r) {
            case 0:
                this.f9171s.onResume();
                return;
            case 1:
                this.f9171s.onPause();
                return;
            case 2:
                this.f9171s.destroy();
                return;
            case 3:
                this.f9171s.a("onSdkImpression", new j(0));
                return;
            case 4:
                this.f9171s.destroy();
                return;
            default:
                this.f9171s.s0();
                return;
        }
    }
}
