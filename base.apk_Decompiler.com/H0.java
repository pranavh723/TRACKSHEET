package B2;

import Q1.j;
import android.media.AudioTrack;
import android.os.Bundle;
import android.os.Handler;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.internal.ads.C1542p6;
import com.google.android.gms.internal.ads.C1629r6;
import com.google.android.gms.internal.ads.C1673s6;
import com.google.android.gms.internal.ads.C1717t6;
import com.google.android.gms.internal.ads.C1761u6;
import com.google.android.gms.internal.ads.C1805v6;
import com.google.android.gms.internal.ads.C1849w6;
import com.google.android.gms.internal.ads.F5;
import com.google.android.gms.internal.ads.Km;
import com.google.android.gms.internal.ads.Kq;
import com.google.android.gms.internal.ads.NE;
import com.google.android.gms.internal.ads.Wt;
import com.google.android.gms.internal.ads.YE;
import com.google.android.gms.internal.measurement.L;
import com.google.android.gms.internal.measurement.L1;
import com.google.android.gms.measurement.internal.AppMeasurementDynamiteService;
import i4.c;
import java.io.IOException;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

public final /* synthetic */ class H0 implements Runnable {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f753r;

    /* renamed from: s  reason: collision with root package name */
    public final /* synthetic */ Object f754s;

    /* renamed from: t  reason: collision with root package name */
    public final /* synthetic */ Object f755t;

    /* renamed from: u  reason: collision with root package name */
    public final /* synthetic */ Object f756u;

    /* renamed from: v  reason: collision with root package name */
    public final /* synthetic */ Object f757v;

    public /* synthetic */ H0(I0 i02, Bundle bundle, String str, h2 h2Var) {
        this.f753r = 2;
        this.f755t = i02;
        this.f756u = bundle;
        this.f754s = str;
        this.f757v = h2Var;
    }

    private final void a() {
        C1542p6 p6Var;
        boolean z3;
        long j;
        Kq kq = (Kq) this.f755t;
        C1629r6 r6Var = (C1629r6) this.f754s;
        C1761u6 u6Var = (C1761u6) this.f757v;
        try {
            C1717t6 t6Var = (C1717t6) r6Var.t();
            boolean z6 = r6Var.z();
            C1673s6 s6Var = (C1673s6) this.f756u;
            if (z6) {
                Parcel R6 = t6Var.R();
                F5.c(R6, s6Var);
                Parcel L12 = t6Var.L1(R6, 2);
                p6Var = (C1542p6) F5.a(L12, C1542p6.CREATOR);
                L12.recycle();
            } else {
                Parcel R7 = t6Var.R();
                F5.c(R7, s6Var);
                Parcel L13 = t6Var.L1(R7, 1);
                p6Var = (C1542p6) F5.a(L13, C1542p6.CREATOR);
                L13.recycle();
            }
            if (!p6Var.c()) {
                u6Var.c(new RuntimeException("No entry contents."));
                L1.x((L1) kq.f10600u);
                return;
            }
            C1805v6 v6Var = new C1805v6(kq, p6Var.b());
            int read = v6Var.read();
            if (read != -1) {
                v6Var.unread(read);
                synchronized (p6Var) {
                    z3 = p6Var.f15755s;
                }
                boolean g6 = p6Var.g();
                synchronized (p6Var) {
                    j = p6Var.f15757u;
                }
                u6Var.b(new C1849w6(v6Var, z3, g6, j, p6Var.f()));
                return;
            }
            throw new IOException("Unable to read from cache.");
        } catch (IOException e4) {
            e = e4;
        } catch (RemoteException e6) {
            e = e6;
        }
        j.g("Unable to obtain a cache service instance.", e);
        u6Var.c(e);
        L1.x((L1) kq.f10600u);
    }

    private final void b() {
        AudioTrack audioTrack = (AudioTrack) this.f755t;
        Wt wt = (Wt) this.f754s;
        Handler handler = (Handler) this.f756u;
        NE ne = (NE) this.f757v;
        try {
            audioTrack.flush();
            audioTrack.release();
            if (wt != null && handler.getLooper().getThread().isAlive()) {
                handler.post(new Km(21, wt, ne));
            }
            synchronized (YE.f12811Z) {
                try {
                    int i6 = YE.f12813b0 - 1;
                    YE.f12813b0 = i6;
                    if (i6 == 0) {
                        YE.f12812a0.shutdown();
                        YE.f12812a0 = null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Throwable th2) {
            if (wt != null && handler.getLooper().getThread().isAlive()) {
                handler.post(new Km(21, wt, ne));
            }
            synchronized (YE.f12811Z) {
                int i7 = YE.f12813b0 - 1;
                YE.f12813b0 = i7;
                if (i7 == 0) {
                    YE.f12812a0.shutdown();
                    YE.f12812a0 = null;
                }
                throw th2;
            }
        } finally {
            while (true) {
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:192:0x0638, code lost:
        if (java.lang.System.currentTimeMillis() >= (r5 + r12)) goto L_0x063a;
     */
    /* JADX WARNING: No exception handlers in catch block: Catch:{  } */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void run() {
        /*
            r27 = this;
            r1 = r27
            int r0 = r1.f753r
            switch(r0) {
                case 0: goto L_0x0585;
                case 1: goto L_0x0529;
                case 2: goto L_0x0409;
                case 3: goto L_0x03da;
                case 4: goto L_0x03ac;
                case 5: goto L_0x0346;
                case 6: goto L_0x02f6;
                case 7: goto L_0x02a6;
                case 8: goto L_0x0275;
                case 9: goto L_0x024e;
                case 10: goto L_0x0227;
                case 11: goto L_0x0213;
                case 12: goto L_0x01fb;
                case 13: goto L_0x01e2;
                case 14: goto L_0x0171;
                case 15: goto L_0x014a;
                case 16: goto L_0x0113;
                case 17: goto L_0x00f8;
                case 18: goto L_0x00d1;
                case 19: goto L_0x00aa;
                case 20: goto L_0x0083;
                case 21: goto L_0x005c;
                case 22: goto L_0x0058;
                case 23: goto L_0x0042;
                case 24: goto L_0x003e;
                default: goto L_0x0007;
            }
        L_0x0007:
            java.lang.Object r0 = r1.f755t
            m.e r0 = (m.e) r0
            if (r0 == 0) goto L_0x0024
            java.lang.Object r2 = r1.f757v
            W1.l r2 = (W1.l) r2
            java.lang.Object r3 = r2.f6343s
            m.f r3 = (m.f) r3
            r4 = 1
            r3.f20438Q = r4
            m.i r0 = r0.f20422b
            r3 = 0
            r0.c(r3)
            java.lang.Object r0 = r2.f6343s
            m.f r0 = (m.f) r0
            r0.f20438Q = r3
        L_0x0024:
            java.lang.Object r0 = r1.f754s
            m.j r0 = (m.j) r0
            boolean r2 = r0.isEnabled()
            if (r2 == 0) goto L_0x003d
            boolean r2 = r0.hasSubMenu()
            if (r2 == 0) goto L_0x003d
            java.lang.Object r2 = r1.f756u
            m.i r2 = (m.i) r2
            r3 = 4
            r4 = 0
            r2.p(r0, r4, r3)
        L_0x003d:
            return
        L_0x003e:
            r1.b()
            return
        L_0x0042:
            java.lang.Object r0 = r1.f755t
            com.google.android.gms.internal.ads.cd r0 = (com.google.android.gms.internal.ads.C0986cd) r0
            java.lang.Object r0 = r0.f13674v
            java.lang.Object r0 = r1.f754s
            com.google.android.gms.internal.ads.yq r0 = (com.google.android.gms.internal.ads.C1964yq) r0
            java.lang.Object r2 = r1.f756u
            com.google.android.gms.internal.ads.sq r2 = (com.google.android.gms.internal.ads.C1700sq) r2
            java.lang.Object r3 = r1.f757v
            com.google.android.gms.internal.ads.Rm r3 = (com.google.android.gms.internal.ads.Rm) r3
            com.google.android.gms.internal.ads.Gn.c(r0, r2, r3)
            return
        L_0x0058:
            r1.a()
            return
        L_0x005c:
            java.lang.Object r0 = r1.f755t
            r2 = r0
            android.content.Context r2 = (android.content.Context) r2
            java.lang.Object r0 = r1.f754s
            java.lang.String r0 = (java.lang.String) r0
            java.lang.Object r3 = r1.f756u
            F1.i r3 = (F1.i) r3
            java.lang.Object r4 = r1.f757v
            a2.b r4 = (a2.b) r4
            com.google.android.gms.internal.ads.Tc r5 = new com.google.android.gms.internal.ads.Tc     // Catch:{ IllegalStateException -> 0x0078 }
            r5.<init>(r2, r0)     // Catch:{ IllegalStateException -> 0x0078 }
            M1.B0 r0 = r3.f1929a     // Catch:{ IllegalStateException -> 0x0078 }
            r5.c(r0, r4)     // Catch:{ IllegalStateException -> 0x0078 }
            goto L_0x0082
        L_0x0078:
            r0 = move-exception
            com.google.android.gms.internal.ads.Zb r2 = com.google.android.gms.internal.ads.C0862Yb.a(r2)
            java.lang.String r3 = "RewardedInterstitialAd.load"
            r2.b(r3, r0)
        L_0x0082:
            return
        L_0x0083:
            java.lang.Object r0 = r1.f755t
            r2 = r0
            android.content.Context r2 = (android.content.Context) r2
            java.lang.Object r0 = r1.f754s
            java.lang.String r0 = (java.lang.String) r0
            java.lang.Object r3 = r1.f756u
            G1.b r3 = (G1.b) r3
            java.lang.Object r4 = r1.f757v
            a2.b r4 = (a2.b) r4
            com.google.android.gms.internal.ads.Tc r5 = new com.google.android.gms.internal.ads.Tc     // Catch:{ IllegalStateException -> 0x009f }
            r5.<init>(r2, r0)     // Catch:{ IllegalStateException -> 0x009f }
            M1.B0 r0 = r3.f1929a     // Catch:{ IllegalStateException -> 0x009f }
            r5.c(r0, r4)     // Catch:{ IllegalStateException -> 0x009f }
            goto L_0x00a9
        L_0x009f:
            r0 = move-exception
            com.google.android.gms.internal.ads.Zb r2 = com.google.android.gms.internal.ads.C0862Yb.a(r2)
            java.lang.String r3 = "RewardedInterstitialAdManager.load"
            r2.b(r3, r0)
        L_0x00a9:
            return
        L_0x00aa:
            java.lang.Object r0 = r1.f755t
            r2 = r0
            android.content.Context r2 = (android.content.Context) r2
            java.lang.Object r0 = r1.f754s
            java.lang.String r0 = (java.lang.String) r0
            java.lang.Object r3 = r1.f756u
            F1.i r3 = (F1.i) r3
            java.lang.Object r4 = r1.f757v
            Z1.d r4 = (Z1.d) r4
            com.google.android.gms.internal.ads.Oc r5 = new com.google.android.gms.internal.ads.Oc     // Catch:{ IllegalStateException -> 0x00c6 }
            r5.<init>(r2, r0)     // Catch:{ IllegalStateException -> 0x00c6 }
            M1.B0 r0 = r3.f1929a     // Catch:{ IllegalStateException -> 0x00c6 }
            r5.c(r0, r4)     // Catch:{ IllegalStateException -> 0x00c6 }
            goto L_0x00d0
        L_0x00c6:
            r0 = move-exception
            com.google.android.gms.internal.ads.Zb r2 = com.google.android.gms.internal.ads.C0862Yb.a(r2)
            java.lang.String r3 = "RewardedAd.load"
            r2.b(r3, r0)
        L_0x00d0:
            return
        L_0x00d1:
            java.lang.Object r0 = r1.f755t
            r2 = r0
            android.content.Context r2 = (android.content.Context) r2
            java.lang.Object r0 = r1.f754s
            java.lang.String r0 = (java.lang.String) r0
            java.lang.Object r3 = r1.f756u
            G1.b r3 = (G1.b) r3
            java.lang.Object r4 = r1.f757v
            Z1.d r4 = (Z1.d) r4
            com.google.android.gms.internal.ads.Oc r5 = new com.google.android.gms.internal.ads.Oc     // Catch:{ IllegalStateException -> 0x00ed }
            r5.<init>(r2, r0)     // Catch:{ IllegalStateException -> 0x00ed }
            M1.B0 r0 = r3.f1929a     // Catch:{ IllegalStateException -> 0x00ed }
            r5.c(r0, r4)     // Catch:{ IllegalStateException -> 0x00ed }
            goto L_0x00f7
        L_0x00ed:
            r0 = move-exception
            com.google.android.gms.internal.ads.Zb r2 = com.google.android.gms.internal.ads.C0862Yb.a(r2)
            java.lang.String r3 = "RewardedAd.loadAdManager"
            r2.b(r3, r0)
        L_0x00f7:
            return
        L_0x00f8:
            java.lang.String r0 = "to"
            java.lang.Object r2 = r1.f755t
            W1.I r2 = (W1.I) r2
            java.lang.Object r3 = r1.f754s
            com.google.android.gms.internal.ads.Wk r3 = (com.google.android.gms.internal.ads.Wk) r3
            java.lang.Object r4 = r1.f756u
            java.util.ArrayDeque r4 = (java.util.ArrayDeque) r4
            r2.d(r3, r4, r0)
            java.lang.String r0 = "of"
            java.lang.Object r4 = r1.f757v
            java.util.ArrayDeque r4 = (java.util.ArrayDeque) r4
            r2.d(r3, r4, r0)
            return
        L_0x0113:
            java.lang.Object r0 = r1.f755t
            W1.n r0 = (W1.n) r0
            java.lang.Object r2 = r1.f754s
            java.lang.String r2 = (java.lang.String) r2
            java.lang.Object r3 = r1.f756u
            W1.j r3 = (W1.C0436j) r3
            java.lang.Object r4 = r1.f757v
            com.google.android.gms.internal.ads.sd r4 = (com.google.android.gms.internal.ads.C1687sd) r4
            W1.y r5 = r0.f6348b
            r5.e()
            java.lang.Object r6 = r5.f6397d
            monitor-enter(r6)
            android.content.SharedPreferences r5 = r5.f6394a     // Catch:{ all -> 0x0147 }
            boolean r2 = r5.contains(r2)     // Catch:{ all -> 0x0147 }
            monitor-exit(r6)     // Catch:{ all -> 0x0147 }
            if (r2 != 0) goto L_0x0146
            boolean r2 = r0.b()
            if (r2 == 0) goto L_0x013b
            goto L_0x0146
        L_0x013b:
            android.content.Context r0 = r0.f6347a
            p2.b r2 = new p2.b
            r2.<init>(r0)
            r0 = 0
            r3.H0(r2, r4, r0)
        L_0x0146:
            return
        L_0x0147:
            r0 = move-exception
            monitor-exit(r6)     // Catch:{ all -> 0x0147 }
            throw r0
        L_0x014a:
            java.lang.Object r0 = r1.f755t
            r2 = r0
            android.content.Context r2 = (android.content.Context) r2
            java.lang.Object r0 = r1.f754s
            java.lang.String r0 = (java.lang.String) r0
            java.lang.Object r3 = r1.f756u
            F1.i r3 = (F1.i) r3
            java.lang.Object r4 = r1.f757v
            R1.b r4 = (R1.b) r4
            com.google.android.gms.internal.ads.ba r5 = new com.google.android.gms.internal.ads.ba     // Catch:{ IllegalStateException -> 0x0166 }
            r5.<init>(r2, r0)     // Catch:{ IllegalStateException -> 0x0166 }
            M1.B0 r0 = r3.f1929a     // Catch:{ IllegalStateException -> 0x0166 }
            r5.f(r0, r4)     // Catch:{ IllegalStateException -> 0x0166 }
            goto L_0x0170
        L_0x0166:
            r0 = move-exception
            com.google.android.gms.internal.ads.Zb r2 = com.google.android.gms.internal.ads.C0862Yb.a(r2)
            java.lang.String r3 = "InterstitialAd.load"
            r2.b(r3, r0)
        L_0x0170:
            return
        L_0x0171:
            java.lang.Object r0 = r1.f757v
            r2 = r0
            O4.a2 r2 = (O4.a2) r2
            monitor-enter(r2)
            java.lang.Object r0 = r1.f755t     // Catch:{ all -> 0x01b2 }
            O4.Y1 r0 = (O4.Y1) r0     // Catch:{ all -> 0x01b2 }
            int r0 = r0.f4001b     // Catch:{ all -> 0x01b2 }
            if (r0 != 0) goto L_0x01de
            r3 = 0
            java.lang.Object r0 = r1.f754s     // Catch:{ all -> 0x01b4 }
            O4.Z1 r0 = (O4.Z1) r0     // Catch:{ all -> 0x01b4 }
            java.lang.Object r4 = r1.f756u     // Catch:{ all -> 0x01b4 }
            r0.l(r4)     // Catch:{ all -> 0x01b4 }
            java.lang.Object r0 = r1.f757v     // Catch:{ all -> 0x01b2 }
            O4.a2 r0 = (O4.a2) r0     // Catch:{ all -> 0x01b2 }
            java.util.IdentityHashMap r0 = r0.f4040a     // Catch:{ all -> 0x01b2 }
            java.lang.Object r4 = r1.f754s     // Catch:{ all -> 0x01b2 }
            O4.Z1 r4 = (O4.Z1) r4     // Catch:{ all -> 0x01b2 }
            r0.remove(r4)     // Catch:{ all -> 0x01b2 }
            java.lang.Object r0 = r1.f757v     // Catch:{ all -> 0x01b2 }
            O4.a2 r0 = (O4.a2) r0     // Catch:{ all -> 0x01b2 }
            java.util.IdentityHashMap r0 = r0.f4040a     // Catch:{ all -> 0x01b2 }
            boolean r0 = r0.isEmpty()     // Catch:{ all -> 0x01b2 }
            if (r0 == 0) goto L_0x01de
            java.lang.Object r0 = r1.f757v     // Catch:{ all -> 0x01b2 }
            O4.a2 r0 = (O4.a2) r0     // Catch:{ all -> 0x01b2 }
            java.util.concurrent.ScheduledExecutorService r0 = r0.f4042c     // Catch:{ all -> 0x01b2 }
            r0.shutdown()     // Catch:{ all -> 0x01b2 }
            java.lang.Object r0 = r1.f757v     // Catch:{ all -> 0x01b2 }
            O4.a2 r0 = (O4.a2) r0     // Catch:{ all -> 0x01b2 }
            r0.f4042c = r3     // Catch:{ all -> 0x01b2 }
            goto L_0x01de
        L_0x01b2:
            r0 = move-exception
            goto L_0x01e0
        L_0x01b4:
            r0 = move-exception
            java.lang.Object r4 = r1.f757v     // Catch:{ all -> 0x01b2 }
            O4.a2 r4 = (O4.a2) r4     // Catch:{ all -> 0x01b2 }
            java.util.IdentityHashMap r4 = r4.f4040a     // Catch:{ all -> 0x01b2 }
            java.lang.Object r5 = r1.f754s     // Catch:{ all -> 0x01b2 }
            O4.Z1 r5 = (O4.Z1) r5     // Catch:{ all -> 0x01b2 }
            r4.remove(r5)     // Catch:{ all -> 0x01b2 }
            java.lang.Object r4 = r1.f757v     // Catch:{ all -> 0x01b2 }
            O4.a2 r4 = (O4.a2) r4     // Catch:{ all -> 0x01b2 }
            java.util.IdentityHashMap r4 = r4.f4040a     // Catch:{ all -> 0x01b2 }
            boolean r4 = r4.isEmpty()     // Catch:{ all -> 0x01b2 }
            if (r4 == 0) goto L_0x01dd
            java.lang.Object r4 = r1.f757v     // Catch:{ all -> 0x01b2 }
            O4.a2 r4 = (O4.a2) r4     // Catch:{ all -> 0x01b2 }
            java.util.concurrent.ScheduledExecutorService r4 = r4.f4042c     // Catch:{ all -> 0x01b2 }
            r4.shutdown()     // Catch:{ all -> 0x01b2 }
            java.lang.Object r4 = r1.f757v     // Catch:{ all -> 0x01b2 }
            O4.a2 r4 = (O4.a2) r4     // Catch:{ all -> 0x01b2 }
            r4.f4042c = r3     // Catch:{ all -> 0x01b2 }
        L_0x01dd:
            throw r0     // Catch:{ all -> 0x01b2 }
        L_0x01de:
            monitor-exit(r2)     // Catch:{ all -> 0x01b2 }
            return
        L_0x01e0:
            monitor-exit(r2)     // Catch:{ all -> 0x01b2 }
            throw r0
        L_0x01e2:
            java.lang.Object r0 = r1.f757v
            O4.F0 r0 = (O4.F0) r0
            r2 = 1
            r0.f3708z = r2
            O4.v r0 = r0.f3703u
            java.lang.Object r2 = r1.f754s
            O4.u r2 = (O4.C0312u) r2
            java.lang.Object r3 = r1.f756u
            M4.Z r3 = (M4.Z) r3
            java.lang.Object r4 = r1.f755t
            M4.k0 r4 = (M4.k0) r4
            r0.f(r4, r2, r3)
            return
        L_0x01fb:
            java.lang.Object r0 = r1.f757v
            O4.N r0 = (O4.N) r0
            java.lang.Object r0 = r0.f3799s
            O4.v r0 = (O4.C0315v) r0
            java.lang.Object r2 = r1.f754s
            O4.u r2 = (O4.C0312u) r2
            java.lang.Object r3 = r1.f756u
            M4.Z r3 = (M4.Z) r3
            java.lang.Object r4 = r1.f755t
            M4.k0 r4 = (M4.k0) r4
            r0.f(r4, r2, r3)
            return
        L_0x0213:
            java.lang.Object r0 = r1.f757v
            O4.a r0 = (O4.C0253a) r0
            java.lang.Object r2 = r1.f755t
            M4.k0 r2 = (M4.k0) r2
            java.lang.Object r3 = r1.f754s
            O4.u r3 = (O4.C0312u) r3
            java.lang.Object r4 = r1.f756u
            M4.Z r4 = (M4.Z) r4
            r0.b(r2, r3, r4)
            return
        L_0x0227:
            java.lang.Object r0 = r1.f755t
            r2 = r0
            android.content.Context r2 = (android.content.Context) r2
            java.lang.Object r0 = r1.f754s
            java.lang.String r0 = (java.lang.String) r0
            java.lang.Object r3 = r1.f756u
            F1.i r3 = (F1.i) r3
            java.lang.Object r4 = r1.f757v
            H1.a r4 = (H1.a) r4
            com.google.android.gms.internal.ads.c2 r5 = new com.google.android.gms.internal.ads.c2     // Catch:{ IllegalStateException -> 0x0243 }
            M1.B0 r3 = r3.f1929a     // Catch:{ IllegalStateException -> 0x0243 }
            r5.<init>(r2, r0, r3, r4)     // Catch:{ IllegalStateException -> 0x0243 }
            r5.a()     // Catch:{ IllegalStateException -> 0x0243 }
            goto L_0x024d
        L_0x0243:
            r0 = move-exception
            com.google.android.gms.internal.ads.Zb r2 = com.google.android.gms.internal.ads.C0862Yb.a(r2)
            java.lang.String r3 = "AppOpenAd.load"
            r2.b(r3, r0)
        L_0x024d:
            return
        L_0x024e:
            java.lang.Object r0 = r1.f755t
            r2 = r0
            android.content.Context r2 = (android.content.Context) r2
            java.lang.Object r0 = r1.f754s
            java.lang.String r0 = (java.lang.String) r0
            java.lang.Object r3 = r1.f756u
            G1.b r3 = (G1.b) r3
            java.lang.Object r4 = r1.f757v
            G1.e r4 = (G1.e) r4
            com.google.android.gms.internal.ads.ba r5 = new com.google.android.gms.internal.ads.ba     // Catch:{ IllegalStateException -> 0x026a }
            r5.<init>(r2, r0)     // Catch:{ IllegalStateException -> 0x026a }
            M1.B0 r0 = r3.f1929a     // Catch:{ IllegalStateException -> 0x026a }
            r5.f(r0, r4)     // Catch:{ IllegalStateException -> 0x026a }
            goto L_0x0274
        L_0x026a:
            r0 = move-exception
            com.google.android.gms.internal.ads.Zb r2 = com.google.android.gms.internal.ads.C0862Yb.a(r2)
            java.lang.String r3 = "AdManagerInterstitialAd.load"
            r2.b(r3, r0)
        L_0x0274:
            return
        L_0x0275:
            java.lang.Object r0 = r1.f757v
            i4.c r0 = (i4.c) r0
            java.lang.Object r0 = r0.f19947s
            B2.Z1 r0 = (B2.Z1) r0
            B2.f2 r2 = r0.j0()
            m2.a r3 = r0.e()
            r3.getClass()
            long r6 = java.lang.System.currentTimeMillis()
            java.lang.Object r3 = r1.f755t
            java.lang.String r3 = (java.lang.String) r3
            java.lang.Object r4 = r1.f756u
            android.os.Bundle r4 = (android.os.Bundle) r4
            java.lang.String r5 = "auto"
            r8 = 0
            B2.x r2 = r2.S(r3, r4, r5, r6, r8)
            i2.y.h(r2)
            java.lang.Object r3 = r1.f754s
            java.lang.String r3 = (java.lang.String) r3
            r0.h(r2, r3)
            return
        L_0x02a6:
            java.lang.Object r0 = r1.f755t
            r2 = r0
            B2.C1 r2 = (B2.C1) r2
            java.lang.Object r0 = r1.f754s
            r3 = r0
            java.util.concurrent.atomic.AtomicReference r3 = (java.util.concurrent.atomic.AtomicReference) r3
            java.lang.Object r0 = r1.f757v
            B2.h2 r0 = (B2.h2) r0
            java.lang.Object r4 = r1.f756u
            B2.S1 r4 = (B2.S1) r4
            monitor-enter(r3)
            B2.K r5 = r2.f589v     // Catch:{ RemoteException -> 0x02d1 }
            if (r5 != 0) goto L_0x02d3
            java.lang.Object r0 = r2.f768s     // Catch:{ RemoteException -> 0x02d1 }
            B2.z0 r0 = (B2.C0088z0) r0     // Catch:{ RemoteException -> 0x02d1 }
            B2.Z r0 = r0.f1414w     // Catch:{ RemoteException -> 0x02d1 }
            B2.C0088z0.l(r0)     // Catch:{ RemoteException -> 0x02d1 }
            B2.X r0 = r0.f910x     // Catch:{ RemoteException -> 0x02d1 }
            java.lang.String r4 = "[sgtm] Failed to get upload batches; not connected to service"
            r0.f(r4)     // Catch:{ RemoteException -> 0x02d1 }
            monitor-exit(r3)     // Catch:{ all -> 0x02cf }
            goto L_0x02f3
        L_0x02cf:
            r0 = move-exception
            goto L_0x02f4
        L_0x02d1:
            r0 = move-exception
            goto L_0x02df
        L_0x02d3:
            B2.v1 r6 = new B2.v1     // Catch:{ RemoteException -> 0x02d1 }
            r6.<init>(r2, r3)     // Catch:{ RemoteException -> 0x02d1 }
            r5.o2(r0, r4, r6)     // Catch:{ RemoteException -> 0x02d1 }
            r2.E()     // Catch:{ RemoteException -> 0x02d1 }
            goto L_0x02f2
        L_0x02df:
            java.lang.Object r2 = r2.f768s     // Catch:{ all -> 0x02cf }
            B2.z0 r2 = (B2.C0088z0) r2     // Catch:{ all -> 0x02cf }
            B2.Z r2 = r2.f1414w     // Catch:{ all -> 0x02cf }
            B2.C0088z0.l(r2)     // Catch:{ all -> 0x02cf }
            B2.X r2 = r2.f910x     // Catch:{ all -> 0x02cf }
            java.lang.String r4 = "[sgtm] Failed to get upload batches; remote exception"
            r2.g(r4, r0)     // Catch:{ all -> 0x02cf }
            r3.notifyAll()     // Catch:{ all -> 0x02cf }
        L_0x02f2:
            monitor-exit(r3)     // Catch:{ all -> 0x02cf }
        L_0x02f3:
            return
        L_0x02f4:
            monitor-exit(r3)     // Catch:{ all -> 0x02cf }
            throw r0
        L_0x02f6:
            java.lang.Object r0 = r1.f755t
            r2 = r0
            B2.C1 r2 = (B2.C1) r2
            java.lang.Object r0 = r1.f754s
            r3 = r0
            java.util.concurrent.atomic.AtomicReference r3 = (java.util.concurrent.atomic.AtomicReference) r3
            java.lang.Object r0 = r1.f756u
            B2.h2 r0 = (B2.h2) r0
            java.lang.Object r4 = r1.f757v
            android.os.Bundle r4 = (android.os.Bundle) r4
            monitor-enter(r3)
            B2.K r5 = r2.f589v     // Catch:{ RemoteException -> 0x0321 }
            if (r5 != 0) goto L_0x0323
            java.lang.Object r0 = r2.f768s     // Catch:{ RemoteException -> 0x0321 }
            B2.z0 r0 = (B2.C0088z0) r0     // Catch:{ RemoteException -> 0x0321 }
            B2.Z r0 = r0.f1414w     // Catch:{ RemoteException -> 0x0321 }
            B2.C0088z0.l(r0)     // Catch:{ RemoteException -> 0x0321 }
            B2.X r0 = r0.f910x     // Catch:{ RemoteException -> 0x0321 }
            java.lang.String r4 = "Failed to request trigger URIs; not connected to service"
            r0.f(r4)     // Catch:{ RemoteException -> 0x0321 }
            monitor-exit(r3)     // Catch:{ all -> 0x031f }
            goto L_0x0343
        L_0x031f:
            r0 = move-exception
            goto L_0x0344
        L_0x0321:
            r0 = move-exception
            goto L_0x032f
        L_0x0323:
            B2.u1 r6 = new B2.u1     // Catch:{ RemoteException -> 0x0321 }
            r6.<init>(r2, r3)     // Catch:{ RemoteException -> 0x0321 }
            r5.i2(r0, r4, r6)     // Catch:{ RemoteException -> 0x0321 }
            r2.E()     // Catch:{ RemoteException -> 0x0321 }
            goto L_0x0342
        L_0x032f:
            java.lang.Object r2 = r2.f768s     // Catch:{ all -> 0x031f }
            B2.z0 r2 = (B2.C0088z0) r2     // Catch:{ all -> 0x031f }
            B2.Z r2 = r2.f1414w     // Catch:{ all -> 0x031f }
            B2.C0088z0.l(r2)     // Catch:{ all -> 0x031f }
            B2.X r2 = r2.f910x     // Catch:{ all -> 0x031f }
            java.lang.String r4 = "Failed to request trigger URIs; remote exception"
            r2.g(r4, r0)     // Catch:{ all -> 0x031f }
            r3.notifyAll()     // Catch:{ all -> 0x031f }
        L_0x0342:
            monitor-exit(r3)     // Catch:{ all -> 0x031f }
        L_0x0343:
            return
        L_0x0344:
            monitor-exit(r3)     // Catch:{ all -> 0x031f }
            throw r0
        L_0x0346:
            java.lang.Object r0 = r1.f756u
            r2 = r0
            com.google.android.gms.internal.measurement.L r2 = (com.google.android.gms.internal.measurement.L) r2
            java.lang.Object r0 = r1.f757v
            r3 = r0
            B2.C1 r3 = (B2.C1) r3
            r4 = 0
            B2.K r0 = r3.f589v     // Catch:{ RemoteException -> 0x0370 }
            if (r0 != 0) goto L_0x0372
            java.lang.Object r0 = r3.f768s     // Catch:{ RemoteException -> 0x0370 }
            B2.z0 r0 = (B2.C0088z0) r0     // Catch:{ RemoteException -> 0x0370 }
            B2.Z r5 = r0.f1414w     // Catch:{ RemoteException -> 0x0370 }
            B2.C0088z0.l(r5)     // Catch:{ RemoteException -> 0x0370 }
            B2.X r5 = r5.f910x     // Catch:{ RemoteException -> 0x0370 }
            java.lang.String r6 = "Discarding data. Failed to send event to service to bundle"
            r5.f(r6)     // Catch:{ RemoteException -> 0x0370 }
            B2.f2 r0 = r0.f1417z
            B2.C0088z0.j(r0)
            r0.b0(r2, r4)
            goto L_0x039e
        L_0x036e:
            r0 = move-exception
            goto L_0x039f
        L_0x0370:
            r0 = move-exception
            goto L_0x0382
        L_0x0372:
            java.lang.Object r5 = r1.f755t     // Catch:{ RemoteException -> 0x0370 }
            B2.x r5 = (B2.C0081x) r5     // Catch:{ RemoteException -> 0x0370 }
            java.lang.Object r6 = r1.f754s     // Catch:{ RemoteException -> 0x0370 }
            java.lang.String r6 = (java.lang.String) r6     // Catch:{ RemoteException -> 0x0370 }
            byte[] r4 = r0.L3(r5, r6)     // Catch:{ RemoteException -> 0x0370 }
            r3.E()     // Catch:{ RemoteException -> 0x0370 }
            goto L_0x0392
        L_0x0382:
            java.lang.Object r5 = r3.f768s     // Catch:{ all -> 0x036e }
            B2.z0 r5 = (B2.C0088z0) r5     // Catch:{ all -> 0x036e }
            B2.Z r5 = r5.f1414w     // Catch:{ all -> 0x036e }
            B2.C0088z0.l(r5)     // Catch:{ all -> 0x036e }
            B2.X r5 = r5.f910x     // Catch:{ all -> 0x036e }
            java.lang.String r6 = "Failed to send event to the service to bundle"
            r5.g(r6, r0)     // Catch:{ all -> 0x036e }
        L_0x0392:
            java.lang.Object r0 = r3.f768s
            B2.z0 r0 = (B2.C0088z0) r0
            B2.f2 r0 = r0.f1417z
            B2.C0088z0.j(r0)
            r0.b0(r2, r4)
        L_0x039e:
            return
        L_0x039f:
            java.lang.Object r3 = r3.f768s
            B2.z0 r3 = (B2.C0088z0) r3
            B2.f2 r3 = r3.f1417z
            B2.C0088z0.j(r3)
            r3.b0(r2, r4)
            throw r0
        L_0x03ac:
            java.lang.Object r0 = r1.f757v
            com.google.android.gms.measurement.internal.AppMeasurementDynamiteService r0 = (com.google.android.gms.measurement.internal.AppMeasurementDynamiteService) r0
            B2.z0 r0 = r0.f18647r
            B2.C1 r3 = r0.o()
            r3.r()
            r3.s()
            r0 = 0
            B2.h2 r6 = r3.H(r0)
            B2.G0 r2 = new B2.G0
            java.lang.Object r0 = r1.f756u
            r5 = r0
            java.lang.String r5 = (java.lang.String) r5
            java.lang.Object r0 = r1.f755t
            r7 = r0
            com.google.android.gms.internal.measurement.L r7 = (com.google.android.gms.internal.measurement.L) r7
            java.lang.Object r0 = r1.f754s
            r4 = r0
            java.lang.String r4 = (java.lang.String) r4
            r8 = 2
            r2.<init>((java.lang.Object) r3, (java.lang.String) r4, (java.lang.String) r5, (java.lang.Object) r6, (java.lang.Object) r7, (int) r8)
            r3.F(r2)
            return
        L_0x03da:
            java.lang.Object r0 = r1.f757v
            B2.g1 r0 = (B2.C0033g1) r0
            java.lang.Object r0 = r0.f768s
            B2.z0 r0 = (B2.C0088z0) r0
            B2.C1 r3 = r0.o()
            r3.r()
            r3.s()
            r0 = 0
            B2.h2 r7 = r3.H(r0)
            B2.G0 r2 = new B2.G0
            java.lang.Object r0 = r1.f755t
            r4 = r0
            java.util.concurrent.atomic.AtomicReference r4 = (java.util.concurrent.atomic.AtomicReference) r4
            java.lang.Object r0 = r1.f754s
            r5 = r0
            java.lang.String r5 = (java.lang.String) r5
            java.lang.Object r0 = r1.f756u
            r6 = r0
            java.lang.String r6 = (java.lang.String) r6
            r2.<init>((B2.C1) r3, (java.util.concurrent.atomic.AtomicReference) r4, (java.lang.String) r5, (java.lang.String) r6, (B2.h2) r7)
            r3.F(r2)
            return
        L_0x0409:
            java.lang.Object r0 = r1.f755t
            B2.I0 r0 = (B2.I0) r0
            B2.Z1 r2 = r0.f761r
            B2.h r0 = r2.d0()
            B2.G r3 = B2.H.f686V0
            r4 = 0
            boolean r0 = r0.B(r4, r3)
            java.lang.Object r3 = r1.f756u
            r14 = r3
            android.os.Bundle r14 = (android.os.Bundle) r14
            boolean r3 = r14.isEmpty()
            java.lang.Object r5 = r1.f754s
            r8 = r5
            java.lang.String r8 = (java.lang.String) r8
            if (r3 == 0) goto L_0x0459
            if (r0 == 0) goto L_0x0459
            B2.o r2 = r2.f948t
            B2.Z1.S(r2)
            r2.r()
            r2.s()
            android.database.sqlite.SQLiteDatabase r0 = r2.i0()     // Catch:{ SQLiteException -> 0x0446 }
            java.lang.String r3 = "delete from default_event_params where app_id=?"
            java.lang.String[] r4 = new java.lang.String[]{r8}     // Catch:{ SQLiteException -> 0x0446 }
            r0.execSQL(r3, r4)     // Catch:{ SQLiteException -> 0x0446 }
            goto L_0x0528
        L_0x0446:
            r0 = move-exception
            java.lang.Object r2 = r2.f768s
            B2.z0 r2 = (B2.C0088z0) r2
            B2.Z r2 = r2.f1414w
            B2.C0088z0.l(r2)
            java.lang.String r3 = "Error clearing default event params"
            B2.X r2 = r2.f910x
            r2.g(r3, r0)
            goto L_0x0528
        L_0x0459:
            B2.o r0 = r2.f948t
            B2.Z1.S(r0)
            r0.r()
            r0.s()
            B2.t r5 = new B2.t
            r10 = 0
            r12 = 0
            java.lang.Object r3 = r0.f768s
            r6 = r3
            B2.z0 r6 = (B2.C0088z0) r6
            java.lang.String r7 = ""
            java.lang.String r9 = "dep"
            r5.<init>((B2.C0088z0) r6, (java.lang.String) r7, (java.lang.String) r8, (java.lang.String) r9, (long) r10, (long) r12, (android.os.Bundle) r14)
            B2.Z1 r3 = r0.f835t
            B2.d0 r3 = r3.f952x
            B2.Z1.S(r3)
            com.google.android.gms.internal.measurement.g1 r3 = r3.T(r5)
            byte[] r3 = r3.a()
            java.lang.Object r5 = r0.f768s
            B2.z0 r5 = (B2.C0088z0) r5
            B2.Z r5 = r5.f1414w
            B2.C0088z0.l(r5)
            int r6 = r3.length
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            java.lang.String r7 = "Saving default event parameters, appId, data size"
            B2.X r9 = r5.f906F
            r9.h(r8, r6, r7)
            android.content.ContentValues r6 = new android.content.ContentValues
            r6.<init>()
            java.lang.String r7 = "app_id"
            r6.put(r7, r8)
            java.lang.String r7 = "parameters"
            r6.put(r7, r3)
            android.database.sqlite.SQLiteDatabase r0 = r0.i0()     // Catch:{ SQLiteException -> 0x04c9 }
            java.lang.String r3 = "default_event_params"
            r7 = 5
            long r6 = r0.insertWithOnConflict(r3, r4, r6, r7)     // Catch:{ SQLiteException -> 0x04c9 }
            r9 = -1
            int r0 = (r6 > r9 ? 1 : (r6 == r9 ? 0 : -1))
            if (r0 != 0) goto L_0x04d8
            B2.C0088z0.l(r5)     // Catch:{ SQLiteException -> 0x04c9 }
            B2.X r0 = r5.f910x     // Catch:{ SQLiteException -> 0x04c9 }
            java.lang.String r3 = "Failed to insert default event parameters (got -1). appId"
            B2.Y r6 = B2.Z.z(r8)     // Catch:{ SQLiteException -> 0x04c9 }
            r0.g(r3, r6)     // Catch:{ SQLiteException -> 0x04c9 }
            goto L_0x04d8
        L_0x04c9:
            r0 = move-exception
            B2.C0088z0.l(r5)
            B2.Y r3 = B2.Z.z(r8)
            java.lang.String r6 = "Error storing default event parameters. appId"
            B2.X r5 = r5.f910x
            r5.h(r3, r0, r6)
        L_0x04d8:
            B2.o r3 = r2.f948t
            B2.Z1.S(r3)
            java.lang.Object r0 = r1.f757v
            B2.h2 r0 = (B2.h2) r0
            long r5 = r0.U
            java.lang.String r0 = "select count(*) from raw_events where app_id=? and timestamp >= ? and name not like '!_%' escape '!' limit 1;"
            java.lang.String r7 = java.lang.String.valueOf(r5)     // Catch:{ SQLiteException -> 0x0517 }
            java.lang.String[] r7 = new java.lang.String[]{r8, r7}     // Catch:{ SQLiteException -> 0x0517 }
            r9 = 0
            long r11 = r3.O(r0, r7, r9)     // Catch:{ SQLiteException -> 0x0517 }
            int r0 = (r11 > r9 ? 1 : (r11 == r9 ? 0 : -1))
            if (r0 <= 0) goto L_0x04f8
            goto L_0x0528
        L_0x04f8:
            java.lang.String r0 = "select count(*) from raw_events where app_id=? and timestamp >= ? and name like '!_%' escape '!' limit 1;"
            java.lang.String r7 = java.lang.String.valueOf(r5)     // Catch:{ SQLiteException -> 0x0517 }
            java.lang.String[] r7 = new java.lang.String[]{r8, r7}     // Catch:{ SQLiteException -> 0x0517 }
            long r11 = r3.O(r0, r7, r9)     // Catch:{ SQLiteException -> 0x0517 }
            int r0 = (r11 > r9 ? 1 : (r11 == r9 ? 0 : -1))
            if (r0 <= 0) goto L_0x0528
            B2.o r0 = r2.f948t
            B2.Z1.S(r0)
            java.lang.Long r2 = java.lang.Long.valueOf(r5)
            r0.L(r8, r2, r4, r14)
            goto L_0x0528
        L_0x0517:
            r0 = move-exception
            java.lang.Object r2 = r3.f768s
            B2.z0 r2 = (B2.C0088z0) r2
            B2.Z r2 = r2.f1414w
            B2.C0088z0.l(r2)
            java.lang.String r3 = "Error checking backfill conditions"
            B2.X r2 = r2.f910x
            r2.g(r3, r0)
        L_0x0528:
            return
        L_0x0529:
            java.lang.Object r0 = r1.f757v
            com.google.android.gms.measurement.internal.AppMeasurementDynamiteService r0 = (com.google.android.gms.measurement.internal.AppMeasurementDynamiteService) r0
            B2.z0 r0 = r0.f18647r
            B2.C1 r3 = r0.o()
            r3.r()
            r3.s()
            java.lang.Object r0 = r3.f768s
            B2.z0 r0 = (B2.C0088z0) r0
            B2.f2 r2 = r0.f1417z
            B2.C0088z0.j(r2)
            f2.f r4 = f2.f.f19415b
            java.lang.Object r2 = r2.f768s
            B2.z0 r2 = (B2.C0088z0) r2
            android.content.Context r2 = r2.f1409r
            r5 = 12451000(0xbdfcb8, float:1.7447567E-38)
            int r2 = r4.c(r2, r5)
            java.lang.Object r4 = r1.f755t
            r6 = r4
            com.google.android.gms.internal.measurement.L r6 = (com.google.android.gms.internal.measurement.L) r6
            if (r2 == 0) goto L_0x0570
            B2.Z r2 = r0.f1414w
            B2.C0088z0.l(r2)
            java.lang.String r3 = "Not bundling data. Service unavailable or out of date"
            B2.X r2 = r2.f902A
            r2.f(r3)
            B2.f2 r0 = r0.f1417z
            B2.C0088z0.j(r0)
            r2 = 0
            byte[] r2 = new byte[r2]
            r0.b0(r6, r2)
            goto L_0x0584
        L_0x0570:
            B2.H0 r2 = new B2.H0
            java.lang.Object r0 = r1.f756u
            r4 = r0
            B2.x r4 = (B2.C0081x) r4
            java.lang.Object r0 = r1.f754s
            r5 = r0
            java.lang.String r5 = (java.lang.String) r5
            r7 = 5
            r8 = 0
            r2.<init>(r3, r4, r5, r6, r7, r8)
            r3.F(r2)
        L_0x0584:
            return
        L_0x0585:
            java.lang.Object r0 = r1.f757v
            B2.O r0 = (B2.O) r0
            java.lang.Object r2 = r1.f755t
            B2.I0 r2 = (B2.I0) r2
            B2.Z1 r2 = r2.f761r
            r2.A()
            B2.v0 r3 = r2.c()
            r3.r()
            r2.k0()
            B2.o r3 = r2.f948t
            B2.Z1.S(r3)
            B2.G r4 = B2.H.f649B
            r5 = 0
            java.lang.Object r4 = r4.a(r5)
            java.lang.Integer r4 = (java.lang.Integer) r4
            int r4 = r4.intValue()
            java.lang.Object r6 = r1.f756u
            B2.S1 r6 = (B2.S1) r6
            java.lang.Object r7 = r1.f754s
            java.lang.String r7 = (java.lang.String) r7
            java.util.List r3 = r3.w(r7, r6, r4)
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            java.util.Iterator r3 = r3.iterator()
        L_0x05c3:
            boolean r6 = r3.hasNext()
            if (r6 == 0) goto L_0x0729
            java.lang.Object r6 = r3.next()
            B2.b2 r6 = (B2.b2) r6
            java.lang.String r8 = r6.f982c
            boolean r8 = r2.s(r7, r8)
            long r9 = r6.f980a
            if (r8 != 0) goto L_0x05eb
            B2.Z r8 = r2.a()
            java.lang.Long r9 = java.lang.Long.valueOf(r9)
            java.lang.String r6 = r6.f982c
            java.lang.String r10 = "[sgtm] batch skipped due to destination in backoff. appId, rowId, url"
            B2.X r8 = r8.f906F
            r8.i(r10, r7, r9, r6)
            goto L_0x05c3
        L_0x05eb:
            int r8 = r6.f988i
            if (r8 > 0) goto L_0x05f2
            r16 = r6
            goto L_0x063a
        L_0x05f2:
            B2.G r11 = B2.H.f751z
            java.lang.Object r11 = r11.a(r5)
            java.lang.Integer r11 = (java.lang.Integer) r11
            int r11 = r11.intValue()
            long r12 = r6.f987h
            if (r8 <= r11) goto L_0x0604
            goto L_0x0715
        L_0x0604:
            B2.G r11 = B2.H.f747x
            java.lang.Object r11 = r11.a(r5)
            java.lang.Long r11 = (java.lang.Long) r11
            long r14 = r11.longValue()
            int r8 = r8 + -1
            r16 = 1
            long r16 = r16 << r8
            long r14 = r14 * r16
            B2.G r8 = B2.H.f749y
            java.lang.Object r8 = r8.a(r5)
            java.lang.Long r8 = (java.lang.Long) r8
            r16 = r6
            long r5 = r8.longValue()
            long r5 = java.lang.Math.min(r14, r5)
            m2.a r8 = r2.e()
            r8.getClass()
            long r14 = java.lang.System.currentTimeMillis()
            long r5 = r5 + r12
            int r5 = (r14 > r5 ? 1 : (r14 == r5 ? 0 : -1))
            if (r5 < 0) goto L_0x0715
        L_0x063a:
            android.os.Bundle r5 = new android.os.Bundle
            r5.<init>()
            r6 = r16
            java.util.HashMap r8 = r6.f983d
            java.util.Set r8 = r8.entrySet()
            java.util.Iterator r8 = r8.iterator()
        L_0x064b:
            boolean r9 = r8.hasNext()
            if (r9 == 0) goto L_0x0667
            java.lang.Object r9 = r8.next()
            java.util.Map$Entry r9 = (java.util.Map.Entry) r9
            java.lang.Object r10 = r9.getKey()
            java.lang.String r10 = (java.lang.String) r10
            java.lang.Object r9 = r9.getValue()
            java.lang.String r9 = (java.lang.String) r9
            r5.putString(r10, r9)
            goto L_0x064b
        L_0x0667:
            B2.R1 r17 = new B2.R1
            com.google.android.gms.internal.measurement.m1 r8 = r6.f981b
            byte[] r20 = r8.a()
            B2.n1 r8 = r6.f984e
            java.lang.String r9 = r6.f982c
            long r12 = r6.f986g
            long r14 = r6.f980a
            int r6 = r8.f1250r
            java.lang.String r26 = ""
            r22 = r5
            r23 = r6
            r21 = r9
            r24 = r12
            r18 = r14
            r17.<init>(r18, r20, r21, r22, r23, r24, r26)
            r5 = r17
            com.google.android.gms.internal.measurement.l1 r6 = com.google.android.gms.internal.measurement.C2080m1.w()     // Catch:{ s2 -> 0x0709 }
            byte[] r8 = r5.f837s     // Catch:{ s2 -> 0x0709 }
            com.google.android.gms.internal.measurement.i2 r6 = B2.C0023d0.e0(r6, r8)     // Catch:{ s2 -> 0x0709 }
            com.google.android.gms.internal.measurement.l1 r6 = (com.google.android.gms.internal.measurement.C2075l1) r6     // Catch:{ s2 -> 0x0709 }
            r8 = 0
        L_0x0697:
            com.google.android.gms.internal.measurement.j2 r9 = r6.f18457s     // Catch:{ s2 -> 0x0709 }
            com.google.android.gms.internal.measurement.m1 r9 = (com.google.android.gms.internal.measurement.C2080m1) r9     // Catch:{ s2 -> 0x0709 }
            int r9 = r9.q()     // Catch:{ s2 -> 0x0709 }
            if (r8 >= r9) goto L_0x06d7
            com.google.android.gms.internal.measurement.j2 r9 = r6.f18457s     // Catch:{ s2 -> 0x0709 }
            com.google.android.gms.internal.measurement.m1 r9 = (com.google.android.gms.internal.measurement.C2080m1) r9     // Catch:{ s2 -> 0x0709 }
            com.google.android.gms.internal.measurement.o1 r9 = r9.r(r8)     // Catch:{ s2 -> 0x0709 }
            com.google.android.gms.internal.measurement.i2 r9 = r9.i()     // Catch:{ s2 -> 0x0709 }
            com.google.android.gms.internal.measurement.n1 r9 = (com.google.android.gms.internal.measurement.C2085n1) r9     // Catch:{ s2 -> 0x0709 }
            m2.a r10 = r2.e()     // Catch:{ s2 -> 0x0709 }
            r10.getClass()     // Catch:{ s2 -> 0x0709 }
            long r12 = java.lang.System.currentTimeMillis()     // Catch:{ s2 -> 0x0709 }
            r9.b()     // Catch:{ s2 -> 0x0709 }
            com.google.android.gms.internal.measurement.j2 r10 = r9.f18457s     // Catch:{ s2 -> 0x0709 }
            com.google.android.gms.internal.measurement.o1 r10 = (com.google.android.gms.internal.measurement.C2090o1) r10     // Catch:{ s2 -> 0x0709 }
            r10.f0(r12)     // Catch:{ s2 -> 0x0709 }
            r6.b()     // Catch:{ s2 -> 0x0709 }
            com.google.android.gms.internal.measurement.j2 r10 = r6.f18457s     // Catch:{ s2 -> 0x0709 }
            com.google.android.gms.internal.measurement.m1 r10 = (com.google.android.gms.internal.measurement.C2080m1) r10     // Catch:{ s2 -> 0x0709 }
            com.google.android.gms.internal.measurement.j2 r9 = r9.e()     // Catch:{ s2 -> 0x0709 }
            com.google.android.gms.internal.measurement.o1 r9 = (com.google.android.gms.internal.measurement.C2090o1) r9     // Catch:{ s2 -> 0x0709 }
            r10.y(r8, r9)     // Catch:{ s2 -> 0x0709 }
            int r8 = r8 + 1
            goto L_0x0697
        L_0x06d7:
            com.google.android.gms.internal.measurement.j2 r8 = r6.e()     // Catch:{ s2 -> 0x0709 }
            com.google.android.gms.internal.measurement.m1 r8 = (com.google.android.gms.internal.measurement.C2080m1) r8     // Catch:{ s2 -> 0x0709 }
            byte[] r8 = r8.a()     // Catch:{ s2 -> 0x0709 }
            r5.f837s = r8     // Catch:{ s2 -> 0x0709 }
            B2.Z r8 = r2.a()     // Catch:{ s2 -> 0x0709 }
            java.lang.String r8 = r8.B()     // Catch:{ s2 -> 0x0709 }
            r9 = 2
            boolean r8 = android.util.Log.isLoggable(r8, r9)     // Catch:{ s2 -> 0x0709 }
            if (r8 == 0) goto L_0x0703
            B2.d0 r8 = r2.f952x     // Catch:{ s2 -> 0x0709 }
            B2.Z1.S(r8)     // Catch:{ s2 -> 0x0709 }
            com.google.android.gms.internal.measurement.j2 r6 = r6.e()     // Catch:{ s2 -> 0x0709 }
            com.google.android.gms.internal.measurement.m1 r6 = (com.google.android.gms.internal.measurement.C2080m1) r6     // Catch:{ s2 -> 0x0709 }
            java.lang.String r6 = r8.U(r6)     // Catch:{ s2 -> 0x0709 }
            r5.f842x = r6     // Catch:{ s2 -> 0x0709 }
        L_0x0703:
            r4.add(r5)
        L_0x0706:
            r5 = 0
            goto L_0x05c3
        L_0x0709:
            B2.Z r5 = r2.a()
            java.lang.String r6 = "Failed to parse queued batch. appId"
            B2.X r5 = r5.f902A
            r5.g(r6, r7)
            goto L_0x0706
        L_0x0715:
            B2.Z r5 = r2.a()
            java.lang.Long r6 = java.lang.Long.valueOf(r9)
            java.lang.Long r8 = java.lang.Long.valueOf(r12)
            java.lang.String r9 = "[sgtm] batch skipped waiting for next retry. appId, rowId, lastUploadMillis"
            B2.X r5 = r5.f906F
            r5.i(r9, r7, r6, r8)
            goto L_0x0706
        L_0x0729:
            B2.T1 r3 = new B2.T1
            r3.<init>(r4)
            r0.I3(r3)     // Catch:{ RemoteException -> 0x0745 }
            B2.Z r0 = r2.a()     // Catch:{ RemoteException -> 0x0745 }
            B2.X r0 = r0.f906F     // Catch:{ RemoteException -> 0x0745 }
            java.lang.String r3 = "[sgtm] Sending queued upload batches to client. appId, count"
            int r4 = r4.size()     // Catch:{ RemoteException -> 0x0745 }
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)     // Catch:{ RemoteException -> 0x0745 }
            r0.h(r7, r4, r3)     // Catch:{ RemoteException -> 0x0745 }
            goto L_0x0751
        L_0x0745:
            r0 = move-exception
            B2.Z r2 = r2.a()
            java.lang.String r3 = "[sgtm] Failed to return upload batches for app"
            B2.X r2 = r2.f910x
            r2.h(r7, r0, r3)
        L_0x0751:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: B2.H0.run():void");
    }

    public /* synthetic */ H0(C1 c12, AtomicReference atomicReference, h2 h2Var, S1 s12) {
        this.f753r = 7;
        this.f755t = c12;
        this.f754s = atomicReference;
        this.f757v = h2Var;
        this.f756u = s12;
    }

    public /* synthetic */ H0(Object obj, Object obj2, Object obj3, Object obj4, int i6) {
        this.f753r = i6;
        this.f755t = obj;
        this.f754s = obj2;
        this.f756u = obj3;
        this.f757v = obj4;
    }

    public /* synthetic */ H0(Object obj, Object obj2, Object obj3, Object obj4, int i6, boolean z3) {
        this.f753r = i6;
        this.f755t = obj2;
        this.f754s = obj3;
        this.f756u = obj4;
        this.f757v = obj;
    }

    public H0(C0033g1 g1Var, AtomicReference atomicReference, String str, String str2) {
        this.f753r = 3;
        this.f755t = atomicReference;
        this.f754s = str;
        this.f756u = str2;
        Objects.requireNonNull(g1Var);
        this.f757v = g1Var;
    }

    public H0(AppMeasurementDynamiteService appMeasurementDynamiteService, L l5, C0081x xVar, String str) {
        this.f753r = 1;
        this.f755t = l5;
        this.f756u = xVar;
        this.f754s = str;
        Objects.requireNonNull(appMeasurementDynamiteService);
        this.f757v = appMeasurementDynamiteService;
    }

    public H0(c cVar, String str, String str2, Bundle bundle) {
        this.f753r = 8;
        this.f754s = str;
        this.f755t = str2;
        this.f756u = bundle;
        Objects.requireNonNull(cVar);
        this.f757v = cVar;
    }
}
