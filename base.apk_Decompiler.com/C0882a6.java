package com.google.android.gms.internal.ads;

import java.security.MessageDigest;

/* renamed from: com.google.android.gms.internal.ads.a6  reason: case insensitive filesystem */
public final class C0882a6 extends C1416mC {

    /* renamed from: t  reason: collision with root package name */
    public MessageDigest f13195t;

    /* renamed from: u  reason: collision with root package name */
    public final int f13196u;

    /* renamed from: v  reason: collision with root package name */
    public final int f13197v;

    public C0882a6(int i6) {
        super(2);
        int i7 = i6 >> 3;
        this.f13196u = (i6 & 7) > 0 ? i7 + 1 : i7;
        this.f13197v = i6;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:26:0x0065, code lost:
        return r3;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final byte[] m1(java.lang.String r9) {
        /*
            r8 = this;
            java.lang.Object r0 = r8.f15191r
            monitor-enter(r0)
            java.security.MessageDigest r1 = r8.X0()     // Catch:{ all -> 0x0010 }
            r8.f13195t = r1     // Catch:{ all -> 0x0010 }
            r2 = 0
            if (r1 != 0) goto L_0x0012
            byte[] r9 = new byte[r2]     // Catch:{ all -> 0x0010 }
            monitor-exit(r0)     // Catch:{ all -> 0x0010 }
            return r9
        L_0x0010:
            r9 = move-exception
            goto L_0x0066
        L_0x0012:
            r1.reset()     // Catch:{ all -> 0x0010 }
            java.security.MessageDigest r1 = r8.f13195t     // Catch:{ all -> 0x0010 }
            java.lang.String r3 = "UTF-8"
            java.nio.charset.Charset r3 = java.nio.charset.Charset.forName(r3)     // Catch:{ all -> 0x0010 }
            byte[] r9 = r9.getBytes(r3)     // Catch:{ all -> 0x0010 }
            r1.update(r9)     // Catch:{ all -> 0x0010 }
            java.security.MessageDigest r9 = r8.f13195t     // Catch:{ all -> 0x0010 }
            byte[] r9 = r9.digest()     // Catch:{ all -> 0x0010 }
            int r1 = r9.length     // Catch:{ all -> 0x0010 }
            int r3 = r8.f13196u     // Catch:{ all -> 0x0010 }
            if (r1 <= r3) goto L_0x0030
            r1 = r3
        L_0x0030:
            byte[] r3 = new byte[r1]     // Catch:{ all -> 0x0010 }
            java.lang.System.arraycopy(r9, r2, r3, r2, r1)     // Catch:{ all -> 0x0010 }
            int r9 = r8.f13197v     // Catch:{ all -> 0x0010 }
            r9 = r9 & 7
            if (r9 <= 0) goto L_0x0064
            r4 = 0
        L_0x003d:
            r9 = 8
            if (r2 >= r1) goto L_0x004d
            if (r2 <= 0) goto L_0x0044
            long r4 = r4 << r9
        L_0x0044:
            byte r9 = r3[r2]     // Catch:{ all -> 0x0010 }
            r9 = r9 & 255(0xff, float:3.57E-43)
            long r6 = (long) r9     // Catch:{ all -> 0x0010 }
            long r4 = r4 + r6
            int r2 = r2 + 1
            goto L_0x003d
        L_0x004d:
            int r1 = r8.f13197v     // Catch:{ all -> 0x0010 }
            r1 = r1 & 7
            int r1 = 8 - r1
            long r1 = r4 >>> r1
            int r4 = r8.f13196u     // Catch:{ all -> 0x0010 }
        L_0x0057:
            int r4 = r4 + -1
            if (r4 < 0) goto L_0x0064
            r5 = 255(0xff, double:1.26E-321)
            long r5 = r5 & r1
            int r5 = (int) r5     // Catch:{ all -> 0x0010 }
            byte r5 = (byte) r5     // Catch:{ all -> 0x0010 }
            r3[r4] = r5     // Catch:{ all -> 0x0010 }
            long r1 = r1 >>> r9
            goto L_0x0057
        L_0x0064:
            monitor-exit(r0)     // Catch:{ all -> 0x0010 }
            return r3
        L_0x0066:
            monitor-exit(r0)     // Catch:{ all -> 0x0010 }
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C0882a6.m1(java.lang.String):byte[]");
    }
}
