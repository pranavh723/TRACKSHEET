package com.google.android.gms.internal.ads;

import L5.m;
import P1.F;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: com.google.android.gms.internal.ads.la  reason: case insensitive filesystem */
public final class C1377la implements C1852w9 {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ long f15050r;

    /* renamed from: s  reason: collision with root package name */
    public final /* synthetic */ C1640ra f15051s;

    /* renamed from: t  reason: collision with root package name */
    public final /* synthetic */ C1203ha f15052t;

    /* renamed from: u  reason: collision with root package name */
    public final /* synthetic */ m f15053u;

    public C1377la(m mVar, long j, C1640ra raVar, C1203ha haVar) {
        this.f15050r = j;
        this.f15051s = raVar;
        this.f15052t = haVar;
        this.f15053u = mVar;
    }

    public final void b(Object obj, Map map) {
        C1684sa saVar = (C1684sa) obj;
        L1.m.f2706B.j.getClass();
        long currentTimeMillis = System.currentTimeMillis() - this.f15050r;
        F.m("onGmsg /jsLoaded. JsLoaded latency is " + currentTimeMillis + " ms.");
        F.m("loadJavascriptEngine > /jsLoaded handler: Trying to acquire lock");
        synchronized (this.f15053u.f2836g) {
            F.m("loadJavascriptEngine > /jsLoaded handler: Lock acquired");
            if (((AtomicInteger) this.f15051s.f5089b).get() != -1) {
                if (((AtomicInteger) this.f15051s.f5089b).get() != 1) {
                    this.f15053u.f2831b = 0;
                    C1203ha haVar = this.f15052t;
                    haVar.b("/log", C1808v9.f17170g);
                    haVar.b("/result", C1808v9.f17177o);
                    C1640ra raVar = this.f15051s;
                    ((C0731Fd) raVar.f5088a).b(this.f15052t);
                    this.f15053u.f2837h = this.f15051s;
                    F.m("Successfully loaded JS Engine.");
                    F.m("loadJavascriptEngine > /jsLoaded handler: Lock released");
                    return;
                }
            }
            F.m("loadJavascriptEngine > /jsLoaded handler: Lock released, the promise is already settled");
        }
    }
}
