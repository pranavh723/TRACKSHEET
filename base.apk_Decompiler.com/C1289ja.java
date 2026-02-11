package com.google.android.gms.internal.ads;

/* renamed from: com.google.android.gms.internal.ads.ja  reason: case insensitive filesystem */
public final /* synthetic */ class C1289ja implements Runnable {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f14683r;

    /* renamed from: s  reason: collision with root package name */
    public final /* synthetic */ C1203ha f14684s;

    public /* synthetic */ C1289ja(C1203ha haVar, int i6) {
        this.f14683r = i6;
        this.f14684s = haVar;
    }

    public final void run() {
        switch (this.f14683r) {
            case 0:
                this.f14684s.r();
                return;
            case 1:
                this.f14684s.r();
                return;
            default:
                C1720t9 t9Var = C1808v9.f17177o;
                C1203ha haVar = this.f14684s;
                haVar.p("/result", t9Var);
                haVar.r();
                return;
        }
    }
}
