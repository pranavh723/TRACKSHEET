package com.google.android.gms.internal.ads;

import android.content.Context;

/* renamed from: com.google.android.gms.internal.ads.yg  reason: case insensitive filesystem */
public final class C1954yg implements C1461nD {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f17859a = 0;

    /* renamed from: b  reason: collision with root package name */
    public final C1417mD f17860b;

    /* renamed from: c  reason: collision with root package name */
    public final C1338kf f17861c;

    /* renamed from: d  reason: collision with root package name */
    public final C0825Sg f17862d;

    /* renamed from: e  reason: collision with root package name */
    public final C1604qh f17863e;

    public C1954yg(C0986cd cdVar, C1417mD mDVar, C1338kf kfVar, C0825Sg sg, C1604qh qhVar) {
        this.f17860b = mDVar;
        this.f17861c = kfVar;
        this.f17862d = sg;
        this.f17863e = qhVar;
    }

    public final Object e() {
        switch (this.f17859a) {
            case 0:
                return new C2000zi(new C1778ug((Context) this.f17860b.e(), this.f17861c.a(), this.f17862d.a(), this.f17863e.a(), 0), C0724Ed.f9487g);
            default:
                return new C2000zi(new C1778ug((Context) this.f17860b.e(), this.f17861c.a(), this.f17862d.a(), this.f17863e.a(), 1), C0724Ed.f9487g);
        }
    }

    public C1954yg(C1417mD mDVar, C1338kf kfVar, C0825Sg sg, C1604qh qhVar) {
        this.f17860b = mDVar;
        this.f17861c = kfVar;
        this.f17862d = sg;
        this.f17863e = qhVar;
    }
}
