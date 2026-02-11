package com.google.android.gms.internal.ads;

import F1.B;
import F1.C0117b;
import F1.o;
import F1.p;
import F1.w;
import G1.d;
import M1.B0;
import M1.C0145j;
import M1.C0153n;
import M1.C0159q;
import M1.C0162s;
import M1.C0165t0;
import M1.K;
import M1.a1;
import M1.d1;
import M1.e1;
import Q1.j;
import android.app.Activity;
import android.content.Context;
import android.os.RemoteException;
import p2.C2574b;

/* renamed from: com.google.android.gms.internal.ads.ba  reason: case insensitive filesystem */
public final class C0939ba extends d {

    /* renamed from: a  reason: collision with root package name */
    public final Context f13446a;

    /* renamed from: b  reason: collision with root package name */
    public final d1 f13447b;

    /* renamed from: c  reason: collision with root package name */
    public final K f13448c;

    /* renamed from: d  reason: collision with root package name */
    public final long f13449d = System.currentTimeMillis();

    public C0939ba(Context context, String str) {
        C0742Ha ha = new C0742Ha();
        this.f13446a = context;
        this.f13447b = d1.f2959r;
        C0153n nVar = C0159q.f3029f.f3031b;
        e1 e1Var = new e1();
        nVar.getClass();
        Context context2 = context;
        this.f13448c = (K) new C0145j(nVar, context2, e1Var, str, ha).d(context2, false);
    }

    public final w a() {
        C0165t0 t0Var = null;
        try {
            K k5 = this.f13448c;
            if (k5 != null) {
                t0Var = k5.k();
            }
        } catch (RemoteException e4) {
            j.k("#007 Could not call remote method.", e4);
        }
        return new w(t0Var);
    }

    public final void c(o oVar) {
        try {
            K k5 = this.f13448c;
            if (k5 != null) {
                k5.q2(new C0162s(oVar));
            }
        } catch (RemoteException e4) {
            j.k("#007 Could not call remote method.", e4);
        }
    }

    public final void d(boolean z3) {
        try {
            K k5 = this.f13448c;
            if (k5 != null) {
                k5.s2(z3);
            }
        } catch (RemoteException e4) {
            j.k("#007 Could not call remote method.", e4);
        }
    }

    public final void e(Activity activity) {
        if (activity == null) {
            j.i("The activity for show is null, will proceed with show using the context provided when loading the ad.");
        }
        try {
            K k5 = this.f13448c;
            if (k5 != null) {
                k5.b3(new C2574b(activity));
            }
        } catch (RemoteException e4) {
            j.k("#007 Could not call remote method.", e4);
        }
    }

    public final void f(B0 b02, B b6) {
        try {
            K k5 = this.f13448c;
            if (k5 != null) {
                b02.f2869m = this.f13449d;
                d1 d1Var = this.f13447b;
                Context context = this.f13446a;
                d1Var.getClass();
                k5.A3(d1.a(context, b02), new a1(b6, this));
            }
        } catch (RemoteException e4) {
            j.k("#007 Could not call remote method.", e4);
            b6.onAdFailedToLoad(new p(0, "Internal Error.", "com.google.android.gms.ads", (C0117b) null, (w) null));
        }
    }
}
