package com.google.android.gms.internal.ads;

/* renamed from: com.google.android.gms.internal.ads.De  reason: case insensitive filesystem */
public final /* synthetic */ class C0718De implements Runnable {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f9336r;

    /* renamed from: s  reason: collision with root package name */
    public final /* synthetic */ C0725Ee f9337s;

    public /* synthetic */ C0718De(C0725Ee ee, int i6) {
        this.f9336r = i6;
        this.f9337s = ee;
    }

    public final void run() {
        switch (this.f9336r) {
            case 0:
                C0808Qd qd = this.f9337s.f9490v;
                if (qd != null) {
                    qd.g();
                    return;
                }
                return;
            case 1:
                C0725Ee ee = this.f9337s;
                C0808Qd qd2 = ee.f9490v;
                if (qd2 != null) {
                    if (!ee.f9491w) {
                        qd2.h();
                        ee.f9491w = true;
                    }
                    ee.f9490v.f();
                    return;
                }
                return;
            default:
                C0808Qd qd3 = this.f9337s.f9490v;
                if (qd3 != null) {
                    qd3.e();
                    return;
                }
                return;
        }
    }
}
