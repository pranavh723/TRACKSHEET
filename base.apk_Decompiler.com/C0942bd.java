package com.google.android.gms.internal.ads;

import android.content.Context;
import m2.C2399a;

/* renamed from: com.google.android.gms.internal.ads.bd  reason: case insensitive filesystem */
public final class C0942bd implements C1461nD {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f13503a;

    /* renamed from: b  reason: collision with root package name */
    public final C1417mD f13504b;

    /* renamed from: c  reason: collision with root package name */
    public final C1505oD f13505c;

    public /* synthetic */ C0942bd(C1417mD mDVar, C1505oD oDVar, int i6) {
        this.f13503a = i6;
        this.f13504b = mDVar;
        this.f13505c = oDVar;
    }

    public final Object e() {
        switch (this.f13503a) {
            case 0:
                return new C0841Vb(10, (C2399a) this.f13505c.f15523a, (C0870Zc) this.f13504b.e());
            case 1:
                return new Ok((C1937y6) this.f13504b.e(), (C0955bq) this.f13505c.f15523a);
            case 2:
                return new C1170gl((C1082el) this.f13504b.e(), (C1558pf) this.f13505c.f15523a);
            case 3:
                C0710Cd cd = C0724Ed.f9481a;
                I7.A(cd);
                return new C0907an((Context) this.f13504b.e(), (C1689sf) this.f13505c.f15523a, cd, 0);
            case 4:
                return new C0996cn((Context) this.f13504b.e(), 0, (C1689sf) this.f13505c.f15523a);
            case 5:
                return new C1216hn((Context) this.f13504b.e(), (C1777uf) this.f13505c.f15523a);
            case 6:
                return new C0996cn((Context) this.f13504b.e(), 1, (C1953yf) this.f13505c.f15523a);
            default:
                return new C0996cn((Context) this.f13504b.e(), 2, (C0698Af) this.f13505c.f15523a);
        }
    }

    public C0942bd(C1505oD oDVar, C1417mD mDVar) {
        this.f13503a = 0;
        this.f13505c = oDVar;
        this.f13504b = mDVar;
    }
}
