package com.google.android.gms.internal.ads;

import B2.V;
import L1.m;
import M1.r;
import android.os.SystemClock;
import java.util.Map;

public final class Qk implements C1482nr {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f11523r = 1;

    /* renamed from: s  reason: collision with root package name */
    public final Object f11524s;

    /* renamed from: t  reason: collision with root package name */
    public final Object f11525t;

    public Qk(C1937y6 y6Var, Map map) {
        this.f11524s = map;
        this.f11525t = y6Var;
    }

    public final void A(C1350kr krVar, String str) {
        switch (this.f11523r) {
            case 0:
                Map map = (Map) this.f11524s;
                if (map.containsKey(krVar)) {
                    ((C1937y6) this.f11525t).b(((Pk) map.get(krVar)).f11404a);
                    return;
                }
                return;
            default:
                if (((Boolean) r.f3035d.f3038c.a(H7.f9959U5)).booleanValue()) {
                    if (C1350kr.RENDERER == krVar) {
                        C1740tm tmVar = (C1740tm) this.f11524s;
                        m.f2706B.j.getClass();
                        long elapsedRealtime = SystemClock.elapsedRealtime();
                        synchronized (tmVar) {
                            synchronized (tmVar.f16783i) {
                                tmVar.f16778d = elapsedRealtime;
                            }
                        }
                        return;
                    } else if (C1350kr.PRELOADED_LOADER == krVar || C1350kr.SERVER_TRANSACTION == krVar) {
                        C1740tm tmVar2 = (C1740tm) this.f11524s;
                        m.f2706B.j.getClass();
                        long elapsedRealtime2 = SystemClock.elapsedRealtime();
                        synchronized (tmVar2) {
                            synchronized (tmVar2.f16780f) {
                                tmVar2.f16775a = elapsedRealtime2;
                            }
                        }
                        C1784um umVar = (C1784um) this.f11525t;
                        ((C0841Vb) umVar.f5089b).g(new V((Object) umVar, ((C1740tm) this.f11524s).b(), 10));
                        return;
                    } else {
                        return;
                    }
                } else {
                    return;
                }
        }
    }

    public final void h(C1350kr krVar, String str) {
        switch (this.f11523r) {
            case 0:
                Map map = (Map) this.f11524s;
                if (map.containsKey(krVar)) {
                    ((C1937y6) this.f11525t).b(((Pk) map.get(krVar)).f11405b);
                    return;
                }
                return;
            default:
                if (((Boolean) r.f3035d.f3038c.a(H7.f9959U5)).booleanValue() && C1350kr.RENDERER == krVar) {
                    C1740tm tmVar = (C1740tm) this.f11524s;
                    if (tmVar.a() != 0) {
                        m.f2706B.j.getClass();
                        long elapsedRealtime = SystemClock.elapsedRealtime() - tmVar.a();
                        synchronized (tmVar) {
                            synchronized (tmVar.j) {
                                tmVar.f16779e = elapsedRealtime;
                            }
                        }
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public final void j(C1350kr krVar, String str, Throwable th) {
        switch (this.f11523r) {
            case 0:
                Map map = (Map) this.f11524s;
                if (map.containsKey(krVar)) {
                    ((C1937y6) this.f11525t).b(((Pk) map.get(krVar)).f11406c);
                    return;
                }
                return;
            default:
                if (((Boolean) r.f3035d.f3038c.a(H7.f9959U5)).booleanValue() && C1350kr.RENDERER == krVar) {
                    C1740tm tmVar = (C1740tm) this.f11524s;
                    if (tmVar.a() != 0) {
                        m.f2706B.j.getClass();
                        long elapsedRealtime = SystemClock.elapsedRealtime() - tmVar.a();
                        synchronized (tmVar) {
                            synchronized (tmVar.j) {
                                tmVar.f16779e = elapsedRealtime;
                            }
                        }
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public final void u(String str) {
        int i6 = this.f11523r;
    }

    public Qk(C1740tm tmVar, C1784um umVar) {
        this.f11524s = tmVar;
        this.f11525t = umVar;
    }

    private final void a(String str) {
    }

    private final void b(String str) {
    }
}
