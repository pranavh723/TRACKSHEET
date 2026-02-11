package com.google.android.gms.internal.ads;

import android.content.Context;
import i2.y;
import p2.C2573a;
import p2.C2574b;

/* renamed from: com.google.android.gms.internal.ads.qq  reason: case insensitive filesystem */
public final class C1613qq extends E5 {

    /* renamed from: r  reason: collision with root package name */
    public final C1349kq f16156r;

    /* renamed from: s  reason: collision with root package name */
    public final C1175gq f16157s;

    /* renamed from: t  reason: collision with root package name */
    public final C2008zq f16158t;

    /* renamed from: u  reason: collision with root package name */
    public C1826vk f16159u;

    /* renamed from: v  reason: collision with root package name */
    public boolean f16160v = false;

    public C1613qq(C1349kq kqVar, C1175gq gqVar, C2008zq zqVar) {
        super("com.google.android.gms.ads.internal.reward.client.IRewardedVideoAd");
        this.f16156r = kqVar;
        this.f16157s = gqVar;
        this.f16158t = zqVar;
    }

    public final synchronized void U3(C2573a aVar) {
        Context context;
        y.d("pause must be called on the main UI thread.");
        if (this.f16159u != null) {
            if (aVar == null) {
                context = null;
            } else {
                context = (Context) C2574b.j2(aVar);
            }
            Fh fh = this.f16159u.f10696c;
            fh.getClass();
            fh.l1(new B7(context, false));
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v4, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v2, resolved type: android.content.Context} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized void b1(p2.C2573a r3) {
        /*
            r2 = this;
            monitor-enter(r2)
            java.lang.String r0 = "destroy must be called on the main UI thread."
            i2.y.d(r0)     // Catch:{ all -> 0x002d }
            com.google.android.gms.internal.ads.gq r0 = r2.f16157s     // Catch:{ all -> 0x002d }
            java.util.concurrent.atomic.AtomicReference r0 = r0.f14313s     // Catch:{ all -> 0x002d }
            r1 = 0
            r0.set(r1)     // Catch:{ all -> 0x002d }
            com.google.android.gms.internal.ads.vk r0 = r2.f16159u     // Catch:{ all -> 0x002d }
            if (r0 == 0) goto L_0x002f
            if (r3 != 0) goto L_0x0015
            goto L_0x001c
        L_0x0015:
            java.lang.Object r3 = p2.C2574b.j2(r3)     // Catch:{ all -> 0x002d }
            r1 = r3
            android.content.Context r1 = (android.content.Context) r1     // Catch:{ all -> 0x002d }
        L_0x001c:
            com.google.android.gms.internal.ads.vk r3 = r2.f16159u     // Catch:{ all -> 0x002d }
            com.google.android.gms.internal.ads.Fh r3 = r3.f10696c     // Catch:{ all -> 0x002d }
            r3.getClass()     // Catch:{ all -> 0x002d }
            com.google.android.gms.internal.ads.x8 r0 = new com.google.android.gms.internal.ads.x8     // Catch:{ all -> 0x002d }
            r0.<init>(r1)     // Catch:{ all -> 0x002d }
            r3.l1(r0)     // Catch:{ all -> 0x002d }
            monitor-exit(r2)
            return
        L_0x002d:
            r3 = move-exception
            goto L_0x0031
        L_0x002f:
            monitor-exit(r2)
            return
        L_0x0031:
            monitor-exit(r2)     // Catch:{ all -> 0x002d }
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C1613qq.b1(p2.a):void");
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v4, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v9, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v11, resolved type: java.lang.Object} */
    /* JADX WARNING: type inference failed for: r2v0 */
    /* JADX WARNING: type inference failed for: r7v4, types: [java.lang.Object, com.google.android.gms.internal.ads.I7] */
    /* JADX WARNING: type inference failed for: r2v16, types: [android.os.IInterface] */
    /* JADX WARNING: type inference failed for: r2v18 */
    /* JADX WARNING: type inference failed for: r2v19 */
    /* JADX WARNING: type inference failed for: r2v20 */
    /* JADX WARNING: type inference failed for: r2v21 */
    /* JADX WARNING: type inference failed for: r2v22 */
    /* JADX WARNING: type inference failed for: r2v23 */
    /* JADX WARNING: Code restructure failed: missing block: B:162:0x021b, code lost:
        if (java.util.regex.Pattern.matches(r1, r7) != false) goto L_0x0242;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:171:0x0240, code lost:
        if (((java.lang.Boolean) M1.r.f3035d.f3038c.a(com.google.android.gms.internal.ads.H7.f10072m5)).booleanValue() == false) goto L_0x0242;
     */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean b4(int r6, android.os.Parcel r7, android.os.Parcel r8) {
        /*
            r5 = this;
            r0 = 1
            r1 = 0
            r2 = 0
            if (r6 == r0) goto L_0x01f3
            r3 = 2
            if (r6 == r3) goto L_0x01e7
            r3 = 3
            if (r6 == r3) goto L_0x01ba
            r3 = 34
            if (r6 == r3) goto L_0x01a3
            switch(r6) {
                case 5: goto L_0x0191;
                case 6: goto L_0x018a;
                case 7: goto L_0x0183;
                case 8: goto L_0x017c;
                case 9: goto L_0x016a;
                case 10: goto L_0x0158;
                case 11: goto L_0x0146;
                case 12: goto L_0x0132;
                case 13: goto L_0x0119;
                case 14: goto L_0x00dd;
                case 15: goto L_0x00b9;
                case 16: goto L_0x008b;
                case 17: goto L_0x0081;
                case 18: goto L_0x006f;
                case 19: goto L_0x0056;
                case 20: goto L_0x0038;
                case 21: goto L_0x0013;
                default: goto L_0x0012;
            }
        L_0x0012:
            return r1
        L_0x0013:
            monitor-enter(r5)
            com.google.android.gms.internal.ads.D7 r6 = com.google.android.gms.internal.ads.H7.v6     // Catch:{ all -> 0x0035 }
            M1.r r7 = M1.r.f3035d     // Catch:{ all -> 0x0035 }
            com.google.android.gms.internal.ads.F7 r7 = r7.f3038c     // Catch:{ all -> 0x0035 }
            java.lang.Object r6 = r7.a(r6)     // Catch:{ all -> 0x0035 }
            java.lang.Boolean r6 = (java.lang.Boolean) r6     // Catch:{ all -> 0x0035 }
            boolean r6 = r6.booleanValue()     // Catch:{ all -> 0x0035 }
            if (r6 != 0) goto L_0x0027
            goto L_0x002d
        L_0x0027:
            com.google.android.gms.internal.ads.vk r6 = r5.f16159u     // Catch:{ all -> 0x0035 }
            if (r6 == 0) goto L_0x002d
            com.google.android.gms.internal.ads.rh r2 = r6.f10699f     // Catch:{ all -> 0x0035 }
        L_0x002d:
            monitor-exit(r5)
            r8.writeNoException()
            com.google.android.gms.internal.ads.F5.e(r8, r2)
            return r0
        L_0x0035:
            r6 = move-exception
            monitor-exit(r5)     // Catch:{ all -> 0x0035 }
            throw r6
        L_0x0038:
            com.google.android.gms.internal.ads.vk r6 = r5.f16159u
            if (r6 == 0) goto L_0x004d
            java.lang.ref.WeakReference r6 = r6.f17258k
            java.lang.Object r6 = r6.get()
            com.google.android.gms.internal.ads.Ke r6 = (com.google.android.gms.internal.ads.C0767Ke) r6
            if (r6 == 0) goto L_0x004d
            boolean r6 = r6.F0()
            if (r6 != 0) goto L_0x004d
            r1 = r0
        L_0x004d:
            r8.writeNoException()
            java.lang.ClassLoader r6 = com.google.android.gms.internal.ads.F5.f9578a
            r8.writeInt(r1)
            return r0
        L_0x0056:
            java.lang.String r6 = r7.readString()
            com.google.android.gms.internal.ads.F5.b(r7)
            monitor-enter(r5)
            java.lang.String r7 = "#008 Must be called on the main UI thread.: setCustomData"
            i2.y.d(r7)     // Catch:{ all -> 0x006c }
            com.google.android.gms.internal.ads.zq r7 = r5.f16158t     // Catch:{ all -> 0x006c }
            r7.f18083b = r6     // Catch:{ all -> 0x006c }
            monitor-exit(r5)
            r8.writeNoException()
            return r0
        L_0x006c:
            r6 = move-exception
            monitor-exit(r5)     // Catch:{ all -> 0x006c }
            throw r6
        L_0x006f:
            android.os.IBinder r6 = r7.readStrongBinder()
            p2.a r6 = p2.C2574b.L1(r6)
            com.google.android.gms.internal.ads.F5.b(r7)
            r5.c4(r6)
            r8.writeNoException()
            return r0
        L_0x0081:
            r7.readString()
            com.google.android.gms.internal.ads.F5.b(r7)
            r8.writeNoException()
            return r0
        L_0x008b:
            android.os.IBinder r6 = r7.readStrongBinder()
            if (r6 != 0) goto L_0x0092
            goto L_0x00a6
        L_0x0092:
            java.lang.String r2 = "com.google.android.gms.ads.internal.reward.client.IRewardedAdSkuListener"
            android.os.IInterface r2 = r6.queryLocalInterface(r2)
            boolean r3 = r2 instanceof com.google.android.gms.internal.ads.C1774uc
            if (r3 == 0) goto L_0x009f
            com.google.android.gms.internal.ads.uc r2 = (com.google.android.gms.internal.ads.C1774uc) r2
            goto L_0x00a6
        L_0x009f:
            com.google.android.gms.internal.ads.uc r2 = new com.google.android.gms.internal.ads.uc
            java.lang.String r3 = "com.google.android.gms.ads.internal.reward.client.IRewardedAdSkuListener"
            r2.<init>(r6, r3, r1)
        L_0x00a6:
            com.google.android.gms.internal.ads.F5.b(r7)
            java.lang.String r6 = "#008 Must be called on the main UI thread.: setRewardedAdSkuListener"
            i2.y.d(r6)
            com.google.android.gms.internal.ads.gq r6 = r5.f16157s
            java.util.concurrent.atomic.AtomicReference r6 = r6.f14318x
            r6.set(r2)
            r8.writeNoException()
            return r0
        L_0x00b9:
            java.lang.String r6 = "getAdMetadata can only be called from the UI thread."
            i2.y.d(r6)
            com.google.android.gms.internal.ads.vk r6 = r5.f16159u
            if (r6 == 0) goto L_0x00d1
            com.google.android.gms.internal.ads.Oh r6 = r6.f17262o
            monitor-enter(r6)
            android.os.Bundle r7 = new android.os.Bundle     // Catch:{ all -> 0x00ce }
            android.os.Bundle r1 = r6.f11233t     // Catch:{ all -> 0x00ce }
            r7.<init>(r1)     // Catch:{ all -> 0x00ce }
            monitor-exit(r6)
            goto L_0x00d6
        L_0x00ce:
            r7 = move-exception
            monitor-exit(r6)     // Catch:{ all -> 0x00ce }
            throw r7
        L_0x00d1:
            android.os.Bundle r7 = new android.os.Bundle
            r7.<init>()
        L_0x00d6:
            r8.writeNoException()
            com.google.android.gms.internal.ads.F5.d(r8, r7)
            return r0
        L_0x00dd:
            android.os.IBinder r6 = r7.readStrongBinder()
            if (r6 != 0) goto L_0x00e5
            r3 = r2
            goto L_0x00f9
        L_0x00e5:
            java.lang.String r3 = "com.google.android.gms.ads.internal.client.IAdMetadataListener"
            android.os.IInterface r3 = r6.queryLocalInterface(r3)
            boolean r4 = r3 instanceof M1.M
            if (r4 == 0) goto L_0x00f2
            M1.M r3 = (M1.M) r3
            goto L_0x00f9
        L_0x00f2:
            M1.M r3 = new M1.M
            java.lang.String r4 = "com.google.android.gms.ads.internal.client.IAdMetadataListener"
            r3.<init>(r6, r4, r1)
        L_0x00f9:
            com.google.android.gms.internal.ads.F5.b(r7)
            java.lang.String r6 = "setAdMetadataListener can only be called from the UI thread."
            i2.y.d(r6)
            com.google.android.gms.internal.ads.gq r6 = r5.f16157s
            if (r3 != 0) goto L_0x010b
            java.util.concurrent.atomic.AtomicReference r6 = r6.f14313s
            r6.set(r2)
            goto L_0x0115
        L_0x010b:
            com.google.android.gms.internal.ads.lq r7 = new com.google.android.gms.internal.ads.lq
            r7.<init>(r5, r3, r0)
            java.util.concurrent.atomic.AtomicReference r6 = r6.f14313s
            r6.set(r7)
        L_0x0115:
            r8.writeNoException()
            return r0
        L_0x0119:
            java.lang.String r6 = r7.readString()
            com.google.android.gms.internal.ads.F5.b(r7)
            monitor-enter(r5)
            java.lang.String r7 = "setUserId must be called on the main UI thread."
            i2.y.d(r7)     // Catch:{ all -> 0x012f }
            com.google.android.gms.internal.ads.zq r7 = r5.f16158t     // Catch:{ all -> 0x012f }
            r7.f18082a = r6     // Catch:{ all -> 0x012f }
            monitor-exit(r5)
            r8.writeNoException()
            return r0
        L_0x012f:
            r6 = move-exception
            monitor-exit(r5)     // Catch:{ all -> 0x012f }
            throw r6
        L_0x0132:
            monitor-enter(r5)
            com.google.android.gms.internal.ads.vk r6 = r5.f16159u     // Catch:{ all -> 0x0143 }
            if (r6 == 0) goto L_0x013b
            com.google.android.gms.internal.ads.rh r6 = r6.f10699f     // Catch:{ all -> 0x0143 }
            java.lang.String r2 = r6.f16264r     // Catch:{ all -> 0x0143 }
        L_0x013b:
            monitor-exit(r5)
            r8.writeNoException()
            r8.writeString(r2)
            return r0
        L_0x0143:
            r6 = move-exception
            monitor-exit(r5)     // Catch:{ all -> 0x0143 }
            throw r6
        L_0x0146:
            android.os.IBinder r6 = r7.readStrongBinder()
            p2.a r6 = p2.C2574b.L1(r6)
            com.google.android.gms.internal.ads.F5.b(r7)
            r5.b1(r6)
            r8.writeNoException()
            return r0
        L_0x0158:
            android.os.IBinder r6 = r7.readStrongBinder()
            p2.a r6 = p2.C2574b.L1(r6)
            com.google.android.gms.internal.ads.F5.b(r7)
            r5.r0(r6)
            r8.writeNoException()
            return r0
        L_0x016a:
            android.os.IBinder r6 = r7.readStrongBinder()
            p2.a r6 = p2.C2574b.L1(r6)
            com.google.android.gms.internal.ads.F5.b(r7)
            r5.U3(r6)
            r8.writeNoException()
            return r0
        L_0x017c:
            r5.b1(r2)
            r8.writeNoException()
            return r0
        L_0x0183:
            r5.r0(r2)
            r8.writeNoException()
            return r0
        L_0x018a:
            r5.U3(r2)
            r8.writeNoException()
            return r0
        L_0x0191:
            java.lang.String r6 = "isLoaded must be called on the main UI thread."
            i2.y.d(r6)
            boolean r6 = r5.d4()
            r8.writeNoException()
            java.lang.ClassLoader r7 = com.google.android.gms.internal.ads.F5.f9578a
            r8.writeInt(r6)
            return r0
        L_0x01a3:
            boolean r6 = com.google.android.gms.internal.ads.F5.f(r7)
            com.google.android.gms.internal.ads.F5.b(r7)
            monitor-enter(r5)
            java.lang.String r7 = "setImmersiveMode must be called on the main UI thread."
            i2.y.d(r7)     // Catch:{ all -> 0x01b7 }
            r5.f16160v = r6     // Catch:{ all -> 0x01b7 }
            monitor-exit(r5)
            r8.writeNoException()
            return r0
        L_0x01b7:
            r6 = move-exception
            monitor-exit(r5)     // Catch:{ all -> 0x01b7 }
            throw r6
        L_0x01ba:
            android.os.IBinder r6 = r7.readStrongBinder()
            if (r6 != 0) goto L_0x01c1
            goto L_0x01d4
        L_0x01c1:
            java.lang.String r1 = "com.google.android.gms.ads.internal.reward.client.IRewardedVideoAdListener"
            android.os.IInterface r1 = r6.queryLocalInterface(r1)
            boolean r2 = r1 instanceof com.google.android.gms.internal.ads.C1818vc
            if (r2 == 0) goto L_0x01cf
            r2 = r1
            com.google.android.gms.internal.ads.vc r2 = (com.google.android.gms.internal.ads.C1818vc) r2
            goto L_0x01d4
        L_0x01cf:
            com.google.android.gms.internal.ads.vc r2 = new com.google.android.gms.internal.ads.vc
            r2.<init>(r6)
        L_0x01d4:
            com.google.android.gms.internal.ads.F5.b(r7)
            java.lang.String r6 = "setRewardedVideoAdListener can only be called from the UI thread."
            i2.y.d(r6)
            com.google.android.gms.internal.ads.gq r6 = r5.f16157s
            java.util.concurrent.atomic.AtomicReference r6 = r6.f14316v
            r6.set(r2)
            r8.writeNoException()
            return r0
        L_0x01e7:
            monitor-enter(r5)
            r5.c4(r2)     // Catch:{ all -> 0x01f0 }
            monitor-exit(r5)
            r8.writeNoException()
            return r0
        L_0x01f0:
            r6 = move-exception
            monitor-exit(r5)     // Catch:{ all -> 0x01f0 }
            throw r6
        L_0x01f3:
            android.os.Parcelable$Creator<com.google.android.gms.internal.ads.wc> r6 = com.google.android.gms.internal.ads.C1862wc.CREATOR
            android.os.Parcelable r6 = com.google.android.gms.internal.ads.F5.a(r7, r6)
            com.google.android.gms.internal.ads.wc r6 = (com.google.android.gms.internal.ads.C1862wc) r6
            com.google.android.gms.internal.ads.F5.b(r7)
            monitor-enter(r5)
            java.lang.String r7 = "loadAd must be called on the main UI thread."
            i2.y.d(r7)     // Catch:{ all -> 0x021e }
            java.lang.String r7 = r6.f17360s     // Catch:{ all -> 0x021e }
            com.google.android.gms.internal.ads.D7 r1 = com.google.android.gms.internal.ads.H7.k5     // Catch:{ all -> 0x021e }
            M1.r r3 = M1.r.f3035d     // Catch:{ all -> 0x021e }
            com.google.android.gms.internal.ads.F7 r3 = r3.f3038c     // Catch:{ all -> 0x021e }
            java.lang.Object r1 = r3.a(r1)     // Catch:{ all -> 0x021e }
            java.lang.String r1 = (java.lang.String) r1     // Catch:{ all -> 0x021e }
            if (r1 == 0) goto L_0x022a
            if (r7 != 0) goto L_0x0217
            goto L_0x022a
        L_0x0217:
            boolean r7 = java.util.regex.Pattern.matches(r1, r7)     // Catch:{ RuntimeException -> 0x0220 }
            if (r7 == 0) goto L_0x022a
            goto L_0x0242
        L_0x021e:
            r6 = move-exception
            goto L_0x0266
        L_0x0220:
            r7 = move-exception
            java.lang.String r1 = "NonagonUtil.isPatternMatched"
            L1.m r3 = L1.m.f2706B     // Catch:{ all -> 0x021e }
            com.google.android.gms.internal.ads.xd r3 = r3.f2714g     // Catch:{ all -> 0x021e }
            r3.h(r1, r7)     // Catch:{ all -> 0x021e }
        L_0x022a:
            boolean r7 = r5.d4()     // Catch:{ all -> 0x021e }
            if (r7 == 0) goto L_0x0244
            com.google.android.gms.internal.ads.D7 r7 = com.google.android.gms.internal.ads.H7.f10072m5     // Catch:{ all -> 0x021e }
            M1.r r1 = M1.r.f3035d     // Catch:{ all -> 0x021e }
            com.google.android.gms.internal.ads.F7 r1 = r1.f3038c     // Catch:{ all -> 0x021e }
            java.lang.Object r7 = r1.a(r7)     // Catch:{ all -> 0x021e }
            java.lang.Boolean r7 = (java.lang.Boolean) r7     // Catch:{ all -> 0x021e }
            boolean r7 = r7.booleanValue()     // Catch:{ all -> 0x021e }
            if (r7 != 0) goto L_0x0244
        L_0x0242:
            monitor-exit(r5)
            goto L_0x0262
        L_0x0244:
            com.google.android.gms.internal.ads.hq r7 = new com.google.android.gms.internal.ads.hq     // Catch:{ all -> 0x021e }
            r7.<init>()     // Catch:{ all -> 0x021e }
            r5.f16159u = r2     // Catch:{ all -> 0x021e }
            com.google.android.gms.internal.ads.kq r1 = r5.f16156r     // Catch:{ all -> 0x021e }
            com.google.android.gms.internal.ads.Bq r2 = r1.f14872h     // Catch:{ all -> 0x021e }
            C3.c r2 = r2.f9027o     // Catch:{ all -> 0x021e }
            r2.f1671s = r0     // Catch:{ all -> 0x021e }
            M1.b1 r2 = r6.f17359r     // Catch:{ all -> 0x021e }
            java.lang.String r6 = r6.f17360s     // Catch:{ all -> 0x021e }
            com.google.android.gms.internal.ads.Sn r3 = new com.google.android.gms.internal.ads.Sn     // Catch:{ all -> 0x021e }
            r4 = 28
            r3.<init>(r4, r5)     // Catch:{ all -> 0x021e }
            r1.a(r2, r6, r7, r3)     // Catch:{ all -> 0x021e }
            monitor-exit(r5)
        L_0x0262:
            r8.writeNoException()
            return r0
        L_0x0266:
            monitor-exit(r5)     // Catch:{ all -> 0x021e }
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C1613qq.b4(int, android.os.Parcel, android.os.Parcel):boolean");
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v3, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v4, resolved type: android.app.Activity} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized void c4(p2.C2573a r3) {
        /*
            r2 = this;
            monitor-enter(r2)
            java.lang.String r0 = "showAd must be called on the main UI thread."
            i2.y.d(r0)     // Catch:{ all -> 0x001a }
            com.google.android.gms.internal.ads.vk r0 = r2.f16159u     // Catch:{ all -> 0x001a }
            if (r0 == 0) goto L_0x0025
            r0 = 0
            if (r3 != 0) goto L_0x000e
            goto L_0x001c
        L_0x000e:
            java.lang.Object r3 = p2.C2574b.j2(r3)     // Catch:{ all -> 0x001a }
            boolean r1 = r3 instanceof android.app.Activity     // Catch:{ all -> 0x001a }
            if (r1 == 0) goto L_0x001c
            r0 = r3
            android.app.Activity r0 = (android.app.Activity) r0     // Catch:{ all -> 0x001a }
            goto L_0x001c
        L_0x001a:
            r3 = move-exception
            goto L_0x0027
        L_0x001c:
            com.google.android.gms.internal.ads.vk r3 = r2.f16159u     // Catch:{ all -> 0x001a }
            boolean r1 = r2.f16160v     // Catch:{ all -> 0x001a }
            r3.b(r0, r1)     // Catch:{ all -> 0x001a }
            monitor-exit(r2)
            return
        L_0x0025:
            monitor-exit(r2)
            return
        L_0x0027:
            monitor-exit(r2)     // Catch:{ all -> 0x001a }
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C1613qq.c4(p2.a):void");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0013, code lost:
        return false;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized boolean d4() {
        /*
            r1 = this;
            monitor-enter(r1)
            com.google.android.gms.internal.ads.vk r0 = r1.f16159u     // Catch:{ all -> 0x0015 }
            if (r0 == 0) goto L_0x0012
            com.google.android.gms.internal.ads.Tg r0 = r0.f17263p     // Catch:{ all -> 0x0015 }
            java.util.concurrent.atomic.AtomicBoolean r0 = r0.f11982s     // Catch:{ all -> 0x0015 }
            boolean r0 = r0.get()     // Catch:{ all -> 0x0015 }
            if (r0 != 0) goto L_0x0012
            monitor-exit(r1)
            r0 = 1
            return r0
        L_0x0012:
            monitor-exit(r1)
            r0 = 0
            return r0
        L_0x0015:
            r0 = move-exception
            monitor-exit(r1)     // Catch:{ all -> 0x0015 }
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C1613qq.d4():boolean");
    }

    public final synchronized void r0(C2573a aVar) {
        Context context;
        y.d("resume must be called on the main UI thread.");
        if (this.f16159u != null) {
            if (aVar == null) {
                context = null;
            } else {
                context = (Context) C2574b.j2(aVar);
            }
            Fh fh = this.f16159u.f10696c;
            fh.getClass();
            fh.l1(new G7(context, 1));
        }
    }
}
