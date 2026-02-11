package com.google.android.gms.internal.ads;

public final class Lu extends Mu {

    /* renamed from: t  reason: collision with root package name */
    public final transient int f10746t;

    /* renamed from: u  reason: collision with root package name */
    public final transient int f10747u;

    /* renamed from: v  reason: collision with root package name */
    public final /* synthetic */ Mu f10748v;

    public Lu(Mu mu, int i6, int i7) {
        this.f10748v = mu;
        this.f10746t = i6;
        this.f10747u = i7;
    }

    public final int c() {
        return this.f10748v.f() + this.f10746t + this.f10747u;
    }

    public final int f() {
        return this.f10748v.f() + this.f10746t;
    }

    public final Object get(int i6) {
        I7.i(i6, this.f10747u);
        return this.f10748v.get(i6 + this.f10746t);
    }

    public final boolean j() {
        return true;
    }

    public final Object[] k() {
        return this.f10748v.k();
    }

    /* renamed from: l */
    public final Mu subList(int i6, int i7) {
        I7.Q(i6, i7, this.f10747u);
        int i8 = this.f10746t;
        return this.f10748v.subList(i6 + i8, i7 + i8);
    }

    public final int size() {
        return this.f10747u;
    }
}
