package com.google.android.gms.internal.ads;

import H2.h;
import M1.C0171w0;
import M1.r;
import P1.H;
import android.os.Bundle;

/* renamed from: com.google.android.gms.internal.ads.sm  reason: case insensitive filesystem */
public final class C1696sm implements Lh, C1911xh {

    /* renamed from: t  reason: collision with root package name */
    public static final Object f16552t = new Object();

    /* renamed from: u  reason: collision with root package name */
    public static int f16553u;

    /* renamed from: r  reason: collision with root package name */
    public final H f16554r;

    /* renamed from: s  reason: collision with root package name */
    public final C1828vm f16555s;

    public C1696sm(C1828vm vmVar, H h6) {
        this.f16555s = vmVar;
        this.f16554r = h6;
    }

    public final void O(C0171w0 w0Var) {
        a(false);
    }

    public final void a(boolean z3) {
        int i6;
        int intValue;
        D7 d7 = H7.f9959U5;
        r rVar = r.f3035d;
        if (((Boolean) rVar.f3038c.a(d7)).booleanValue() && !this.f16554r.k()) {
            Object obj = f16552t;
            synchronized (obj) {
                i6 = f16553u;
                intValue = ((Integer) rVar.f3038c.a(H7.f9966V5)).intValue();
            }
            if (i6 < intValue) {
                C1828vm vmVar = this.f16555s;
                C1306jr a6 = vmVar.f17274d.a(new Bundle());
                a6.a(new C1575pw(0, a6, new h(vmVar, z3)), C0724Ed.f9487g);
                synchronized (obj) {
                    f16553u++;
                }
            }
        }
    }

    public final void j0() {
        a(true);
    }
}
