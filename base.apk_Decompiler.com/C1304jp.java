package com.google.android.gms.internal.ads;

import M1.e1;
import android.os.Bundle;
import android.os.RemoteException;
import java.util.List;
import p2.C2574b;

/* renamed from: com.google.android.gms.internal.ads.jp  reason: case insensitive filesystem */
public final /* synthetic */ class C1304jp implements Runnable {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ C1392lp f14720r;

    /* renamed from: s  reason: collision with root package name */
    public final /* synthetic */ C1422mb f14721s;

    /* renamed from: t  reason: collision with root package name */
    public final /* synthetic */ Bundle f14722t;

    /* renamed from: u  reason: collision with root package name */
    public final /* synthetic */ List f14723u;

    /* renamed from: v  reason: collision with root package name */
    public final /* synthetic */ C0908ao f14724v;

    /* renamed from: w  reason: collision with root package name */
    public final /* synthetic */ C0731Fd f14725w;

    public /* synthetic */ C1304jp(C1392lp lpVar, C1422mb mbVar, Bundle bundle, List list, C0908ao aoVar, C0731Fd fd) {
        this.f14720r = lpVar;
        this.f14721s = mbVar;
        this.f14722t = bundle;
        this.f14723u = list;
        this.f14724v = aoVar;
        this.f14725w = fd;
    }

    public final void run() {
        C1392lp lpVar = this.f14720r;
        C1422mb mbVar = this.f14721s;
        Bundle bundle = this.f14722t;
        List list = this.f14723u;
        C0908ao aoVar = this.f14724v;
        try {
            lpVar.getClass();
            e1 e1Var = lpVar.f15118e.f9375e;
            String str = lpVar.j;
            mbVar.h3(new C2574b(lpVar.f15117d), str, bundle, (Bundle) list.get(0), e1Var, aoVar);
        } catch (RemoteException e4) {
            this.f14725w.c(e4);
        }
    }
}
