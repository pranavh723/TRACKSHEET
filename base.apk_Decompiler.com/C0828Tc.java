package com.google.android.gms.internal.ads;

import F1.t;
import M1.B0;
import M1.C0129b;
import M1.C0153n;
import M1.C0159q;
import M1.d1;
import Q1.j;
import a2.a;
import a2.b;
import android.app.Activity;
import android.content.Context;
import android.os.RemoteException;
import p2.C2574b;

/* renamed from: com.google.android.gms.internal.ads.Tc  reason: case insensitive filesystem */
public final class C0828Tc extends a {

    /* renamed from: a  reason: collision with root package name */
    public final C0730Fc f11967a;

    /* renamed from: b  reason: collision with root package name */
    public final Context f11968b;

    /* renamed from: c  reason: collision with root package name */
    public final C0821Sc f11969c;

    /* renamed from: d  reason: collision with root package name */
    public final long f11970d = System.currentTimeMillis();

    /* JADX WARNING: type inference failed for: r3v3, types: [com.google.android.gms.internal.ads.Sc, com.google.android.gms.internal.ads.Hc] */
    public C0828Tc(Context context, String str) {
        this.f11968b = context.getApplicationContext();
        C0153n nVar = C0159q.f3029f.f3031b;
        C0742Ha ha = new C0742Ha();
        nVar.getClass();
        this.f11967a = (C0730Fc) new C0129b(context, str, ha).d(context, false);
        this.f11969c = new C0744Hc();
    }

    public final void b(Activity activity, t tVar) {
        C0821Sc sc = this.f11969c;
        sc.f11833s = tVar;
        C0730Fc fc = this.f11967a;
        if (fc != null) {
            try {
                fc.H1(sc);
                fc.h2(new C2574b(activity));
            } catch (RemoteException e4) {
                j.k("#007 Could not call remote method.", e4);
            }
        }
    }

    public final void c(B0 b02, b bVar) {
        try {
            C0730Fc fc = this.f11967a;
            if (fc != null) {
                b02.f2869m = this.f11970d;
                fc.X2(d1.a(this.f11968b, b02), new C0800Pc(bVar, this, 1));
            }
        } catch (RemoteException e4) {
            j.k("#007 Could not call remote method.", e4);
        }
    }
}
