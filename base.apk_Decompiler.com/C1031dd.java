package com.google.android.gms.internal.ads;

import android.content.Context;

/* renamed from: com.google.android.gms.internal.ads.dd  reason: case insensitive filesystem */
public final class C1031dd implements L5 {

    /* renamed from: r  reason: collision with root package name */
    public final Context f13878r;

    /* renamed from: s  reason: collision with root package name */
    public final Object f13879s;

    /* renamed from: t  reason: collision with root package name */
    public final String f13880t;

    /* renamed from: u  reason: collision with root package name */
    public boolean f13881u;

    public C1031dd(Context context, String str) {
        this.f13878r = context.getApplicationContext() != null ? context.getApplicationContext() : context;
        this.f13880t = str;
        this.f13881u = false;
        this.f13879s = new Object();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:27:0x004e, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void a(boolean r5) {
        /*
            r4 = this;
            L1.m r0 = L1.m.f2706B
            com.google.android.gms.internal.ads.fd r1 = r0.f2730x
            android.content.Context r2 = r4.f13878r
            boolean r1 = r1.e(r2)
            if (r1 != 0) goto L_0x000d
            return
        L_0x000d:
            java.lang.Object r1 = r4.f13879s
            monitor-enter(r1)
            boolean r2 = r4.f13881u     // Catch:{ all -> 0x0016 }
            if (r2 != r5) goto L_0x0018
            monitor-exit(r1)     // Catch:{ all -> 0x0016 }
            return
        L_0x0016:
            r5 = move-exception
            goto L_0x004f
        L_0x0018:
            r4.f13881u = r5     // Catch:{ all -> 0x0016 }
            java.lang.String r5 = r4.f13880t     // Catch:{ all -> 0x0016 }
            boolean r5 = android.text.TextUtils.isEmpty(r5)     // Catch:{ all -> 0x0016 }
            if (r5 == 0) goto L_0x0024
            monitor-exit(r1)     // Catch:{ all -> 0x0016 }
            return
        L_0x0024:
            boolean r5 = r4.f13881u     // Catch:{ all -> 0x0016 }
            if (r5 == 0) goto L_0x003b
            com.google.android.gms.internal.ads.fd r5 = r0.f2730x     // Catch:{ all -> 0x0016 }
            android.content.Context r0 = r4.f13878r     // Catch:{ all -> 0x0016 }
            java.lang.String r2 = r4.f13880t     // Catch:{ all -> 0x0016 }
            boolean r3 = r5.e(r0)     // Catch:{ all -> 0x0016 }
            if (r3 != 0) goto L_0x0035
            goto L_0x004d
        L_0x0035:
            java.lang.String r3 = "beginAdUnitExposure"
            r5.j(r0, r2, r3)     // Catch:{ all -> 0x0016 }
            goto L_0x004d
        L_0x003b:
            com.google.android.gms.internal.ads.fd r5 = r0.f2730x     // Catch:{ all -> 0x0016 }
            android.content.Context r0 = r4.f13878r     // Catch:{ all -> 0x0016 }
            java.lang.String r2 = r4.f13880t     // Catch:{ all -> 0x0016 }
            boolean r3 = r5.e(r0)     // Catch:{ all -> 0x0016 }
            if (r3 != 0) goto L_0x0048
            goto L_0x004d
        L_0x0048:
            java.lang.String r3 = "endAdUnitExposure"
            r5.j(r0, r2, r3)     // Catch:{ all -> 0x0016 }
        L_0x004d:
            monitor-exit(r1)     // Catch:{ all -> 0x0016 }
            return
        L_0x004f:
            monitor-exit(r1)     // Catch:{ all -> 0x0016 }
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C1031dd.a(boolean):void");
    }

    public final void m0(K5 k5) {
        a(k5.j);
    }
}
