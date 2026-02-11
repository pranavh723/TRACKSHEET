package com.google.android.gms.internal.ads;

import M1.b1;
import Q1.j;
import android.content.Context;
import android.os.RemoteException;
import p2.C2574b;

/* renamed from: com.google.android.gms.internal.ads.nl  reason: case insensitive filesystem */
public final class C1476nl implements C1214hl {

    /* renamed from: a  reason: collision with root package name */
    public final long f15430a;

    /* renamed from: b  reason: collision with root package name */
    public final C1528ot f15431b;

    /* renamed from: c  reason: collision with root package name */
    public final C1481nq f15432c;

    public C1476nl(long j, Context context, C1528ot otVar, C1558pf pfVar, String str) {
        this.f15430a = j;
        this.f15431b = otVar;
        this.f15432c = (C1481nq) ((C1417mD) new Xi(pfVar.f15873b, context, str).f12734t).e();
    }

    public final void a() {
    }

    public final void b(b1 b1Var) {
        try {
            this.f15432c.V3(b1Var, new C1388ll(this));
        } catch (RemoteException e4) {
            j.k("#007 Could not call remote method.", e4);
        }
    }

    public final void j() {
        C1481nq nqVar = this.f15432c;
        try {
            nqVar.H1(new C1432ml(this));
            nqVar.h2(new C2574b((Object) null));
        } catch (RemoteException e4) {
            j.k("#007 Could not call remote method.", e4);
        }
    }
}
