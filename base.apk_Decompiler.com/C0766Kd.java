package com.google.android.gms.internal.ads;

import P1.G;
import P1.K;

/* renamed from: com.google.android.gms.internal.ads.Kd  reason: case insensitive filesystem */
public final class C0766Kd implements Runnable {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f10544r;

    /* renamed from: s  reason: collision with root package name */
    public final /* synthetic */ C0780Md f10545s;

    public /* synthetic */ C0766Kd(C0780Md md, int i6) {
        this.f10544r = i6;
        this.f10545s = md;
    }

    public final void run() {
        switch (this.f10544r) {
            case 0:
                C0808Qd qd = this.f10545s.f10822H;
                if (qd != null) {
                    qd.d();
                    return;
                }
                return;
            case 1:
                C0808Qd qd2 = this.f10545s.f10822H;
                if (qd2 != null) {
                    C0801Pd pd = qd2.f11512v;
                    pd.f11393s = false;
                    G g6 = K.f4520l;
                    g6.removeCallbacks(pd);
                    g6.postDelayed(pd, 250);
                    g6.post(new C0794Od(qd2, 1));
                    return;
                }
                return;
            case 2:
                C0780Md md = this.f10545s;
                C0808Qd qd3 = md.f10822H;
                if (qd3 != null) {
                    qd3.e();
                    md.f10822H.i();
                    return;
                }
                return;
            case 3:
                C0780Md md2 = this.f10545s;
                C0808Qd qd4 = md2.f10822H;
                if (qd4 != null) {
                    if (!md2.I) {
                        qd4.h();
                        md2.I = true;
                    }
                    md2.f10822H.f();
                    return;
                }
                return;
            default:
                C0808Qd qd5 = this.f10545s.f10822H;
                if (qd5 != null) {
                    qd5.e();
                    return;
                }
                return;
        }
    }
}
