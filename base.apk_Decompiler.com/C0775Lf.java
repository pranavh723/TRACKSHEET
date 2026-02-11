package com.google.android.gms.internal.ads;

/* renamed from: com.google.android.gms.internal.ads.Lf  reason: case insensitive filesystem */
public final class C0775Lf implements C1461nD {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f10692a;

    /* renamed from: b  reason: collision with root package name */
    public final Cif f10693b;

    public /* synthetic */ C0775Lf(Cif ifVar, int i6) {
        this.f10692a = i6;
        this.f10693b = ifVar;
    }

    public final /* bridge */ /* synthetic */ Object e() {
        switch (this.f10692a) {
            case 0:
                return new C0768Kf(this.f10693b.a(), 0);
            default:
                return new C0768Kf(this.f10693b.a(), 1);
        }
    }
}
