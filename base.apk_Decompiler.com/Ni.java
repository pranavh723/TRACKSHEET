package com.google.android.gms.internal.ads;

import java.util.Set;
import java.util.concurrent.Executor;

public final class Ni implements C1461nD {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f11126a;

    /* renamed from: b  reason: collision with root package name */
    public final C0841Vb f11127b;

    /* renamed from: c  reason: collision with root package name */
    public final C1417mD f11128c;

    public /* synthetic */ Ni(C0841Vb vb, C1417mD mDVar, int i6) {
        this.f11126a = i6;
        this.f11127b = vb;
        this.f11128c = mDVar;
    }

    public final Object e() {
        switch (this.f11126a) {
            case 0:
                Set o6 = this.f11127b.o((C1210hh) this.f11128c.e());
                I7.A(o6);
                return o6;
            default:
                return new C2000zi(new C1822vg(1, (C0767Ke) this.f11127b.f12406t), (Executor) this.f11128c.e());
        }
    }
}
