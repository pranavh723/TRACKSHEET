package com.google.android.gms.internal.ads;

import P1.G;
import P1.K;
import Q1.j;
import java.io.IOException;

/* renamed from: com.google.android.gms.internal.ads.Zd  reason: case insensitive filesystem */
public final /* synthetic */ class C0871Zd implements Runnable {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f13071r;

    /* renamed from: s  reason: collision with root package name */
    public final /* synthetic */ C0987ce f13072s;

    public /* synthetic */ C0871Zd(C0987ce ceVar, int i6) {
        this.f13071r = i6;
        this.f13072s = ceVar;
    }

    public final void run() {
        float f6;
        switch (this.f13071r) {
            case 0:
                C0808Qd qd = this.f13072s.f13688x;
                if (qd != null) {
                    qd.h();
                    return;
                }
                return;
            case 1:
                C0808Qd qd2 = this.f13072s.f13688x;
                if (qd2 != null) {
                    qd2.f();
                    return;
                }
                return;
            case 2:
                C0987ce ceVar = this.f13072s;
                C0864Yd yd = ceVar.f11122s;
                float f7 = 0.0f;
                if (yd.f12888e) {
                    f6 = 0.0f;
                } else {
                    f6 = yd.f12889f;
                }
                if (yd.f12886c) {
                    f7 = f6;
                }
                C0697Ae ae = ceVar.f13690z;
                if (ae != null) {
                    try {
                        C1725tE tEVar = ae.f8784x;
                        if (tEVar != null) {
                            tEVar.f16710u.a();
                            tEVar.f16709t.G1(f7);
                            return;
                        }
                        return;
                    } catch (IOException e4) {
                        j.j("", e4);
                        return;
                    }
                } else {
                    j.i("Trying to set volume before player is initialized.");
                    return;
                }
            case 3:
                C0808Qd qd3 = this.f13072s.f13688x;
                if (qd3 != null) {
                    qd3.i();
                    return;
                }
                return;
            case 4:
                C0808Qd qd4 = this.f13072s.f13688x;
                if (qd4 != null) {
                    qd4.e();
                    return;
                }
                return;
            case 5:
                C0808Qd qd5 = this.f13072s.f13688x;
                if (qd5 != null) {
                    C0801Pd pd = qd5.f11512v;
                    pd.f11393s = false;
                    G g6 = K.f4520l;
                    g6.removeCallbacks(pd);
                    g6.postDelayed(pd, 250);
                    g6.post(new C0794Od(qd5, 1));
                    return;
                }
                return;
            case 6:
                C0808Qd qd6 = this.f13072s.f13688x;
                if (qd6 != null) {
                    qd6.d();
                    return;
                }
                return;
            default:
                C0808Qd qd7 = this.f13072s.f13688x;
                if (qd7 != null) {
                    qd7.g();
                    return;
                }
                return;
        }
    }
}
