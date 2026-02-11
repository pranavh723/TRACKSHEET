package com.google.android.gms.internal.ads;

import F1.c;
import M1.O;
import M1.V0;
import Q1.j;
import android.os.Parcel;
import android.os.RemoteException;

/* renamed from: com.google.android.gms.internal.ads.as  reason: case insensitive filesystem */
public final /* synthetic */ class C0912as implements Runnable {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f13318r;

    /* renamed from: s  reason: collision with root package name */
    public final /* synthetic */ Tr f13319s;

    public /* synthetic */ C0912as(Tr tr, int i6) {
        this.f13318r = i6;
        this.f13319s = tr;
    }

    public final void run() {
        switch (this.f13318r) {
            case 0:
                Tr tr = this.f13319s;
                synchronized (tr) {
                    if (tr.f12044l.get()) {
                        try {
                            O o6 = tr.f12040g;
                            V0 v02 = tr.f12038e;
                            Parcel R6 = o6.R();
                            F5.c(R6, v02);
                            o6.U2(R6, 1);
                        } catch (RemoteException unused) {
                            j.i("Failed to call onAdsAvailable");
                            return;
                        }
                    }
                }
                return;
            case 1:
                this.f13319s.i();
                return;
            case 2:
                Tr tr2 = this.f13319s;
                synchronized (tr2) {
                    if (tr2.f12044l.get()) {
                        try {
                            O o7 = tr2.f12040g;
                            V0 v03 = tr2.f12038e;
                            Parcel R7 = o7.R();
                            F5.c(R7, v03);
                            o7.U2(R7, 2);
                        } catch (RemoteException unused2) {
                            j.i("Failed to call onAdsExhausted");
                            return;
                        }
                    }
                }
                return;
            default:
                Tr tr3 = this.f13319s;
                Xr xr = tr3.f12046n;
                if (xr != null) {
                    c a6 = c.a(tr3.f12038e.f2916s);
                    tr3.f12047o.getClass();
                    xr.l(a6, (String) null, "paeo_ts", System.currentTimeMillis(), (String) null);
                    return;
                }
                return;
        }
    }
}
