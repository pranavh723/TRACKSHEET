package com.google.android.gms.internal.ads;

import L1.m;
import P1.F;
import Q1.j;
import android.os.SystemClock;
import android.widget.ImageView;

/* renamed from: com.google.android.gms.internal.ads.Od  reason: case insensitive filesystem */
public final /* synthetic */ class C0794Od implements Runnable {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f11214r;

    /* renamed from: s  reason: collision with root package name */
    public final /* synthetic */ C0808Qd f11215s;

    public /* synthetic */ C0794Od(C0808Qd qd, int i6) {
        this.f11214r = i6;
        this.f11215s = qd;
    }

    public final void run() {
        switch (this.f11214r) {
            case 0:
                this.f11215s.c("firstFrameRendered", new String[0]);
                return;
            case 1:
                this.f11215s.c("surfaceCreated", new String[0]);
                return;
            case 2:
                this.f11215s.c("surfaceDestroyed", new String[0]);
                return;
            default:
                C0808Qd qd = this.f11215s;
                if (qd.f11515y) {
                    ImageView imageView = qd.f11507H;
                    if (imageView.getParent() != null) {
                        qd.f11509s.removeView(imageView);
                    }
                }
                C0787Nd nd = qd.f11514x;
                if (nd != null && qd.f11506G != null) {
                    m mVar = m.f2706B;
                    mVar.j.getClass();
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    if (nd.getBitmap(qd.f11506G) != null) {
                        qd.I = true;
                    }
                    mVar.j.getClass();
                    long elapsedRealtime2 = SystemClock.elapsedRealtime() - elapsedRealtime;
                    if (F.o()) {
                        F.m("Spinner frame grab took " + elapsedRealtime2 + "ms");
                    }
                    if (elapsedRealtime2 > qd.f11513w) {
                        j.i("Spinner frame grab crossed jank threshold! Suspending spinner.");
                        qd.f11502B = false;
                        qd.f11506G = null;
                        N7 n7 = qd.f11511u;
                        if (n7 != null) {
                            n7.b("spinner_jank", Long.toString(elapsedRealtime2));
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
