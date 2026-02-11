package com.google.android.gms.internal.ads;

/* renamed from: com.google.android.gms.internal.ads.Ne  reason: case insensitive filesystem */
public final /* synthetic */ class C0788Ne implements C0899af {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f11123r;

    /* renamed from: s  reason: collision with root package name */
    public final /* synthetic */ C1761u6 f11124s;

    public /* synthetic */ C0788Ne(C1761u6 u6Var, int i6) {
        this.f11123r = i6;
        this.f11124s = u6Var;
    }

    public final void m(String str, int i6, String str2, boolean z3) {
        switch (this.f11123r) {
            case 0:
                this.f11124s.d();
                return;
            default:
                C1761u6 u6Var = this.f11124s;
                if (z3) {
                    u6Var.d();
                    return;
                }
                u6Var.c(new Ll(1, "Image Web View failed to load. Error code: " + i6 + ", Description: " + str + ", Failing URL: " + str2));
                return;
        }
    }
}
