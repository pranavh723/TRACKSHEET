package M4;

import A.d;
import B2.D0;
import Q1.b;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Bundle;
import android.os.PowerManager;
import android.util.Log;
import com.google.android.gms.internal.ads.C1655rp;
import com.google.android.gms.internal.ads.C1743tp;
import com.google.firebase.messaging.FirebaseMessaging;
import java.io.IOException;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

public final class n0 implements Runnable {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f3192r;

    /* renamed from: s  reason: collision with root package name */
    public final long f3193s;

    /* renamed from: t  reason: collision with root package name */
    public final Object f3194t;

    /* renamed from: u  reason: collision with root package name */
    public final Object f3195u;

    /* renamed from: v  reason: collision with root package name */
    public final Object f3196v;

    public /* synthetic */ n0(C1743tp tpVar, long j, C1655rp rpVar, Bundle bundle) {
        this.f3192r = 2;
        this.f3194t = tpVar;
        this.f3193s = j;
        this.f3195u = rpVar;
        this.f3196v = bundle;
    }

    public boolean a() {
        NetworkInfo networkInfo;
        ConnectivityManager connectivityManager = (ConnectivityManager) ((FirebaseMessaging) this.f3195u).f18826b.getSystemService("connectivity");
        if (connectivityManager != null) {
            networkInfo = connectivityManager.getActiveNetworkInfo();
        } else {
            networkInfo = null;
        }
        if (networkInfo == null || !networkInfo.isConnected()) {
            return false;
        }
        return true;
    }

    public boolean b() {
        try {
            if (((FirebaseMessaging) this.f3195u).a() == null) {
                Log.e("FirebaseMessaging", "Token retrieval failed: null");
                return false;
            } else if (!Log.isLoggable("FirebaseMessaging", 3)) {
                return true;
            } else {
                Log.d("FirebaseMessaging", "Token successfully retrieved");
                return true;
            }
        } catch (IOException e4) {
            String message = e4.getMessage();
            if ("SERVICE_NOT_AVAILABLE".equals(message) || "INTERNAL_SERVER_ERROR".equals(message) || "InternalServerError".equals(message)) {
                Log.w("FirebaseMessaging", "Token retrieval failed: " + e4.getMessage() + ". Will retry token retrieval");
                return false;
            } else if (e4.getMessage() == null) {
                Log.w("FirebaseMessaging", "Token retrieval failed without exception message. Will retry token retrieval");
                return false;
            } else {
                throw e4;
            }
        } catch (SecurityException unused) {
            Log.w("FirebaseMessaging", "Token retrieval failed with SecurityException. Will retry token retrieval");
            return false;
        }
    }

    /* JADX WARNING: CFG modification limit reached, blocks count: 244 */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x003a, code lost:
        if (com.google.firebase.messaging.u.n().q(r2.f18826b) != false) goto L_0x003c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x003c, code lost:
        r3.release();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:34:0x006a, code lost:
        if (com.google.firebase.messaging.u.n().q(r2.f18826b) != false) goto L_0x003c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:52:0x008e, code lost:
        if (com.google.firebase.messaging.u.n().q(r2.f18826b) != false) goto L_0x003c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:67:0x00bc, code lost:
        if (com.google.firebase.messaging.u.n().q(r2.f18826b) == false) goto L_0x00c0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:68:0x00c0, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void run() {
        /*
            r10 = this;
            int r0 = r10.f3192r
            switch(r0) {
                case 0: goto L_0x0252;
                case 1: goto L_0x0221;
                case 2: goto L_0x00d4;
                default: goto L_0x0005;
            }
        L_0x0005:
            java.lang.String r0 = "Topic sync or token retrieval failed on hard failure exceptions: "
            com.google.firebase.messaging.u r1 = com.google.firebase.messaging.u.n()
            java.lang.Object r2 = r10.f3195u
            com.google.firebase.messaging.FirebaseMessaging r2 = (com.google.firebase.messaging.FirebaseMessaging) r2
            android.content.Context r3 = r2.f18826b
            boolean r1 = r1.q(r3)
            java.lang.Object r3 = r10.f3194t
            android.os.PowerManager$WakeLock r3 = (android.os.PowerManager.WakeLock) r3
            if (r1 == 0) goto L_0x001e
            r3.acquire()
        L_0x001e:
            r1 = 0
            monitor-enter(r2)     // Catch:{ IOException -> 0x006f }
            r4 = 1
            r2.j = r4     // Catch:{ all -> 0x0091 }
            monitor-exit(r2)     // Catch:{ IOException -> 0x006f }
            com.google.android.gms.internal.ads.tl r4 = r2.f18833i     // Catch:{ IOException -> 0x006f }
            boolean r4 = r4.d()     // Catch:{ IOException -> 0x006f }
            if (r4 != 0) goto L_0x0044
            monitor-enter(r2)     // Catch:{ IOException -> 0x006f }
            r2.j = r1     // Catch:{ all -> 0x0041 }
            monitor-exit(r2)     // Catch:{ IOException -> 0x006f }
            com.google.firebase.messaging.u r0 = com.google.firebase.messaging.u.n()
            android.content.Context r1 = r2.f18826b
            boolean r0 = r0.q(r1)
            if (r0 == 0) goto L_0x00c0
        L_0x003c:
            r3.release()
            goto L_0x00c0
        L_0x0041:
            r4 = move-exception
            monitor-exit(r2)     // Catch:{ all -> 0x0041 }
            throw r4     // Catch:{ IOException -> 0x006f }
        L_0x0044:
            com.google.firebase.messaging.u r4 = com.google.firebase.messaging.u.n()     // Catch:{ IOException -> 0x006f }
            android.content.Context r5 = r2.f18826b     // Catch:{ IOException -> 0x006f }
            boolean r4 = r4.o(r5)     // Catch:{ IOException -> 0x006f }
            if (r4 == 0) goto L_0x0071
            boolean r4 = r10.a()     // Catch:{ IOException -> 0x006f }
            if (r4 != 0) goto L_0x0071
            com.google.firebase.messaging.w r4 = new com.google.firebase.messaging.w     // Catch:{ IOException -> 0x006f }
            r4.<init>()     // Catch:{ IOException -> 0x006f }
            r4.f18918c = r10     // Catch:{ IOException -> 0x006f }
            r4.a()     // Catch:{ IOException -> 0x006f }
            com.google.firebase.messaging.u r0 = com.google.firebase.messaging.u.n()
            android.content.Context r1 = r2.f18826b
            boolean r0 = r0.q(r1)
            if (r0 == 0) goto L_0x00c0
            goto L_0x003c
        L_0x006d:
            r0 = move-exception
            goto L_0x00c4
        L_0x006f:
            r4 = move-exception
            goto L_0x0094
        L_0x0071:
            boolean r4 = r10.b()     // Catch:{ IOException -> 0x006f }
            if (r4 == 0) goto L_0x007f
            monitor-enter(r2)     // Catch:{ IOException -> 0x006f }
            r2.j = r1     // Catch:{ all -> 0x007c }
            monitor-exit(r2)     // Catch:{ IOException -> 0x006f }
            goto L_0x0084
        L_0x007c:
            r4 = move-exception
            monitor-exit(r2)     // Catch:{ all -> 0x007c }
            throw r4     // Catch:{ IOException -> 0x006f }
        L_0x007f:
            long r4 = r10.f3193s     // Catch:{ IOException -> 0x006f }
            r2.l(r4)     // Catch:{ IOException -> 0x006f }
        L_0x0084:
            com.google.firebase.messaging.u r0 = com.google.firebase.messaging.u.n()
            android.content.Context r1 = r2.f18826b
            boolean r0 = r0.q(r1)
            if (r0 == 0) goto L_0x00c0
            goto L_0x003c
        L_0x0091:
            r4 = move-exception
            monitor-exit(r2)     // Catch:{ all -> 0x0091 }
            throw r4     // Catch:{ IOException -> 0x006f }
        L_0x0094:
            java.lang.String r5 = "FirebaseMessaging"
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch:{ all -> 0x006d }
            r6.<init>(r0)     // Catch:{ all -> 0x006d }
            java.lang.String r0 = r4.getMessage()     // Catch:{ all -> 0x006d }
            r6.append(r0)     // Catch:{ all -> 0x006d }
            java.lang.String r0 = ". Won't retry the operation."
            r6.append(r0)     // Catch:{ all -> 0x006d }
            java.lang.String r0 = r6.toString()     // Catch:{ all -> 0x006d }
            android.util.Log.e(r5, r0)     // Catch:{ all -> 0x006d }
            monitor-enter(r2)     // Catch:{ all -> 0x006d }
            r2.j = r1     // Catch:{ all -> 0x00c1 }
            monitor-exit(r2)     // Catch:{ all -> 0x006d }
            com.google.firebase.messaging.u r0 = com.google.firebase.messaging.u.n()
            android.content.Context r1 = r2.f18826b
            boolean r0 = r0.q(r1)
            if (r0 == 0) goto L_0x00c0
            goto L_0x003c
        L_0x00c0:
            return
        L_0x00c1:
            r0 = move-exception
            monitor-exit(r2)     // Catch:{ all -> 0x00c1 }
            throw r0     // Catch:{ all -> 0x006d }
        L_0x00c4:
            com.google.firebase.messaging.u r1 = com.google.firebase.messaging.u.n()
            android.content.Context r2 = r2.f18826b
            boolean r1 = r1.q(r2)
            if (r1 == 0) goto L_0x00d3
            r3.release()
        L_0x00d3:
            throw r0
        L_0x00d4:
            java.lang.Object r0 = r10.f3194t
            com.google.android.gms.internal.ads.tp r0 = (com.google.android.gms.internal.ads.C1743tp) r0
            long r1 = r10.f3193s
            java.lang.Object r3 = r10.f3195u
            com.google.android.gms.internal.ads.rp r3 = (com.google.android.gms.internal.ads.C1655rp) r3
            java.lang.Object r4 = r10.f3196v
            android.os.Bundle r4 = (android.os.Bundle) r4
            java.lang.String r5 = "sig"
            L1.m r6 = L1.m.f2706B
            m2.a r7 = r6.j
            r7.getClass()
            long r7 = android.os.SystemClock.elapsedRealtime()
            long r7 = r7 - r1
            com.google.android.gms.internal.ads.J3 r1 = com.google.android.gms.internal.ads.C1368l8.f14984a
            java.lang.Object r1 = r1.p()
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            if (r1 == 0) goto L_0x0123
            java.lang.Class r1 = r3.getClass()
            java.lang.String r1 = r1.getCanonicalName()
            if (r1 != 0) goto L_0x010a
            java.lang.String r1 = ""
        L_0x010a:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r9 = "Signal runtime (ms) : "
            r2.<init>(r9)
            r2.append(r1)
            java.lang.String r1 = " = "
            r2.append(r1)
            r2.append(r7)
            java.lang.String r1 = r2.toString()
            P1.F.m(r1)
        L_0x0123:
            com.google.android.gms.internal.ads.D7 r1 = com.google.android.gms.internal.ads.H7.f10026f2
            M1.r r2 = M1.r.f3035d
            com.google.android.gms.internal.ads.F7 r9 = r2.f3038c
            java.lang.Object r1 = r9.a(r1)
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            if (r1 == 0) goto L_0x015e
            com.google.android.gms.internal.ads.D7 r1 = com.google.android.gms.internal.ads.H7.f10053j2
            com.google.android.gms.internal.ads.F7 r9 = r2.f3038c
            java.lang.Object r1 = r9.a(r1)
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            if (r1 == 0) goto L_0x015e
            monitor-enter(r0)
            int r1 = r3.a()     // Catch:{ all -> 0x015b }
            java.lang.StringBuilder r9 = new java.lang.StringBuilder     // Catch:{ all -> 0x015b }
            r9.<init>(r5)     // Catch:{ all -> 0x015b }
            r9.append(r1)     // Catch:{ all -> 0x015b }
            java.lang.String r1 = r9.toString()     // Catch:{ all -> 0x015b }
            r4.putLong(r1, r7)     // Catch:{ all -> 0x015b }
            monitor-exit(r0)     // Catch:{ all -> 0x015b }
            goto L_0x015e
        L_0x015b:
            r1 = move-exception
            monitor-exit(r0)     // Catch:{ all -> 0x015b }
            throw r1
        L_0x015e:
            com.google.android.gms.internal.ads.D7 r1 = com.google.android.gms.internal.ads.H7.f10013d2
            com.google.android.gms.internal.ads.F7 r4 = r2.f3038c
            java.lang.Object r1 = r4.a(r1)
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            if (r1 != 0) goto L_0x0170
            goto L_0x0220
        L_0x0170:
            com.google.android.gms.internal.ads.Yk r1 = r0.f16794e
            com.google.android.gms.internal.ads.Vb r1 = r1.a()
            java.lang.String r4 = "action"
            java.lang.String r5 = "lat_ms"
            r1.l(r4, r5)
            java.lang.String r4 = "lat_grp"
            java.lang.String r5 = "sig_lat_grp"
            r1.l(r4, r5)
            int r4 = r3.a()
            java.lang.String r4 = java.lang.String.valueOf(r4)
            java.lang.String r5 = "lat_id"
            r1.l(r5, r4)
            java.lang.String r4 = java.lang.String.valueOf(r7)
            java.lang.String r5 = "clat_ms"
            r1.l(r5, r4)
            com.google.android.gms.internal.ads.D7 r4 = com.google.android.gms.internal.ads.H7.f10020e2
            com.google.android.gms.internal.ads.F7 r2 = r2.f3038c
            java.lang.Object r2 = r2.a(r4)
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            if (r2 == 0) goto L_0x0211
            monitor-enter(r0)
            int r2 = r0.f16796g     // Catch:{ all -> 0x020e }
            int r2 = r2 + 1
            r0.f16796g = r2     // Catch:{ all -> 0x020e }
            monitor-exit(r0)     // Catch:{ all -> 0x020e }
            com.google.android.gms.internal.ads.xd r2 = r6.f2714g
            com.google.android.gms.internal.ads.zd r2 = r2.f17590c
            com.google.android.gms.internal.ads.Xi r2 = r2.f18015c
            monitor-enter(r2)
            java.lang.Object r4 = r2.f12734t     // Catch:{ all -> 0x020c }
            java.lang.String r4 = (java.lang.String) r4     // Catch:{ all -> 0x020c }
            monitor-exit(r2)
            java.lang.String r2 = "seq_num"
            r1.l(r2, r4)
            monitor-enter(r0)
            int r2 = r0.f16796g     // Catch:{ all -> 0x01ff }
            java.util.Set r4 = r0.f16791b     // Catch:{ all -> 0x01ff }
            int r4 = r4.size()     // Catch:{ all -> 0x01ff }
            if (r2 != r4) goto L_0x0206
            long r4 = r0.f16795f     // Catch:{ all -> 0x01ff }
            r7 = 0
            int r2 = (r4 > r7 ? 1 : (r4 == r7 ? 0 : -1))
            if (r2 == 0) goto L_0x0206
            r2 = 0
            r0.f16796g = r2     // Catch:{ all -> 0x01ff }
            m2.a r2 = r6.j     // Catch:{ all -> 0x01ff }
            r2.getClass()     // Catch:{ all -> 0x01ff }
            long r4 = android.os.SystemClock.elapsedRealtime()     // Catch:{ all -> 0x01ff }
            long r6 = r0.f16795f     // Catch:{ all -> 0x01ff }
            long r4 = r4 - r6
            java.lang.String r2 = java.lang.String.valueOf(r4)     // Catch:{ all -> 0x01ff }
            int r4 = r3.a()     // Catch:{ all -> 0x01ff }
            r5 = 39
            if (r4 <= r5) goto L_0x0201
            int r3 = r3.a()     // Catch:{ all -> 0x01ff }
            r4 = 52
            if (r3 >= r4) goto L_0x0201
            java.lang.String r3 = "lat_gmssg"
            r1.l(r3, r2)     // Catch:{ all -> 0x01ff }
            goto L_0x0206
        L_0x01ff:
            r1 = move-exception
            goto L_0x0208
        L_0x0201:
            java.lang.String r3 = "lat_clsg"
            r1.l(r3, r2)     // Catch:{ all -> 0x01ff }
        L_0x0206:
            monitor-exit(r0)     // Catch:{ all -> 0x01ff }
            goto L_0x0211
        L_0x0208:
            monitor-exit(r0)     // Catch:{ all -> 0x01ff }
            throw r1
        L_0x020a:
            monitor-exit(r2)     // Catch:{ all -> 0x020c }
            throw r0
        L_0x020c:
            r0 = move-exception
            goto L_0x020a
        L_0x020e:
            r1 = move-exception
            monitor-exit(r0)     // Catch:{ all -> 0x020e }
            throw r1
        L_0x0211:
            java.lang.Object r0 = r1.f12406t
            com.google.android.gms.internal.ads.Yk r0 = (com.google.android.gms.internal.ads.Yk) r0
            com.google.android.gms.internal.ads.vw r0 = r0.f12930b
            com.google.android.gms.internal.ads.Xk r2 = new com.google.android.gms.internal.ads.Xk
            r3 = 1
            r2.<init>(r1, r3)
            r0.execute(r2)
        L_0x0220:
            return
        L_0x0221:
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            java.lang.String r1 = "event"
            java.lang.String r2 = "precacheComplete"
            r0.put(r1, r2)
            java.lang.String r1 = "src"
            java.lang.Object r2 = r10.f3194t
            java.lang.String r2 = (java.lang.String) r2
            r0.put(r1, r2)
            java.lang.String r1 = "cachedSrc"
            java.lang.Object r2 = r10.f3195u
            java.lang.String r2 = (java.lang.String) r2
            r0.put(r1, r2)
            long r1 = r10.f3193s
            java.lang.String r1 = java.lang.Long.toString(r1)
            java.lang.String r2 = "totalDuration"
            r0.put(r2, r1)
            java.lang.Object r1 = r10.f3196v
            com.google.android.gms.internal.ads.oe r1 = (com.google.android.gms.internal.ads.C1513oe) r1
            com.google.android.gms.internal.ads.C1513oe.i(r1, r0)
            return
        L_0x0252:
            java.lang.Object r0 = r10.f3196v
            M4.p0 r0 = (M4.p0) r0
            java.lang.Object r1 = r10.f3194t
            M4.o0 r1 = (M4.o0) r1
            r0.execute(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: M4.n0.run():void");
    }

    public String toString() {
        switch (this.f3192r) {
            case 0:
                StringBuilder sb = new StringBuilder();
                sb.append(((D0) this.f3195u).toString());
                sb.append("(scheduled in SynchronizationContext with delay of ");
                return d.m(sb, this.f3193s, ")");
            default:
                return super.toString();
        }
    }

    public /* synthetic */ n0(Object obj, Object obj2, Object obj3, long j, int i6) {
        this.f3192r = i6;
        this.f3196v = obj;
        this.f3194t = obj2;
        this.f3195u = obj3;
        this.f3193s = j;
    }

    public n0(FirebaseMessaging firebaseMessaging, long j) {
        this.f3192r = 3;
        this.f3196v = new ThreadPoolExecutor(0, 1, 30, TimeUnit.SECONDS, new LinkedBlockingQueue(), new b("firebase-iid-executor", 1));
        this.f3195u = firebaseMessaging;
        this.f3193s = j;
        PowerManager.WakeLock newWakeLock = ((PowerManager) firebaseMessaging.f18826b.getSystemService("power")).newWakeLock(1, "fiid-sync");
        this.f3194t = newWakeLock;
        newWakeLock.setReferenceCounted(false);
    }
}
