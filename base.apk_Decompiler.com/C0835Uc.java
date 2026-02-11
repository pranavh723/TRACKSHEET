package com.google.android.gms.internal.ads;

import Q1.a;
import android.content.Context;
import f2.f;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import o2.C2503b;

/* renamed from: com.google.android.gms.internal.ads.Uc  reason: case insensitive filesystem */
public final class C0835Uc implements C0849Wc {

    /* renamed from: l  reason: collision with root package name */
    public static final List f12173l = Collections.synchronizedList(new ArrayList());

    /* renamed from: a  reason: collision with root package name */
    public final C1855wC f12174a;

    /* renamed from: b  reason: collision with root package name */
    public final LinkedHashMap f12175b;

    /* renamed from: c  reason: collision with root package name */
    public final ArrayList f12176c = new ArrayList();

    /* renamed from: d  reason: collision with root package name */
    public final ArrayList f12177d = new ArrayList();

    /* renamed from: e  reason: collision with root package name */
    public final Context f12178e;

    /* renamed from: f  reason: collision with root package name */
    public boolean f12179f;

    /* renamed from: g  reason: collision with root package name */
    public final C0842Vc f12180g;

    /* renamed from: h  reason: collision with root package name */
    public final Object f12181h = new Object();

    /* renamed from: i  reason: collision with root package name */
    public final HashSet f12182i = new HashSet();
    public boolean j = false;

    /* renamed from: k  reason: collision with root package name */
    public boolean f12183k = false;

    public C0835Uc(Context context, a aVar, C0842Vc vc, String str) {
        this.f12178e = context.getApplicationContext() != null ? context.getApplicationContext() : context;
        this.f12175b = new LinkedHashMap();
        this.f12180g = vc;
        for (String lowerCase : vc.f12411v) {
            this.f12182i.add(lowerCase.toLowerCase(Locale.ENGLISH));
        }
        this.f12182i.remove("cookie".toLowerCase(Locale.ENGLISH));
        C1855wC w6 = ZC.w();
        w6.d();
        ZC.K((ZC) w6.f17338s, 9);
        w6.d();
        ZC.J((ZC) w6.f17338s, str);
        w6.d();
        ZC.H((ZC) w6.f17338s, str);
        C1899xC w7 = C1943yC.w();
        String str2 = this.f12180g.f12407r;
        if (str2 != null) {
            w7.d();
            C1943yC.x((C1943yC) w7.f17338s, str2);
        }
        w6.d();
        ZC.G((ZC) w6.f17338s, (C1943yC) w7.b());
        TC w8 = UC.w();
        boolean e4 = C2503b.a(this.f12178e).e();
        w8.d();
        UC.z((UC) w8.f17338s, e4);
        String str3 = aVar.f5011r;
        if (str3 != null) {
            w8.d();
            UC.x((UC) w8.f17338s, str3);
        }
        f fVar = f.f19415b;
        Context context2 = this.f12178e;
        fVar.getClass();
        long a6 = (long) f.a(context2);
        if (a6 > 0) {
            w8.d();
            UC.y((UC) w8.f17338s, a6);
        }
        w6.d();
        ZC.F((ZC) w6.f17338s, (UC) w8.b());
        this.f12174a = w6;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:13:0x002b, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void a(java.lang.String r8, java.util.Map r9, int r10) {
        /*
            r7 = this;
            java.lang.Object r0 = r7.f12181h
            monitor-enter(r0)
            r1 = 1
            r2 = 3
            if (r10 != r2) goto L_0x000d
            r7.f12183k = r1     // Catch:{ all -> 0x000a }
            goto L_0x000d
        L_0x000a:
            r8 = move-exception
            goto L_0x0108
        L_0x000d:
            java.util.LinkedHashMap r3 = r7.f12175b     // Catch:{ all -> 0x000a }
            boolean r3 = r3.containsKey(r8)     // Catch:{ all -> 0x000a }
            r4 = 4
            if (r3 == 0) goto L_0x002c
            if (r10 != r2) goto L_0x002a
            java.util.LinkedHashMap r9 = r7.f12175b     // Catch:{ all -> 0x000a }
            java.lang.Object r8 = r9.get(r8)     // Catch:{ all -> 0x000a }
            com.google.android.gms.internal.ads.RC r8 = (com.google.android.gms.internal.ads.RC) r8     // Catch:{ all -> 0x000a }
            r8.d()     // Catch:{ all -> 0x000a }
            com.google.android.gms.internal.ads.yB r8 = r8.f17338s     // Catch:{ all -> 0x000a }
            com.google.android.gms.internal.ads.SC r8 = (com.google.android.gms.internal.ads.SC) r8     // Catch:{ all -> 0x000a }
            com.google.android.gms.internal.ads.SC.D(r8, r4)     // Catch:{ all -> 0x000a }
        L_0x002a:
            monitor-exit(r0)     // Catch:{ all -> 0x000a }
            return
        L_0x002c:
            com.google.android.gms.internal.ads.RC r3 = com.google.android.gms.internal.ads.SC.x()     // Catch:{ all -> 0x000a }
            if (r10 == 0) goto L_0x0040
            r5 = 2
            if (r10 == r1) goto L_0x003f
            if (r10 == r5) goto L_0x003d
            if (r10 == r2) goto L_0x003b
            r1 = 0
            goto L_0x0040
        L_0x003b:
            r1 = r4
            goto L_0x0040
        L_0x003d:
            r1 = r2
            goto L_0x0040
        L_0x003f:
            r1 = r5
        L_0x0040:
            if (r1 == 0) goto L_0x004c
            r3.d()     // Catch:{ all -> 0x000a }
            com.google.android.gms.internal.ads.yB r10 = r3.f17338s     // Catch:{ all -> 0x000a }
            com.google.android.gms.internal.ads.SC r10 = (com.google.android.gms.internal.ads.SC) r10     // Catch:{ all -> 0x000a }
            com.google.android.gms.internal.ads.SC.D(r10, r1)     // Catch:{ all -> 0x000a }
        L_0x004c:
            java.util.LinkedHashMap r10 = r7.f12175b     // Catch:{ all -> 0x000a }
            int r10 = r10.size()     // Catch:{ all -> 0x000a }
            r3.d()     // Catch:{ all -> 0x000a }
            com.google.android.gms.internal.ads.yB r1 = r3.f17338s     // Catch:{ all -> 0x000a }
            com.google.android.gms.internal.ads.SC r1 = (com.google.android.gms.internal.ads.SC) r1     // Catch:{ all -> 0x000a }
            com.google.android.gms.internal.ads.SC.A(r1, r10)     // Catch:{ all -> 0x000a }
            r3.d()     // Catch:{ all -> 0x000a }
            com.google.android.gms.internal.ads.yB r10 = r3.f17338s     // Catch:{ all -> 0x000a }
            com.google.android.gms.internal.ads.SC r10 = (com.google.android.gms.internal.ads.SC) r10     // Catch:{ all -> 0x000a }
            com.google.android.gms.internal.ads.SC.C(r10, r8)     // Catch:{ all -> 0x000a }
            com.google.android.gms.internal.ads.EC r10 = com.google.android.gms.internal.ads.GC.w()     // Catch:{ all -> 0x000a }
            java.util.HashSet r1 = r7.f12182i     // Catch:{ all -> 0x000a }
            boolean r1 = r1.isEmpty()     // Catch:{ all -> 0x000a }
            if (r1 != 0) goto L_0x00f1
            if (r9 == 0) goto L_0x00f1
            java.util.Set r9 = r9.entrySet()     // Catch:{ all -> 0x000a }
            java.util.Iterator r9 = r9.iterator()     // Catch:{ all -> 0x000a }
        L_0x007c:
            boolean r1 = r9.hasNext()     // Catch:{ all -> 0x000a }
            if (r1 == 0) goto L_0x00f1
            java.lang.Object r1 = r9.next()     // Catch:{ all -> 0x000a }
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1     // Catch:{ all -> 0x000a }
            java.lang.Object r2 = r1.getKey()     // Catch:{ all -> 0x000a }
            if (r2 == 0) goto L_0x0095
            java.lang.Object r2 = r1.getKey()     // Catch:{ all -> 0x000a }
            java.lang.String r2 = (java.lang.String) r2     // Catch:{ all -> 0x000a }
            goto L_0x0097
        L_0x0095:
            java.lang.String r2 = ""
        L_0x0097:
            java.lang.Object r4 = r1.getValue()     // Catch:{ all -> 0x000a }
            if (r4 == 0) goto L_0x00a4
            java.lang.Object r1 = r1.getValue()     // Catch:{ all -> 0x000a }
            java.lang.String r1 = (java.lang.String) r1     // Catch:{ all -> 0x000a }
            goto L_0x00a6
        L_0x00a4:
            java.lang.String r1 = ""
        L_0x00a6:
            java.util.Locale r4 = java.util.Locale.ENGLISH     // Catch:{ all -> 0x000a }
            java.lang.String r4 = r2.toLowerCase(r4)     // Catch:{ all -> 0x000a }
            java.util.HashSet r5 = r7.f12182i     // Catch:{ all -> 0x000a }
            boolean r4 = r5.contains(r4)     // Catch:{ all -> 0x000a }
            if (r4 == 0) goto L_0x007c
            com.google.android.gms.internal.ads.CC r4 = com.google.android.gms.internal.ads.DC.w()     // Catch:{ all -> 0x000a }
            com.google.android.gms.internal.ads.hB r5 = new com.google.android.gms.internal.ads.hB     // Catch:{ all -> 0x000a }
            java.nio.charset.Charset r6 = com.google.android.gms.internal.ads.GB.f9722a     // Catch:{ all -> 0x000a }
            byte[] r2 = r2.getBytes(r6)     // Catch:{ all -> 0x000a }
            r5.<init>(r2)     // Catch:{ all -> 0x000a }
            r4.d()     // Catch:{ all -> 0x000a }
            com.google.android.gms.internal.ads.yB r2 = r4.f17338s     // Catch:{ all -> 0x000a }
            com.google.android.gms.internal.ads.DC r2 = (com.google.android.gms.internal.ads.DC) r2     // Catch:{ all -> 0x000a }
            com.google.android.gms.internal.ads.DC.x(r2, r5)     // Catch:{ all -> 0x000a }
            com.google.android.gms.internal.ads.hB r2 = new com.google.android.gms.internal.ads.hB     // Catch:{ all -> 0x000a }
            byte[] r1 = r1.getBytes(r6)     // Catch:{ all -> 0x000a }
            r2.<init>(r1)     // Catch:{ all -> 0x000a }
            r4.d()     // Catch:{ all -> 0x000a }
            com.google.android.gms.internal.ads.yB r1 = r4.f17338s     // Catch:{ all -> 0x000a }
            com.google.android.gms.internal.ads.DC r1 = (com.google.android.gms.internal.ads.DC) r1     // Catch:{ all -> 0x000a }
            com.google.android.gms.internal.ads.DC.y(r1, r2)     // Catch:{ all -> 0x000a }
            com.google.android.gms.internal.ads.yB r1 = r4.b()     // Catch:{ all -> 0x000a }
            com.google.android.gms.internal.ads.DC r1 = (com.google.android.gms.internal.ads.DC) r1     // Catch:{ all -> 0x000a }
            r10.d()     // Catch:{ all -> 0x000a }
            com.google.android.gms.internal.ads.yB r2 = r10.f17338s     // Catch:{ all -> 0x000a }
            com.google.android.gms.internal.ads.GC r2 = (com.google.android.gms.internal.ads.GC) r2     // Catch:{ all -> 0x000a }
            com.google.android.gms.internal.ads.GC.x(r2, r1)     // Catch:{ all -> 0x000a }
            goto L_0x007c
        L_0x00f1:
            com.google.android.gms.internal.ads.yB r9 = r10.b()     // Catch:{ all -> 0x000a }
            com.google.android.gms.internal.ads.GC r9 = (com.google.android.gms.internal.ads.GC) r9     // Catch:{ all -> 0x000a }
            r3.d()     // Catch:{ all -> 0x000a }
            com.google.android.gms.internal.ads.yB r10 = r3.f17338s     // Catch:{ all -> 0x000a }
            com.google.android.gms.internal.ads.SC r10 = (com.google.android.gms.internal.ads.SC) r10     // Catch:{ all -> 0x000a }
            com.google.android.gms.internal.ads.SC.B(r10, r9)     // Catch:{ all -> 0x000a }
            java.util.LinkedHashMap r9 = r7.f12175b     // Catch:{ all -> 0x000a }
            r9.put(r8, r3)     // Catch:{ all -> 0x000a }
            monitor-exit(r0)     // Catch:{ all -> 0x000a }
            return
        L_0x0108:
            monitor-exit(r0)     // Catch:{ all -> 0x000a }
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C0835Uc.a(java.lang.String, java.util.Map, int):void");
    }

    public final void b(String str) {
        synchronized (this.f12181h) {
            if (str == null) {
                try {
                    C1855wC wCVar = this.f12174a;
                    wCVar.d();
                    ZC.D((ZC) wCVar.f17338s);
                } catch (Throwable th) {
                    throw th;
                }
            } else {
                C1855wC wCVar2 = this.f12174a;
                wCVar2.d();
                ZC.E((ZC) wCVar2.f17338s, str);
            }
        }
    }
}
