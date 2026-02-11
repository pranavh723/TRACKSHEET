package com.google.android.gms.internal.ads;

import android.os.Handler;
import android.os.Looper;
import c5.C0691h;
import n5.h;

/* renamed from: com.google.android.gms.internal.ads.mF  reason: case insensitive filesystem */
public final class C1419mF extends Handler {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f15195a = 1;

    /* renamed from: b  reason: collision with root package name */
    public final Object f15196b;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C1419mF(C1507oF oFVar, Looper looper) {
        super(looper);
        this.f15196b = oFVar;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v4, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v3, resolved type: com.google.android.gms.internal.ads.nF} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void handleMessage(android.os.Message r12) {
        /*
            r11 = this;
            int r0 = r11.f15195a
            switch(r0) {
                case 0: goto L_0x004d;
                default: goto L_0x0005;
            }
        L_0x0005:
            java.lang.String r0 = "msg"
            n5.h.e(r0, r12)
            int r0 = r12.what
            r1 = 3
            java.lang.String r2 = "SessionLifecycleClient"
            if (r0 != r1) goto L_0x0038
            android.os.Bundle r12 = r12.getData()
            if (r12 == 0) goto L_0x001f
            java.lang.String r0 = "SessionUpdateExtra"
            java.lang.String r12 = r12.getString(r0)
            if (r12 != 0) goto L_0x0021
        L_0x001f:
            java.lang.String r12 = ""
        L_0x0021:
            java.lang.String r0 = "Session update received."
            android.util.Log.d(r2, r0)
            java.lang.Object r0 = r11.f15196b
            c5.h r0 = (c5.C0691h) r0
            C5.d r0 = x5.C2931v.b(r0)
            o4.X r2 = new o4.X
            r3 = 0
            r2.<init>(r12, r3)
            x5.C2931v.p(r0, r3, r3, r2, r1)
            goto L_0x004c
        L_0x0038:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Received unexpected event from the SessionLifecycleService: "
            r0.<init>(r1)
            r0.append(r12)
            java.lang.String r0 = r0.toString()
            android.util.Log.w(r2, r0)
            super.handleMessage(r12)
        L_0x004c:
            return
        L_0x004d:
            java.lang.Object r0 = r11.f15196b
            r1 = r0
            com.google.android.gms.internal.ads.oF r1 = (com.google.android.gms.internal.ads.C1507oF) r1
            int r0 = r12.what
            r2 = 1
            if (r0 == r2) goto L_0x00ad
            r2 = 2
            if (r0 == r2) goto L_0x008a
            r2 = 3
            r3 = 0
            if (r0 == r2) goto L_0x0084
            r2 = 4
            if (r0 == r2) goto L_0x0072
            java.util.concurrent.atomic.AtomicReference r0 = r1.f15535d
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            int r12 = r12.what
            java.lang.String r12 = java.lang.String.valueOf(r12)
            r1.<init>(r12)
            com.google.android.gms.internal.ads.J7.q(r0, r1)
            goto L_0x00c8
        L_0x0072:
            java.lang.Object r12 = r12.obj
            android.os.Bundle r12 = (android.os.Bundle) r12
            android.media.MediaCodec r0 = r1.f15532a     // Catch:{ RuntimeException -> 0x007c }
            r0.setParameters(r12)     // Catch:{ RuntimeException -> 0x007c }
            goto L_0x00c8
        L_0x007c:
            r0 = move-exception
            r12 = r0
            java.util.concurrent.atomic.AtomicReference r0 = r1.f15535d
            com.google.android.gms.internal.ads.J7.q(r0, r12)
            goto L_0x00c8
        L_0x0084:
            f3.b r12 = r1.f15536e
            r12.b()
            goto L_0x00c8
        L_0x008a:
            java.lang.Object r12 = r12.obj
            r3 = r12
            com.google.android.gms.internal.ads.nF r3 = (com.google.android.gms.internal.ads.C1463nF) r3
            int r5 = r3.f15359a
            android.media.MediaCodec$CryptoInfo r7 = r3.f15361c
            long r8 = r3.f15362d
            int r10 = r3.f15363e
            java.lang.Object r12 = com.google.android.gms.internal.ads.C1507oF.f15531h     // Catch:{ RuntimeException -> 0x00a5 }
            monitor-enter(r12)     // Catch:{ RuntimeException -> 0x00a5 }
            android.media.MediaCodec r4 = r1.f15532a     // Catch:{ all -> 0x00a2 }
            r6 = 0
            r4.queueSecureInputBuffer(r5, r6, r7, r8, r10)     // Catch:{ all -> 0x00a2 }
            monitor-exit(r12)     // Catch:{ all -> 0x00a2 }
            goto L_0x00c8
        L_0x00a2:
            r0 = move-exception
            monitor-exit(r12)     // Catch:{ all -> 0x00a2 }
            throw r0     // Catch:{ RuntimeException -> 0x00a5 }
        L_0x00a5:
            r0 = move-exception
            r12 = r0
            java.util.concurrent.atomic.AtomicReference r0 = r1.f15535d
            com.google.android.gms.internal.ads.J7.q(r0, r12)
            goto L_0x00c8
        L_0x00ad:
            java.lang.Object r12 = r12.obj
            r3 = r12
            com.google.android.gms.internal.ads.nF r3 = (com.google.android.gms.internal.ads.C1463nF) r3
            int r5 = r3.f15359a
            int r7 = r3.f15360b
            long r8 = r3.f15362d
            int r10 = r3.f15363e
            android.media.MediaCodec r4 = r1.f15532a     // Catch:{ RuntimeException -> 0x00c1 }
            r6 = 0
            r4.queueInputBuffer(r5, r6, r7, r8, r10)     // Catch:{ RuntimeException -> 0x00c1 }
            goto L_0x00c8
        L_0x00c1:
            r0 = move-exception
            r12 = r0
            java.util.concurrent.atomic.AtomicReference r0 = r1.f15535d
            com.google.android.gms.internal.ads.J7.q(r0, r12)
        L_0x00c8:
            if (r3 == 0) goto L_0x00d5
            java.util.ArrayDeque r12 = com.google.android.gms.internal.ads.C1507oF.f15530g
            monitor-enter(r12)
            r12.add(r3)     // Catch:{ all -> 0x00d2 }
            monitor-exit(r12)     // Catch:{ all -> 0x00d2 }
            goto L_0x00d5
        L_0x00d2:
            r0 = move-exception
            monitor-exit(r12)     // Catch:{ all -> 0x00d2 }
            throw r0
        L_0x00d5:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C1419mF.handleMessage(android.os.Message):void");
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C1419mF(C0691h hVar) {
        super(Looper.getMainLooper());
        h.e("backgroundDispatcher", hVar);
        this.f15196b = hVar;
    }
}
