package com.google.android.gms.internal.ads;

import M1.C0153n;
import N0.l;
import O1.d;
import P1.G;
import P1.K;
import android.app.AlertDialog;
import android.webkit.WebView;
import java.util.Objects;
import java.util.Timer;
import java.util.TimerTask;

public final class Dm extends TimerTask {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f9364r = 1;

    /* renamed from: s  reason: collision with root package name */
    public final /* synthetic */ Timer f9365s;

    /* renamed from: t  reason: collision with root package name */
    public final /* synthetic */ Object f9366t;

    /* renamed from: u  reason: collision with root package name */
    public final /* synthetic */ Object f9367u;

    public Dm(C0153n nVar, C1747tt ttVar, Timer timer) {
        this.f9367u = ttVar;
        this.f9365s = timer;
        this.f9366t = nVar;
    }

    public final void run() {
        Timer timer = this.f9365s;
        Object obj = this.f9367u;
        Object obj2 = this.f9366t;
        switch (this.f9364r) {
            case 0:
                ((AlertDialog) obj2).dismiss();
                timer.cancel();
                d dVar = (d) obj;
                if (dVar != null) {
                    dVar.r();
                    return;
                }
                return;
            default:
                C0153n nVar = (C0153n) obj2;
                nVar.getClass();
                boolean z3 = M0.d.f2844a;
                if (l.f3360d.b()) {
                    M0.d.b((WebView) nVar.f3023t).f3366a.removeWebMessageListener("omidJsSessionService");
                    G g6 = K.f4520l;
                    C0837Ue ue = ((C0816Re) ((C1747tt) obj).f16815s).f11636r;
                    Objects.requireNonNull(ue);
                    g6.post(new C0809Qe(ue, 0));
                    timer.cancel();
                    return;
                }
                throw l.a();
        }
    }

    public Dm(AlertDialog alertDialog, Timer timer, d dVar) {
        this.f9366t = alertDialog;
        this.f9365s = timer;
        this.f9367u = dVar;
    }
}
