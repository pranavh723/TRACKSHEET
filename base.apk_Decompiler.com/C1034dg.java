package com.google.android.gms.internal.ads;

import android.content.Context;
import android.view.View;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;

/* renamed from: com.google.android.gms.internal.ads.dg  reason: case insensitive filesystem */
public final class C1034dg implements C1461nD {

    /* renamed from: a  reason: collision with root package name */
    public final C1338kf f13894a;

    /* renamed from: b  reason: collision with root package name */
    public final C1417mD f13895b;

    /* renamed from: c  reason: collision with root package name */
    public final C1417mD f13896c;

    /* renamed from: d  reason: collision with root package name */
    public final C0825Sg f13897d;

    /* renamed from: e  reason: collision with root package name */
    public final C0825Sg f13898e;

    /* renamed from: f  reason: collision with root package name */
    public final C1417mD f13899f;

    /* renamed from: g  reason: collision with root package name */
    public final C1417mD f13900g;

    /* renamed from: h  reason: collision with root package name */
    public final C1461nD f13901h;

    /* renamed from: i  reason: collision with root package name */
    public final C1461nD f13902i;
    public final C1417mD j;

    /* renamed from: k  reason: collision with root package name */
    public final C1417mD f13903k;

    /* renamed from: l  reason: collision with root package name */
    public final C1417mD f13904l;

    /* renamed from: m  reason: collision with root package name */
    public final C1604qh f13905m;

    public C1034dg(C1338kf kfVar, C1417mD mDVar, C1417mD mDVar2, C0825Sg sg, C0825Sg sg2, C1417mD mDVar3, C1417mD mDVar4, C1461nD nDVar, C1461nD nDVar2, C1417mD mDVar5, C1417mD mDVar6, C1417mD mDVar7, C1604qh qhVar) {
        this.f13894a = kfVar;
        this.f13895b = mDVar;
        this.f13896c = mDVar2;
        this.f13897d = sg;
        this.f13898e = sg2;
        this.f13899f = mDVar3;
        this.f13900g = mDVar4;
        this.f13901h = nDVar;
        this.f13902i = nDVar2;
        this.j = mDVar5;
        this.f13903k = mDVar6;
        this.f13904l = mDVar7;
        this.f13905m = qhVar;
    }

    public final Object e() {
        Context b6 = this.f13894a.b();
        C0710Cd cd = C0724Ed.f9481a;
        I7.A(cd);
        C1964yq yqVar = (C1964yq) this.f13897d.f11854b.f10598s;
        I7.A(yqVar);
        C1745tr trVar = (C1745tr) this.f13904l.e();
        return new C0989cg(b6, cd, (Executor) this.f13895b.e(), (ScheduledExecutorService) this.f13896c.e(), yqVar, this.f13898e.a(), (Or) this.f13899f.e(), (Gq) this.f13900g.e(), (View) this.f13901h.e(), (C0767Ke) this.f13902i.e(), (T4) this.j.e(), (W7) this.f13903k.e(), this.f13905m.f16130b.f15693e);
    }
}
