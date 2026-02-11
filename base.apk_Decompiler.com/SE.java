package com.google.android.gms.internal.ads;

import android.media.AudioTrack;
import android.os.SystemClock;
import io.flutter.embedding.android.KeyboardMap;
import java.lang.reflect.Method;
import java.math.RoundingMode;

public final class SE {

    /* renamed from: A  reason: collision with root package name */
    public long f11791A;

    /* renamed from: B  reason: collision with root package name */
    public boolean f11792B;

    /* renamed from: C  reason: collision with root package name */
    public long f11793C;

    /* renamed from: D  reason: collision with root package name */
    public long f11794D;
    public An E;

    /* renamed from: a  reason: collision with root package name */
    public final C1701sr f11795a;

    /* renamed from: b  reason: collision with root package name */
    public final long[] f11796b;

    /* renamed from: c  reason: collision with root package name */
    public AudioTrack f11797c;

    /* renamed from: d  reason: collision with root package name */
    public int f11798d;

    /* renamed from: e  reason: collision with root package name */
    public RE f11799e;

    /* renamed from: f  reason: collision with root package name */
    public int f11800f;

    /* renamed from: g  reason: collision with root package name */
    public long f11801g;

    /* renamed from: h  reason: collision with root package name */
    public float f11802h;

    /* renamed from: i  reason: collision with root package name */
    public boolean f11803i;
    public long j;

    /* renamed from: k  reason: collision with root package name */
    public long f11804k;

    /* renamed from: l  reason: collision with root package name */
    public Method f11805l;

    /* renamed from: m  reason: collision with root package name */
    public long f11806m;

    /* renamed from: n  reason: collision with root package name */
    public boolean f11807n;

    /* renamed from: o  reason: collision with root package name */
    public boolean f11808o;

    /* renamed from: p  reason: collision with root package name */
    public long f11809p;

    /* renamed from: q  reason: collision with root package name */
    public long f11810q;

    /* renamed from: r  reason: collision with root package name */
    public long f11811r;

    /* renamed from: s  reason: collision with root package name */
    public long f11812s;

    /* renamed from: t  reason: collision with root package name */
    public int f11813t;

    /* renamed from: u  reason: collision with root package name */
    public int f11814u;

    /* renamed from: v  reason: collision with root package name */
    public long f11815v;

    /* renamed from: w  reason: collision with root package name */
    public long f11816w;

    /* renamed from: x  reason: collision with root package name */
    public long f11817x;

    /* renamed from: y  reason: collision with root package name */
    public long f11818y;

    /* renamed from: z  reason: collision with root package name */
    public long f11819z;

    public SE(C1701sr srVar) {
        this.f11795a = srVar;
        try {
            this.f11805l = AudioTrack.class.getMethod("getLatency", (Class[]) null);
        } catch (NoSuchMethodException unused) {
        }
        this.f11796b = new long[10];
        this.E = An.f8893a;
    }

    /* JADX WARNING: Removed duplicated region for block: B:100:0x026d  */
    /* JADX WARNING: Removed duplicated region for block: B:101:0x0289  */
    /* JADX WARNING: Removed duplicated region for block: B:110:0x02b2  */
    /* JADX WARNING: Removed duplicated region for block: B:113:0x02c5  */
    /* JADX WARNING: Removed duplicated region for block: B:122:0x02fd  */
    /* JADX WARNING: Removed duplicated region for block: B:125:0x0318  */
    /* JADX WARNING: Removed duplicated region for block: B:97:0x0268  */
    /* JADX WARNING: Removed duplicated region for block: B:98:0x026a  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final long a(boolean r29) {
        /*
            r28 = this;
            r0 = r28
            r1 = 1
            android.media.AudioTrack r2 = r0.f11797c
            r2.getClass()
            int r3 = r2.getPlayState()
            com.google.android.gms.internal.ads.sr r4 = r0.f11795a
            r6 = 1000(0x3e8, double:4.94E-321)
            r8 = 2
            r9 = 3
            java.lang.Object r4 = r4.f16645s
            com.google.android.gms.internal.ads.YE r4 = (com.google.android.gms.internal.ads.YE) r4
            r11 = 0
            if (r3 != r9) goto L_0x024b
            com.google.android.gms.internal.ads.An r3 = r0.E
            r3.getClass()
            long r13 = java.lang.System.nanoTime()
            long r13 = r13 / r6
            r15 = r6
            r3 = 1065353216(0x3f800000, float:1.0)
            long r5 = r0.f11804k
            long r5 = r13 - r5
            r17 = 30000(0x7530, double:1.4822E-319)
            int r5 = (r5 > r17 ? 1 : (r5 == r17 ? 0 : -1))
            if (r5 < 0) goto L_0x0085
            long r5 = r0.d()
            int r7 = r0.f11800f
            long r5 = com.google.android.gms.internal.ads.So.u(r5, r7)
            int r7 = (r5 > r11 ? 1 : (r5 == r11 ? 0 : -1))
            if (r7 != 0) goto L_0x0049
            r12 = r2
            r17 = r3
            r25 = r15
            r6 = 0
            r16 = r4
            goto L_0x0253
        L_0x0049:
            int r7 = r0.f11813t
            r17 = r3
            float r3 = r0.f11802h
            int r18 = (r3 > r17 ? 1 : (r3 == r17 ? 0 : -1))
            if (r18 != 0) goto L_0x0054
            goto L_0x005b
        L_0x0054:
            double r5 = (double) r5
            double r9 = (double) r3
            double r5 = r5 / r9
            long r5 = java.lang.Math.round(r5)
        L_0x005b:
            long r5 = r5 - r13
            long[] r3 = r0.f11796b
            r3[r7] = r5
            int r5 = r0.f11813t
            int r5 = r5 + r1
            r6 = 10
            int r5 = r5 % r6
            r0.f11813t = r5
            int r5 = r0.f11814u
            if (r5 >= r6) goto L_0x006f
            int r5 = r5 + r1
            r0.f11814u = r5
        L_0x006f:
            r0.f11804k = r13
            r0.j = r11
            r5 = 0
        L_0x0074:
            int r6 = r0.f11814u
            if (r5 >= r6) goto L_0x0087
            long r9 = r0.j
            long r6 = (long) r6
            r20 = r3[r5]
            long r20 = r20 / r6
            long r6 = r20 + r9
            r0.j = r6
            int r5 = r5 + r1
            goto L_0x0074
        L_0x0085:
            r17 = r3
        L_0x0087:
            com.google.android.gms.internal.ads.RE r3 = r0.f11799e
            r3.getClass()
            long r5 = r3.f11627e
            long r5 = r13 - r5
            long r9 = r3.f11626d
            int r5 = (r5 > r9 ? 1 : (r5 == r9 ? 0 : -1))
            com.google.android.gms.internal.ads.n3 r9 = r3.f11623a
            if (r5 >= 0) goto L_0x009f
            r12 = r2
            r1 = 0
            r20 = 500000(0x7a120, double:2.47033E-318)
            goto L_0x012f
        L_0x009f:
            r3.f11627e = r13
            java.lang.Object r5 = r9.f15332d
            android.media.AudioTrack r5 = (android.media.AudioTrack) r5
            java.lang.Object r10 = r9.f15333e
            android.media.AudioTimestamp r10 = (android.media.AudioTimestamp) r10
            boolean r5 = r5.getTimestamp(r10)
            if (r5 == 0) goto L_0x00ce
            r20 = 500000(0x7a120, double:2.47033E-318)
            long r6 = r10.framePosition
            long r11 = r9.f15330b
            int r11 = (r11 > r6 ? 1 : (r11 == r6 ? 0 : -1))
            if (r11 <= 0) goto L_0x00c2
            long r11 = r9.f15329a
            r22 = 1
            long r11 = r11 + r22
            r9.f15329a = r11
        L_0x00c2:
            r9.f15330b = r6
            long r11 = r9.f15329a
            r22 = 32
            long r11 = r11 << r22
            long r6 = r6 + r11
            r9.f15331c = r6
            goto L_0x00d1
        L_0x00ce:
            r20 = 500000(0x7a120, double:2.47033E-318)
        L_0x00d1:
            int r6 = r3.f11624b
            if (r6 == 0) goto L_0x010b
            if (r6 == r1) goto L_0x00f4
            if (r6 == r8) goto L_0x00ea
            r7 = 3
            if (r6 == r7) goto L_0x00df
            r12 = r2
            r1 = r5
            goto L_0x012f
        L_0x00df:
            if (r5 != 0) goto L_0x00e4
            r12 = r2
        L_0x00e2:
            r1 = 0
            goto L_0x012f
        L_0x00e4:
            r6 = 0
            r3.a(r6)
        L_0x00e8:
            r12 = r2
            goto L_0x012f
        L_0x00ea:
            r6 = 0
            if (r5 == 0) goto L_0x00ee
            goto L_0x00e8
        L_0x00ee:
            r3.a(r6)
            r12 = r2
            r1 = r6
            goto L_0x012f
        L_0x00f4:
            r6 = 0
            if (r5 == 0) goto L_0x0106
            long r10 = r9.f15331c
            r12 = r2
            long r1 = r3.f11628f
            int r1 = (r10 > r1 ? 1 : (r10 == r1 ? 0 : -1))
            if (r1 > 0) goto L_0x0102
        L_0x0100:
            r1 = 1
            goto L_0x012f
        L_0x0102:
            r3.a(r8)
            goto L_0x0100
        L_0x0106:
            r12 = r2
            r3.a(r6)
            goto L_0x00e2
        L_0x010b:
            r12 = r2
            if (r5 == 0) goto L_0x0121
            long r1 = r10.nanoTime
            long r1 = r1 / r15
            long r5 = r3.f11625c
            int r1 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            if (r1 >= 0) goto L_0x0118
        L_0x0117:
            goto L_0x00e2
        L_0x0118:
            long r1 = r9.f15331c
            r3.f11628f = r1
            r7 = 1
            r3.a(r7)
            goto L_0x0100
        L_0x0121:
            long r1 = r3.f11625c
            long r1 = r13 - r1
            int r1 = (r1 > r20 ? 1 : (r1 == r20 ? 0 : -1))
            if (r1 > 0) goto L_0x012a
            goto L_0x0117
        L_0x012a:
            r1 = 3
            r3.a(r1)
            goto L_0x00e2
        L_0x012f:
            java.lang.String r2 = "DefaultAudioSink"
            if (r1 != 0) goto L_0x013c
            r25 = r15
            r22 = 5000000(0x4c4b40, double:2.470328E-317)
            r16 = r4
            goto L_0x01f3
        L_0x013c:
            java.lang.Object r1 = r9.f15333e
            android.media.AudioTimestamp r1 = (android.media.AudioTimestamp) r1
            long r10 = r1.nanoTime
            long r10 = r10 / r15
            r22 = 5000000(0x4c4b40, double:2.470328E-317)
            long r5 = r9.f15331c
            long r7 = r0.d()
            int r1 = r0.f11800f
            long r7 = com.google.android.gms.internal.ads.So.u(r7, r1)
            long r24 = r10 - r13
            long r24 = java.lang.Math.abs(r24)
            int r1 = (r24 > r22 ? 1 : (r24 == r22 ? 0 : -1))
            java.lang.String r9 = ", "
            r25 = r15
            if (r1 <= 0) goto L_0x019d
            long r0 = r4.a()
            r27 = r3
            r16 = r4
            long r3 = r16.b()
            java.lang.String r15 = "Spurious audio timestamp (system clock mismatch): "
            java.lang.StringBuilder r5 = n.C2477s.j(r5, r15, r9)
            r5.append(r10)
            r5.append(r9)
            r5.append(r13)
            r5.append(r9)
            r5.append(r7)
            r5.append(r9)
            r5.append(r0)
            r5.append(r9)
            r5.append(r3)
            java.lang.String r0 = r5.toString()
            com.google.android.gms.internal.ads.Ih.M(r2, r0)
            r0 = r27
            r1 = 4
            r0.a(r1)
        L_0x019a:
            r0 = r28
            goto L_0x01f3
        L_0x019d:
            r1 = r0
            r0 = r3
            r16 = r4
            int r3 = r1.f11800f
            long r3 = com.google.android.gms.internal.ads.So.u(r5, r3)
            long r3 = r3 - r7
            long r3 = java.lang.Math.abs(r3)
            int r3 = (r3 > r22 ? 1 : (r3 == r22 ? 0 : -1))
            if (r3 <= 0) goto L_0x01e9
            long r3 = r16.a()
            r27 = r0
            long r0 = r16.b()
            java.lang.String r15 = "Spurious audio timestamp (frame position mismatch): "
            java.lang.StringBuilder r5 = n.C2477s.j(r5, r15, r9)
            r5.append(r10)
            r5.append(r9)
            r5.append(r13)
            r5.append(r9)
            r5.append(r7)
            r5.append(r9)
            r5.append(r3)
            r5.append(r9)
            r5.append(r0)
            java.lang.String r0 = r5.toString()
            com.google.android.gms.internal.ads.Ih.M(r2, r0)
            r0 = r27
            r1 = 4
            r0.a(r1)
            goto L_0x019a
        L_0x01e9:
            r1 = 4
            int r3 = r0.f11624b
            if (r3 != r1) goto L_0x019a
            r6 = 0
            r0.a(r6)
            goto L_0x019a
        L_0x01f3:
            boolean r1 = r0.f11808o
            if (r1 == 0) goto L_0x0249
            java.lang.reflect.Method r1 = r0.f11805l
            if (r1 == 0) goto L_0x0249
            long r3 = r0.f11809p
            long r3 = r13 - r3
            int r3 = (r3 > r20 ? 1 : (r3 == r20 ? 0 : -1))
            if (r3 < 0) goto L_0x0249
            r3 = 0
            android.media.AudioTrack r4 = r0.f11797c     // Catch:{ Exception -> 0x0243 }
            if (r4 == 0) goto L_0x0241
            r6 = 0
            java.lang.Object[] r5 = new java.lang.Object[r6]     // Catch:{ Exception -> 0x0244 }
            java.lang.Object r1 = r1.invoke(r4, r5)     // Catch:{ Exception -> 0x0244 }
            java.lang.Integer r1 = (java.lang.Integer) r1     // Catch:{ Exception -> 0x0244 }
            int r4 = com.google.android.gms.internal.ads.So.f11890a     // Catch:{ Exception -> 0x0244 }
            int r1 = r1.intValue()     // Catch:{ Exception -> 0x0244 }
            long r4 = (long) r1     // Catch:{ Exception -> 0x0244 }
            long r4 = r4 * r25
            long r7 = r0.f11801g     // Catch:{ Exception -> 0x0244 }
            long r4 = r4 - r7
            r0.f11806m = r4     // Catch:{ Exception -> 0x0244 }
            r7 = 0
            long r4 = java.lang.Math.max(r4, r7)     // Catch:{ Exception -> 0x0244 }
            r0.f11806m = r4     // Catch:{ Exception -> 0x0244 }
            int r1 = (r4 > r22 ? 1 : (r4 == r22 ? 0 : -1))
            if (r1 <= 0) goto L_0x0246
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x0244 }
            java.lang.String r7 = "Ignoring impossibly large audio latency: "
            r1.<init>(r7)     // Catch:{ Exception -> 0x0244 }
            r1.append(r4)     // Catch:{ Exception -> 0x0244 }
            java.lang.String r1 = r1.toString()     // Catch:{ Exception -> 0x0244 }
            com.google.android.gms.internal.ads.Ih.M(r2, r1)     // Catch:{ Exception -> 0x0244 }
            r7 = 0
            r0.f11806m = r7     // Catch:{ Exception -> 0x0244 }
            goto L_0x0246
        L_0x0241:
            r6 = 0
            throw r3     // Catch:{ Exception -> 0x0244 }
        L_0x0243:
            r6 = 0
        L_0x0244:
            r0.f11805l = r3
        L_0x0246:
            r0.f11809p = r13
            goto L_0x0253
        L_0x0249:
            r6 = 0
            goto L_0x0253
        L_0x024b:
            r12 = r2
            r16 = r4
            r25 = r6
            r6 = 0
            r17 = 1065353216(0x3f800000, float:1.0)
        L_0x0253:
            com.google.android.gms.internal.ads.An r1 = r0.E
            r1.getClass()
            long r1 = java.lang.System.nanoTime()
            long r1 = r1 / r25
            com.google.android.gms.internal.ads.RE r3 = r0.f11799e
            r3.getClass()
            int r4 = r3.f11624b
            r5 = 2
            if (r4 != r5) goto L_0x026a
            r10 = 1
            goto L_0x026b
        L_0x026a:
            r10 = r6
        L_0x026b:
            if (r10 == 0) goto L_0x0289
            com.google.android.gms.internal.ads.n3 r3 = r3.f11623a
            long r4 = r3.f15331c
            int r6 = r0.f11800f
            long r4 = com.google.android.gms.internal.ads.So.u(r4, r6)
            java.lang.Object r3 = r3.f15333e
            android.media.AudioTimestamp r3 = (android.media.AudioTimestamp) r3
            long r6 = r3.nanoTime
            long r6 = r6 / r25
            long r6 = r1 - r6
            float r3 = r0.f11802h
            long r6 = com.google.android.gms.internal.ads.So.s(r6, r3)
            long r6 = r6 + r4
            goto L_0x02ae
        L_0x0289:
            int r3 = r0.f11814u
            if (r3 != 0) goto L_0x0299
            long r3 = r0.d()
            int r5 = r0.f11800f
            long r3 = com.google.android.gms.internal.ads.So.u(r3, r5)
        L_0x0297:
            r6 = r3
            goto L_0x02a3
        L_0x0299:
            long r3 = r0.j
            long r3 = r3 + r1
            float r5 = r0.f11802h
            long r3 = com.google.android.gms.internal.ads.So.s(r3, r5)
            goto L_0x0297
        L_0x02a3:
            if (r29 != 0) goto L_0x02ae
            long r3 = r0.f11806m
            long r6 = r6 - r3
            r3 = 0
            long r6 = java.lang.Math.max(r3, r6)
        L_0x02ae:
            boolean r3 = r0.f11792B
            if (r3 == r10) goto L_0x02ba
            long r3 = r0.f11791A
            r0.f11794D = r3
            long r3 = r0.f11819z
            r0.f11793C = r3
        L_0x02ba:
            long r3 = r0.f11794D
            long r3 = r1 - r3
            r8 = 1000000(0xf4240, double:4.940656E-318)
            int r5 = (r3 > r8 ? 1 : (r3 == r8 ? 0 : -1))
            if (r5 >= 0) goto L_0x02da
            long r13 = r0.f11793C
            float r5 = r0.f11802h
            long r19 = com.google.android.gms.internal.ads.So.s(r3, r5)
            long r19 = r19 + r13
            long r3 = r3 * r25
            long r3 = r3 / r8
            long r6 = r6 * r3
            long r3 = r25 - r3
            long r3 = r3 * r19
            long r3 = r3 + r6
            long r6 = r3 / r25
        L_0x02da:
            boolean r3 = r0.f11803i
            if (r3 != 0) goto L_0x032c
            long r3 = r0.f11819z
            int r3 = (r6 > r3 ? 1 : (r6 == r3 ? 0 : -1))
            if (r3 <= 0) goto L_0x032c
            int r3 = r12.getPlayState()
            r4 = 3
            if (r3 != r4) goto L_0x032c
            r9 = 1
            r0.f11803i = r9
            long r3 = r0.f11819z
            long r3 = r6 - r3
            float r5 = r0.f11802h
            long r3 = com.google.android.gms.internal.ads.So.w(r3)
            int r8 = (r5 > r17 ? 1 : (r5 == r17 ? 0 : -1))
            if (r8 != 0) goto L_0x02fd
            goto L_0x0304
        L_0x02fd:
            double r3 = (double) r3
            double r8 = (double) r5
            double r3 = r3 / r8
            long r3 = java.lang.Math.round(r3)
        L_0x0304:
            com.google.android.gms.internal.ads.An r5 = r0.E
            r5.getClass()
            long r8 = java.lang.System.currentTimeMillis()
            long r3 = com.google.android.gms.internal.ads.So.w(r3)
            long r8 = r8 - r3
            r4 = r16
            com.google.android.gms.internal.ads.Wt r3 = r4.f12846l
            if (r3 == 0) goto L_0x032c
            java.lang.Object r3 = r3.f12653r
            com.google.android.gms.internal.ads.aF r3 = (com.google.android.gms.internal.ads.C0891aF) r3
            com.google.android.gms.internal.ads.br r3 = r3.f13224R0
            java.lang.Object r4 = r3.f13568s
            android.os.Handler r4 = (android.os.Handler) r4
            if (r4 == 0) goto L_0x032c
            com.google.android.gms.internal.ads.ME r5 = new com.google.android.gms.internal.ads.ME
            r5.<init>(r3, r8)
            r4.post(r5)
        L_0x032c:
            r0.f11791A = r1
            r0.f11819z = r6
            r0.f11792B = r10
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.SE.a(boolean):long");
    }

    public final void b(AudioTrack audioTrack, boolean z3, int i6, int i7, int i8) {
        long j5;
        this.f11797c = audioTrack;
        this.f11798d = i8;
        this.f11799e = new RE(audioTrack);
        this.f11800f = audioTrack.getSampleRate();
        if (z3) {
            int i9 = So.f11890a;
        }
        boolean c2 = So.c(i6);
        this.f11808o = c2;
        if (c2) {
            j5 = So.u((long) (i8 / i7), this.f11800f);
        } else {
            j5 = -9223372036854775807L;
        }
        this.f11801g = j5;
        this.f11811r = 0;
        this.f11812s = 0;
        this.f11807n = false;
        this.f11815v = -9223372036854775807L;
        this.f11816w = -9223372036854775807L;
        this.f11809p = 0;
        this.f11806m = 0;
        this.f11802h = 1.0f;
    }

    /* JADX WARNING: Removed duplicated region for block: B:6:0x002b A[RETURN] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean c(long r10) {
        /*
            r9 = this;
            long r0 = r9.f11815v
            r2 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            r1 = 0
            if (r0 == 0) goto L_0x0015
            long r2 = r9.d()
            int r10 = (r10 > r2 ? 1 : (r10 == r2 ? 0 : -1))
            if (r10 > 0) goto L_0x002c
            goto L_0x002b
        L_0x0015:
            long r2 = r9.a(r1)
            int r0 = r9.f11800f
            int r4 = com.google.android.gms.internal.ads.So.f11890a
            java.math.RoundingMode r8 = java.math.RoundingMode.UP
            long r4 = (long) r0
            r6 = 1000000(0xf4240, double:4.940656E-318)
            long r2 = com.google.android.gms.internal.ads.So.v(r2, r4, r6, r8)
            int r10 = (r10 > r2 ? 1 : (r10 == r2 ? 0 : -1))
            if (r10 > 0) goto L_0x002c
        L_0x002b:
            return r1
        L_0x002c:
            r10 = 1
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.SE.c(long):boolean");
    }

    public final long d() {
        this.E.getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (this.f11815v != -9223372036854775807L) {
            AudioTrack audioTrack = this.f11797c;
            audioTrack.getClass();
            if (audioTrack.getPlayState() == 2) {
                return this.f11817x;
            }
            return Math.min(this.f11818y, this.f11817x + So.v(So.s(So.t(elapsedRealtime) - this.f11815v, this.f11802h), (long) this.f11800f, 1000000, RoundingMode.UP));
        }
        if (elapsedRealtime - this.f11810q >= 5) {
            AudioTrack audioTrack2 = this.f11797c;
            audioTrack2.getClass();
            int playState = audioTrack2.getPlayState();
            if (playState != 1) {
                long playbackHeadPosition = (long) audioTrack2.getPlaybackHeadPosition();
                int i6 = So.f11890a;
                long j5 = playbackHeadPosition & KeyboardMap.kValueMask;
                if (i6 <= 29) {
                    if (j5 == 0) {
                        if (this.f11811r <= 0 || playState != 3) {
                            j5 = 0;
                        } else if (this.f11816w == -9223372036854775807L) {
                            this.f11816w = elapsedRealtime;
                        }
                    }
                    this.f11816w = -9223372036854775807L;
                }
                if (this.f11811r > j5) {
                    this.f11812s++;
                }
                this.f11811r = j5;
            }
            this.f11810q = elapsedRealtime;
        }
        return this.f11811r + (this.f11812s << 32);
    }
}
