package com.google.android.gms.internal.ads;

import N2.c;
import android.content.Context;
import java.util.concurrent.Executor;

/* renamed from: com.google.android.gms.internal.ads.dn  reason: case insensitive filesystem */
public final class C1041dn implements Om {

    /* renamed from: a  reason: collision with root package name */
    public final C1777uf f13926a;

    /* renamed from: b  reason: collision with root package name */
    public final Context f13927b;

    /* renamed from: c  reason: collision with root package name */
    public final Dk f13928c;

    /* renamed from: d  reason: collision with root package name */
    public final Dq f13929d;

    /* renamed from: e  reason: collision with root package name */
    public final Executor f13930e;

    /* renamed from: f  reason: collision with root package name */
    public final Pt f13931f;

    /* renamed from: g  reason: collision with root package name */
    public final Wk f13932g;

    public C1041dn(C1777uf ufVar, Context context, Executor executor, Dk dk, Dq dq, Pt pt, Wk wk) {
        this.f13927b = context;
        this.f13926a = ufVar;
        this.f13930e = executor;
        this.f13928c = dk;
        this.f13929d = dq;
        this.f13931f = pt;
        this.f13932g = wk;
    }

    public final c a(C1964yq yqVar, C1700sq sqVar) {
        return C7.E0(C1662rw.f16339s, new C0818Rg(this, yqVar, sqVar, 3), this.f13930e);
    }

    public final boolean b(C1964yq yqVar, C1700sq sqVar) {
        C1876wq wqVar = sqVar.f16628s;
        if (wqVar == null || wqVar.f17434a == null) {
            return false;
        }
        return true;
    }
}
