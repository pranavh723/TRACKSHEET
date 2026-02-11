package com.google.android.gms.internal.ads;

import android.content.Context;

/* renamed from: com.google.android.gms.internal.ads.nn  reason: case insensitive filesystem */
public final class C1478nn implements C1461nD {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f15438a = 0;

    /* renamed from: b  reason: collision with root package name */
    public final C1417mD f15439b;

    /* renamed from: c  reason: collision with root package name */
    public final C1505oD f15440c;

    /* renamed from: d  reason: collision with root package name */
    public final C1338kf f15441d;

    public C1478nn(C1417mD mDVar, C1338kf kfVar, C1505oD oDVar) {
        this.f15439b = mDVar;
        this.f15441d = kfVar;
        this.f15440c = oDVar;
    }

    public final Object e() {
        switch (this.f15438a) {
            case 0:
                C0710Cd cd = C0724Ed.f9481a;
                I7.A(cd);
                return new C1216hn((Context) this.f15439b.e(), this.f15441d.a(), (C1953yf) this.f15440c.f15523a, cd);
            default:
                return new C1216hn((Context) this.f15439b.e(), (C1514of) this.f15440c.f15523a, this.f15441d.a());
        }
    }

    public C1478nn(C1417mD mDVar, C1505oD oDVar, C1338kf kfVar) {
        this.f15439b = mDVar;
        this.f15440c = oDVar;
        this.f15441d = kfVar;
    }
}
