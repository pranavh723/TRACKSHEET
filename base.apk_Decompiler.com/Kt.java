package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.Intent;
import java.util.ArrayList;

public final /* synthetic */ class Kt implements Runnable {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f10603r;

    /* renamed from: s  reason: collision with root package name */
    public final /* synthetic */ C0862Yb f10604s;

    /* renamed from: t  reason: collision with root package name */
    public final /* synthetic */ Runnable f10605t;

    public /* synthetic */ Kt(C0862Yb yb, Runnable runnable, int i6) {
        this.f10603r = i6;
        this.f10604s = yb;
        this.f10605t = runnable;
    }

    public final void run() {
        switch (this.f10603r) {
            case 0:
                try {
                    this.f10605t.run();
                    return;
                } catch (RuntimeException e4) {
                    ((C1400lx) this.f10604s.f12876v).b("error caused by ", e4);
                    return;
                }
            default:
                C0862Yb yb = this.f10604s;
                Runnable runnable = this.f10605t;
                if (((C1967yt) yb.f12871A) == null && !yb.f12874t) {
                    ((C1400lx) yb.f12876v).d("Initiate binding to the service.", new Object[0]);
                    synchronized (((ArrayList) yb.f12877w)) {
                        ((ArrayList) yb.f12877w).add(runnable);
                    }
                    Lt lt = new Lt(yb);
                    yb.f12880z = lt;
                    yb.f12874t = true;
                    if (!((Context) yb.f12872r).bindService((Intent) yb.f12873s, lt, 1)) {
                        ((C1400lx) yb.f12876v).d("Failed to bind to the service.", new Object[0]);
                        yb.f12874t = false;
                        synchronized (((ArrayList) yb.f12877w)) {
                            ((ArrayList) yb.f12877w).clear();
                        }
                        return;
                    }
                    return;
                } else if (yb.f12874t) {
                    ((C1400lx) yb.f12876v).d("Waiting to bind to the service.", new Object[0]);
                    synchronized (((ArrayList) yb.f12877w)) {
                        ((ArrayList) yb.f12877w).add(runnable);
                    }
                    return;
                } else {
                    runnable.run();
                    return;
                }
        }
    }
}
