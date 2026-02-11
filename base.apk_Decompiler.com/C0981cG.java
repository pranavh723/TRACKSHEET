package com.google.android.gms.internal.ads;

/* renamed from: com.google.android.gms.internal.ads.cG  reason: case insensitive filesystem */
public final class C0981cG implements OG {

    /* renamed from: a  reason: collision with root package name */
    public final OG f13660a;

    /* renamed from: b  reason: collision with root package name */
    public final C0707Ca f13661b;

    public C0981cG(OG og, C0707Ca ca) {
        this.f13660a = og;
        this.f13661b = ca;
    }

    public final int a(int i6) {
        return this.f13660a.a(i6);
    }

    public final int b(int i6) {
        return this.f13660a.b(i6);
    }

    public final WG c() {
        return this.f13661b.f9130d[this.f13660a.e()];
    }

    public final int e() {
        return this.f13660a.e();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0981cG)) {
            return false;
        }
        C0981cG cGVar = (C0981cG) obj;
        if (!this.f13660a.equals(cGVar.f13660a) || !this.f13661b.equals(cGVar.f13661b)) {
            return false;
        }
        return true;
    }

    public final C0707Ca f() {
        return this.f13661b;
    }

    public final int h() {
        return this.f13660a.h();
    }

    public final int hashCode() {
        return this.f13660a.hashCode() + ((this.f13661b.hashCode() + 527) * 31);
    }

    public final WG y(int i6) {
        return this.f13661b.f9130d[this.f13660a.a(i6)];
    }
}
