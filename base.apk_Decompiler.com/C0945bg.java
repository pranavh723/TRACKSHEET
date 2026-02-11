package com.google.android.gms.internal.ads;

/* renamed from: com.google.android.gms.internal.ads.bg  reason: case insensitive filesystem */
public final /* synthetic */ class C0945bg implements Runnable {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f13509r;

    /* renamed from: s  reason: collision with root package name */
    public final /* synthetic */ C0989cg f13510s;

    /* renamed from: t  reason: collision with root package name */
    public final /* synthetic */ int f13511t;

    /* renamed from: u  reason: collision with root package name */
    public final /* synthetic */ int f13512u;

    public /* synthetic */ C0945bg(C0989cg cgVar, int i6, int i7, int i8) {
        this.f13509r = i8;
        this.f13510s = cgVar;
        this.f13511t = i6;
        this.f13512u = i7;
    }

    public final void run() {
        switch (this.f13509r) {
            case 0:
                int i6 = this.f13511t;
                int i7 = this.f13512u;
                C0989cg cgVar = this.f13510s;
                cgVar.f13700s.execute(new C0945bg(cgVar, i6, i7, 1));
                return;
            default:
                this.f13510s.k(this.f13511t - 1, this.f13512u);
                return;
        }
    }
}
