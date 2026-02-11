package com.google.android.gms.internal.ads;

import Q1.a;
import android.content.Context;

/* renamed from: com.google.android.gms.internal.ads.Fg  reason: case insensitive filesystem */
public final class C0734Fg implements Lh, Dh {

    /* renamed from: r  reason: collision with root package name */
    public final Context f9647r;

    /* renamed from: s  reason: collision with root package name */
    public final C0767Ke f9648s;

    /* renamed from: t  reason: collision with root package name */
    public final C1700sq f9649t;

    /* renamed from: u  reason: collision with root package name */
    public final a f9650u;

    /* renamed from: v  reason: collision with root package name */
    public Mm f9651v;

    /* renamed from: w  reason: collision with root package name */
    public boolean f9652w;

    /* renamed from: x  reason: collision with root package name */
    public final Lm f9653x;

    public C0734Fg(Context context, C0767Ke ke, C1700sq sqVar, a aVar, Lm lm) {
        this.f9647r = context;
        this.f9648s = ke;
        this.f9649t = sqVar;
        this.f9650u = aVar;
        this.f9653x = lm;
    }

    /* JADX WARNING: type inference failed for: r1v2, types: [java.util.Map, s.j] */
    /* JADX WARNING: Code restructure failed: missing block: B:36:0x00f5, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized void a() {
        /*
            r10 = this;
            monitor-enter(r10)
            com.google.android.gms.internal.ads.sq r0 = r10.f9649t     // Catch:{ all -> 0x00c8 }
            boolean r0 = r0.f16589T     // Catch:{ all -> 0x00c8 }
            if (r0 != 0) goto L_0x0009
            goto L_0x00f4
        L_0x0009:
            com.google.android.gms.internal.ads.Ke r0 = r10.f9648s     // Catch:{ all -> 0x00c8 }
            if (r0 == 0) goto L_0x00f4
            android.content.Context r0 = r10.f9647r     // Catch:{ all -> 0x00c8 }
            L1.m r1 = L1.m.f2706B     // Catch:{ all -> 0x00c8 }
            com.google.android.gms.internal.ads.Fi r2 = r1.f2729w     // Catch:{ all -> 0x00c8 }
            r2.getClass()     // Catch:{ all -> 0x00c8 }
            boolean r0 = com.google.android.gms.internal.ads.Fi.o(r0)     // Catch:{ all -> 0x00c8 }
            if (r0 == 0) goto L_0x00f4
            Q1.a r0 = r10.f9650u     // Catch:{ all -> 0x00c8 }
            int r2 = r0.f5012s     // Catch:{ all -> 0x00c8 }
            int r0 = r0.f5013t     // Catch:{ all -> 0x00c8 }
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ all -> 0x00c8 }
            r3.<init>()     // Catch:{ all -> 0x00c8 }
            r3.append(r2)     // Catch:{ all -> 0x00c8 }
            java.lang.String r2 = "."
            r3.append(r2)     // Catch:{ all -> 0x00c8 }
            r3.append(r0)     // Catch:{ all -> 0x00c8 }
            java.lang.String r7 = r3.toString()     // Catch:{ all -> 0x00c8 }
            com.google.android.gms.internal.ads.sq r0 = r10.f9649t     // Catch:{ all -> 0x00c8 }
            com.google.android.gms.internal.ads.mq r0 = r0.f16590V     // Catch:{ all -> 0x00c8 }
            int r2 = r0.f()     // Catch:{ all -> 0x00c8 }
            int r2 = r2 + -1
            r3 = 1
            if (r2 == r3) goto L_0x0047
            java.lang.String r2 = "javascript"
        L_0x0045:
            r8 = r2
            goto L_0x0049
        L_0x0047:
            r2 = 0
            goto L_0x0045
        L_0x0049:
            int r0 = r0.f()     // Catch:{ all -> 0x00c8 }
            r2 = 3
            if (r0 != r3) goto L_0x0054
            r0 = 2
            r4 = r0
            r5 = r2
            goto L_0x005f
        L_0x0054:
            com.google.android.gms.internal.ads.sq r0 = r10.f9649t     // Catch:{ all -> 0x00c8 }
            int r0 = r0.f16603e     // Catch:{ all -> 0x00c8 }
            if (r0 != r3) goto L_0x005d
            r4 = r2
            r5 = r3
            goto L_0x005f
        L_0x005d:
            r4 = r3
            r5 = r4
        L_0x005f:
            com.google.android.gms.internal.ads.Ke r0 = r10.f9648s     // Catch:{ all -> 0x00c8 }
            com.google.android.gms.internal.ads.sq r2 = r10.f9649t     // Catch:{ all -> 0x00c8 }
            com.google.android.gms.internal.ads.Fi r6 = r1.f2729w     // Catch:{ all -> 0x00c8 }
            android.webkit.WebView r0 = r0.q()     // Catch:{ all -> 0x00c8 }
            java.lang.String r9 = r2.f16616l0     // Catch:{ all -> 0x00c8 }
            r6.getClass()     // Catch:{ all -> 0x00c8 }
            r6 = r0
            com.google.android.gms.internal.ads.Mm r0 = com.google.android.gms.internal.ads.Fi.f(r4, r5, r6, r7, r8, r9)     // Catch:{ all -> 0x00c8 }
            r10.f9651v = r0     // Catch:{ all -> 0x00c8 }
            com.google.android.gms.internal.ads.Ke r0 = r10.f9648s     // Catch:{ all -> 0x00c8 }
            android.view.View r0 = r0.L()     // Catch:{ all -> 0x00c8 }
            com.google.android.gms.internal.ads.Mm r2 = r10.f9651v     // Catch:{ all -> 0x00c8 }
            if (r2 == 0) goto L_0x00f4
            com.google.android.gms.internal.ads.fs r2 = r2.f10849a     // Catch:{ all -> 0x00c8 }
            com.google.android.gms.internal.ads.D7 r4 = com.google.android.gms.internal.ads.H7.f9996a5     // Catch:{ all -> 0x00c8 }
            M1.r r5 = M1.r.f3035d     // Catch:{ all -> 0x00c8 }
            com.google.android.gms.internal.ads.F7 r5 = r5.f3038c     // Catch:{ all -> 0x00c8 }
            java.lang.Object r4 = r5.a(r4)     // Catch:{ all -> 0x00c8 }
            java.lang.Boolean r4 = (java.lang.Boolean) r4     // Catch:{ all -> 0x00c8 }
            boolean r4 = r4.booleanValue()     // Catch:{ all -> 0x00c8 }
            if (r4 == 0) goto L_0x00ca
            com.google.android.gms.internal.ads.Ke r0 = r10.f9648s     // Catch:{ all -> 0x00c8 }
            com.google.android.gms.internal.ads.Fi r1 = r1.f2729w     // Catch:{ all -> 0x00c8 }
            android.webkit.WebView r0 = r0.q()     // Catch:{ all -> 0x00c8 }
            r1.getClass()     // Catch:{ all -> 0x00c8 }
            com.google.android.gms.internal.ads.Fi.m(r2, r0)     // Catch:{ all -> 0x00c8 }
            com.google.android.gms.internal.ads.Ke r0 = r10.f9648s     // Catch:{ all -> 0x00c8 }
            java.util.ArrayList r0 = r0.Q0()     // Catch:{ all -> 0x00c8 }
            java.util.Iterator r0 = r0.iterator()     // Catch:{ all -> 0x00c8 }
        L_0x00ab:
            boolean r1 = r0.hasNext()     // Catch:{ all -> 0x00c8 }
            if (r1 == 0) goto L_0x00d2
            java.lang.Object r1 = r0.next()     // Catch:{ all -> 0x00c8 }
            android.view.View r1 = (android.view.View) r1     // Catch:{ all -> 0x00c8 }
            L1.m r4 = L1.m.f2706B     // Catch:{ all -> 0x00c8 }
            com.google.android.gms.internal.ads.Fi r4 = r4.f2729w     // Catch:{ all -> 0x00c8 }
            r4.getClass()     // Catch:{ all -> 0x00c8 }
            com.google.android.gms.internal.ads.Fm r4 = new com.google.android.gms.internal.ads.Fm     // Catch:{ all -> 0x00c8 }
            r5 = 0
            r4.<init>(r2, r1, r5)     // Catch:{ all -> 0x00c8 }
            com.google.android.gms.internal.ads.Fi.u(r4)     // Catch:{ all -> 0x00c8 }
            goto L_0x00ab
        L_0x00c8:
            r0 = move-exception
            goto L_0x00f6
        L_0x00ca:
            com.google.android.gms.internal.ads.Fi r1 = r1.f2729w     // Catch:{ all -> 0x00c8 }
            r1.getClass()     // Catch:{ all -> 0x00c8 }
            com.google.android.gms.internal.ads.Fi.m(r2, r0)     // Catch:{ all -> 0x00c8 }
        L_0x00d2:
            com.google.android.gms.internal.ads.Ke r0 = r10.f9648s     // Catch:{ all -> 0x00c8 }
            com.google.android.gms.internal.ads.Mm r1 = r10.f9651v     // Catch:{ all -> 0x00c8 }
            r0.v0(r1)     // Catch:{ all -> 0x00c8 }
            L1.m r0 = L1.m.f2706B     // Catch:{ all -> 0x00c8 }
            com.google.android.gms.internal.ads.Fi r0 = r0.f2729w     // Catch:{ all -> 0x00c8 }
            r0.getClass()     // Catch:{ all -> 0x00c8 }
            com.google.android.gms.internal.ads.Fi.n(r2)     // Catch:{ all -> 0x00c8 }
            r10.f9652w = r3     // Catch:{ all -> 0x00c8 }
            com.google.android.gms.internal.ads.Ke r0 = r10.f9648s     // Catch:{ all -> 0x00c8 }
            s.e r1 = new s.e     // Catch:{ all -> 0x00c8 }
            r2 = 0
            r1.<init>((int) r2)     // Catch:{ all -> 0x00c8 }
            java.lang.String r2 = "onSdkLoaded"
            r0.a(r2, r1)     // Catch:{ all -> 0x00c8 }
            monitor-exit(r10)
            return
        L_0x00f4:
            monitor-exit(r10)
            return
        L_0x00f6:
            monitor-exit(r10)     // Catch:{ all -> 0x00c8 }
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C0734Fg.a():void");
    }

    /* JADX WARNING: Removed duplicated region for block: B:20:0x0025  */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x002e A[SYNTHETIC, Splitter:B:24:0x002e] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized void j0() {
        /*
            r2 = this;
            monitor-enter(r2)
            com.google.android.gms.internal.ads.D7 r0 = com.google.android.gms.internal.ads.H7.f10003b5     // Catch:{ all -> 0x002c }
            M1.r r1 = M1.r.f3035d     // Catch:{ all -> 0x002c }
            com.google.android.gms.internal.ads.F7 r1 = r1.f3038c     // Catch:{ all -> 0x002c }
            java.lang.Object r0 = r1.a(r0)     // Catch:{ all -> 0x002c }
            java.lang.Boolean r0 = (java.lang.Boolean) r0     // Catch:{ all -> 0x002c }
            boolean r0 = r0.booleanValue()     // Catch:{ all -> 0x002c }
            if (r0 == 0) goto L_0x0022
            com.google.android.gms.internal.ads.Lm r0 = r2.f9653x     // Catch:{ all -> 0x002c }
            monitor-enter(r0)     // Catch:{ all -> 0x002c }
            M1.n r1 = r0.f10721f     // Catch:{ all -> 0x001f }
            if (r1 == 0) goto L_0x001d
            monitor-exit(r0)     // Catch:{ all -> 0x002c }
            r0 = 1
            goto L_0x0023
        L_0x001d:
            monitor-exit(r0)     // Catch:{ all -> 0x002c }
            goto L_0x0022
        L_0x001f:
            r1 = move-exception
            monitor-exit(r0)     // Catch:{ all -> 0x001f }
            throw r1     // Catch:{ all -> 0x002c }
        L_0x0022:
            r0 = 0
        L_0x0023:
            if (r0 == 0) goto L_0x002e
            com.google.android.gms.internal.ads.Lm r0 = r2.f9653x     // Catch:{ all -> 0x002c }
            r0.b()     // Catch:{ all -> 0x002c }
            monitor-exit(r2)
            return
        L_0x002c:
            r0 = move-exception
            goto L_0x0039
        L_0x002e:
            boolean r0 = r2.f9652w     // Catch:{ all -> 0x002c }
            if (r0 == 0) goto L_0x0034
            monitor-exit(r2)
            return
        L_0x0034:
            r2.a()     // Catch:{ all -> 0x002c }
            monitor-exit(r2)
            return
        L_0x0039:
            monitor-exit(r2)     // Catch:{ all -> 0x002c }
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C0734Fg.j0():void");
    }

    /* JADX WARNING: type inference failed for: r2v0, types: [java.util.Map, s.j] */
    /* JADX WARNING: Code restructure failed: missing block: B:38:0x0051, code lost:
        return;
     */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x0026  */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x002f A[SYNTHETIC, Splitter:B:24:0x002f] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized void v() {
        /*
            r3 = this;
            monitor-enter(r3)
            com.google.android.gms.internal.ads.D7 r0 = com.google.android.gms.internal.ads.H7.f10003b5     // Catch:{ all -> 0x002d }
            M1.r r1 = M1.r.f3035d     // Catch:{ all -> 0x002d }
            com.google.android.gms.internal.ads.F7 r1 = r1.f3038c     // Catch:{ all -> 0x002d }
            java.lang.Object r0 = r1.a(r0)     // Catch:{ all -> 0x002d }
            java.lang.Boolean r0 = (java.lang.Boolean) r0     // Catch:{ all -> 0x002d }
            boolean r0 = r0.booleanValue()     // Catch:{ all -> 0x002d }
            r1 = 0
            if (r0 == 0) goto L_0x0023
            com.google.android.gms.internal.ads.Lm r0 = r3.f9653x     // Catch:{ all -> 0x002d }
            monitor-enter(r0)     // Catch:{ all -> 0x002d }
            M1.n r2 = r0.f10721f     // Catch:{ all -> 0x0020 }
            if (r2 == 0) goto L_0x001e
            monitor-exit(r0)     // Catch:{ all -> 0x002d }
            r0 = 1
            goto L_0x0024
        L_0x001e:
            monitor-exit(r0)     // Catch:{ all -> 0x002d }
            goto L_0x0023
        L_0x0020:
            r1 = move-exception
            monitor-exit(r0)     // Catch:{ all -> 0x0020 }
            throw r1     // Catch:{ all -> 0x002d }
        L_0x0023:
            r0 = r1
        L_0x0024:
            if (r0 == 0) goto L_0x002f
            com.google.android.gms.internal.ads.Lm r0 = r3.f9653x     // Catch:{ all -> 0x002d }
            r0.a()     // Catch:{ all -> 0x002d }
            monitor-exit(r3)
            return
        L_0x002d:
            r0 = move-exception
            goto L_0x0052
        L_0x002f:
            boolean r0 = r3.f9652w     // Catch:{ all -> 0x002d }
            if (r0 != 0) goto L_0x0036
            r3.a()     // Catch:{ all -> 0x002d }
        L_0x0036:
            com.google.android.gms.internal.ads.sq r0 = r3.f9649t     // Catch:{ all -> 0x002d }
            boolean r0 = r0.f16589T     // Catch:{ all -> 0x002d }
            if (r0 == 0) goto L_0x0050
            com.google.android.gms.internal.ads.Mm r0 = r3.f9651v     // Catch:{ all -> 0x002d }
            if (r0 == 0) goto L_0x0050
            com.google.android.gms.internal.ads.Ke r0 = r3.f9648s     // Catch:{ all -> 0x002d }
            if (r0 == 0) goto L_0x0050
            s.e r2 = new s.e     // Catch:{ all -> 0x002d }
            r2.<init>((int) r1)     // Catch:{ all -> 0x002d }
            java.lang.String r1 = "onSdkImpression"
            r0.a(r1, r2)     // Catch:{ all -> 0x002d }
            monitor-exit(r3)
            return
        L_0x0050:
            monitor-exit(r3)
            return
        L_0x0052:
            monitor-exit(r3)     // Catch:{ all -> 0x002d }
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C0734Fg.v():void");
    }
}
