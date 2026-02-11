package com.google.android.gms.internal.ads;

import m2.C2399a;

public final class Cj implements C1461nD {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f9173a = 0;

    /* renamed from: b  reason: collision with root package name */
    public final C1417mD f9174b;

    /* renamed from: c  reason: collision with root package name */
    public final C1037dj f9175c;

    public Cj(C1037dj djVar, C1417mD mDVar) {
        this.f9175c = djVar;
        this.f9174b = mDVar;
    }

    public final Object e() {
        switch (this.f9173a) {
            case 0:
                C1563pk pkVar = (C1563pk) this.f9175c.f13911b.f12734t;
                I7.A(pkVar);
                return new Bj(pkVar, (C2399a) this.f9174b.e());
            default:
                C1563pk pkVar2 = (C1563pk) this.f9175c.f13911b.f12734t;
                I7.A(pkVar2);
                return new Hj((Dk) this.f9174b.e(), pkVar2);
        }
    }

    public Cj(C1417mD mDVar, C1037dj djVar) {
        this.f9174b = mDVar;
        this.f9175c = djVar;
    }
}
