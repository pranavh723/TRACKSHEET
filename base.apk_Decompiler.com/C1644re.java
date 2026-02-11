package com.google.android.gms.internal.ads;

import B2.V;
import Q1.e;
import Q3.z;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: com.google.android.gms.internal.ads.re  reason: case insensitive filesystem */
public final class C1644re extends C1513oe implements C1810vB {

    /* renamed from: F  reason: collision with root package name */
    public static final AtomicInteger f16241F = new AtomicInteger(0);

    /* renamed from: A  reason: collision with root package name */
    public boolean f16242A;

    /* renamed from: B  reason: collision with root package name */
    public final Object f16243B = new Object();

    /* renamed from: C  reason: collision with root package name */
    public final String f16244C;

    /* renamed from: D  reason: collision with root package name */
    public final int f16245D;
    public boolean E;

    /* renamed from: u  reason: collision with root package name */
    public String f16246u;

    /* renamed from: v  reason: collision with root package name */
    public final C0843Vd f16247v;

    /* renamed from: w  reason: collision with root package name */
    public boolean f16248w;

    /* renamed from: x  reason: collision with root package name */
    public final V f16249x = new V(9);

    /* renamed from: y  reason: collision with root package name */
    public final z f16250y = new Object();

    /* renamed from: z  reason: collision with root package name */
    public ByteBuffer f16251z;

    /* JADX WARNING: type inference failed for: r3v2, types: [java.lang.Object, Q3.z] */
    public C1644re(C0767Ke ke, C0843Vd vd) {
        super(ke);
        St st;
        this.f16247v = vd;
        String v6 = ke.v();
        if (v6 == null) {
            st = Nt.f11162r;
        } else {
            st = new Vt(v6);
        }
        this.f16244C = (String) st.b();
        this.f16245D = ke.c();
        f16241F.incrementAndGet();
    }

    public final void g(C1703st stVar, Dw dw, boolean z3) {
        if (stVar instanceof C1313jy) {
            ((ArrayList) this.f16249x.f866t).add((C1313jy) stVar);
        }
    }

    public final void h() {
        f16241F.decrementAndGet();
    }

    public final void k() {
        this.f16248w = true;
    }

    /* JADX WARNING: type inference failed for: r0v43, types: [com.google.android.gms.internal.ads.de] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean q(java.lang.String r24) {
        /*
            r23 = this;
            r1 = r23
            r2 = r24
            r1.f16246u = r2
            java.lang.String r7 = "error"
            java.lang.String r0 = "MD5"
            java.lang.String r0 = Q1.e.a(r2, r0)
            java.lang.String r0 = java.lang.String.valueOf(r0)
            java.lang.String r3 = "cache:"
            java.lang.String r3 = r3.concat(r0)
            com.google.android.gms.internal.ads.br r14 = new com.google.android.gms.internal.ads.br     // Catch:{ Exception -> 0x0042 }
            r0 = 6
            r14.<init>((int) r0)     // Catch:{ Exception -> 0x0042 }
            java.lang.String r10 = r1.f15559s     // Catch:{ Exception -> 0x0042 }
            com.google.android.gms.internal.ads.Vd r0 = r1.f16247v     // Catch:{ Exception -> 0x0042 }
            int r11 = r0.f12418d     // Catch:{ Exception -> 0x0042 }
            int r12 = r0.f12419e     // Catch:{ Exception -> 0x0042 }
            com.google.android.gms.internal.ads.jy r9 = new com.google.android.gms.internal.ads.jy     // Catch:{ Exception -> 0x0042 }
            r13 = 1
            r9.<init>(r10, r11, r12, r13, r14)     // Catch:{ Exception -> 0x0042 }
            r9.d(r1)     // Catch:{ Exception -> 0x0042 }
            com.google.android.gms.internal.ads.Vd r0 = r1.f16247v     // Catch:{ Exception -> 0x0042 }
            boolean r0 = r0.f12423i     // Catch:{ Exception -> 0x0042 }
            if (r0 == 0) goto L_0x0045
            com.google.android.gms.internal.ads.de r0 = new com.google.android.gms.internal.ads.de     // Catch:{ Exception -> 0x0042 }
            android.content.Context r4 = r1.f15558r     // Catch:{ Exception -> 0x0042 }
            java.lang.String r5 = r1.f16244C     // Catch:{ Exception -> 0x0042 }
            int r6 = r1.f16245D     // Catch:{ Exception -> 0x0042 }
            r0.<init>(r4, r9, r5, r6)     // Catch:{ Exception -> 0x0042 }
            r9 = r0
            goto L_0x0045
        L_0x0042:
            r0 = move-exception
            goto L_0x0163
        L_0x0045:
            android.net.Uri r11 = android.net.Uri.parse(r2)     // Catch:{ Exception -> 0x0042 }
            com.google.android.gms.internal.ads.Dw r10 = new com.google.android.gms.internal.ads.Dw     // Catch:{ Exception -> 0x0042 }
            r14 = -1
            r12 = 0
            r10.<init>(r11, r12, r14)     // Catch:{ Exception -> 0x0042 }
            r9.a(r10)     // Catch:{ Exception -> 0x0042 }
            java.lang.ref.WeakReference r0 = r1.f15560t     // Catch:{ Exception -> 0x0042 }
            java.lang.Object r0 = r0.get()     // Catch:{ Exception -> 0x0042 }
            com.google.android.gms.internal.ads.Ke r0 = (com.google.android.gms.internal.ads.C0767Ke) r0     // Catch:{ Exception -> 0x0042 }
            if (r0 == 0) goto L_0x0062
            r0.w0(r3, r1)     // Catch:{ Exception -> 0x0042 }
        L_0x0062:
            L1.m r0 = L1.m.f2706B     // Catch:{ Exception -> 0x0042 }
            m2.a r0 = r0.j     // Catch:{ Exception -> 0x0042 }
            r0.getClass()     // Catch:{ Exception -> 0x0042 }
            long r4 = java.lang.System.currentTimeMillis()     // Catch:{ Exception -> 0x0042 }
            com.google.android.gms.internal.ads.D7 r0 = com.google.android.gms.internal.ads.H7.E     // Catch:{ Exception -> 0x0042 }
            M1.r r6 = M1.r.f3035d     // Catch:{ Exception -> 0x0042 }
            com.google.android.gms.internal.ads.F7 r10 = r6.f3038c     // Catch:{ Exception -> 0x0042 }
            java.lang.Object r0 = r10.a(r0)     // Catch:{ Exception -> 0x0042 }
            java.lang.Long r0 = (java.lang.Long) r0     // Catch:{ Exception -> 0x0042 }
            long r10 = r0.longValue()     // Catch:{ Exception -> 0x0042 }
            com.google.android.gms.internal.ads.D7 r0 = com.google.android.gms.internal.ads.H7.f9843D     // Catch:{ Exception -> 0x0042 }
            com.google.android.gms.internal.ads.F7 r6 = r6.f3038c     // Catch:{ Exception -> 0x0042 }
            java.lang.Object r0 = r6.a(r0)     // Catch:{ Exception -> 0x0042 }
            java.lang.Long r0 = (java.lang.Long) r0     // Catch:{ Exception -> 0x0042 }
            long r12 = r0.longValue()     // Catch:{ Exception -> 0x0042 }
            com.google.android.gms.internal.ads.Vd r0 = r1.f16247v     // Catch:{ Exception -> 0x0042 }
            int r0 = r0.f12417c     // Catch:{ Exception -> 0x0042 }
            java.nio.ByteBuffer r0 = java.nio.ByteBuffer.allocate(r0)     // Catch:{ Exception -> 0x0042 }
            r1.f16251z = r0     // Catch:{ Exception -> 0x0042 }
            r0 = 8192(0x2000, float:1.14794E-41)
            byte[] r6 = new byte[r0]     // Catch:{ Exception -> 0x0042 }
            r14 = r4
        L_0x009a:
            java.nio.ByteBuffer r8 = r1.f16251z     // Catch:{ Exception -> 0x0042 }
            int r8 = r8.remaining()     // Catch:{ Exception -> 0x0042 }
            int r8 = java.lang.Math.min(r8, r0)     // Catch:{ Exception -> 0x0042 }
            r2 = 0
            int r8 = r9.e(r6, r2, r8)     // Catch:{ Exception -> 0x00cc }
            r2 = -1
            r17 = r6
            r6 = 1
            if (r8 != r2) goto L_0x00d1
            r1.E = r6     // Catch:{ Exception -> 0x00cc }
            Q3.z r0 = r1.f16250y     // Catch:{ Exception -> 0x00cc }
            java.nio.ByteBuffer r2 = r1.f16251z     // Catch:{ Exception -> 0x00cc }
            long r4 = r0.a(r2)     // Catch:{ Exception -> 0x00cc }
            int r0 = (int) r4     // Catch:{ Exception -> 0x00cc }
            long r4 = (long) r0     // Catch:{ Exception -> 0x00cc }
            com.google.android.gms.internal.ads.mt r8 = Q1.e.f5021b     // Catch:{ Exception -> 0x00cc }
            M4.n0 r0 = new M4.n0     // Catch:{ Exception -> 0x00cc }
            r2 = r6
            r6 = 1
            r18 = r2
            r2 = r24
            r0.<init>(r1, r2, r3, r4, r6)     // Catch:{ Exception -> 0x0042 }
            r8.post(r0)     // Catch:{ Exception -> 0x0042 }
            return r18
        L_0x00cc:
            r0 = move-exception
            r2 = r24
            goto L_0x0163
        L_0x00d1:
            r2 = r24
            r18 = r6
            java.lang.Object r6 = r1.f16243B     // Catch:{ Exception -> 0x0042 }
            monitor-enter(r6)     // Catch:{ Exception -> 0x0042 }
            boolean r0 = r1.f16248w     // Catch:{ all -> 0x00e7 }
            if (r0 != 0) goto L_0x00ea
            java.nio.ByteBuffer r0 = r1.f16251z     // Catch:{ all -> 0x00e7 }
            r19 = r4
            r5 = r17
            r4 = 0
            r0.put(r5, r4, r8)     // Catch:{ all -> 0x00e7 }
            goto L_0x00ee
        L_0x00e7:
            r0 = move-exception
            goto L_0x0161
        L_0x00ea:
            r19 = r4
            r5 = r17
        L_0x00ee:
            monitor-exit(r6)     // Catch:{ all -> 0x00e7 }
            java.nio.ByteBuffer r0 = r1.f16251z     // Catch:{ Exception -> 0x0042 }
            int r0 = r0.remaining()     // Catch:{ Exception -> 0x0042 }
            if (r0 > 0) goto L_0x00fb
            r1.t()     // Catch:{ Exception -> 0x0042 }
            return r18
        L_0x00fb:
            boolean r0 = r1.f16248w     // Catch:{ Exception -> 0x0042 }
            if (r0 != 0) goto L_0x013d
            long r17 = java.lang.System.currentTimeMillis()     // Catch:{ Exception -> 0x0042 }
            long r21 = r17 - r14
            int r0 = (r21 > r10 ? 1 : (r21 == r10 ? 0 : -1))
            if (r0 < 0) goto L_0x010e
            r1.t()     // Catch:{ Exception -> 0x0042 }
            r14 = r17
        L_0x010e:
            long r17 = r17 - r19
            r21 = 1000(0x3e8, double:4.94E-321)
            long r21 = r21 * r12
            int r0 = (r17 > r21 ? 1 : (r17 == r21 ? 0 : -1))
            if (r0 > 0) goto L_0x011f
            r6 = r5
            r4 = r19
            r0 = 8192(0x2000, float:1.14794E-41)
            goto L_0x009a
        L_0x011f:
            java.lang.String r7 = "downloadTimeout"
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x0042 }
            r0.<init>()     // Catch:{ Exception -> 0x0042 }
            java.lang.String r4 = "Timeout exceeded. Limit: "
            r0.append(r4)     // Catch:{ Exception -> 0x0042 }
            r0.append(r12)     // Catch:{ Exception -> 0x0042 }
            java.lang.String r4 = " sec"
            r0.append(r4)     // Catch:{ Exception -> 0x0042 }
            java.lang.String r0 = r0.toString()     // Catch:{ Exception -> 0x0042 }
            java.io.IOException r4 = new java.io.IOException     // Catch:{ Exception -> 0x0042 }
            r4.<init>(r0)     // Catch:{ Exception -> 0x0042 }
            throw r4     // Catch:{ Exception -> 0x0042 }
        L_0x013d:
            java.lang.String r7 = "externalAbort"
            java.io.IOException r0 = new java.io.IOException     // Catch:{ Exception -> 0x0042 }
            java.nio.ByteBuffer r4 = r1.f16251z     // Catch:{ Exception -> 0x0042 }
            int r4 = r4.limit()     // Catch:{ Exception -> 0x0042 }
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x0042 }
            r5.<init>()     // Catch:{ Exception -> 0x0042 }
            java.lang.String r6 = "Precache abort at "
            r5.append(r6)     // Catch:{ Exception -> 0x0042 }
            r5.append(r4)     // Catch:{ Exception -> 0x0042 }
            java.lang.String r4 = " bytes"
            r5.append(r4)     // Catch:{ Exception -> 0x0042 }
            java.lang.String r4 = r5.toString()     // Catch:{ Exception -> 0x0042 }
            r0.<init>(r4)     // Catch:{ Exception -> 0x0042 }
            throw r0     // Catch:{ Exception -> 0x0042 }
        L_0x0161:
            monitor-exit(r6)     // Catch:{ all -> 0x00e7 }
            throw r0     // Catch:{ Exception -> 0x0042 }
        L_0x0163:
            java.lang.Class r4 = r0.getClass()
            java.lang.String r4 = r4.getCanonicalName()
            java.lang.String r0 = r0.getMessage()
            java.lang.String r5 = ":"
            java.lang.String r0 = n.C2477s.e(r4, r5, r0)
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "Failed to preload url "
            r4.<init>(r5)
            r4.append(r2)
            java.lang.String r5 = " Exception: "
            r4.append(r5)
            r4.append(r0)
            java.lang.String r4 = r4.toString()
            Q1.j.i(r4)
            r1.l(r2, r3, r7, r0)
            r16 = 0
            return r16
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C1644re.q(java.lang.String):boolean");
    }

    public final void t() {
        boolean z3;
        V v6 = this.f16249x;
        Iterator it = ((ArrayList) v6.f866t).iterator();
        while (it.hasNext()) {
            for (Map.Entry entry : ((C1313jy) it.next()).b().entrySet()) {
                try {
                    if ("content-length".equalsIgnoreCase((String) entry.getKey())) {
                        v6.f865s = Math.max(v6.f865s, Long.parseLong((String) ((List) entry.getValue()).get(0)));
                    }
                } catch (RuntimeException unused) {
                }
            }
            it.remove();
        }
        int i6 = (int) v6.f865s;
        int a6 = (int) this.f16250y.a(this.f16251z);
        int position = this.f16251z.position();
        int round = Math.round((((float) position) / ((float) i6)) * ((float) a6));
        int i7 = C0697Ae.f8767L.get();
        int i8 = C0697Ae.f8768M.get();
        int i9 = position;
        String str = this.f16246u;
        String concat = "cache:".concat(String.valueOf(e.a(str, "MD5")));
        long j = (long) round;
        if (round > 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        e.f5021b.post(new C1425me(this, str, concat, i9, i6, j, (long) a6, z3, i7, i8));
    }

    public final void e(Dw dw, boolean z3) {
    }

    public final void j(Dw dw, boolean z3, int i6) {
    }
}
