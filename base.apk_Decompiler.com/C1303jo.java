package com.google.android.gms.internal.ads;

import M1.C0127a;
import M1.C0166u;
import Q1.j;
import android.os.RemoteException;

/* renamed from: com.google.android.gms.internal.ads.jo  reason: case insensitive filesystem */
public final class C1303jo implements C0127a, Ci {

    /* renamed from: r  reason: collision with root package name */
    public C0166u f14719r;

    public final synchronized void A() {
        C0166u uVar = this.f14719r;
        if (uVar != null) {
            try {
                uVar.r();
            } catch (RemoteException e4) {
                j.j("Remote Exception at onPhysicalClick.", e4);
            }
        }
    }

    public final synchronized void onAdClicked() {
        C0166u uVar = this.f14719r;
        if (uVar != null) {
            try {
                uVar.r();
            } catch (RemoteException e4) {
                j.j("Remote Exception at onAdClicked.", e4);
            }
        }
    }

    public final synchronized void u() {
    }
}
