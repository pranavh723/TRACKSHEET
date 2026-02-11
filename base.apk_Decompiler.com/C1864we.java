package com.google.android.gms.internal.ads;

import M1.r;
import N2.c;
import android.content.Context;
import android.net.Uri;
import java.io.IOException;
import java.io.InputStream;
import java.util.concurrent.atomic.AtomicLong;
import m2.b;

/* renamed from: com.google.android.gms.internal.ads.we  reason: case insensitive filesystem */
public final class C1864we extends C1703st {

    /* renamed from: A  reason: collision with root package name */
    public InputStream f17364A;

    /* renamed from: B  reason: collision with root package name */
    public boolean f17365B;

    /* renamed from: C  reason: collision with root package name */
    public Uri f17366C;

    /* renamed from: D  reason: collision with root package name */
    public volatile C1673s6 f17367D;
    public boolean E = false;

    /* renamed from: F  reason: collision with root package name */
    public boolean f17368F = false;

    /* renamed from: G  reason: collision with root package name */
    public boolean f17369G = false;

    /* renamed from: H  reason: collision with root package name */
    public boolean f17370H = false;
    public long I = 0;

    /* renamed from: J  reason: collision with root package name */
    public c f17371J = null;

    /* renamed from: K  reason: collision with root package name */
    public final AtomicLong f17372K = new AtomicLong(-1);

    /* renamed from: L  reason: collision with root package name */
    public final C1747tt f17373L;

    /* renamed from: v  reason: collision with root package name */
    public final Context f17374v;

    /* renamed from: w  reason: collision with root package name */
    public final Xu f17375w;

    /* renamed from: x  reason: collision with root package name */
    public final String f17376x;

    /* renamed from: y  reason: collision with root package name */
    public final int f17377y;

    /* renamed from: z  reason: collision with root package name */
    public final boolean f17378z = ((Boolean) r.f3035d.f3038c.a(H7.f9943S1)).booleanValue();

    public C1864we(Context context, Xu xu, String str, int i6, C1810vB vBVar, C1747tt ttVar) {
        super(false);
        this.f17374v = context;
        this.f17375w = xu;
        this.f17373L = ttVar;
        this.f17376x = str;
        this.f17377y = i6;
        d(vBVar);
    }

    /* JADX WARNING: Removed duplicated region for block: B:105:0x0203  */
    /* JADX WARNING: Removed duplicated region for block: B:49:0x0132  */
    /* JADX WARNING: Removed duplicated region for block: B:60:0x015e  */
    /* JADX WARNING: Removed duplicated region for block: B:64:0x017f  */
    /* JADX WARNING: Unknown top exception splitter block from list: {B:45:0x0112=Splitter:B:45:0x0112, B:56:0x0145=Splitter:B:56:0x0145} */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final long a(com.google.android.gms.internal.ads.Dw r15) {
        /*
            r14 = this;
            java.lang.String r1 = "ms"
            java.lang.String r2 = "Cache connection took "
            boolean r0 = r14.f17365B
            if (r0 != 0) goto L_0x022b
            r3 = 1
            r14.f17365B = r3
            android.net.Uri r0 = r15.f9395a
            r14.f17366C = r0
            boolean r0 = r14.f17378z
            if (r0 != 0) goto L_0x0016
            r14.k(r15)
        L_0x0016:
            android.net.Uri r0 = r15.f9395a
            com.google.android.gms.internal.ads.s6 r0 = com.google.android.gms.internal.ads.C1673s6.b(r0)
            r14.f17367D = r0
            com.google.android.gms.internal.ads.D7 r0 = com.google.android.gms.internal.ads.H7.f10071m4
            M1.r r4 = M1.r.f3035d
            com.google.android.gms.internal.ads.F7 r5 = r4.f3038c
            java.lang.Object r0 = r5.a(r0)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            java.lang.String r5 = ""
            r6 = -1
            r8 = 0
            if (r0 == 0) goto L_0x0197
            com.google.android.gms.internal.ads.s6 r0 = r14.f17367D
            if (r0 == 0) goto L_0x01fd
            com.google.android.gms.internal.ads.s6 r0 = r14.f17367D
            long r9 = r15.f9397c
            r0.f16425y = r9
            com.google.android.gms.internal.ads.s6 r0 = r14.f17367D
            java.lang.String r9 = r14.f17376x
            if (r9 != 0) goto L_0x0046
            goto L_0x0047
        L_0x0046:
            r5 = r9
        L_0x0047:
            r0.f16426z = r5
            com.google.android.gms.internal.ads.s6 r0 = r14.f17367D
            int r5 = r14.f17377y
            r0.f16417A = r5
            com.google.android.gms.internal.ads.s6 r0 = r14.f17367D
            boolean r0 = r0.f16424x
            if (r0 == 0) goto L_0x0060
            com.google.android.gms.internal.ads.D7 r0 = com.google.android.gms.internal.ads.H7.f10083o4
            com.google.android.gms.internal.ads.F7 r4 = r4.f3038c
            java.lang.Object r0 = r4.a(r0)
            java.lang.Long r0 = (java.lang.Long) r0
            goto L_0x006a
        L_0x0060:
            com.google.android.gms.internal.ads.D7 r0 = com.google.android.gms.internal.ads.H7.f10077n4
            com.google.android.gms.internal.ads.F7 r4 = r4.f3038c
            java.lang.Object r0 = r4.a(r0)
            java.lang.Long r0 = (java.lang.Long) r0
        L_0x006a:
            long r4 = r0.longValue()
            L1.m r0 = L1.m.f2706B
            m2.a r9 = r0.j
            r9.getClass()
            long r9 = android.os.SystemClock.elapsedRealtime()
            android.content.Context r11 = r14.f17374v
            com.google.android.gms.internal.ads.s6 r12 = r14.f17367D
            com.google.android.gms.internal.ads.u6 r11 = com.google.android.gms.internal.ads.C1712t1.o(r11, r12)
            java.util.concurrent.TimeUnit r12 = java.util.concurrent.TimeUnit.MILLISECONDS     // Catch:{ ExecutionException | TimeoutException -> 0x0144, InterruptedException -> 0x0111, all -> 0x010d }
            com.google.android.gms.internal.ads.Bw r13 = r11.f9630r     // Catch:{ ExecutionException | TimeoutException -> 0x0144, InterruptedException -> 0x0111, all -> 0x010d }
            java.lang.Object r4 = r13.get(r4, r12)     // Catch:{ ExecutionException | TimeoutException -> 0x0144, InterruptedException -> 0x0111, all -> 0x010d }
            com.google.android.gms.internal.ads.w6 r4 = (com.google.android.gms.internal.ads.C1849w6) r4     // Catch:{ ExecutionException | TimeoutException -> 0x0144, InterruptedException -> 0x0111, all -> 0x010d }
            boolean r5 = r4.f17331b     // Catch:{ ExecutionException | TimeoutException -> 0x010b, InterruptedException -> 0x0109, all -> 0x00d8 }
            r14.E = r5     // Catch:{ ExecutionException | TimeoutException -> 0x010b, InterruptedException -> 0x0109, all -> 0x00d8 }
            boolean r5 = r4.f17332c     // Catch:{ ExecutionException | TimeoutException -> 0x010b, InterruptedException -> 0x0109, all -> 0x00d8 }
            r14.f17369G = r5     // Catch:{ ExecutionException | TimeoutException -> 0x010b, InterruptedException -> 0x0109, all -> 0x00d8 }
            boolean r5 = r4.f17334e     // Catch:{ ExecutionException | TimeoutException -> 0x010b, InterruptedException -> 0x0109, all -> 0x00d8 }
            r14.f17370H = r5     // Catch:{ ExecutionException | TimeoutException -> 0x010b, InterruptedException -> 0x0109, all -> 0x00d8 }
            long r12 = r4.f17333d     // Catch:{ ExecutionException | TimeoutException -> 0x010b, InterruptedException -> 0x0109, all -> 0x00d8 }
            r14.I = r12     // Catch:{ ExecutionException | TimeoutException -> 0x010b, InterruptedException -> 0x0109, all -> 0x00d8 }
            boolean r5 = r14.l()     // Catch:{ ExecutionException | TimeoutException -> 0x010b, InterruptedException -> 0x0109, all -> 0x00d8 }
            if (r5 != 0) goto L_0x00dc
            com.google.android.gms.internal.ads.v6 r4 = r4.f17330a     // Catch:{ ExecutionException | TimeoutException -> 0x010b, InterruptedException -> 0x0109, all -> 0x00d8 }
            r14.f17364A = r4     // Catch:{ ExecutionException | TimeoutException -> 0x010b, InterruptedException -> 0x0109, all -> 0x00d8 }
            boolean r4 = r14.f17378z     // Catch:{ ExecutionException | TimeoutException -> 0x010b, InterruptedException -> 0x0109, all -> 0x00d8 }
            if (r4 == 0) goto L_0x00ac
            r14.k(r15)     // Catch:{ ExecutionException | TimeoutException -> 0x010b, InterruptedException -> 0x0109, all -> 0x00d8 }
        L_0x00ac:
            m2.a r15 = r0.j
            r15.getClass()
            long r4 = android.os.SystemClock.elapsedRealtime()
            long r4 = r4 - r9
            com.google.android.gms.internal.ads.tt r15 = r14.f17373L
            java.lang.Object r15 = r15.f16815s
            com.google.android.gms.internal.ads.Ae r15 = (com.google.android.gms.internal.ads.C0697Ae) r15
            com.google.android.gms.internal.ads.Rd r15 = r15.f8769A
            if (r15 == 0) goto L_0x00c3
            r15.c(r4, r3)
        L_0x00c3:
            r14.f17368F = r3
            java.lang.StringBuilder r15 = new java.lang.StringBuilder
            r15.<init>(r2)
            r15.append(r4)
            r15.append(r1)
            java.lang.String r15 = r15.toString()
            P1.F.m(r15)
            return r6
        L_0x00d8:
            r0 = move-exception
            r15 = r0
            goto L_0x0169
        L_0x00dc:
            m2.a r0 = r0.j
            r0.getClass()
            long r4 = android.os.SystemClock.elapsedRealtime()
            long r4 = r4 - r9
            com.google.android.gms.internal.ads.tt r0 = r14.f17373L
            java.lang.Object r0 = r0.f16815s
            com.google.android.gms.internal.ads.Ae r0 = (com.google.android.gms.internal.ads.C0697Ae) r0
            com.google.android.gms.internal.ads.Rd r0 = r0.f8769A
            if (r0 == 0) goto L_0x00f3
            r0.c(r4, r3)
        L_0x00f3:
            r14.f17368F = r3
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>(r2)
            r0.append(r4)
        L_0x00fd:
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            P1.F.m(r0)
            goto L_0x01fd
        L_0x0109:
            r4 = r3
            goto L_0x0112
        L_0x010b:
            r4 = r3
            goto L_0x0145
        L_0x010d:
            r0 = move-exception
            r15 = r0
            r3 = r8
            goto L_0x0169
        L_0x0111:
            r4 = r8
        L_0x0112:
            r11.cancel(r3)     // Catch:{ all -> 0x0140 }
            java.lang.Thread r0 = java.lang.Thread.currentThread()     // Catch:{ all -> 0x0140 }
            r0.interrupt()     // Catch:{ all -> 0x0140 }
            L1.m r0 = L1.m.f2706B
            m2.a r0 = r0.j
            r0.getClass()
            long r5 = android.os.SystemClock.elapsedRealtime()
            long r5 = r5 - r9
            com.google.android.gms.internal.ads.tt r0 = r14.f17373L
            java.lang.Object r0 = r0.f16815s
            com.google.android.gms.internal.ads.Ae r0 = (com.google.android.gms.internal.ads.C0697Ae) r0
            com.google.android.gms.internal.ads.Rd r0 = r0.f8769A
            if (r0 == 0) goto L_0x0135
            r0.c(r5, r4)
        L_0x0135:
            r14.f17368F = r4
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>(r2)
        L_0x013c:
            r0.append(r5)
            goto L_0x00fd
        L_0x0140:
            r0 = move-exception
            r15 = r0
            r3 = r4
            goto L_0x0169
        L_0x0144:
            r4 = r8
        L_0x0145:
            r11.cancel(r3)     // Catch:{ all -> 0x0140 }
            L1.m r0 = L1.m.f2706B
            m2.a r0 = r0.j
            r0.getClass()
            long r5 = android.os.SystemClock.elapsedRealtime()
            long r5 = r5 - r9
            com.google.android.gms.internal.ads.tt r0 = r14.f17373L
            java.lang.Object r0 = r0.f16815s
            com.google.android.gms.internal.ads.Ae r0 = (com.google.android.gms.internal.ads.C0697Ae) r0
            com.google.android.gms.internal.ads.Rd r0 = r0.f8769A
            if (r0 == 0) goto L_0x0161
            r0.c(r5, r4)
        L_0x0161:
            r14.f17368F = r4
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>(r2)
            goto L_0x013c
        L_0x0169:
            L1.m r0 = L1.m.f2706B
            m2.a r0 = r0.j
            r0.getClass()
            long r4 = android.os.SystemClock.elapsedRealtime()
            long r4 = r4 - r9
            com.google.android.gms.internal.ads.tt r0 = r14.f17373L
            java.lang.Object r0 = r0.f16815s
            com.google.android.gms.internal.ads.Ae r0 = (com.google.android.gms.internal.ads.C0697Ae) r0
            com.google.android.gms.internal.ads.Rd r0 = r0.f8769A
            if (r0 == 0) goto L_0x0182
            r0.c(r4, r3)
        L_0x0182:
            r14.f17368F = r3
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>(r2)
            r0.append(r4)
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            P1.F.m(r0)
            throw r15
        L_0x0197:
            com.google.android.gms.internal.ads.s6 r0 = r14.f17367D
            if (r0 == 0) goto L_0x01bd
            com.google.android.gms.internal.ads.s6 r0 = r14.f17367D
            long r1 = r15.f9397c
            r0.f16425y = r1
            com.google.android.gms.internal.ads.s6 r0 = r14.f17367D
            java.lang.String r1 = r14.f17376x
            if (r1 != 0) goto L_0x01a8
            goto L_0x01a9
        L_0x01a8:
            r5 = r1
        L_0x01a9:
            r0.f16426z = r5
            com.google.android.gms.internal.ads.s6 r0 = r14.f17367D
            int r1 = r14.f17377y
            r0.f16417A = r1
            L1.m r0 = L1.m.f2706B
            com.google.android.gms.internal.ads.o6 r0 = r0.f2716i
            com.google.android.gms.internal.ads.s6 r1 = r14.f17367D
            com.google.android.gms.internal.ads.p6 r0 = r0.f(r1)
        L_0x01bb:
            r1 = r0
            goto L_0x01bf
        L_0x01bd:
            r0 = 0
            goto L_0x01bb
        L_0x01bf:
            if (r1 == 0) goto L_0x01fd
            boolean r0 = r1.c()
            if (r0 == 0) goto L_0x01fd
            monitor-enter(r1)
            boolean r0 = r1.f15755s     // Catch:{ all -> 0x01f9 }
            monitor-exit(r1)
            r14.E = r0
            boolean r0 = r1.g()
            r14.f17369G = r0
            boolean r0 = r1.f()
            r14.f17370H = r0
            monitor-enter(r1)
            long r4 = r1.f15757u     // Catch:{ all -> 0x01f5 }
            monitor-exit(r1)
            r14.I = r4
            r14.f17368F = r3
            boolean r0 = r14.l()
            if (r0 != 0) goto L_0x01fd
            android.os.ParcelFileDescriptor$AutoCloseInputStream r0 = r1.b()
            r14.f17364A = r0
            boolean r0 = r14.f17378z
            if (r0 == 0) goto L_0x01f4
            r14.k(r15)
        L_0x01f4:
            return r6
        L_0x01f5:
            r0 = move-exception
            r15 = r0
            monitor-exit(r1)     // Catch:{ all -> 0x01f5 }
            throw r15
        L_0x01f9:
            r0 = move-exception
            r15 = r0
            monitor-exit(r1)     // Catch:{ all -> 0x01f9 }
            throw r15
        L_0x01fd:
            r14.f17368F = r8
            com.google.android.gms.internal.ads.s6 r0 = r14.f17367D
            if (r0 == 0) goto L_0x0224
            java.util.Map r3 = r15.f9396b
            long r4 = r15.f9397c
            long r6 = r15.f9398d
            int r8 = r15.f9399e
            com.google.android.gms.internal.ads.s6 r15 = r14.f17367D
            java.lang.String r15 = r15.f16418r
            android.net.Uri r2 = android.net.Uri.parse(r15)
            if (r2 == 0) goto L_0x021c
            com.google.android.gms.internal.ads.Dw r1 = new com.google.android.gms.internal.ads.Dw
            r1.<init>(r2, r3, r4, r6, r8)
            r15 = r1
            goto L_0x0224
        L_0x021c:
            java.lang.IllegalStateException r15 = new java.lang.IllegalStateException
            java.lang.String r0 = "The uri must be set."
            r15.<init>(r0)
            throw r15
        L_0x0224:
            com.google.android.gms.internal.ads.Xu r0 = r14.f17375w
            long r0 = r0.a(r15)
            return r0
        L_0x022b:
            java.io.IOException r15 = new java.io.IOException
            java.lang.String r0 = "Attempt to open an already open GcacheDataSource."
            r15.<init>(r0)
            throw r15
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C1864we.a(com.google.android.gms.internal.ads.Dw):long");
    }

    public final int e(byte[] bArr, int i6, int i7) {
        int i8;
        if (this.f17365B) {
            InputStream inputStream = this.f17364A;
            if (inputStream != null) {
                i8 = inputStream.read(bArr, i6, i7);
            } else {
                i8 = this.f17375w.e(bArr, i6, i7);
            }
            if (this.f17378z && this.f17364A == null) {
                return i8;
            }
            w(i8);
            return i8;
        }
        throw new IOException("Attempt to read closed GcacheDataSource.");
    }

    public final void h() {
        if (this.f17365B) {
            boolean z3 = false;
            this.f17365B = false;
            this.f17366C = null;
            if (!this.f17378z || this.f17364A != null) {
                z3 = true;
            }
            InputStream inputStream = this.f17364A;
            if (inputStream != null) {
                b.d(inputStream);
                this.f17364A = null;
            } else {
                this.f17375w.h();
            }
            if (z3) {
                f();
                return;
            }
            return;
        }
        throw new IOException("Attempt to close an already closed GcacheDataSource.");
    }

    public final Uri j() {
        return this.f17366C;
    }

    public final boolean l() {
        if (!this.f17378z) {
            return false;
        }
        D7 d7 = H7.f10090p4;
        r rVar = r.f3035d;
        if (((Boolean) rVar.f3038c.a(d7)).booleanValue() && !this.f17369G) {
            return true;
        }
        if (!((Boolean) rVar.f3038c.a(H7.f10097q4)).booleanValue() || this.f17370H) {
            return false;
        }
        return true;
    }
}
