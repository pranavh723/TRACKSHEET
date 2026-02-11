package com.google.android.gms.internal.ads;

import M1.r;
import P1.F;
import Q1.j;
import java.util.concurrent.ConcurrentHashMap;

public final /* synthetic */ class Xk implements Runnable {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f12737r;

    /* renamed from: s  reason: collision with root package name */
    public final /* synthetic */ C0841Vb f12738s;

    public /* synthetic */ Xk(C0841Vb vb, int i6) {
        this.f12737r = i6;
        this.f12738s = vb;
    }

    public final void run() {
        switch (this.f12737r) {
            case 0:
                C0841Vb vb = this.f12738s;
                ((Yk) vb.f12406t).f12929a.b((ConcurrentHashMap) vb.f12405s, false);
                return;
            case 1:
                C0841Vb vb2 = this.f12738s;
                ((Yk) vb2.f12406t).f12929a.b((ConcurrentHashMap) vb2.f12405s, true);
                return;
            default:
                C0841Vb vb3 = this.f12738s;
                C0950bl blVar = ((Yk) vb3.f12406t).f12929a;
                ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) vb3.f12405s;
                blVar.getClass();
                if (concurrentHashMap.isEmpty()) {
                    j.d("Empty paramMap.");
                    return;
                }
                blVar.a(concurrentHashMap);
                String a6 = blVar.f13550f.a(concurrentHashMap);
                F.m(a6);
                if (((Boolean) r.f3035d.f3038c.a(H7.Nc)).booleanValue() || blVar.f13549e) {
                    blVar.f13547c.execute(new C0994cl(blVar, a6, 1));
                    return;
                }
                return;
        }
    }
}
