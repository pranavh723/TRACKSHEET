package com.google.android.gms.internal.ads;

import y0.C2940c;

/* renamed from: com.google.android.gms.internal.ads.Vf  reason: case insensitive filesystem */
public final /* synthetic */ class C0845Vf implements Runnable {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f12433r;

    /* renamed from: s  reason: collision with root package name */
    public final /* synthetic */ Qr f12434s;

    /* renamed from: t  reason: collision with root package name */
    public final /* synthetic */ String f12435t;

    /* renamed from: u  reason: collision with root package name */
    public final /* synthetic */ C2940c f12436u;

    public /* synthetic */ C0845Vf(Qr qr, String str, C2940c cVar, int i6) {
        this.f12433r = i6;
        this.f12434s = qr;
        this.f12435t = str;
        this.f12436u = cVar;
    }

    public final void run() {
        switch (this.f12433r) {
            case 0:
                this.f12434s.b(this.f12435t, this.f12436u, (C1745tr) null);
                return;
            default:
                this.f12434s.a(this.f12435t, this.f12436u);
                return;
        }
    }
}
