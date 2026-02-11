package com.google.android.gms.internal.ads;

import M1.Y0;
import M1.r;

public final /* synthetic */ class Wj implements C0899af {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f12627r;

    /* renamed from: s  reason: collision with root package name */
    public final /* synthetic */ C0949bk f12628s;

    /* renamed from: t  reason: collision with root package name */
    public final /* synthetic */ C0767Ke f12629t;

    /* renamed from: u  reason: collision with root package name */
    public final /* synthetic */ C1761u6 f12630u;

    public /* synthetic */ Wj(C0949bk bkVar, C0767Ke ke, C1761u6 u6Var, int i6) {
        this.f12627r = i6;
        this.f12628s = bkVar;
        this.f12629t = ke;
        this.f12630u = u6Var;
    }

    public final void m(String str, int i6, String str2, boolean z3) {
        switch (this.f12627r) {
            case 0:
                boolean booleanValue = ((Boolean) r.f3035d.f3038c.a(H7.f9964V3)).booleanValue();
                C1761u6 u6Var = this.f12630u;
                C0949bk bkVar = this.f12628s;
                C0767Ke ke = this.f12629t;
                if (!booleanValue) {
                    Y0 y02 = bkVar.f13537a.f9371a;
                    if (!(y02 == null || ke.o() == null)) {
                        ke.o().e4(y02);
                    }
                    u6Var.d();
                    return;
                } else if (z3) {
                    Y0 y03 = bkVar.f13537a.f9371a;
                    if (!(y03 == null || ke.o() == null)) {
                        ke.o().e4(y03);
                    }
                    u6Var.d();
                    return;
                } else {
                    u6Var.c(new Ll(1, "Native Video WebView failed to load. Error code: " + i6 + ", Description: " + str + ", Failing URL: " + str2));
                    return;
                }
            default:
                C1761u6 u6Var2 = this.f12630u;
                if (z3) {
                    C0949bk bkVar2 = this.f12628s;
                    if (bkVar2.f13537a.f9371a != null) {
                        C0767Ke ke2 = this.f12629t;
                        if (ke2.o() != null) {
                            ke2.o().e4(bkVar2.f13537a.f9371a);
                        }
                    }
                    u6Var2.d();
                    return;
                }
                u6Var2.c(new Ll(1, "Html video Web View failed to load. Error code: " + i6 + ", Description: " + str + ", Failing URL: " + str2));
                return;
        }
    }
}
