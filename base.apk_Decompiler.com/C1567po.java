package com.google.android.gms.internal.ads;

import java.math.RoundingMode;

/* renamed from: com.google.android.gms.internal.ads.po  reason: case insensitive filesystem */
public final class C1567po {

    /* renamed from: a  reason: collision with root package name */
    public long f15976a;

    /* renamed from: b  reason: collision with root package name */
    public long f15977b;

    /* renamed from: c  reason: collision with root package name */
    public long f15978c;

    /* renamed from: d  reason: collision with root package name */
    public final ThreadLocal f15979d = new ThreadLocal();

    public C1567po() {
        e(0);
    }

    /*  JADX ERROR: IndexOutOfBoundsException in pass: RegionMakerVisitor
        java.lang.IndexOutOfBoundsException: Index: 0, Size: 0
        	at java.util.ArrayList.rangeCheck(ArrayList.java:659)
        	at java.util.ArrayList.get(ArrayList.java:435)
        	at jadx.core.dex.nodes.InsnNode.getArg(InsnNode.java:101)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:611)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.processMonitorEnter(RegionMaker.java:561)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:133)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
        	at jadx.core.dex.visitors.regions.RegionMaker.processIf(RegionMaker.java:698)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:123)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
        	at jadx.core.dex.visitors.regions.RegionMaker.processMonitorEnter(RegionMaker.java:598)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:133)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:49)
        */
    public final synchronized long a(long r5) {
        /*
            r4 = this;
            monitor-enter(r4)
            r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r2 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
            if (r2 != 0) goto L_0x000c
            monitor-exit(r4)
            return r0
        L_0x000c:
            monitor-enter(r4)     // Catch:{ all -> 0x0034 }
            long r2 = r4.f15977b     // Catch:{ all -> 0x0045 }
            int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r0 == 0) goto L_0x0016
            monitor-exit(r4)     // Catch:{ all -> 0x0034 }
            r0 = 1
            goto L_0x0018
        L_0x0016:
            monitor-exit(r4)     // Catch:{ all -> 0x0034 }
            r0 = 0
        L_0x0018:
            if (r0 != 0) goto L_0x003e
            long r0 = r4.f15976a     // Catch:{ all -> 0x0034 }
            r2 = 9223372036854775806(0x7ffffffffffffffe, double:NaN)
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 != 0) goto L_0x0038
            java.lang.ThreadLocal r0 = r4.f15979d     // Catch:{ all -> 0x0034 }
            java.lang.Object r0 = r0.get()     // Catch:{ all -> 0x0034 }
            java.lang.Long r0 = (java.lang.Long) r0     // Catch:{ all -> 0x0034 }
            if (r0 == 0) goto L_0x0036
            long r0 = r0.longValue()     // Catch:{ all -> 0x0034 }
            goto L_0x0038
        L_0x0034:
            r5 = move-exception
            goto L_0x0048
        L_0x0036:
            r5 = 0
            throw r5     // Catch:{ all -> 0x0034 }
        L_0x0038:
            long r0 = r0 - r5
            r4.f15977b = r0     // Catch:{ all -> 0x0034 }
            r4.notifyAll()     // Catch:{ all -> 0x0034 }
        L_0x003e:
            r4.f15978c = r5     // Catch:{ all -> 0x0034 }
            long r0 = r4.f15977b     // Catch:{ all -> 0x0034 }
            long r5 = r5 + r0
            monitor-exit(r4)
            return r5
        L_0x0045:
            r5 = move-exception
            monitor-exit(r4)     // Catch:{ all -> 0x0045 }
            throw r5     // Catch:{ all -> 0x0034 }
        L_0x0048:
            monitor-exit(r4)     // Catch:{ all -> 0x0034 }
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C1567po.a(long):long");
    }

    public final synchronized long b(long j) {
        if (j == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        try {
            long j5 = this.f15978c;
            if (j5 != -9223372036854775807L) {
                long v6 = So.v(j5, 90000, 1000000, RoundingMode.DOWN);
                long j6 = (4294967296L + v6) / 8589934592L;
                long j7 = ((-1 + j6) * 8589934592L) + j;
                long j8 = (j6 * 8589934592L) + j;
                if (Math.abs(j7 - v6) < Math.abs(j8 - v6)) {
                    j = j7;
                } else {
                    j = j8;
                }
            }
            return a(So.v(j, 1000000, 90000, RoundingMode.DOWN));
        } catch (Throwable th) {
            while (true) {
                throw th;
            }
        }
    }

    public final synchronized long c(long j) {
        if (j == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        try {
            long j5 = this.f15978c;
            if (j5 != -9223372036854775807L) {
                long v6 = So.v(j5, 90000, 1000000, RoundingMode.DOWN);
                long j6 = v6 / 8589934592L;
                long j7 = (j6 * 8589934592L) + j;
                long j8 = ((j6 + 1) * 8589934592L) + j;
                if (j7 >= v6) {
                    j = j7;
                } else {
                    j = j8;
                }
            }
            return a(So.v(j, 1000000, 90000, RoundingMode.DOWN));
        } catch (Throwable th) {
            while (true) {
                throw th;
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x0019, code lost:
        return -9223372036854775807L;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized long d() {
        /*
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f15976a     // Catch:{ all -> 0x001f }
            r2 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 == 0) goto L_0x0018
            r2 = 9223372036854775806(0x7ffffffffffffffe, double:NaN)
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 != 0) goto L_0x0016
            goto L_0x0018
        L_0x0016:
            monitor-exit(r4)
            return r0
        L_0x0018:
            monitor-exit(r4)
            r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            return r0
        L_0x001f:
            r0 = move-exception
            monitor-exit(r4)     // Catch:{ all -> 0x001f }
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C1567po.d():long");
    }

    public final synchronized void e(long j) {
        this.f15976a = j;
        this.f15977b = j == Long.MAX_VALUE ? 0 : -9223372036854775807L;
        this.f15978c = -9223372036854775807L;
    }
}
