package com.google.android.gms.internal.ads;

import java.util.HashMap;

public final class Jk {

    /* renamed from: a  reason: collision with root package name */
    public final HashMap f10439a = new HashMap();

    public final synchronized Ik a(String str) {
        return (Ik) this.f10439a.get(str);
    }

    /* JADX WARNING: Missing exception handler attribute for start block: B:25:0x0031 */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x0023 A[SYNTHETIC, Splitter:B:19:0x0023] */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x0045  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized void b(java.lang.String r6, com.google.android.gms.internal.ads.Lq r7) {
        /*
            r5 = this;
            monitor-enter(r5)
            java.util.HashMap r0 = r5.f10439a     // Catch:{ all -> 0x004e }
            boolean r0 = r0.containsKey(r6)     // Catch:{ all -> 0x004e }
            if (r0 == 0) goto L_0x000b
            monitor-exit(r5)
            return
        L_0x000b:
            com.google.android.gms.internal.ads.Ik r0 = new com.google.android.gms.internal.ads.Ik     // Catch:{ all -> 0x004e }
            r1 = 0
            if (r7 != 0) goto L_0x0012
        L_0x0010:
            r2 = r1
            goto L_0x0020
        L_0x0012:
            com.google.android.gms.internal.ads.La r2 = r7.f10740a     // Catch:{ all -> 0x0019 }
            com.google.android.gms.internal.ads.sb r2 = r2.l()     // Catch:{ all -> 0x0019 }
            goto L_0x0020
        L_0x0019:
            r2 = move-exception
            com.google.android.gms.internal.ads.Fq r3 = new com.google.android.gms.internal.ads.Fq     // Catch:{ Fq -> 0x0010 }
            r3.<init>(r2)     // Catch:{ Fq -> 0x0010 }
            throw r3     // Catch:{ Fq -> 0x0010 }
        L_0x0020:
            if (r7 != 0) goto L_0x0023
            goto L_0x0031
        L_0x0023:
            com.google.android.gms.internal.ads.La r3 = r7.f10740a     // Catch:{ all -> 0x002a }
            com.google.android.gms.internal.ads.sb r1 = r3.m()     // Catch:{ all -> 0x002a }
            goto L_0x0031
        L_0x002a:
            r3 = move-exception
            com.google.android.gms.internal.ads.Fq r4 = new com.google.android.gms.internal.ads.Fq     // Catch:{ Fq -> 0x0031 }
            r4.<init>(r3)     // Catch:{ Fq -> 0x0031 }
            throw r4     // Catch:{ Fq -> 0x0031 }
        L_0x0031:
            com.google.android.gms.internal.ads.D7 r3 = com.google.android.gms.internal.ads.H7.d9     // Catch:{ all -> 0x004e }
            M1.r r4 = M1.r.f3035d     // Catch:{ all -> 0x004e }
            com.google.android.gms.internal.ads.F7 r4 = r4.f3038c     // Catch:{ all -> 0x004e }
            java.lang.Object r3 = r4.a(r3)     // Catch:{ all -> 0x004e }
            java.lang.Boolean r3 = (java.lang.Boolean) r3     // Catch:{ all -> 0x004e }
            boolean r3 = r3.booleanValue()     // Catch:{ all -> 0x004e }
            r4 = 1
            if (r3 != 0) goto L_0x0045
            goto L_0x0050
        L_0x0045:
            r3 = 0
            if (r7 != 0) goto L_0x004a
        L_0x0048:
            r4 = r3
            goto L_0x0050
        L_0x004a:
            r7.a()     // Catch:{ Fq -> 0x0048 }
            goto L_0x0050
        L_0x004e:
            r6 = move-exception
            goto L_0x005a
        L_0x0050:
            r0.<init>(r6, r2, r1, r4)     // Catch:{ all -> 0x004e }
            java.util.HashMap r7 = r5.f10439a     // Catch:{ all -> 0x004e }
            r7.put(r6, r0)     // Catch:{ all -> 0x004e }
            monitor-exit(r5)
            return
        L_0x005a:
            monitor-exit(r5)     // Catch:{ all -> 0x004e }
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.Jk.b(java.lang.String, com.google.android.gms.internal.ads.Lq):void");
    }
}
