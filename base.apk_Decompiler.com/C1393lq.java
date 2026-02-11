package com.google.android.gms.internal.ads;

import M1.C0152m0;
import M1.M;
import Q1.j;
import Z1.a;
import android.os.IInterface;
import android.os.RemoteException;

/* renamed from: com.google.android.gms.internal.ads.lq  reason: case insensitive filesystem */
public final class C1393lq implements a {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f15123r;

    /* renamed from: s  reason: collision with root package name */
    public final /* synthetic */ IInterface f15124s;

    /* renamed from: t  reason: collision with root package name */
    public final /* synthetic */ E5 f15125t;

    public /* synthetic */ C1393lq(E5 e52, IInterface iInterface, int i6) {
        this.f15123r = i6;
        this.f15124s = iInterface;
        this.f15125t = e52;
    }

    public final void onAdMetadataChanged() {
        switch (this.f15123r) {
            case 0:
                if (((C1481nq) this.f15125t).f15451A != null) {
                    try {
                        ((C0152m0) this.f15124s).b();
                        return;
                    } catch (RemoteException e4) {
                        j.k("#007 Could not call remote method.", e4);
                        return;
                    }
                } else {
                    return;
                }
            default:
                if (((C1613qq) this.f15125t).f16159u != null) {
                    try {
                        M m6 = (M) this.f15124s;
                        m6.U2(m6.R(), 1);
                        return;
                    } catch (RemoteException e6) {
                        j.k("#007 Could not call remote method.", e6);
                        return;
                    }
                } else {
                    return;
                }
        }
    }
}
