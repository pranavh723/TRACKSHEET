package com.google.android.gms.internal.ads;

import F1.t;
import M1.B0;
import M1.C0129b;
import M1.C0153n;
import M1.C0159q;
import M1.d1;
import Q1.j;
import Z1.c;
import Z1.d;
import android.app.Activity;
import android.content.Context;
import android.os.RemoteException;
import p2.C2574b;

/* renamed from: com.google.android.gms.internal.ads.Oc  reason: case insensitive filesystem */
public final class C0793Oc extends c {

    /* renamed from: a  reason: collision with root package name */
    public final C0730Fc f11210a;

    /* renamed from: b  reason: collision with root package name */
    public final Context f11211b;

    /* renamed from: c  reason: collision with root package name */
    public final C0821Sc f11212c;

    /* renamed from: d  reason: collision with root package name */
    public final long f11213d = System.currentTimeMillis();

    /* JADX WARNING: type inference failed for: r3v2, types: [com.google.android.gms.internal.ads.Sc, com.google.android.gms.internal.ads.Hc] */
    public C0793Oc(Context context, String str) {
        C0153n nVar = C0159q.f3029f.f3031b;
        C0742Ha ha = new C0742Ha();
        nVar.getClass();
        this.f11211b = context.getApplicationContext();
        this.f11210a = (C0730Fc) new C0129b(context, str, ha).d(context, false);
        this.f11212c = new C0744Hc();
    }

    public final void b(Activity activity, t tVar) {
        C0821Sc sc = this.f11212c;
        sc.f11833s = tVar;
        if (activity == null) {
            j.i("The activity for show is null, will proceed with show using the context provided when loading the ad.");
        }
        C0730Fc fc = this.f11210a;
        if (fc != null) {
            try {
                fc.H1(sc);
                fc.h2(new C2574b(activity));
            } catch (RemoteException e4) {
                j.k("#007 Could not call remote method.", e4);
            }
        }
    }

    public final void c(B0 b02, d dVar) {
        try {
            C0730Fc fc = this.f11210a;
            if (fc != null) {
                b02.f2869m = this.f11213d;
                fc.V3(d1.a(this.f11211b, b02), new C0800Pc(dVar, this, 0));
            }
        } catch (RemoteException e4) {
            j.k("#007 Could not call remote method.", e4);
        }
    }
}
