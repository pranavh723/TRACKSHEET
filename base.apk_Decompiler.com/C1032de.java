package com.google.android.gms.internal.ads;

import M1.r;
import android.content.Context;
import android.net.Uri;
import java.io.IOException;
import java.io.InputStream;
import java.util.Collections;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;
import m2.b;

/* renamed from: com.google.android.gms.internal.ads.de  reason: case insensitive filesystem */
public final class C1032de implements Xu {

    /* renamed from: A  reason: collision with root package name */
    public boolean f13882A = false;

    /* renamed from: B  reason: collision with root package name */
    public boolean f13883B = false;

    /* renamed from: C  reason: collision with root package name */
    public Dw f13884C;

    /* renamed from: r  reason: collision with root package name */
    public final Context f13885r;

    /* renamed from: s  reason: collision with root package name */
    public final C1313jy f13886s;

    /* renamed from: t  reason: collision with root package name */
    public final String f13887t;

    /* renamed from: u  reason: collision with root package name */
    public final int f13888u;

    /* renamed from: v  reason: collision with root package name */
    public final boolean f13889v;

    /* renamed from: w  reason: collision with root package name */
    public InputStream f13890w;

    /* renamed from: x  reason: collision with root package name */
    public boolean f13891x;

    /* renamed from: y  reason: collision with root package name */
    public Uri f13892y;

    /* renamed from: z  reason: collision with root package name */
    public volatile C1673s6 f13893z;

    public C1032de(Context context, C1313jy jyVar, String str, int i6) {
        this.f13885r = context;
        this.f13886s = jyVar;
        this.f13887t = str;
        this.f13888u = i6;
        new AtomicLong(-1);
        this.f13889v = ((Boolean) r.f3035d.f3038c.a(H7.f9943S1)).booleanValue();
    }

    /* JADX WARNING: Missing exception handler attribute for start block: B:18:0x0094 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final long a(com.google.android.gms.internal.ads.Dw r10) {
        /*
            r9 = this;
            boolean r0 = r9.f13891x
            if (r0 != 0) goto L_0x0123
            r0 = 1
            r9.f13891x = r0
            android.net.Uri r0 = r10.f9395a
            r9.f13892y = r0
            r9.f13884C = r10
            com.google.android.gms.internal.ads.s6 r0 = com.google.android.gms.internal.ads.C1673s6.b(r0)
            r9.f13893z = r0
            com.google.android.gms.internal.ads.D7 r0 = com.google.android.gms.internal.ads.H7.f10071m4
            M1.r r1 = M1.r.f3035d
            com.google.android.gms.internal.ads.F7 r2 = r1.f3038c
            java.lang.Object r0 = r2.a(r0)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            r2 = 0
            java.lang.String r3 = ""
            if (r0 == 0) goto L_0x00ad
            com.google.android.gms.internal.ads.s6 r0 = r9.f13893z
            if (r0 == 0) goto L_0x00f4
            com.google.android.gms.internal.ads.s6 r0 = r9.f13893z
            long r4 = r10.f9397c
            r0.f16425y = r4
            com.google.android.gms.internal.ads.s6 r10 = r9.f13893z
            java.lang.String r0 = r9.f13887t
            if (r0 != 0) goto L_0x0039
            goto L_0x003a
        L_0x0039:
            r3 = r0
        L_0x003a:
            r10.f16426z = r3
            com.google.android.gms.internal.ads.s6 r10 = r9.f13893z
            int r0 = r9.f13888u
            r10.f16417A = r0
            com.google.android.gms.internal.ads.s6 r10 = r9.f13893z
            boolean r10 = r10.f16424x
            if (r10 == 0) goto L_0x0053
            com.google.android.gms.internal.ads.D7 r10 = com.google.android.gms.internal.ads.H7.f10083o4
            com.google.android.gms.internal.ads.F7 r0 = r1.f3038c
            java.lang.Object r10 = r0.a(r10)
            java.lang.Long r10 = (java.lang.Long) r10
            goto L_0x005d
        L_0x0053:
            com.google.android.gms.internal.ads.D7 r10 = com.google.android.gms.internal.ads.H7.f10077n4
            com.google.android.gms.internal.ads.F7 r0 = r1.f3038c
            java.lang.Object r10 = r0.a(r10)
            java.lang.Long r10 = (java.lang.Long) r10
        L_0x005d:
            long r0 = r10.longValue()
            L1.m r10 = L1.m.f2706B
            m2.a r10 = r10.j
            r10.getClass()
            android.os.SystemClock.elapsedRealtime()
            android.content.Context r10 = r9.f13885r
            com.google.android.gms.internal.ads.s6 r3 = r9.f13893z
            com.google.android.gms.internal.ads.u6 r10 = com.google.android.gms.internal.ads.C1712t1.o(r10, r3)
            r3 = 0
            java.util.concurrent.TimeUnit r4 = java.util.concurrent.TimeUnit.MILLISECONDS     // Catch:{ ExecutionException | TimeoutException -> 0x009f, InterruptedException -> 0x0094 }
            com.google.android.gms.internal.ads.Bw r5 = r10.f9630r     // Catch:{ ExecutionException | TimeoutException -> 0x009f, InterruptedException -> 0x0094 }
            java.lang.Object r0 = r5.get(r0, r4)     // Catch:{ ExecutionException | TimeoutException -> 0x009f, InterruptedException -> 0x0094 }
            com.google.android.gms.internal.ads.w6 r0 = (com.google.android.gms.internal.ads.C1849w6) r0     // Catch:{ ExecutionException | TimeoutException -> 0x009f, InterruptedException -> 0x0094 }
            r0.getClass()     // Catch:{ ExecutionException | TimeoutException -> 0x009f, InterruptedException -> 0x0094 }
            boolean r1 = r0.f17332c     // Catch:{ ExecutionException | TimeoutException -> 0x009f, InterruptedException -> 0x0094 }
            r9.f13882A = r1     // Catch:{ ExecutionException | TimeoutException -> 0x009f, InterruptedException -> 0x0094 }
            boolean r1 = r0.f17334e     // Catch:{ ExecutionException | TimeoutException -> 0x009f, InterruptedException -> 0x0094 }
            r9.f13883B = r1     // Catch:{ ExecutionException | TimeoutException -> 0x009f, InterruptedException -> 0x0094 }
            boolean r1 = r9.f()     // Catch:{ ExecutionException | TimeoutException -> 0x009f, InterruptedException -> 0x0094 }
            if (r1 != 0) goto L_0x00a2
            com.google.android.gms.internal.ads.v6 r0 = r0.f17330a     // Catch:{ ExecutionException | TimeoutException -> 0x009f, InterruptedException -> 0x0094 }
            r9.f13890w = r0     // Catch:{ ExecutionException | TimeoutException -> 0x009f, InterruptedException -> 0x0094 }
            goto L_0x00a2
        L_0x0094:
            r10.cancel(r3)     // Catch:{ all -> 0x00a2 }
            java.lang.Thread r10 = java.lang.Thread.currentThread()     // Catch:{ all -> 0x00a2 }
            r10.interrupt()     // Catch:{ all -> 0x00a2 }
            goto L_0x00a2
        L_0x009f:
            r10.cancel(r3)     // Catch:{ all -> 0x00a2 }
        L_0x00a2:
            L1.m r10 = L1.m.f2706B
            m2.a r10 = r10.j
            r10.getClass()
            android.os.SystemClock.elapsedRealtime()
            throw r2
        L_0x00ad:
            com.google.android.gms.internal.ads.s6 r0 = r9.f13893z
            if (r0 == 0) goto L_0x00d1
            com.google.android.gms.internal.ads.s6 r0 = r9.f13893z
            long r1 = r10.f9397c
            r0.f16425y = r1
            com.google.android.gms.internal.ads.s6 r0 = r9.f13893z
            java.lang.String r1 = r9.f13887t
            if (r1 != 0) goto L_0x00be
            goto L_0x00bf
        L_0x00be:
            r3 = r1
        L_0x00bf:
            r0.f16426z = r3
            com.google.android.gms.internal.ads.s6 r0 = r9.f13893z
            int r1 = r9.f13888u
            r0.f16417A = r1
            L1.m r0 = L1.m.f2706B
            com.google.android.gms.internal.ads.o6 r0 = r0.f2716i
            com.google.android.gms.internal.ads.s6 r1 = r9.f13893z
            com.google.android.gms.internal.ads.p6 r2 = r0.f(r1)
        L_0x00d1:
            if (r2 == 0) goto L_0x00f4
            boolean r0 = r2.c()
            if (r0 == 0) goto L_0x00f4
            boolean r0 = r2.g()
            r9.f13882A = r0
            boolean r0 = r2.f()
            r9.f13883B = r0
            boolean r0 = r9.f()
            if (r0 != 0) goto L_0x00f4
            android.os.ParcelFileDescriptor$AutoCloseInputStream r10 = r2.b()
            r9.f13890w = r10
            r0 = -1
            return r0
        L_0x00f4:
            com.google.android.gms.internal.ads.s6 r0 = r9.f13893z
            if (r0 == 0) goto L_0x011a
            java.util.Map r3 = r10.f9396b
            long r4 = r10.f9397c
            long r6 = r10.f9398d
            int r8 = r10.f9399e
            com.google.android.gms.internal.ads.s6 r10 = r9.f13893z
            java.lang.String r10 = r10.f16418r
            android.net.Uri r2 = android.net.Uri.parse(r10)
            if (r2 == 0) goto L_0x0112
            com.google.android.gms.internal.ads.Dw r1 = new com.google.android.gms.internal.ads.Dw
            r1.<init>(r2, r3, r4, r6, r8)
            r9.f13884C = r1
            goto L_0x011a
        L_0x0112:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = "The uri must be set."
            r10.<init>(r0)
            throw r10
        L_0x011a:
            com.google.android.gms.internal.ads.jy r10 = r9.f13886s
            com.google.android.gms.internal.ads.Dw r0 = r9.f13884C
            long r0 = r10.a(r0)
            return r0
        L_0x0123:
            java.io.IOException r10 = new java.io.IOException
            java.lang.String r0 = "Attempt to open an already open CacheDataSource."
            r10.<init>(r0)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C1032de.a(com.google.android.gms.internal.ads.Dw):long");
    }

    public final /* synthetic */ Map b() {
        return Collections.EMPTY_MAP;
    }

    public final void d(C1810vB vBVar) {
    }

    public final int e(byte[] bArr, int i6, int i7) {
        if (this.f13891x) {
            InputStream inputStream = this.f13890w;
            if (inputStream != null) {
                return inputStream.read(bArr, i6, i7);
            }
            return this.f13886s.e(bArr, i6, i7);
        }
        throw new IOException("Attempt to read closed CacheDataSource.");
    }

    public final boolean f() {
        if (!this.f13889v) {
            return false;
        }
        D7 d7 = H7.f10090p4;
        r rVar = r.f3035d;
        if (((Boolean) rVar.f3038c.a(d7)).booleanValue() && !this.f13882A) {
            return true;
        }
        if (!((Boolean) rVar.f3038c.a(H7.f10097q4)).booleanValue() || this.f13883B) {
            return false;
        }
        return true;
    }

    public final void h() {
        if (this.f13891x) {
            this.f13891x = false;
            this.f13892y = null;
            InputStream inputStream = this.f13890w;
            if (inputStream != null) {
                b.d(inputStream);
                this.f13890w = null;
                return;
            }
            this.f13886s.h();
            return;
        }
        throw new IOException("Attempt to close an already closed CacheDataSource.");
    }

    public final Uri j() {
        return this.f13892y;
    }
}
