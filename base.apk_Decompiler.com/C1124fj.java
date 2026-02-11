package com.google.android.gms.internal.ads;

import android.graphics.drawable.Drawable;
import p2.C2573a;
import p2.C2574b;

/* renamed from: com.google.android.gms.internal.ads.fj  reason: case insensitive filesystem */
public final class C1124fj extends E5 implements J8 {

    /* renamed from: r  reason: collision with root package name */
    public final C1562pj f14178r;

    /* renamed from: s  reason: collision with root package name */
    public C2573a f14179s;

    public C1124fj(C1562pj pjVar) {
        super("com.google.android.gms.ads.internal.formats.client.IMediaContent");
        this.f14178r = pjVar;
    }

    public static float c4(C2573a aVar) {
        Drawable drawable;
        if (aVar == null || (drawable = (Drawable) C2574b.j2(aVar)) == null || drawable.getIntrinsicWidth() == -1 || drawable.getIntrinsicHeight() == -1) {
            return 0.0f;
        }
        return ((float) drawable.getIntrinsicWidth()) / ((float) drawable.getIntrinsicHeight());
    }

    /* JADX WARNING: type inference failed for: r0v14, types: [android.os.IInterface] */
    /* JADX WARNING: type inference failed for: r0v15, types: [com.google.android.gms.internal.ads.D5] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean b4(int r5, android.os.Parcel r6, android.os.Parcel r7) {
        /*
            r4 = this;
            r0 = 0
            r1 = 1
            r2 = 0
            switch(r5) {
                case 2: goto L_0x00c6;
                case 3: goto L_0x00b5;
                case 4: goto L_0x00aa;
                case 5: goto L_0x0093;
                case 6: goto L_0x007c;
                case 7: goto L_0x006f;
                case 8: goto L_0x005d;
                case 9: goto L_0x001c;
                case 10: goto L_0x0007;
                default: goto L_0x0006;
            }
        L_0x0006:
            return r2
        L_0x0007:
            com.google.android.gms.internal.ads.pj r5 = r4.f14178r
            monitor-enter(r5)
            com.google.android.gms.internal.ads.Ke r6 = r5.j     // Catch:{ all -> 0x0019 }
            monitor-exit(r5)
            if (r6 == 0) goto L_0x0010
            r2 = r1
        L_0x0010:
            r7.writeNoException()
            java.lang.ClassLoader r5 = com.google.android.gms.internal.ads.F5.f9578a
            r7.writeInt(r2)
            return r1
        L_0x0019:
            r6 = move-exception
            monitor-exit(r5)     // Catch:{ all -> 0x0019 }
            throw r6
        L_0x001c:
            android.os.IBinder r5 = r6.readStrongBinder()
            if (r5 != 0) goto L_0x0024
            r5 = 0
            goto L_0x003a
        L_0x0024:
            java.lang.String r0 = "com.google.android.gms.ads.internal.formats.client.IOnMediaContentChangedListener"
            android.os.IInterface r0 = r5.queryLocalInterface(r0)
            boolean r3 = r0 instanceof com.google.android.gms.internal.ads.C1019d9
            if (r3 == 0) goto L_0x0032
            r5 = r0
            com.google.android.gms.internal.ads.d9 r5 = (com.google.android.gms.internal.ads.C1019d9) r5
            goto L_0x003a
        L_0x0032:
            com.google.android.gms.internal.ads.d9 r0 = new com.google.android.gms.internal.ads.d9
            java.lang.String r3 = "com.google.android.gms.ads.internal.formats.client.IOnMediaContentChangedListener"
            r0.<init>(r5, r3, r2)
            r5 = r0
        L_0x003a:
            com.google.android.gms.internal.ads.F5.b(r6)
            com.google.android.gms.internal.ads.pj r6 = r4.f14178r
            M1.x0 r6 = r6.i()
            boolean r6 = r6 instanceof com.google.android.gms.internal.ads.C0851We
            if (r6 == 0) goto L_0x0059
            com.google.android.gms.internal.ads.pj r6 = r4.f14178r
            M1.x0 r6 = r6.i()
            com.google.android.gms.internal.ads.We r6 = (com.google.android.gms.internal.ads.C0851We) r6
            java.lang.Object r0 = r6.f12594s
            monitor-enter(r0)
            r6.E = r5     // Catch:{ all -> 0x0056 }
            monitor-exit(r0)     // Catch:{ all -> 0x0056 }
            goto L_0x0059
        L_0x0056:
            r5 = move-exception
            monitor-exit(r0)     // Catch:{ all -> 0x0056 }
            throw r5
        L_0x0059:
            r7.writeNoException()
            return r1
        L_0x005d:
            com.google.android.gms.internal.ads.pj r5 = r4.f14178r
            M1.x0 r5 = r5.i()
            if (r5 == 0) goto L_0x0066
            r2 = r1
        L_0x0066:
            r7.writeNoException()
            java.lang.ClassLoader r5 = com.google.android.gms.internal.ads.F5.f9578a
            r7.writeInt(r2)
            return r1
        L_0x006f:
            com.google.android.gms.internal.ads.pj r5 = r4.f14178r
            M1.x0 r5 = r5.i()
            r7.writeNoException()
            com.google.android.gms.internal.ads.F5.e(r7, r5)
            return r1
        L_0x007c:
            com.google.android.gms.internal.ads.pj r5 = r4.f14178r
            M1.x0 r6 = r5.i()
            if (r6 == 0) goto L_0x008c
            M1.x0 r5 = r5.i()
            float r0 = r5.c()
        L_0x008c:
            r7.writeNoException()
            r7.writeFloat(r0)
            return r1
        L_0x0093:
            com.google.android.gms.internal.ads.pj r5 = r4.f14178r
            M1.x0 r6 = r5.i()
            if (r6 == 0) goto L_0x00a3
            M1.x0 r5 = r5.i()
            float r0 = r5.f()
        L_0x00a3:
            r7.writeNoException()
            r7.writeFloat(r0)
            return r1
        L_0x00aa:
            p2.a r5 = r4.d()
            r7.writeNoException()
            com.google.android.gms.internal.ads.F5.e(r7, r5)
            return r1
        L_0x00b5:
            android.os.IBinder r5 = r6.readStrongBinder()
            p2.a r5 = p2.C2574b.L1(r5)
            com.google.android.gms.internal.ads.F5.b(r6)
            r4.f14179s = r5
            r7.writeNoException()
            return r1
        L_0x00c6:
            com.google.android.gms.internal.ads.pj r5 = r4.f14178r
            monitor-enter(r5)
            float r6 = r5.f15953x     // Catch:{ all -> 0x012d }
            monitor-exit(r5)
            int r6 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
            if (r6 == 0) goto L_0x00d8
            monitor-enter(r5)
            float r0 = r5.f15953x     // Catch:{ all -> 0x00d5 }
            monitor-exit(r5)
            goto L_0x0126
        L_0x00d5:
            r6 = move-exception
            monitor-exit(r5)     // Catch:{ all -> 0x00d5 }
            throw r6
        L_0x00d8:
            M1.x0 r6 = r5.i()
            if (r6 == 0) goto L_0x00ee
            M1.x0 r5 = r5.i()     // Catch:{ RemoteException -> 0x00e7 }
            float r0 = r5.b()     // Catch:{ RemoteException -> 0x00e7 }
            goto L_0x0126
        L_0x00e7:
            r5 = move-exception
            java.lang.String r6 = "Remote exception getting video controller aspect ratio."
            Q1.j.g(r6, r5)
            goto L_0x0126
        L_0x00ee:
            p2.a r6 = r4.f14179s
            if (r6 == 0) goto L_0x00f7
            float r0 = c4(r6)
            goto L_0x0126
        L_0x00f7:
            com.google.android.gms.internal.ads.L8 r5 = r5.k()
            if (r5 != 0) goto L_0x00fe
            goto L_0x0126
        L_0x00fe:
            int r6 = r5.h()
            r2 = -1
            if (r6 == r2) goto L_0x0117
            int r6 = r5.j()
            if (r6 == r2) goto L_0x0117
            int r6 = r5.h()
            float r6 = (float) r6
            int r2 = r5.j()
            float r2 = (float) r2
            float r6 = r6 / r2
            goto L_0x0118
        L_0x0117:
            r6 = r0
        L_0x0118:
            int r0 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x0125
            p2.a r5 = r5.c()
            float r0 = c4(r5)
            goto L_0x0126
        L_0x0125:
            r0 = r6
        L_0x0126:
            r7.writeNoException()
            r7.writeFloat(r0)
            return r1
        L_0x012d:
            r6 = move-exception
            monitor-exit(r5)     // Catch:{ all -> 0x012d }
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C1124fj.b4(int, android.os.Parcel, android.os.Parcel):boolean");
    }

    public final C2573a d() {
        C2573a aVar = this.f14179s;
        if (aVar != null) {
            return aVar;
        }
        L8 k5 = this.f14178r.k();
        if (k5 == null) {
            return null;
        }
        return k5.c();
    }
}
