package com.google.android.gms.internal.ads;

/* renamed from: com.google.android.gms.internal.ads.ea  reason: case insensitive filesystem */
public final /* synthetic */ class C1071ea implements Runnable {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f14010r;

    /* renamed from: s  reason: collision with root package name */
    public final /* synthetic */ C1203ha f14011s;

    /* renamed from: t  reason: collision with root package name */
    public final /* synthetic */ String f14012t;

    public /* synthetic */ C1071ea(C1203ha haVar, String str, int i6) {
        this.f14010r = i6;
        this.f14011s = haVar;
        this.f14012t = str;
    }

    public final void run() {
        switch (this.f14010r) {
            case 0:
                this.f14011s.f14405r.loadUrl(this.f14012t);
                return;
            case 1:
                this.f14011s.f14405r.e(this.f14012t);
                return;
            case 2:
                this.f14011s.f14405r.loadData(this.f14012t, "text/html", "UTF-8");
                return;
            default:
                this.f14011s.f14405r.loadData(this.f14012t, "text/html", "UTF-8");
                return;
        }
    }
}
