package com.google.android.gms.internal.ads;

public final class Mi implements C1461nD {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f10836a;

    /* renamed from: b  reason: collision with root package name */
    public final C0841Vb f10837b;

    public /* synthetic */ Mi(C0841Vb vb, int i6) {
        this.f10836a = i6;
        this.f10837b = vb;
    }

    public final Object e() {
        switch (this.f10836a) {
            case 0:
                C0767Ke ke = (C0767Ke) this.f10837b.f12406t;
                if (ke == null) {
                    return null;
                }
                return ke.q();
            case 1:
                C0767Ke ke2 = (C0767Ke) this.f10837b.f12406t;
                if (ke2 != null) {
                    return ke2.q();
                }
                return null;
            default:
                return (C0767Ke) this.f10837b.f12406t;
        }
    }
}
