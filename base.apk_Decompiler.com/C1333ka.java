package com.google.android.gms.internal.ads;

import L5.m;
import M1.r;
import P1.F;
import java.util.ArrayList;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: com.google.android.gms.internal.ads.ka  reason: case insensitive filesystem */
public final /* synthetic */ class C1333ka implements Runnable {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f14818r;

    /* renamed from: s  reason: collision with root package name */
    public final /* synthetic */ C1640ra f14819s;

    /* renamed from: t  reason: collision with root package name */
    public final /* synthetic */ C1203ha f14820t;

    /* renamed from: u  reason: collision with root package name */
    public final /* synthetic */ ArrayList f14821u;

    /* renamed from: v  reason: collision with root package name */
    public final /* synthetic */ long f14822v;

    /* renamed from: w  reason: collision with root package name */
    public final /* synthetic */ m f14823w;

    public /* synthetic */ C1333ka(m mVar, C1640ra raVar, C1203ha haVar, ArrayList arrayList, long j, int i6) {
        this.f14818r = i6;
        this.f14823w = mVar;
        this.f14819s = raVar;
        this.f14820t = haVar;
        this.f14821u = arrayList;
        this.f14822v = j;
    }

    public final void run() {
        String str;
        switch (this.f14818r) {
            case 0:
                m mVar = this.f14823w;
                C1640ra raVar = this.f14819s;
                C1203ha haVar = this.f14820t;
                ArrayList arrayList = this.f14821u;
                long j = this.f14822v;
                F.m("loadJavascriptEngine > newEngine.setLoadedListener(postDelayed): Trying to acquire lock");
                synchronized (mVar.f2836g) {
                    try {
                        F.m("loadJavascriptEngine > newEngine.setLoadedListener(postDelayed): Lock acquired");
                        if (((AtomicInteger) raVar.f5089b).get() != -1) {
                            if (((AtomicInteger) raVar.f5089b).get() != 1) {
                                D7 d7 = H7.w7;
                                r rVar = r.f3035d;
                                if (((Boolean) rVar.f3038c.a(d7)).booleanValue()) {
                                    raVar.j("SdkJavascriptFactory.loadJavascriptEngine.setLoadedListener", new TimeoutException("Unable to receive /jsLoaded GMSG."));
                                } else {
                                    raVar.i();
                                }
                                C0724Ed.f9486f.execute(new C1289ja(haVar, 0));
                                String valueOf = String.valueOf(rVar.f3038c.a(H7.f9997b));
                                int i6 = ((AtomicInteger) raVar.f5089b).get();
                                int i7 = mVar.f2831b;
                                String valueOf2 = String.valueOf(arrayList.get(0));
                                L1.m.f2706B.j.getClass();
                                long currentTimeMillis = System.currentTimeMillis() - j;
                                F.m("Could not receive /jsLoaded in " + valueOf + " ms. JS engine session reference status(onEngLoadedTimeout) is " + i6 + ". Update status(onEngLoadedTimeout) is " + i7 + ". LoadNewJavascriptEngine(onEngLoadedTimeout) latency is " + valueOf2 + " ms. Total latency(onEngLoadedTimeout) is " + currentTimeMillis + " ms. Rejecting.");
                                F.m("loadJavascriptEngine > newEngine.setLoadedListener(postDelayed): Lock released");
                                return;
                            }
                        }
                        F.m("loadJavascriptEngine > newEngine.setLoadedListener(postDelayed): Lock released, the promise is already settled");
                        return;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            default:
                F.m("loadJavascriptEngine > ADMOB_UI_HANDLER.postDelayed: Trying to acquire lock");
                synchronized (this.f14823w.f2836g) {
                    try {
                        F.m("loadJavascriptEngine > ADMOB_UI_HANDLER.postDelayed: Lock acquired");
                        if (((AtomicInteger) this.f14819s.f5089b).get() != -1) {
                            if (((AtomicInteger) this.f14819s.f5089b).get() != 1) {
                                D7 d72 = H7.w7;
                                r rVar2 = r.f3035d;
                                if (((Boolean) rVar2.f3038c.a(d72)).booleanValue()) {
                                    this.f14819s.j("SdkJavascriptFactory.loadJavascriptEngine.Runnable", new TimeoutException("Unable to fully load JS engine."));
                                } else {
                                    this.f14819s.i();
                                }
                                C0724Ed.f9486f.execute(new C1289ja(this.f14820t, 1));
                                String valueOf3 = String.valueOf(rVar2.f3038c.a(H7.f10004c));
                                int i8 = ((AtomicInteger) this.f14819s.f5089b).get();
                                int i9 = this.f14823w.f2831b;
                                if (this.f14821u.isEmpty()) {
                                    str = ". Still waiting for the engine to be loaded";
                                } else {
                                    str = ". While waiting for the /jsLoaded gmsg, observed the loadNewJavascriptEngine latency is ".concat(String.valueOf(this.f14821u.get(0)));
                                }
                                L1.m.f2706B.j.getClass();
                                long currentTimeMillis2 = System.currentTimeMillis() - this.f14822v;
                                F.m("Could not finish the full JS engine loading in " + valueOf3 + " ms. JS engine session reference status(fullLoadTimeout) is " + i8 + ". Update status(fullLoadTimeout) is " + i9 + str + " ms. Total latency(fullLoadTimeout) is " + currentTimeMillis2 + " ms at timeout. Rejecting.");
                                F.m("loadJavascriptEngine > ADMOB_UI_HANDLER.postDelayed: Lock released");
                                return;
                            }
                        }
                        F.m("loadJavascriptEngine > ADMOB_UI_HANDLER.postDelayed: Lock released, the promise is already settled");
                        return;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
        }
    }
}
