package com.google.android.gms.internal.ads;

/* renamed from: com.google.android.gms.internal.ads.mf  reason: case insensitive filesystem */
public final class C1426mf implements C1461nD {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f15225a;

    /* renamed from: b  reason: collision with root package name */
    public final C1505oD f15226b;

    public /* synthetic */ C1426mf(C1505oD oDVar, int i6) {
        this.f15225a = i6;
        this.f15226b = oDVar;
    }

    public final Object e() {
        switch (this.f15225a) {
            case 0:
                C1558pf pfVar = (C1558pf) this.f15226b.f15523a;
                I7.A(pfVar);
                return pfVar;
            case 1:
                return new C1528ot(19, (Object) (G9) this.f15226b.f15523a);
            case 2:
                return new Sn(25, (C1953yf) this.f15226b.f15523a);
            case 3:
                return new C1611qo(3, (Sp) this.f15226b.f15523a);
            default:
                return new C1568pp((C0955bq) this.f15226b.f15523a);
        }
    }
}
