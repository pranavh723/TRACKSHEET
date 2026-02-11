package com.google.android.gms.internal.ads;

import P1.J;
import android.app.ActivityManager;
import android.app.Application;
import android.app.UiModeManager;
import android.content.Context;
import android.content.IntentFilter;
import android.os.Handler;
import android.view.WindowManager;
import f3.C2269b;
import java.lang.ref.WeakReference;

/* renamed from: com.google.android.gms.internal.ads.ss  reason: case insensitive filesystem */
public final class C1702ss {

    /* renamed from: b  reason: collision with root package name */
    public static final C1702ss f16646b = new Object();

    /* renamed from: a  reason: collision with root package name */
    public Context f16647a;

    public /* synthetic */ C1702ss(Context context) {
        this.f16647a = context;
    }

    public Object a() {
        boolean z3;
        C2269b bVar = C1766uB.f16902x;
        if (bVar.f19456s) {
            return Boolean.TRUE;
        }
        Context applicationContext = this.f16647a.getApplicationContext();
        if (applicationContext != null) {
            if (!bVar.f19456s) {
                bVar.f19456s = true;
                C1746ts a6 = C1746ts.a();
                a6.getClass();
                a6.f16811b = new C1351ks(new Handler(), applicationContext, a6);
                C1439ms msVar = C1439ms.f15310u;
                boolean z6 = applicationContext instanceof Application;
                if (z6) {
                    ((Application) applicationContext).registerActivityLifecycleCallbacks(msVar);
                }
                J7.f10406a = (UiModeManager) applicationContext.getSystemService("uimode");
                WindowManager windowManager = C1966ys.f17902a;
                C1966ys.f17904c = applicationContext.getResources().getDisplayMetrics().density;
                C1966ys.f17902a = (WindowManager) applicationContext.getSystemService("window");
                applicationContext.registerReceiver(new J(2), new IntentFilter("android.media.action.HDMI_AUDIO_PLUG"));
                f16646b.f16647a = applicationContext.getApplicationContext();
                C1395ls lsVar = C1395ls.f15126e;
                if (!lsVar.f15127a) {
                    C1571ps psVar = (C1571ps) lsVar.f15130d;
                    if (z6) {
                        ((Application) applicationContext).registerActivityLifecycleCallbacks(psVar);
                    }
                    psVar.f15988t = lsVar;
                    psVar.f15986r = true;
                    ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
                    ActivityManager.getMyMemoryState(runningAppProcessInfo);
                    if (runningAppProcessInfo.importance == 100) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    psVar.f15987s = z3;
                    lsVar.f15128b = psVar.f15987s;
                    lsVar.f15127a = true;
                }
                C1790us.f17107d.f17108a = new WeakReference(applicationContext);
                IntentFilter intentFilter = new IntentFilter("android.intent.action.SCREEN_OFF");
                intentFilter.addAction("android.intent.action.SCREEN_ON");
                applicationContext.registerReceiver(new J(1), intentFilter);
            }
            return Boolean.valueOf(bVar.f19456s);
        }
        throw new IllegalArgumentException("Application Context cannot be null");
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v1, resolved type: com.google.android.gms.internal.ads.kF} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v4, resolved type: android.media.MediaCodec} */
    /* JADX WARNING: type inference failed for: r6v0 */
    /* JADX WARNING: type inference failed for: r6v2 */
    /* JADX WARNING: type inference failed for: r6v5 */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x00b8  */
    /* JADX WARNING: Removed duplicated region for block: B:43:0x00be  */
    /* JADX WARNING: Removed duplicated region for block: B:65:0x0118  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public com.google.android.gms.internal.ads.C1682sF b(M1.C0153n r13) {
        /*
            r12 = this;
            int r0 = com.google.android.gms.internal.ads.So.f11890a
            r1 = 31
            r2 = 8
            r3 = 35
            java.lang.String r4 = "createCodec:"
            r5 = 0
            r6 = 0
            if (r0 < r1) goto L_0x000f
            goto L_0x0025
        L_0x000f:
            android.content.Context r1 = r12.f16647a
            if (r1 == 0) goto L_0x00c2
            r7 = 28
            if (r0 < r7) goto L_0x00c2
            android.content.pm.PackageManager r1 = r1.getPackageManager()
            java.lang.String r7 = "com.amazon.hardware.tv_screen"
            boolean r1 = r1.hasSystemFeature(r7)
            if (r1 != 0) goto L_0x0025
            goto L_0x00c2
        L_0x0025:
            java.lang.Object r1 = r13.f3024u
            com.google.android.gms.internal.ads.WG r1 = (com.google.android.gms.internal.ads.WG) r1
            java.lang.String r1 = r1.f12553m
            int r1 = com.google.android.gms.internal.ads.O5.b(r1)
            switch(r1) {
                case -2: goto L_0x004a;
                case -1: goto L_0x0047;
                case 0: goto L_0x0044;
                case 1: goto L_0x0041;
                case 2: goto L_0x003e;
                case 3: goto L_0x003b;
                case 4: goto L_0x0038;
                case 5: goto L_0x0035;
                default: goto L_0x0032;
            }
        L_0x0032:
            java.lang.String r7 = "camera motion"
            goto L_0x004c
        L_0x0035:
            java.lang.String r7 = "metadata"
            goto L_0x004c
        L_0x0038:
            java.lang.String r7 = "image"
            goto L_0x004c
        L_0x003b:
            java.lang.String r7 = "text"
            goto L_0x004c
        L_0x003e:
            java.lang.String r7 = "video"
            goto L_0x004c
        L_0x0041:
            java.lang.String r7 = "audio"
            goto L_0x004c
        L_0x0044:
            java.lang.String r7 = "default"
            goto L_0x004c
        L_0x0047:
            java.lang.String r7 = "unknown"
            goto L_0x004c
        L_0x004a:
            java.lang.String r7 = "none"
        L_0x004c:
            java.lang.String r8 = "Creating an asynchronous MediaCodec adapter for track type "
            java.lang.String r7 = r8.concat(r7)
            java.lang.String r8 = "DMCodecAdapterFactory"
            com.google.android.gms.internal.ads.Ih.I(r8, r7)
            java.lang.Object r7 = r13.f3022s
            com.google.android.gms.internal.ads.uF r7 = (com.google.android.gms.internal.ads.C1770uF) r7
            java.lang.String r8 = r7.f16909a
            java.lang.StringBuilder r9 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x00b4 }
            r9.<init>(r4)     // Catch:{ Exception -> 0x00b4 }
            r9.append(r8)     // Catch:{ Exception -> 0x00b4 }
            java.lang.String r4 = r9.toString()     // Catch:{ Exception -> 0x00b4 }
            android.os.Trace.beginSection(r4)     // Catch:{ Exception -> 0x00b4 }
            android.media.MediaCodec r4 = android.media.MediaCodec.createByCodecName(r8)     // Catch:{ Exception -> 0x00b4 }
            com.google.android.gms.internal.ads.oF r8 = new com.google.android.gms.internal.ads.oF     // Catch:{ Exception -> 0x00b2 }
            android.os.HandlerThread r9 = new android.os.HandlerThread     // Catch:{ Exception -> 0x00b2 }
            java.lang.String r10 = "ExoPlayer:MediaCodecQueueingThread:"
            java.lang.String r10 = com.google.android.gms.internal.ads.C1331kF.p(r1, r10)     // Catch:{ Exception -> 0x00b2 }
            r9.<init>(r10)     // Catch:{ Exception -> 0x00b2 }
            r8.<init>(r4, r9)     // Catch:{ Exception -> 0x00b2 }
            com.google.android.gms.internal.ads.kF r9 = new com.google.android.gms.internal.ads.kF     // Catch:{ Exception -> 0x00b2 }
            android.os.HandlerThread r10 = new android.os.HandlerThread     // Catch:{ Exception -> 0x00b2 }
            java.lang.String r11 = "ExoPlayer:MediaCodecAsyncAdapter:"
            java.lang.String r1 = com.google.android.gms.internal.ads.C1331kF.p(r1, r11)     // Catch:{ Exception -> 0x00b2 }
            r10.<init>(r1)     // Catch:{ Exception -> 0x00b2 }
            java.lang.Object r1 = r13.f3026w     // Catch:{ Exception -> 0x00b2 }
            com.google.android.gms.internal.ads.Xr r1 = (com.google.android.gms.internal.ads.Xr) r1     // Catch:{ Exception -> 0x00b2 }
            r9.<init>(r4, r10, r8, r1)     // Catch:{ Exception -> 0x00b2 }
            android.os.Trace.endSection()     // Catch:{ Exception -> 0x00a6 }
            java.lang.Object r1 = r13.f3025v     // Catch:{ Exception -> 0x00a6 }
            android.view.Surface r1 = (android.view.Surface) r1     // Catch:{ Exception -> 0x00a6 }
            if (r1 != 0) goto L_0x00a4
            boolean r6 = r7.f16916h     // Catch:{ Exception -> 0x00a6 }
            if (r6 == 0) goto L_0x00a4
            if (r0 < r3) goto L_0x00a4
            goto L_0x00a8
        L_0x00a4:
            r2 = r5
            goto L_0x00a8
        L_0x00a6:
            r13 = move-exception
            goto L_0x00b0
        L_0x00a8:
            java.lang.Object r13 = r13.f3023t     // Catch:{ Exception -> 0x00a6 }
            android.media.MediaFormat r13 = (android.media.MediaFormat) r13     // Catch:{ Exception -> 0x00a6 }
            com.google.android.gms.internal.ads.C1331kF.k(r9, r13, r1, r2)     // Catch:{ Exception -> 0x00a6 }
            return r9
        L_0x00b0:
            r6 = r9
            goto L_0x00b6
        L_0x00b2:
            r13 = move-exception
            goto L_0x00b6
        L_0x00b4:
            r13 = move-exception
            r4 = r6
        L_0x00b6:
            if (r6 != 0) goto L_0x00be
            if (r4 == 0) goto L_0x00c1
            r4.release()
            goto L_0x00c1
        L_0x00be:
            r6.m()
        L_0x00c1:
            throw r13
        L_0x00c2:
            java.lang.Object r1 = r13.f3022s     // Catch:{ IOException -> 0x0115, RuntimeException -> 0x0113 }
            com.google.android.gms.internal.ads.uF r1 = (com.google.android.gms.internal.ads.C1770uF) r1     // Catch:{ IOException -> 0x0115, RuntimeException -> 0x0113 }
            java.lang.String r1 = r1.f16909a     // Catch:{ IOException -> 0x0115, RuntimeException -> 0x0113 }
            java.lang.String r4 = r4.concat(r1)     // Catch:{ IOException -> 0x0115, RuntimeException -> 0x0113 }
            android.os.Trace.beginSection(r4)     // Catch:{ IOException -> 0x0115, RuntimeException -> 0x0113 }
            android.media.MediaCodec r1 = android.media.MediaCodec.createByCodecName(r1)     // Catch:{ IOException -> 0x0115, RuntimeException -> 0x0113 }
            android.os.Trace.endSection()     // Catch:{ IOException -> 0x0115, RuntimeException -> 0x0113 }
            java.lang.String r4 = "configureCodec"
            android.os.Trace.beginSection(r4)     // Catch:{ IOException -> 0x00f0, RuntimeException -> 0x00ee }
            java.lang.Object r4 = r13.f3025v     // Catch:{ IOException -> 0x00f0, RuntimeException -> 0x00ee }
            android.view.Surface r4 = (android.view.Surface) r4     // Catch:{ IOException -> 0x00f0, RuntimeException -> 0x00ee }
            if (r4 != 0) goto L_0x00ec
            java.lang.Object r7 = r13.f3022s     // Catch:{ IOException -> 0x00f0, RuntimeException -> 0x00ee }
            com.google.android.gms.internal.ads.uF r7 = (com.google.android.gms.internal.ads.C1770uF) r7     // Catch:{ IOException -> 0x00f0, RuntimeException -> 0x00ee }
            boolean r7 = r7.f16916h     // Catch:{ IOException -> 0x00f0, RuntimeException -> 0x00ee }
            if (r7 == 0) goto L_0x00ec
            if (r0 < r3) goto L_0x00ec
            goto L_0x00f2
        L_0x00ec:
            r2 = r5
            goto L_0x00f2
        L_0x00ee:
            r13 = move-exception
            goto L_0x0111
        L_0x00f0:
            r13 = move-exception
            goto L_0x0111
        L_0x00f2:
            java.lang.Object r0 = r13.f3023t     // Catch:{ IOException -> 0x00f0, RuntimeException -> 0x00ee }
            android.media.MediaFormat r0 = (android.media.MediaFormat) r0     // Catch:{ IOException -> 0x00f0, RuntimeException -> 0x00ee }
            r1.configure(r0, r4, r6, r2)     // Catch:{ IOException -> 0x00f0, RuntimeException -> 0x00ee }
            android.os.Trace.endSection()     // Catch:{ IOException -> 0x00f0, RuntimeException -> 0x00ee }
            java.lang.String r0 = "startCodec"
            android.os.Trace.beginSection(r0)     // Catch:{ IOException -> 0x00f0, RuntimeException -> 0x00ee }
            r1.start()     // Catch:{ IOException -> 0x00f0, RuntimeException -> 0x00ee }
            android.os.Trace.endSection()     // Catch:{ IOException -> 0x00f0, RuntimeException -> 0x00ee }
            com.google.android.gms.internal.ads.br r0 = new com.google.android.gms.internal.ads.br     // Catch:{ IOException -> 0x00f0, RuntimeException -> 0x00ee }
            java.lang.Object r13 = r13.f3026w     // Catch:{ IOException -> 0x00f0, RuntimeException -> 0x00ee }
            com.google.android.gms.internal.ads.Xr r13 = (com.google.android.gms.internal.ads.Xr) r13     // Catch:{ IOException -> 0x00f0, RuntimeException -> 0x00ee }
            r0.<init>((android.media.MediaCodec) r1, (com.google.android.gms.internal.ads.Xr) r13)     // Catch:{ IOException -> 0x00f0, RuntimeException -> 0x00ee }
            return r0
        L_0x0111:
            r6 = r1
            goto L_0x0116
        L_0x0113:
            r13 = move-exception
            goto L_0x0116
        L_0x0115:
            r13 = move-exception
        L_0x0116:
            if (r6 == 0) goto L_0x011b
            r6.release()
        L_0x011b:
            throw r13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C1702ss.b(M1.n):com.google.android.gms.internal.ads.sF");
    }
}
