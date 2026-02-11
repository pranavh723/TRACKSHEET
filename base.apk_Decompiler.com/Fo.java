package com.google.android.gms.internal.ads;

import M1.h1;
import M1.r;
import android.os.Bundle;

public final class Fo implements C1612qp {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f9679a;

    /* renamed from: b  reason: collision with root package name */
    public final Object f9680b;

    /* renamed from: c  reason: collision with root package name */
    public final boolean f9681c;

    public /* synthetic */ Fo(int i6, Object obj, boolean z3) {
        this.f9679a = i6;
        this.f9680b = obj;
        this.f9681c = z3;
    }

    public final /* synthetic */ void k(Object obj) {
        switch (this.f9679a) {
            case 0:
                return;
            case 1:
                ((C1384lh) obj).f15078b.putString("gct", (String) this.f9680b);
                return;
            default:
                return;
        }
    }

    public final void p(Object obj) {
        switch (this.f9679a) {
            case 0:
                C1384lh lhVar = (C1384lh) obj;
                String str = (String) this.f9680b;
                if (str != null) {
                    Bundle d6 = J7.d(lhVar.f15077a, "pii");
                    d6.putString("afai", str);
                    d6.putBoolean("is_afai_lat", this.f9681c);
                    return;
                }
                return;
            case 1:
                Bundle bundle = ((C1384lh) obj).f15077a;
                bundle.putString("gct", (String) this.f9680b);
                if (this.f9681c) {
                    bundle.putString("de", "1");
                    return;
                }
                return;
            default:
                Bundle bundle2 = ((C1384lh) obj).f15077a;
                if (((Boolean) r.f3035d.f3038c.a(H7.f10050i5)).booleanValue()) {
                    bundle2.putBoolean("app_switched", this.f9681c);
                }
                h1 h1Var = (h1) this.f9680b;
                if (h1Var != null) {
                    int i6 = h1Var.f3001r;
                    if (i6 == 1) {
                        bundle2.putString("avo", "p");
                        return;
                    } else if (i6 == 2) {
                        bundle2.putString("avo", "l");
                        return;
                    } else {
                        return;
                    }
                } else {
                    return;
                }
        }
    }

    private final /* synthetic */ void a(Object obj) {
    }

    private final /* synthetic */ void b(Object obj) {
    }
}
