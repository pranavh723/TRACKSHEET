package com.google.android.gms.internal.ads;

import L1.m;
import M1.r;
import P1.H;
import android.os.SystemClock;
import java.util.ArrayList;
import java.util.HashMap;

/* renamed from: com.google.android.gms.internal.ads.dl  reason: case insensitive filesystem */
public final class C1039dl {

    /* renamed from: a  reason: collision with root package name */
    public final H f13917a;

    /* renamed from: b  reason: collision with root package name */
    public final ArrayList f13918b = new ArrayList();

    /* renamed from: c  reason: collision with root package name */
    public boolean f13919c = false;

    /* renamed from: d  reason: collision with root package name */
    public boolean f13920d = false;

    /* renamed from: e  reason: collision with root package name */
    public final String f13921e;

    /* renamed from: f  reason: collision with root package name */
    public final C0950bl f13922f;

    public C1039dl(String str, C0950bl blVar) {
        this.f13921e = str;
        this.f13922f = blVar;
        this.f13917a = m.f2706B.f2714g.d();
    }

    public final synchronized void a(String str, String str2) {
        if (((Boolean) r.f3035d.f3038c.a(H7.f10000b2)).booleanValue()) {
            HashMap e4 = e();
            e4.put("action", "adapter_init_finished");
            e4.put("ancn", str);
            e4.put("rqe", str2);
            this.f13918b.add(e4);
        }
    }

    public final synchronized void b(String str) {
        if (((Boolean) r.f3035d.f3038c.a(H7.f10000b2)).booleanValue()) {
            HashMap e4 = e();
            e4.put("action", "adapter_init_started");
            e4.put("ancn", str);
            this.f13918b.add(e4);
        }
    }

    public final synchronized void c(String str) {
        if (((Boolean) r.f3035d.f3038c.a(H7.f10000b2)).booleanValue()) {
            HashMap e4 = e();
            e4.put("action", "adapter_init_finished");
            e4.put("ancn", str);
            this.f13918b.add(e4);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0030, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized void d() {
        /*
            r3 = this;
            monitor-enter(r3)
            com.google.android.gms.internal.ads.D7 r0 = com.google.android.gms.internal.ads.H7.f10000b2     // Catch:{ all -> 0x002d }
            M1.r r1 = M1.r.f3035d     // Catch:{ all -> 0x002d }
            com.google.android.gms.internal.ads.F7 r1 = r1.f3038c     // Catch:{ all -> 0x002d }
            java.lang.Object r0 = r1.a(r0)     // Catch:{ all -> 0x002d }
            java.lang.Boolean r0 = (java.lang.Boolean) r0     // Catch:{ all -> 0x002d }
            boolean r0 = r0.booleanValue()     // Catch:{ all -> 0x002d }
            if (r0 != 0) goto L_0x0014
            goto L_0x002f
        L_0x0014:
            boolean r0 = r3.f13919c     // Catch:{ all -> 0x002d }
            if (r0 != 0) goto L_0x002f
            java.util.HashMap r0 = r3.e()     // Catch:{ all -> 0x002d }
            java.lang.String r1 = "action"
            java.lang.String r2 = "init_started"
            r0.put(r1, r2)     // Catch:{ all -> 0x002d }
            java.util.ArrayList r1 = r3.f13918b     // Catch:{ all -> 0x002d }
            r1.add(r0)     // Catch:{ all -> 0x002d }
            r0 = 1
            r3.f13919c = r0     // Catch:{ all -> 0x002d }
            monitor-exit(r3)
            return
        L_0x002d:
            r0 = move-exception
            goto L_0x0031
        L_0x002f:
            monitor-exit(r3)
            return
        L_0x0031:
            monitor-exit(r3)     // Catch:{ all -> 0x002d }
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C1039dl.d():void");
    }

    public final HashMap e() {
        String str;
        C0950bl blVar = this.f13922f;
        blVar.getClass();
        HashMap hashMap = new HashMap(blVar.f13545a);
        m.f2706B.j.getClass();
        hashMap.put("tms", Long.toString(SystemClock.elapsedRealtime(), 10));
        if (this.f13917a.k()) {
            str = "";
        } else {
            str = this.f13921e;
        }
        hashMap.put("tid", str);
        return hashMap;
    }
}
