package com.google.android.gms.internal.ads;

/* renamed from: com.google.android.gms.internal.ads.Qe  reason: case insensitive filesystem */
public final /* synthetic */ class C0809Qe implements Runnable {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f11517r;

    /* renamed from: s  reason: collision with root package name */
    public final /* synthetic */ C0837Ue f11518s;

    public /* synthetic */ C0809Qe(C0837Ue ue, int i6) {
        this.f11517r = i6;
        this.f11518s = ue;
    }

    public final void run() {
        switch (this.f11517r) {
            case 0:
                this.f11518s.destroy();
                return;
            case 1:
                C0809Qe.super.loadUrl("about:blank");
                return;
            default:
                C0809Qe.super.destroy();
                return;
        }
    }
}
