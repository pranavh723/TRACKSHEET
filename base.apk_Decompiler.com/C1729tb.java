package com.google.android.gms.internal.ads;

import O1.m;
import Q1.j;
import android.os.RemoteException;
import i2.y;

/* renamed from: com.google.android.gms.internal.ads.tb  reason: case insensitive filesystem */
public final class C1729tb implements m {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ zzbrg f16717r;

    public C1729tb(zzbrg zzbrg) {
        this.f16717r = zzbrg;
    }

    public final void F3() {
        j.d("AdMobCustomTabsAdapter overlay is resumed.");
    }

    public final void L1() {
        j.d("AdMobCustomTabsAdapter overlay is paused.");
    }

    public final void R(int i6) {
        j.d("AdMobCustomTabsAdapter overlay is closed.");
        Kq kq = (Kq) this.f16717r.f18097b;
        kq.getClass();
        y.d("#008 Must be called on the main UI thread.");
        j.d("Adapter called onAdClosed.");
        try {
            ((C0791Oa) kq.f10598s).c();
        } catch (RemoteException e4) {
            j.k("#007 Could not call remote method.", e4);
        }
    }

    public final void j2() {
        j.d("Delay close AdMobCustomTabsAdapter overlay.");
    }

    public final void p3() {
        j.d("Opening AdMobCustomTabsAdapter overlay.");
        Kq kq = (Kq) this.f16717r.f18097b;
        kq.getClass();
        y.d("#008 Must be called on the main UI thread.");
        j.d("Adapter called onAdOpened.");
        try {
            ((C0791Oa) kq.f10598s).s();
        } catch (RemoteException e4) {
            j.k("#007 Could not call remote method.", e4);
        }
    }

    public final void q1() {
    }
}
