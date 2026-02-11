package com.google.android.gms.internal.ads;

import P1.F;
import Q1.j;

public final class Up implements Pt {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f12299a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Kq f12300b;

    public /* synthetic */ Up(Kq kq, int i6) {
        this.f12299a = i6;
        this.f12300b = kq;
    }

    public final /* bridge */ /* synthetic */ Object apply(Object obj) {
        switch (this.f12299a) {
            case 0:
                j.g("", (C1127fm) obj);
                F.m("Failed to get a cache key, reverting to legacy flow.");
                Kq kq = this.f12300b;
                Vp vp = new Vp((C1423mc) null, kq.B());
                kq.f10600u = vp;
                return vp;
            default:
                C1423mc mcVar = (C1423mc) obj;
                Vp vp2 = new Vp(mcVar, new Xq(mcVar.f15201A));
                this.f12300b.f10600u = vp2;
                return vp2;
        }
    }
}
