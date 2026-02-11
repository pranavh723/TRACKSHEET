package com.google.android.gms.internal.ads;

import F1.B;
import L1.b;
import M1.r;
import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import f2.d;
import i2.C2338b;
import i2.C2339c;
import i2.y;

/* renamed from: com.google.android.gms.internal.ads.r6  reason: case insensitive filesystem */
public final class C1629r6 extends b {

    /* renamed from: P  reason: collision with root package name */
    public final /* synthetic */ int f16227P = 1;

    public /* synthetic */ C1629r6(int i6, Context context, Looper looper, C2338b bVar, C2339c cVar) {
        super(i6, context, looper, bVar, cVar);
    }

    public int f() {
        switch (this.f16227P) {
            case 2:
                return 242115000;
            default:
                return super.f();
        }
    }

    public final IInterface o(IBinder iBinder) {
        switch (this.f16227P) {
            case 0:
                if (iBinder == null) {
                    return null;
                }
                IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.cache.ICacheService");
                if (queryLocalInterface instanceof C1717t6) {
                    return (C1717t6) queryLocalInterface;
                }
                return new D5(iBinder, "com.google.android.gms.ads.internal.cache.ICacheService", 0);
            case 1:
                if (iBinder == null) {
                    return null;
                }
                IInterface queryLocalInterface2 = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.httpcache.IHttpAssetsCacheService");
                if (queryLocalInterface2 instanceof K9) {
                    return (K9) queryLocalInterface2;
                }
                return new D5(iBinder, "com.google.android.gms.ads.internal.httpcache.IHttpAssetsCacheService", 0);
            default:
                if (iBinder == null) {
                    return null;
                }
                IInterface queryLocalInterface3 = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.request.IAdRequestService");
                if (queryLocalInterface3 instanceof C1161gc) {
                    return (C1161gc) queryLocalInterface3;
                }
                return new D5(iBinder, "com.google.android.gms.ads.internal.request.IAdRequestService", 0);
        }
    }

    public d[] q() {
        switch (this.f16227P) {
            case 0:
                return B.f1911s;
            default:
                return super.q();
        }
    }

    public final String u() {
        switch (this.f16227P) {
            case 0:
                return "com.google.android.gms.ads.internal.cache.ICacheService";
            case 1:
                return "com.google.android.gms.ads.internal.httpcache.IHttpAssetsCacheService";
            default:
                return "com.google.android.gms.ads.internal.request.IAdRequestService";
        }
    }

    public final String v() {
        switch (this.f16227P) {
            case 0:
                return "com.google.android.gms.ads.service.CACHE";
            case 1:
                return "com.google.android.gms.ads.service.HTTP";
            default:
                return "com.google.android.gms.ads.service.START";
        }
    }

    public boolean z() {
        int i6;
        d[] h6 = h();
        if (((Boolean) r.f3035d.f3038c.a(H7.f9943S1)).booleanValue()) {
            d dVar = B.f1910r;
            if (h6 != null) {
                i6 = h6.length;
            } else {
                i6 = 0;
            }
            int i7 = 0;
            while (true) {
                if (i7 >= i6) {
                    break;
                } else if (!y.l(h6[i7], dVar)) {
                    i7++;
                } else if (i7 >= 0) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public C1629r6(android.content.Context r8, android.os.Looper r9, com.google.android.gms.internal.ads.Yl r10, com.google.android.gms.internal.ads.Yl r11) {
        /*
            r7 = this;
            r0 = 2
            r7.f16227P = r0
            int r0 = com.google.android.gms.internal.ads.C1686sc.f16444a
            android.content.Context r0 = r8.getApplicationContext()
            if (r0 != 0) goto L_0x000d
            r3 = r8
            goto L_0x000e
        L_0x000d:
            r3 = r0
        L_0x000e:
            r2 = 8
            r1 = r7
            r4 = r9
            r5 = r10
            r6 = r11
            r1.<init>(r2, r3, r4, r5, r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C1629r6.<init>(android.content.Context, android.os.Looper, com.google.android.gms.internal.ads.Yl, com.google.android.gms.internal.ads.Yl):void");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public C1629r6(android.content.Context r8, android.os.Looper r9, i2.C2338b r10, i2.C2339c r11) {
        /*
            r7 = this;
            r0 = 0
            r7.f16227P = r0
            int r0 = com.google.android.gms.internal.ads.C1686sc.f16444a
            android.content.Context r0 = r8.getApplicationContext()
            if (r0 != 0) goto L_0x000d
            r3 = r8
            goto L_0x000e
        L_0x000d:
            r3 = r0
        L_0x000e:
            r2 = 123(0x7b, float:1.72E-43)
            r1 = r7
            r4 = r9
            r5 = r10
            r6 = r11
            r1.<init>(r2, r3, r4, r5, r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C1629r6.<init>(android.content.Context, android.os.Looper, i2.b, i2.c):void");
    }
}
