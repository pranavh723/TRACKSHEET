package com.google.android.gms.internal.ads;

import M1.r;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;

public final class Yk {

    /* renamed from: a  reason: collision with root package name */
    public final C0950bl f12929a;

    /* renamed from: b  reason: collision with root package name */
    public final C1838vw f12930b;

    /* renamed from: c  reason: collision with root package name */
    public final HashMap f12931c;

    public Yk(C0950bl blVar, C1838vw vwVar) {
        this.f12929a = blVar;
        blVar.getClass();
        this.f12931c = new HashMap(blVar.f13545a);
        this.f12930b = vwVar;
    }

    public final C0841Vb a() {
        C0841Vb vb = new C0841Vb(this);
        ((ConcurrentHashMap) vb.f12405s).putAll(this.f12931c);
        return vb;
    }

    public final void b() {
        if (((Boolean) r.f3035d.f3038c.a(H7.ob)).booleanValue()) {
            C0841Vb a6 = a();
            a6.l("action", "pecr");
            a6.s();
        }
    }
}
