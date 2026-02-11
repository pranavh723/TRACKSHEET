package B2;

import A.j;
import P4.m;
import R4.g;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.google.android.gms.internal.ads.GE;
import com.google.android.gms.internal.ads.PD;
import com.google.firebase.iid.FirebaseInstanceIdReceiver;
import j2.C2371a;
import java.util.Objects;
import java.util.logging.Level;

/* renamed from: B2.w1  reason: case insensitive filesystem */
public final class C0080w1 implements Runnable {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f1372r;

    /* renamed from: s  reason: collision with root package name */
    public final Object f1373s;

    /* renamed from: t  reason: collision with root package name */
    public boolean f1374t;

    /* renamed from: u  reason: collision with root package name */
    public final /* synthetic */ Object f1375u;

    /* renamed from: v  reason: collision with root package name */
    public final Object f1376v;

    public /* synthetic */ C0080w1(C1 c12, h2 h2Var, boolean z3, C2371a aVar, int i6) {
        this.f1372r = i6;
        this.f1373s = h2Var;
        this.f1374t = z3;
        this.f1376v = aVar;
        this.f1375u = c12;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v0, resolved type: B2.f} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v1, resolved type: B2.c2} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v5, resolved type: B2.x} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v9, resolved type: B2.f} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v29, resolved type: B2.c2} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v30, resolved type: B2.x} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v31, resolved type: B2.f} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v32, resolved type: java.util.concurrent.ExecutorService} */
    /* JADX WARNING: type inference failed for: r2v18 */
    /* JADX WARNING: type inference failed for: r2v19, types: [java.util.concurrent.Executor] */
    /* JADX WARNING: type inference failed for: r2v33 */
    /* JADX WARNING: Failed to insert additional move for type inference */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void run() {
        /*
            r19 = this;
            r1 = r19
            r0 = 1
            r2 = 0
            int r3 = r1.f1372r
            switch(r3) {
                case 0: goto L_0x0293;
                case 1: goto L_0x0266;
                case 2: goto L_0x0239;
                case 3: goto L_0x0140;
                case 4: goto L_0x00e9;
                default: goto L_0x0009;
            }
        L_0x0009:
            java.lang.Object r3 = r1.f1373s
            android.content.Intent r3 = (android.content.Intent) r3
            java.lang.Object r4 = r1.f1376v
            android.content.Context r4 = (android.content.Context) r4
            boolean r5 = r1.f1374t
            java.lang.Object r6 = r1.f1375u
            android.content.BroadcastReceiver$PendingResult r6 = (android.content.BroadcastReceiver.PendingResult) r6
            java.lang.String r7 = "wrapped_intent"
            android.os.Parcelable r7 = r3.getParcelableExtra(r7)     // Catch:{ all -> 0x0024 }
            boolean r8 = r7 instanceof android.content.Intent     // Catch:{ all -> 0x0024 }
            if (r8 == 0) goto L_0x0027
            android.content.Intent r7 = (android.content.Intent) r7     // Catch:{ all -> 0x0024 }
            goto L_0x0028
        L_0x0024:
            r0 = move-exception
            goto L_0x00e3
        L_0x0027:
            r7 = r2
        L_0x0028:
            if (r7 == 0) goto L_0x0030
            int r0 = com.google.firebase.iid.FirebaseInstanceIdReceiver.a(r7)     // Catch:{ all -> 0x0024 }
            goto L_0x00d4
        L_0x0030:
            android.os.Bundle r7 = r3.getExtras()     // Catch:{ all -> 0x0024 }
            r8 = 500(0x1f4, float:7.0E-43)
            if (r7 != 0) goto L_0x003b
        L_0x0038:
            r0 = r8
            goto L_0x00d4
        L_0x003b:
            e2.a r7 = new e2.a     // Catch:{ all -> 0x0024 }
            r7.<init>(r3)     // Catch:{ all -> 0x0024 }
            java.util.concurrent.CountDownLatch r9 = new java.util.concurrent.CountDownLatch     // Catch:{ all -> 0x0024 }
            r9.<init>(r0)     // Catch:{ all -> 0x0024 }
            java.lang.Class<com.google.firebase.iid.FirebaseInstanceIdReceiver> r10 = com.google.firebase.iid.FirebaseInstanceIdReceiver.class
            monitor-enter(r10)     // Catch:{ all -> 0x0024 }
            java.lang.ref.SoftReference r11 = com.google.firebase.iid.FirebaseInstanceIdReceiver.f18795b     // Catch:{ all -> 0x0053 }
            if (r11 == 0) goto L_0x0056
            java.lang.Object r2 = r11.get()     // Catch:{ all -> 0x0053 }
            java.util.concurrent.Executor r2 = (java.util.concurrent.Executor) r2     // Catch:{ all -> 0x0053 }
            goto L_0x0056
        L_0x0053:
            r0 = move-exception
            goto L_0x00e1
        L_0x0056:
            if (r2 != 0) goto L_0x007f
            Q1.b r2 = new Q1.b     // Catch:{ all -> 0x0053 }
            java.lang.String r11 = "pscm-ack-executor"
            r2.<init>(r11, r0)     // Catch:{ all -> 0x0053 }
            java.util.concurrent.ThreadPoolExecutor r11 = new java.util.concurrent.ThreadPoolExecutor     // Catch:{ all -> 0x0053 }
            java.util.concurrent.TimeUnit r16 = java.util.concurrent.TimeUnit.SECONDS     // Catch:{ all -> 0x0053 }
            java.util.concurrent.LinkedBlockingQueue r17 = new java.util.concurrent.LinkedBlockingQueue     // Catch:{ all -> 0x0053 }
            r17.<init>()     // Catch:{ all -> 0x0053 }
            r14 = 60
            r12 = 1
            r13 = 1
            r18 = r2
            r11.<init>(r12, r13, r14, r16, r17, r18)     // Catch:{ all -> 0x0053 }
            r11.allowCoreThreadTimeOut(r0)     // Catch:{ all -> 0x0053 }
            java.util.concurrent.ExecutorService r2 = java.util.concurrent.Executors.unconfigurableExecutorService(r11)     // Catch:{ all -> 0x0053 }
            java.lang.ref.SoftReference r0 = new java.lang.ref.SoftReference     // Catch:{ all -> 0x0053 }
            r0.<init>(r2)     // Catch:{ all -> 0x0053 }
            com.google.firebase.iid.FirebaseInstanceIdReceiver.f18795b = r0     // Catch:{ all -> 0x0053 }
        L_0x007f:
            monitor-exit(r10)     // Catch:{ all -> 0x0053 }
            B2.D0 r0 = new B2.D0     // Catch:{ all -> 0x0024 }
            r10 = 23
            r0.<init>((java.lang.Object) r4, (java.lang.Object) r7, (java.lang.Object) r9, (int) r10)     // Catch:{ all -> 0x0024 }
            r2.execute(r0)     // Catch:{ all -> 0x0024 }
            com.google.firebase.messaging.i r0 = new com.google.firebase.messaging.i     // Catch:{ ExecutionException -> 0x00a1, InterruptedException -> 0x009f }
            r0.<init>((android.content.Context) r4)     // Catch:{ ExecutionException -> 0x00a1, InterruptedException -> 0x009f }
            G2.i r0 = r0.b(r3)     // Catch:{ ExecutionException -> 0x00a1, InterruptedException -> 0x009f }
            java.lang.Object r0 = W5.b.e(r0)     // Catch:{ ExecutionException -> 0x00a1, InterruptedException -> 0x009f }
            java.lang.Integer r0 = (java.lang.Integer) r0     // Catch:{ ExecutionException -> 0x00a1, InterruptedException -> 0x009f }
            int r0 = r0.intValue()     // Catch:{ ExecutionException -> 0x00a1, InterruptedException -> 0x009f }
            r8 = r0
            goto L_0x00a9
        L_0x009f:
            r0 = move-exception
            goto L_0x00a2
        L_0x00a1:
            r0 = move-exception
        L_0x00a2:
            java.lang.String r2 = "FirebaseMessaging"
            java.lang.String r3 = "Failed to send message to service."
            android.util.Log.e(r2, r3, r0)     // Catch:{ all -> 0x0024 }
        L_0x00a9:
            java.util.concurrent.TimeUnit r0 = java.util.concurrent.TimeUnit.SECONDS     // Catch:{ InterruptedException -> 0x00c2 }
            r2 = 1
            long r2 = r0.toMillis(r2)     // Catch:{ InterruptedException -> 0x00c2 }
            java.util.concurrent.TimeUnit r0 = java.util.concurrent.TimeUnit.MILLISECONDS     // Catch:{ InterruptedException -> 0x00c2 }
            boolean r0 = r9.await(r2, r0)     // Catch:{ InterruptedException -> 0x00c2 }
            if (r0 != 0) goto L_0x0038
            java.lang.String r0 = "CloudMessagingReceiver"
            java.lang.String r2 = "Message ack timed out"
            android.util.Log.w(r0, r2)     // Catch:{ InterruptedException -> 0x00c2 }
            goto L_0x0038
        L_0x00c2:
            r0 = move-exception
            java.lang.String r2 = "CloudMessagingReceiver"
            java.lang.String r0 = r0.toString()     // Catch:{ all -> 0x0024 }
            java.lang.String r3 = "Message ack failed: "
            java.lang.String r0 = r3.concat(r0)     // Catch:{ all -> 0x0024 }
            android.util.Log.w(r2, r0)     // Catch:{ all -> 0x0024 }
            goto L_0x0038
        L_0x00d4:
            if (r5 == 0) goto L_0x00db
            if (r6 == 0) goto L_0x00db
            r6.setResultCode(r0)     // Catch:{ all -> 0x0024 }
        L_0x00db:
            if (r6 == 0) goto L_0x00e0
            r6.finish()
        L_0x00e0:
            return
        L_0x00e1:
            monitor-exit(r10)     // Catch:{ all -> 0x0053 }
            throw r0     // Catch:{ all -> 0x0024 }
        L_0x00e3:
            if (r6 == 0) goto L_0x00e8
            r6.finish()
        L_0x00e8:
            throw r0
        L_0x00e9:
            java.lang.Object r0 = r1.f1373s
            android.content.Context r0 = (android.content.Context) r0
            java.lang.String r3 = "media_metrics"
            java.lang.Object r3 = r0.getSystemService(r3)
            android.media.metrics.MediaMetricsManager r3 = C.C0105o.g(r3)
            if (r3 != 0) goto L_0x00fb
            r4 = r2
            goto L_0x0104
        L_0x00fb:
            com.google.android.gms.internal.ads.FE r4 = new com.google.android.gms.internal.ads.FE
            android.media.metrics.PlaybackSession r3 = r3.createPlaybackSession()
            r4.<init>(r0, r3)
        L_0x0104:
            if (r4 != 0) goto L_0x010e
            java.lang.String r0 = "ExoPlayerImpl"
            java.lang.String r2 = "MediaMetricsService unavailable."
            com.google.android.gms.internal.ads.Ih.M(r0, r2)
            goto L_0x013a
        L_0x010e:
            boolean r0 = r1.f1374t
            if (r0 == 0) goto L_0x0119
            java.lang.Object r0 = r1.f1376v
            com.google.android.gms.internal.ads.PD r0 = (com.google.android.gms.internal.ads.PD) r0
            r0.J1(r4)
        L_0x0119:
            java.lang.Object r0 = r1.f1375u
            r3 = r0
            com.google.android.gms.internal.ads.GE r3 = (com.google.android.gms.internal.ads.GE) r3
            android.media.metrics.PlaybackSession r0 = r4.f9607u
            android.media.metrics.LogSessionId r0 = r0.getSessionId()
            monitor-enter(r3)
            com.google.android.gms.internal.ads.Wt r4 = r3.f9728b     // Catch:{ all -> 0x013b }
            if (r4 == 0) goto L_0x013d
            java.lang.Object r2 = r4.f12653r     // Catch:{ all -> 0x013b }
            android.media.metrics.LogSessionId r2 = (android.media.metrics.LogSessionId) r2     // Catch:{ all -> 0x013b }
            android.media.metrics.LogSessionId unused = android.media.metrics.LogSessionId.LOG_SESSION_ID_NONE     // Catch:{ all -> 0x013b }
            boolean r2 = r2.equals(android.media.metrics.LogSessionId.LOG_SESSION_ID_NONE)     // Catch:{ all -> 0x013b }
            com.google.android.gms.internal.ads.C7.k0(r2)     // Catch:{ all -> 0x013b }
            r4.f12653r = r0     // Catch:{ all -> 0x013b }
            monitor-exit(r3)
        L_0x013a:
            return
        L_0x013b:
            r0 = move-exception
            goto L_0x013e
        L_0x013d:
            throw r2     // Catch:{ all -> 0x013b }
        L_0x013e:
            monitor-exit(r3)     // Catch:{ all -> 0x013b }
            throw r0
        L_0x0140:
            java.lang.Thread r0 = java.lang.Thread.currentThread()
            java.lang.String r2 = r0.getName()
            java.lang.Thread r0 = java.lang.Thread.currentThread()
            java.lang.String r3 = "OkHttpClientTransport"
            r0.setName(r3)
        L_0x0151:
            r3 = 0
            java.lang.Object r0 = r1.f1376v     // Catch:{ all -> 0x0168 }
            R4.g r0 = (R4.g) r0     // Catch:{ all -> 0x0168 }
            boolean r0 = r0.a(r1)     // Catch:{ all -> 0x0168 }
            if (r0 == 0) goto L_0x016a
            java.lang.Object r0 = r1.f1375u     // Catch:{ all -> 0x0168 }
            P4.m r0 = (P4.m) r0     // Catch:{ all -> 0x0168 }
            O4.y0 r0 = r0.f4872F     // Catch:{ all -> 0x0168 }
            if (r0 == 0) goto L_0x0151
            r0.a()     // Catch:{ all -> 0x0168 }
            goto L_0x0151
        L_0x0168:
            r0 = move-exception
            goto L_0x01c2
        L_0x016a:
            java.lang.Object r0 = r1.f1375u     // Catch:{ all -> 0x0168 }
            P4.m r0 = (P4.m) r0     // Catch:{ all -> 0x0168 }
            java.lang.Object r4 = r0.f4890k     // Catch:{ all -> 0x0168 }
            monitor-enter(r4)     // Catch:{ all -> 0x0168 }
            java.lang.Object r0 = r1.f1375u     // Catch:{ all -> 0x01bf }
            P4.m r0 = (P4.m) r0     // Catch:{ all -> 0x01bf }
            M4.k0 r0 = r0.f4901v     // Catch:{ all -> 0x01bf }
            monitor-exit(r4)     // Catch:{ all -> 0x01bf }
            if (r0 != 0) goto L_0x0182
            M4.k0 r0 = M4.k0.f3179n     // Catch:{ all -> 0x0168 }
            java.lang.String r4 = "End of stream or IOException"
            M4.k0 r0 = r0.g(r4)     // Catch:{ all -> 0x0168 }
        L_0x0182:
            java.lang.Object r4 = r1.f1375u     // Catch:{ all -> 0x0168 }
            P4.m r4 = (P4.m) r4     // Catch:{ all -> 0x0168 }
            R4.a r5 = R4.a.INTERNAL_ERROR     // Catch:{ all -> 0x0168 }
            r4.s(r3, r5, r0)     // Catch:{ all -> 0x0168 }
            java.lang.Object r0 = r1.f1376v     // Catch:{ IOException -> 0x0195, RuntimeException -> 0x0193 }
            R4.g r0 = (R4.g) r0     // Catch:{ IOException -> 0x0195, RuntimeException -> 0x0193 }
            r0.close()     // Catch:{ IOException -> 0x0195, RuntimeException -> 0x0193 }
            goto L_0x01ae
        L_0x0193:
            r0 = move-exception
            goto L_0x0197
        L_0x0195:
            r0 = move-exception
            goto L_0x01a5
        L_0x0197:
            java.lang.String r3 = "bio == null"
            java.lang.String r4 = r0.getMessage()
            boolean r3 = r3.equals(r4)
            if (r3 == 0) goto L_0x01a4
            goto L_0x01ae
        L_0x01a4:
            throw r0
        L_0x01a5:
            java.util.logging.Logger r3 = P4.m.f4867Q
            java.util.logging.Level r4 = java.util.logging.Level.INFO
            java.lang.String r5 = "Exception closing frame reader"
            r3.log(r4, r5, r0)
        L_0x01ae:
            java.lang.Object r0 = r1.f1375u
            P4.m r0 = (P4.m) r0
        L_0x01b2:
            com.google.android.gms.internal.measurement.L1 r0 = r0.f4888h
            r0.k()
            java.lang.Thread r0 = java.lang.Thread.currentThread()
            r0.setName(r2)
            goto L_0x0201
        L_0x01bf:
            r0 = move-exception
            monitor-exit(r4)     // Catch:{ all -> 0x01bf }
            throw r0     // Catch:{ all -> 0x0168 }
        L_0x01c2:
            java.lang.Object r4 = r1.f1375u     // Catch:{ all -> 0x0204 }
            P4.m r4 = (P4.m) r4     // Catch:{ all -> 0x0204 }
            R4.a r5 = R4.a.PROTOCOL_ERROR     // Catch:{ all -> 0x0204 }
            M4.k0 r6 = M4.k0.f3178m     // Catch:{ all -> 0x0204 }
            java.lang.String r7 = "error in frame handler"
            M4.k0 r6 = r6.g(r7)     // Catch:{ all -> 0x0204 }
            M4.k0 r0 = r6.f(r0)     // Catch:{ all -> 0x0204 }
            java.util.Map r6 = P4.m.f4866P     // Catch:{ all -> 0x0204 }
            r4.s(r3, r5, r0)     // Catch:{ all -> 0x0204 }
            java.lang.Object r0 = r1.f1376v     // Catch:{ IOException -> 0x01e3, RuntimeException -> 0x01e1 }
            R4.g r0 = (R4.g) r0     // Catch:{ IOException -> 0x01e3, RuntimeException -> 0x01e1 }
            r0.close()     // Catch:{ IOException -> 0x01e3, RuntimeException -> 0x01e1 }
            goto L_0x01fc
        L_0x01e1:
            r0 = move-exception
            goto L_0x01e5
        L_0x01e3:
            r0 = move-exception
            goto L_0x01f3
        L_0x01e5:
            java.lang.String r3 = "bio == null"
            java.lang.String r4 = r0.getMessage()
            boolean r3 = r3.equals(r4)
            if (r3 == 0) goto L_0x01f2
            goto L_0x01fc
        L_0x01f2:
            throw r0
        L_0x01f3:
            java.util.logging.Logger r3 = P4.m.f4867Q
            java.util.logging.Level r4 = java.util.logging.Level.INFO
            java.lang.String r5 = "Exception closing frame reader"
            r3.log(r4, r5, r0)
        L_0x01fc:
            java.lang.Object r0 = r1.f1375u
            P4.m r0 = (P4.m) r0
            goto L_0x01b2
        L_0x0201:
            return
        L_0x0202:
            r3 = r0
            goto L_0x0206
        L_0x0204:
            r0 = move-exception
            goto L_0x0202
        L_0x0206:
            java.lang.Object r0 = r1.f1376v     // Catch:{ IOException -> 0x0210, RuntimeException -> 0x020e }
            R4.g r0 = (R4.g) r0     // Catch:{ IOException -> 0x0210, RuntimeException -> 0x020e }
            r0.close()     // Catch:{ IOException -> 0x0210, RuntimeException -> 0x020e }
            goto L_0x0228
        L_0x020e:
            r0 = move-exception
            goto L_0x0212
        L_0x0210:
            r0 = move-exception
            goto L_0x021f
        L_0x0212:
            java.lang.String r4 = "bio == null"
            java.lang.String r5 = r0.getMessage()
            boolean r4 = r4.equals(r5)
            if (r4 != 0) goto L_0x0228
            throw r0
        L_0x021f:
            java.util.logging.Logger r4 = P4.m.f4867Q
            java.util.logging.Level r5 = java.util.logging.Level.INFO
            java.lang.String r6 = "Exception closing frame reader"
            r4.log(r5, r6, r0)
        L_0x0228:
            java.lang.Object r0 = r1.f1375u
            P4.m r0 = (P4.m) r0
            com.google.android.gms.internal.measurement.L1 r0 = r0.f4888h
            r0.k()
            java.lang.Thread r0 = java.lang.Thread.currentThread()
            r0.setName(r2)
            throw r3
        L_0x0239:
            java.lang.Object r0 = r1.f1375u
            B2.C1 r0 = (B2.C1) r0
            B2.K r3 = r0.f589v
            if (r3 != 0) goto L_0x0252
            java.lang.Object r0 = r0.f768s
            B2.z0 r0 = (B2.C0088z0) r0
            B2.Z r0 = r0.f1414w
            B2.C0088z0.l(r0)
            java.lang.String r2 = "Discarding data. Failed to send conditional user property to service"
            B2.X r0 = r0.f910x
            r0.f(r2)
            goto L_0x0265
        L_0x0252:
            java.lang.Object r4 = r1.f1373s
            B2.h2 r4 = (B2.h2) r4
            boolean r5 = r1.f1374t
            if (r5 == 0) goto L_0x025b
            goto L_0x025f
        L_0x025b:
            java.lang.Object r2 = r1.f1376v
            B2.f r2 = (B2.C0028f) r2
        L_0x025f:
            r0.J(r3, r2, r4)
            r0.E()
        L_0x0265:
            return
        L_0x0266:
            java.lang.Object r0 = r1.f1375u
            B2.C1 r0 = (B2.C1) r0
            B2.K r3 = r0.f589v
            if (r3 != 0) goto L_0x027f
            java.lang.Object r0 = r0.f768s
            B2.z0 r0 = (B2.C0088z0) r0
            B2.Z r0 = r0.f1414w
            B2.C0088z0.l(r0)
            java.lang.String r2 = "Discarding data. Failed to send event to service"
            B2.X r0 = r0.f910x
            r0.f(r2)
            goto L_0x0292
        L_0x027f:
            java.lang.Object r4 = r1.f1373s
            B2.h2 r4 = (B2.h2) r4
            boolean r5 = r1.f1374t
            if (r5 == 0) goto L_0x0288
            goto L_0x028c
        L_0x0288:
            java.lang.Object r2 = r1.f1376v
            B2.x r2 = (B2.C0081x) r2
        L_0x028c:
            r0.J(r3, r2, r4)
            r0.E()
        L_0x0292:
            return
        L_0x0293:
            java.lang.Object r0 = r1.f1375u
            B2.C1 r0 = (B2.C1) r0
            B2.K r3 = r0.f589v
            if (r3 != 0) goto L_0x02ac
            java.lang.Object r0 = r0.f768s
            B2.z0 r0 = (B2.C0088z0) r0
            B2.Z r0 = r0.f1414w
            B2.C0088z0.l(r0)
            java.lang.String r2 = "Discarding data. Failed to set user property"
            B2.X r0 = r0.f910x
            r0.f(r2)
            goto L_0x02bf
        L_0x02ac:
            java.lang.Object r4 = r1.f1373s
            B2.h2 r4 = (B2.h2) r4
            boolean r5 = r1.f1374t
            if (r5 == 0) goto L_0x02b5
            goto L_0x02b9
        L_0x02b5:
            java.lang.Object r2 = r1.f1376v
            B2.c2 r2 = (B2.c2) r2
        L_0x02b9:
            r0.J(r3, r2, r4)
            r0.E()
        L_0x02bf:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: B2.C0080w1.run():void");
    }

    public /* synthetic */ C0080w1(Context context, boolean z3, PD pd, GE ge) {
        this.f1372r = 4;
        this.f1373s = context;
        this.f1374t = z3;
        this.f1376v = pd;
        this.f1375u = ge;
    }

    public /* synthetic */ C0080w1(FirebaseInstanceIdReceiver firebaseInstanceIdReceiver, Intent intent, Context context, boolean z3, BroadcastReceiver.PendingResult pendingResult) {
        this.f1372r = 5;
        this.f1373s = intent;
        this.f1376v = context;
        this.f1374t = z3;
        this.f1375u = pendingResult;
    }

    public C0080w1(C1 c12, h2 h2Var, boolean z3, C0028f fVar) {
        this.f1372r = 2;
        this.f1373s = h2Var;
        this.f1374t = z3;
        this.f1376v = fVar;
        Objects.requireNonNull(c12);
        this.f1375u = c12;
    }

    public C0080w1(m mVar, g gVar) {
        this.f1372r = 3;
        this.f1375u = mVar;
        Level level = Level.FINE;
        this.f1373s = new j(18);
        this.f1374t = true;
        this.f1376v = gVar;
    }
}
