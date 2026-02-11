package com.google.android.gms.internal.ads;

/* renamed from: com.google.android.gms.internal.ads.hj  reason: case insensitive filesystem */
public final /* synthetic */ class C1212hj implements Runnable {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f14428r;

    /* renamed from: s  reason: collision with root package name */
    public final /* synthetic */ C1386lj f14429s;

    /* renamed from: t  reason: collision with root package name */
    public final /* synthetic */ E5 f14430t;

    public /* synthetic */ C1212hj(C1386lj ljVar, Ij ij, int i6) {
        this.f14428r = i6;
        switch (i6) {
            case 1:
                this.f14429s = ljVar;
                this.f14430t = (E5) ij;
                return;
            default:
                this.f14429s = ljVar;
                this.f14430t = (E5) ij;
                return;
        }
    }

    /* JADX WARNING: type inference failed for: r0v1, types: [com.google.android.gms.internal.ads.Ij, com.google.android.gms.internal.ads.E5] */
    /* JADX WARNING: type inference failed for: r0v2, types: [com.google.android.gms.internal.ads.Ij, com.google.android.gms.internal.ads.E5] */
    public final void run() {
        switch (this.f14428r) {
            case 0:
                this.f14429s.n(this.f14430t);
                return;
            default:
                this.f14429s.p(this.f14430t);
                return;
        }
    }
}
