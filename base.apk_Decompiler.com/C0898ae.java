package com.google.android.gms.internal.ads;

/* renamed from: com.google.android.gms.internal.ads.ae  reason: case insensitive filesystem */
public final /* synthetic */ class C0898ae implements Runnable {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f13250r;

    /* renamed from: s  reason: collision with root package name */
    public final /* synthetic */ boolean f13251s;

    /* renamed from: t  reason: collision with root package name */
    public final /* synthetic */ long f13252t;

    /* renamed from: u  reason: collision with root package name */
    public final /* synthetic */ Object f13253u;

    public /* synthetic */ C0898ae(Object obj, boolean z3, long j, int i6) {
        this.f13250r = i6;
        this.f13253u = obj;
        this.f13251s = z3;
        this.f13252t = j;
    }

    public final void run() {
        switch (this.f13250r) {
            case 0:
                ((C0987ce) this.f13253u).f13684t.f0(this.f13252t, this.f13251s);
                return;
            case 1:
                ((C0767Ke) this.f13253u).f0(this.f13252t, this.f13251s);
                return;
            default:
                ((C0865Ye) this.f13253u).f12912r.f0(this.f13252t, this.f13251s);
                return;
        }
    }
}
