package com.google.android.gms.internal.ads;

import L5.m;
import N0.h;
import P1.F;
import Q1.j;
import android.os.RemoteException;
import java.util.Map;

/* renamed from: com.google.android.gms.internal.ads.ma  reason: case insensitive filesystem */
public final class C1421ma implements C1852w9 {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f15197r = 0;

    /* renamed from: s  reason: collision with root package name */
    public final Object f15198s;

    /* renamed from: t  reason: collision with root package name */
    public final Object f15199t;

    /* renamed from: u  reason: collision with root package name */
    public final Object f15200u;

    public C1421ma(m mVar, C1203ha haVar, h hVar) {
        this.f15198s = haVar;
        this.f15199t = hVar;
        this.f15200u = mVar;
    }

    public final void b(Object obj, Map map) {
        switch (this.f15197r) {
            case 0:
                C1684sa saVar = (C1684sa) obj;
                F.m("loadJavascriptEngine > /requestReload handler: Trying to acquire lock");
                synchronized (((m) this.f15200u).f2836g) {
                    try {
                        F.m("loadJavascriptEngine > /requestReload handler: Lock acquired");
                        j.h("JS Engine is requesting an update");
                        if (((m) this.f15200u).f2831b == 0) {
                            j.h("Starting reload.");
                            m mVar = (m) this.f15200u;
                            mVar.f2831b = 2;
                            mVar.m();
                        }
                        ((C1203ha) this.f15198s).p("/requestReload", (C1421ma) ((h) this.f15199t).f3354r);
                    } catch (Throwable th) {
                        while (true) {
                            throw th;
                            break;
                        }
                    }
                }
                F.m("loadJavascriptEngine > /requestReload handler: Lock released");
                return;
            default:
                String str = (String) map.get("asset");
                try {
                    ((C0885a9) this.f15198s).Z1((W8) ((C1329kD) this.f15200u).e(), str);
                    return;
                } catch (RemoteException e4) {
                    j.j("Failed to call onCustomClick for asset " + str + ".", e4);
                    return;
                }
        }
    }

    public C1421ma(C1737tj tjVar, C1562pj pjVar, C1563pk pkVar, C1329kD kDVar) {
        this.f15198s = (C0885a9) tjVar.f16768g.get(pjVar.a());
        this.f15199t = pkVar;
        this.f15200u = kDVar;
    }
}
