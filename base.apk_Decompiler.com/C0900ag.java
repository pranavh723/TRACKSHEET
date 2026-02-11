package com.google.android.gms.internal.ads;

/* renamed from: com.google.android.gms.internal.ads.ag  reason: case insensitive filesystem */
public final /* synthetic */ class C0900ag implements Runnable {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f13254r;

    /* renamed from: s  reason: collision with root package name */
    public final /* synthetic */ C0989cg f13255s;

    public /* synthetic */ C0900ag(C0989cg cgVar, int i6) {
        this.f13254r = i6;
        this.f13255s = cgVar;
    }

    public final void run() {
        switch (this.f13254r) {
            case 0:
                C0989cg cgVar = this.f13255s;
                cgVar.f13700s.execute(new C0900ag(cgVar, 1));
                return;
            default:
                this.f13255s.j();
                return;
        }
    }
}
