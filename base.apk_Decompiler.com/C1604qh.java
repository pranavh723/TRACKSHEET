package com.google.android.gms.internal.ads;

/* renamed from: com.google.android.gms.internal.ads.qh  reason: case insensitive filesystem */
public final class C1604qh implements C1461nD {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f16129a;

    /* renamed from: b  reason: collision with root package name */
    public final C1516oh f16130b;

    public /* synthetic */ C1604qh(C1516oh ohVar, int i6) {
        this.f16129a = i6;
        this.f16130b = ohVar;
    }

    public Dq a() {
        Dq dq = this.f16130b.f15690b;
        I7.A(dq);
        return dq;
    }

    public final Object e() {
        switch (this.f16129a) {
            case 0:
                return this.f16130b.f15691c;
            case 1:
                return this.f16130b.f15693e;
            case 2:
                return Integer.valueOf(this.f16130b.f15695g);
            case 3:
                return this.f16130b.f15692d;
            case 4:
                Dq dq = this.f16130b.f15690b;
                I7.A(dq);
                return dq;
            default:
                return this.f16130b.a();
        }
    }
}
