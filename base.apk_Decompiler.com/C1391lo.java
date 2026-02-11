package com.google.android.gms.internal.ads;

import M1.C0171w0;
import Q1.j;
import android.os.Parcel;
import android.os.RemoteException;

/* renamed from: com.google.android.gms.internal.ads.lo  reason: case insensitive filesystem */
public final /* synthetic */ class C1391lo implements C1911xh {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ C1217ho f15111r;

    /* renamed from: s  reason: collision with root package name */
    public final /* synthetic */ C0894aa f15112s;

    public /* synthetic */ C1391lo(C1217ho hoVar, C0894aa aaVar) {
        this.f15111r = hoVar;
        this.f15112s = aaVar;
    }

    public final void O(C0171w0 w0Var) {
        this.f15111r.O(w0Var);
        C0894aa aaVar = this.f15112s;
        if (aaVar != null) {
            try {
                Parcel R6 = aaVar.R();
                F5.c(R6, w0Var);
                aaVar.U2(R6, 3);
            } catch (RemoteException e4) {
                j.k("#007 Could not call remote method.", e4);
            }
        }
        if (aaVar != null) {
            try {
                int i6 = w0Var.f3040r;
                Parcel R7 = aaVar.R();
                R7.writeInt(i6);
                aaVar.U2(R7, 2);
            } catch (RemoteException e6) {
                j.k("#007 Could not call remote method.", e6);
            }
        }
    }
}
