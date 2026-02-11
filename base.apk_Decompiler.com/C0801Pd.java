package com.google.android.gms.internal.ads;

import P1.G;
import P1.K;

/* renamed from: com.google.android.gms.internal.ads.Pd  reason: case insensitive filesystem */
public final /* synthetic */ class C0801Pd implements Runnable {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f11392r;

    /* renamed from: s  reason: collision with root package name */
    public boolean f11393s;

    /* renamed from: t  reason: collision with root package name */
    public final C0808Qd f11394t;

    public C0801Pd(C0808Qd qd) {
        this.f11392r = 2;
        this.f11393s = false;
        this.f11394t = qd;
    }

    public void a() {
        this.f11393s = true;
        this.f11394t.l();
    }

    public final void run() {
        switch (this.f11392r) {
            case 0:
                this.f11394t.c("windowFocusChanged", "hasWindowFocus", String.valueOf(this.f11393s));
                return;
            case 1:
                this.f11394t.c("windowVisibilityChanged", "isVisible", String.valueOf(this.f11393s));
                return;
            default:
                if (!this.f11393s) {
                    this.f11394t.l();
                    G g6 = K.f4520l;
                    g6.removeCallbacks(this);
                    g6.postDelayed(this, 250);
                    return;
                }
                return;
        }
    }

    public /* synthetic */ C0801Pd(C0808Qd qd, boolean z3, int i6) {
        this.f11392r = i6;
        this.f11394t = qd;
        this.f11393s = z3;
    }
}
