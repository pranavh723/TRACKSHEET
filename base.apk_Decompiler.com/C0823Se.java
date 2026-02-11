package com.google.android.gms.internal.ads;

/* renamed from: com.google.android.gms.internal.ads.Se  reason: case insensitive filesystem */
public final /* synthetic */ class C0823Se implements C1893x6 {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ boolean f11837r;

    /* renamed from: s  reason: collision with root package name */
    public final /* synthetic */ int f11838s;

    public /* synthetic */ C0823Se(int i6, boolean z3) {
        this.f11837r = z3;
        this.f11838s = i6;
    }

    public final void c(C1806v7 v7Var) {
        int i6 = C0837Ue.f12210t0;
        C1279j7 w6 = C1323k7.w();
        boolean x6 = ((C1323k7) w6.f17338s).x();
        boolean z3 = this.f11837r;
        if (x6 != z3) {
            w6.d();
            C1323k7.y((C1323k7) w6.f17338s, z3);
        }
        w6.d();
        C1323k7.z((C1323k7) w6.f17338s, this.f11838s);
        v7Var.d();
        C1850w7.C((C1850w7) v7Var.f17338s, (C1323k7) w6.b());
    }
}
