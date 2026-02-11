package com.google.android.gms.internal.ads;

import H1.b;
import Q1.j;
import android.app.Activity;
import android.os.RemoteException;
import p2.C2574b;

/* renamed from: com.google.android.gms.internal.ads.d6  reason: case insensitive filesystem */
public final class C1016d6 extends b {

    /* renamed from: a  reason: collision with root package name */
    public final C1148g6 f13836a;

    /* renamed from: b  reason: collision with root package name */
    public final C1060e6 f13837b = new E5("com.google.android.gms.ads.internal.appopen.client.IAppOpenFullScreenContentCallback");

    /* JADX WARNING: type inference failed for: r0v0, types: [com.google.android.gms.internal.ads.e6, com.google.android.gms.internal.ads.E5] */
    public C1016d6(C1148g6 g6Var) {
        this.f13836a = g6Var;
    }

    public final void b(Activity activity) {
        try {
            this.f13836a.k3(new C2574b(activity), this.f13837b);
        } catch (RemoteException e4) {
            j.k("#007 Could not call remote method.", e4);
        }
    }
}
