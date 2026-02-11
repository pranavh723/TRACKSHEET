package B2;

import O4.F0;
import O4.K1;
import com.google.android.gms.internal.ads.C1608ql;
import com.google.android.gms.internal.ads.C1651rl;
import com.google.android.gms.internal.ads.Lq;
import com.google.android.gms.internal.ads.Qr;
import com.google.firebase.messaging.u;
import java.util.ArrayList;
import java.util.Collection;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicReference;
import y0.C2940c;

public final /* synthetic */ class G0 implements Runnable {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f638r;

    /* renamed from: s  reason: collision with root package name */
    public final /* synthetic */ Object f639s;

    /* renamed from: t  reason: collision with root package name */
    public final /* synthetic */ Object f640t;

    /* renamed from: u  reason: collision with root package name */
    public final /* synthetic */ Object f641u;

    /* renamed from: v  reason: collision with root package name */
    public final /* synthetic */ Object f642v;

    /* renamed from: w  reason: collision with root package name */
    public final /* synthetic */ Object f643w;

    public /* synthetic */ G0(C1651rl rlVar, String str, C1608ql qlVar, Lq lq, ArrayList arrayList) {
        this.f638r = 6;
        this.f641u = rlVar;
        this.f639s = str;
        this.f640t = qlVar;
        this.f642v = lq;
        this.f643w = arrayList;
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Missing exception handler attribute for start block: B:44:0x012d */
    /* JADX WARNING: No exception handlers in catch block: Catch:{  } */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void run() {
        /*
            r8 = this;
            int r0 = r8.f638r
            switch(r0) {
                case 0: goto L_0x03fc;
                case 1: goto L_0x0360;
                case 2: goto L_0x02f5;
                case 3: goto L_0x0282;
                case 4: goto L_0x01a3;
                case 5: goto L_0x0149;
                case 6: goto L_0x00e4;
                default: goto L_0x0005;
            }
        L_0x0005:
            java.lang.Object r0 = r8.f641u
            w2.b r0 = (w2.C2770b) r0
            java.lang.Object r1 = r8.f640t
            android.app.Activity r1 = (android.app.Activity) r1
            java.lang.Object r2 = r8.f642v
            H2.i r2 = (H2.i) r2
            java.lang.Object r3 = r8.f643w
            H2.f r3 = (H2.f) r3
            java.lang.Object r4 = r8.f639s
            H2.e r4 = (H2.e) r4
            java.lang.String r5 = "Use new ConsentDebugSettings.Builder().addTestDeviceHashedId(\""
            H2.b r6 = r2.f2159b     // Catch:{ L -> 0x00b3, RuntimeException -> 0x00b1 }
            if (r6 == 0) goto L_0x0023
            boolean r6 = r6.f2154a     // Catch:{ L -> 0x00b3, RuntimeException -> 0x00b1 }
            if (r6 != 0) goto L_0x0041
        L_0x0023:
            java.lang.Object r6 = r0.f22181r     // Catch:{ L -> 0x00b3, RuntimeException -> 0x00b1 }
            android.app.Application r6 = (android.app.Application) r6     // Catch:{ L -> 0x00b3, RuntimeException -> 0x00b1 }
            java.lang.String r6 = w2.s.a(r6)     // Catch:{ L -> 0x00b3, RuntimeException -> 0x00b1 }
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch:{ L -> 0x00b3, RuntimeException -> 0x00b1 }
            r7.<init>(r5)     // Catch:{ L -> 0x00b3, RuntimeException -> 0x00b1 }
            r7.append(r6)     // Catch:{ L -> 0x00b3, RuntimeException -> 0x00b1 }
            java.lang.String r5 = "\") to set this as a debug device."
            r7.append(r5)     // Catch:{ L -> 0x00b3, RuntimeException -> 0x00b1 }
            java.lang.String r5 = r7.toString()     // Catch:{ L -> 0x00b3, RuntimeException -> 0x00b1 }
            java.lang.String r6 = "UserMessagingPlatform"
            android.util.Log.i(r6, r5)     // Catch:{ L -> 0x00b3, RuntimeException -> 0x00b1 }
        L_0x0041:
            java.lang.Object r5 = r0.f22186w     // Catch:{ L -> 0x00b3, RuntimeException -> 0x00b1 }
            u3.i r5 = (u3.C2694i) r5     // Catch:{ L -> 0x00b3, RuntimeException -> 0x00b1 }
            C3.f r1 = r5.j(r1, r2)     // Catch:{ L -> 0x00b3, RuntimeException -> 0x00b1 }
            com.google.android.gms.internal.ads.Im r1 = r0.d(r1)     // Catch:{ L -> 0x00b3, RuntimeException -> 0x00b1 }
            java.lang.Object r2 = r0.f22187x     // Catch:{ L -> 0x00b3, RuntimeException -> 0x00b1 }
            Y0.V r2 = (Y0.V) r2     // Catch:{ L -> 0x00b3, RuntimeException -> 0x00b1 }
            W3.g r5 = new W3.g     // Catch:{ L -> 0x00b3, RuntimeException -> 0x00b1 }
            r5.<init>((Y0.V) r2, (com.google.android.gms.internal.ads.Im) r1)     // Catch:{ L -> 0x00b3, RuntimeException -> 0x00b1 }
            A.h r1 = r5.f()     // Catch:{ L -> 0x00b3, RuntimeException -> 0x00b1 }
            java.lang.Object r2 = r0.f22184u     // Catch:{ L -> 0x00b3, RuntimeException -> 0x00b1 }
            w2.e r2 = (w2.C2773e) r2     // Catch:{ L -> 0x00b3, RuntimeException -> 0x00b1 }
            int r5 = r1.f90a     // Catch:{ L -> 0x00b3, RuntimeException -> 0x00b1 }
            android.content.SharedPreferences r6 = r2.f22199b     // Catch:{ L -> 0x00b3, RuntimeException -> 0x00b1 }
            android.content.SharedPreferences$Editor r6 = r6.edit()     // Catch:{ L -> 0x00b3, RuntimeException -> 0x00b1 }
            java.lang.String r7 = "consent_status"
            android.content.SharedPreferences$Editor r5 = r6.putInt(r7, r5)     // Catch:{ L -> 0x00b3, RuntimeException -> 0x00b1 }
            r5.commit()     // Catch:{ L -> 0x00b3, RuntimeException -> 0x00b1 }
            int r5 = r1.f91b     // Catch:{ L -> 0x00b3, RuntimeException -> 0x00b1 }
            android.content.SharedPreferences r2 = r2.f22199b     // Catch:{ L -> 0x00b3, RuntimeException -> 0x00b1 }
            android.content.SharedPreferences$Editor r2 = r2.edit()     // Catch:{ L -> 0x00b3, RuntimeException -> 0x00b1 }
            java.lang.String r6 = "privacy_options_requirement_status"
            r7 = 1
            if (r5 == r7) goto L_0x008a
            r7 = 2
            if (r5 == r7) goto L_0x0087
            r7 = 3
            if (r5 != r7) goto L_0x0085
            java.lang.String r5 = "REQUIRED"
            goto L_0x008c
        L_0x0085:
            r1 = 0
            throw r1     // Catch:{ L -> 0x00b3, RuntimeException -> 0x00b1 }
        L_0x0087:
            java.lang.String r5 = "NOT_REQUIRED"
            goto L_0x008c
        L_0x008a:
            java.lang.String r5 = "UNKNOWN"
        L_0x008c:
            android.content.SharedPreferences$Editor r2 = r2.putString(r6, r5)     // Catch:{ L -> 0x00b3, RuntimeException -> 0x00b1 }
            r2.commit()     // Catch:{ L -> 0x00b3, RuntimeException -> 0x00b1 }
            java.lang.Object r2 = r0.f22185v     // Catch:{ L -> 0x00b3, RuntimeException -> 0x00b1 }
            w2.k r2 = (w2.C2779k) r2     // Catch:{ L -> 0x00b3, RuntimeException -> 0x00b1 }
            java.lang.Object r5 = r1.f92c     // Catch:{ L -> 0x00b3, RuntimeException -> 0x00b1 }
            w2.l r5 = (w2.C2780l) r5     // Catch:{ L -> 0x00b3, RuntimeException -> 0x00b1 }
            java.util.concurrent.atomic.AtomicReference r2 = r2.f22222c     // Catch:{ L -> 0x00b3, RuntimeException -> 0x00b1 }
            r2.set(r5)     // Catch:{ L -> 0x00b3, RuntimeException -> 0x00b1 }
            java.lang.Object r2 = r0.f22188y     // Catch:{ L -> 0x00b3, RuntimeException -> 0x00b1 }
            w2.K r2 = (w2.K) r2     // Catch:{ L -> 0x00b3, RuntimeException -> 0x00b1 }
            M4.p0 r2 = r2.f22162a     // Catch:{ L -> 0x00b3, RuntimeException -> 0x00b1 }
            B2.D0 r5 = new B2.D0     // Catch:{ L -> 0x00b3, RuntimeException -> 0x00b1 }
            r6 = 25
            r5.<init>((java.lang.Object) r0, (java.lang.Object) r3, (java.lang.Object) r1, (int) r6)     // Catch:{ L -> 0x00b3, RuntimeException -> 0x00b1 }
            r2.execute(r5)     // Catch:{ L -> 0x00b3, RuntimeException -> 0x00b1 }
            goto L_0x00e3
        L_0x00b1:
            r1 = move-exception
            goto L_0x00b5
        L_0x00b3:
            r1 = move-exception
            goto L_0x00d6
        L_0x00b5:
            w2.L r2 = new w2.L
            java.lang.String r1 = android.util.Log.getStackTraceString(r1)
            java.lang.String r1 = java.lang.String.valueOf(r1)
            java.lang.String r3 = "Caught exception when trying to request consent info update: "
            java.lang.String r1 = r3.concat(r1)
            r3 = 1
            r2.<init>(r3, r1)
            java.lang.Object r0 = r0.f22182s
            android.os.Handler r0 = (android.os.Handler) r0
            w2.P r1 = new w2.P
            r1.<init>(r4, r2, r3)
            r0.post(r1)
            goto L_0x00e3
        L_0x00d6:
            java.lang.Object r0 = r0.f22182s
            android.os.Handler r0 = (android.os.Handler) r0
            w2.P r2 = new w2.P
            r3 = 0
            r2.<init>(r4, r1, r3)
            r0.post(r2)
        L_0x00e3:
            return
        L_0x00e4:
            java.lang.Object r0 = r8.f641u
            com.google.android.gms.internal.ads.rl r0 = (com.google.android.gms.internal.ads.C1651rl) r0
            java.lang.Object r1 = r8.f639s
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Object r2 = r8.f640t
            com.google.android.gms.internal.ads.ql r2 = (com.google.android.gms.internal.ads.C1608ql) r2
            java.lang.Object r3 = r8.f642v
            com.google.android.gms.internal.ads.Lq r3 = (com.google.android.gms.internal.ads.Lq) r3
            java.lang.Object r4 = r8.f643w
            java.util.ArrayList r4 = (java.util.ArrayList) r4
            java.lang.String r5 = "Failed to initialize adapter. "
            java.lang.String r6 = "com.google.ads.mediation.admob.AdMobAdapter"
            boolean r6 = java.util.Objects.equals(r1, r6)     // Catch:{ Fq -> 0x012d, RemoteException -> 0x0106 }
            if (r6 == 0) goto L_0x0108
            r2.c()     // Catch:{ Fq -> 0x012d, RemoteException -> 0x0106 }
            goto L_0x0148
        L_0x0106:
            r0 = move-exception
            goto L_0x0127
        L_0x0108:
            java.lang.ref.WeakReference r6 = r0.f16289g     // Catch:{ Fq -> 0x012d, RemoteException -> 0x0106 }
            java.lang.Object r6 = r6.get()     // Catch:{ Fq -> 0x012d, RemoteException -> 0x0106 }
            android.content.Context r6 = (android.content.Context) r6     // Catch:{ Fq -> 0x012d, RemoteException -> 0x0106 }
            if (r6 == 0) goto L_0x0113
            goto L_0x0115
        L_0x0113:
            android.content.Context r6 = r0.f16288f     // Catch:{ Fq -> 0x012d, RemoteException -> 0x0106 }
        L_0x0115:
            com.google.android.gms.internal.ads.La r0 = r3.f10740a     // Catch:{ all -> 0x0120 }
            p2.b r3 = new p2.b     // Catch:{ all -> 0x0120 }
            r3.<init>(r6)     // Catch:{ all -> 0x0120 }
            r0.u2(r3, r2, r4)     // Catch:{ all -> 0x0120 }
            goto L_0x0148
        L_0x0120:
            r0 = move-exception
            com.google.android.gms.internal.ads.Fq r3 = new com.google.android.gms.internal.ads.Fq     // Catch:{ Fq -> 0x012d, RemoteException -> 0x0106 }
            r3.<init>(r0)     // Catch:{ Fq -> 0x012d, RemoteException -> 0x0106 }
            throw r3     // Catch:{ Fq -> 0x012d, RemoteException -> 0x0106 }
        L_0x0127:
            H0.c r1 = new H0.c
            r1.<init>(r0)
            throw r1
        L_0x012d:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch:{ RemoteException -> 0x0142 }
            r0.<init>(r5)     // Catch:{ RemoteException -> 0x0142 }
            r0.append(r1)     // Catch:{ RemoteException -> 0x0142 }
            java.lang.String r1 = " does not implement the initialize() method."
            r0.append(r1)     // Catch:{ RemoteException -> 0x0142 }
            java.lang.String r0 = r0.toString()     // Catch:{ RemoteException -> 0x0142 }
            r2.c4(r0)     // Catch:{ RemoteException -> 0x0142 }
            goto L_0x0148
        L_0x0142:
            r0 = move-exception
            java.lang.String r1 = ""
            Q1.j.g(r1, r0)
        L_0x0148:
            return
        L_0x0149:
            com.google.android.gms.internal.ads.D7 r0 = com.google.android.gms.internal.ads.H7.Z9
            M1.r r1 = M1.r.f3035d
            com.google.android.gms.internal.ads.F7 r1 = r1.f3038c
            java.lang.Object r0 = r1.a(r0)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            java.lang.Object r1 = r8.f641u
            com.google.firebase.messaging.u r1 = (com.google.firebase.messaging.u) r1
            java.lang.Object r2 = r8.f640t
            java.lang.Throwable r2 = (java.lang.Throwable) r2
            if (r0 == 0) goto L_0x017b
            java.lang.Object r0 = r1.f18911v
            com.google.android.gms.internal.ads.Wf r0 = (com.google.android.gms.internal.ads.C0852Wf) r0
            android.content.Context r3 = r0.f12602a
            com.google.android.gms.internal.ads.Zb r3 = com.google.android.gms.internal.ads.C0862Yb.e(r3)
            r0.f12610i = r3
            java.lang.Object r0 = r1.f18911v
            com.google.android.gms.internal.ads.Wf r0 = (com.google.android.gms.internal.ads.C0852Wf) r0
            com.google.android.gms.internal.ads.Zb r0 = r0.f12610i
            java.lang.String r1 = "AttributionReporting.registerSourceAndPingClickUrl"
            r0.b(r1, r2)
            goto L_0x0192
        L_0x017b:
            java.lang.Object r0 = r1.f18911v
            com.google.android.gms.internal.ads.Wf r0 = (com.google.android.gms.internal.ads.C0852Wf) r0
            android.content.Context r3 = r0.f12602a
            com.google.android.gms.internal.ads.Zb r3 = com.google.android.gms.internal.ads.C0862Yb.a(r3)
            r0.f12609h = r3
            java.lang.Object r0 = r1.f18911v
            com.google.android.gms.internal.ads.Wf r0 = (com.google.android.gms.internal.ads.C0852Wf) r0
            com.google.android.gms.internal.ads.Zb r0 = r0.f12609h
            java.lang.String r1 = "AttributionReportingSampled.registerSourceAndPingClickUrl"
            r0.b(r1, r2)
        L_0x0192:
            java.lang.Object r0 = r8.f639s
            java.lang.String r0 = (java.lang.String) r0
            java.lang.Object r1 = r8.f643w
            y0.c r1 = (y0.C2940c) r1
            java.lang.Object r2 = r8.f642v
            com.google.android.gms.internal.ads.Qr r2 = (com.google.android.gms.internal.ads.Qr) r2
            r3 = 0
            r2.b(r0, r1, r3)
            return
        L_0x01a3:
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            java.lang.String r1 = "event"
            java.lang.String r2 = "precacheCanceled"
            r0.put(r1, r2)
            java.lang.String r1 = "src"
            java.lang.Object r2 = r8.f639s
            java.lang.String r2 = (java.lang.String) r2
            r0.put(r1, r2)
            java.lang.Object r1 = r8.f641u
            java.lang.String r1 = (java.lang.String) r1
            boolean r2 = android.text.TextUtils.isEmpty(r1)
            if (r2 != 0) goto L_0x01c7
            java.lang.String r2 = "cachedSrc"
            r0.put(r2, r1)
        L_0x01c7:
            java.lang.Object r1 = r8.f640t
            java.lang.String r1 = (java.lang.String) r1
            int r2 = r1.hashCode()
            switch(r2) {
                case -1947652542: goto L_0x0248;
                case -1396664534: goto L_0x023d;
                case -1347010958: goto L_0x0233;
                case -918817863: goto L_0x0228;
                case -659376217: goto L_0x021e;
                case -642208130: goto L_0x0214;
                case -354048396: goto L_0x0209;
                case -32082395: goto L_0x01fe;
                case 3387234: goto L_0x01f4;
                case 96784904: goto L_0x01ea;
                case 580119100: goto L_0x01df;
                case 725497484: goto L_0x01d4;
                default: goto L_0x01d2;
            }
        L_0x01d2:
            goto L_0x0252
        L_0x01d4:
            java.lang.String r2 = "noCacheDir"
            boolean r2 = r1.equals(r2)
            if (r2 == 0) goto L_0x0252
            r2 = 7
            goto L_0x0253
        L_0x01df:
            java.lang.String r2 = "expireFailed"
            boolean r2 = r1.equals(r2)
            if (r2 == 0) goto L_0x0252
            r2 = 6
            goto L_0x0253
        L_0x01ea:
            java.lang.String r2 = "error"
            boolean r2 = r1.equals(r2)
            if (r2 == 0) goto L_0x0252
            r2 = 1
            goto L_0x0253
        L_0x01f4:
            java.lang.String r2 = "noop"
            boolean r2 = r1.equals(r2)
            if (r2 == 0) goto L_0x0252
            r2 = 4
            goto L_0x0253
        L_0x01fe:
            java.lang.String r2 = "externalAbort"
            boolean r2 = r1.equals(r2)
            if (r2 == 0) goto L_0x0252
            r2 = 10
            goto L_0x0253
        L_0x0209:
            java.lang.String r2 = "sizeExceeded"
            boolean r2 = r1.equals(r2)
            if (r2 == 0) goto L_0x0252
            r2 = 11
            goto L_0x0253
        L_0x0214:
            java.lang.String r2 = "playerFailed"
            boolean r2 = r1.equals(r2)
            if (r2 == 0) goto L_0x0252
            r2 = 5
            goto L_0x0253
        L_0x021e:
            java.lang.String r2 = "contentLengthMissing"
            boolean r2 = r1.equals(r2)
            if (r2 == 0) goto L_0x0252
            r2 = 0
            goto L_0x0253
        L_0x0228:
            java.lang.String r2 = "downloadTimeout"
            boolean r2 = r1.equals(r2)
            if (r2 == 0) goto L_0x0252
            r2 = 9
            goto L_0x0253
        L_0x0233:
            java.lang.String r2 = "inProgress"
            boolean r2 = r1.equals(r2)
            if (r2 == 0) goto L_0x0252
            r2 = 2
            goto L_0x0253
        L_0x023d:
            java.lang.String r2 = "badUrl"
            boolean r2 = r1.equals(r2)
            if (r2 == 0) goto L_0x0252
            r2 = 8
            goto L_0x0253
        L_0x0248:
            java.lang.String r2 = "interrupted"
            boolean r2 = r1.equals(r2)
            if (r2 == 0) goto L_0x0252
            r2 = 3
            goto L_0x0253
        L_0x0252:
            r2 = -1
        L_0x0253:
            switch(r2) {
                case 6: goto L_0x025f;
                case 7: goto L_0x025f;
                case 8: goto L_0x025c;
                case 9: goto L_0x025c;
                case 10: goto L_0x0259;
                case 11: goto L_0x0259;
                default: goto L_0x0256;
            }
        L_0x0256:
            java.lang.String r2 = "internal"
            goto L_0x0261
        L_0x0259:
            java.lang.String r2 = "policy"
            goto L_0x0261
        L_0x025c:
            java.lang.String r2 = "network"
            goto L_0x0261
        L_0x025f:
            java.lang.String r2 = "io"
        L_0x0261:
            java.lang.String r3 = "type"
            r0.put(r3, r2)
            java.lang.String r2 = "reason"
            r0.put(r2, r1)
            java.lang.Object r1 = r8.f642v
            java.lang.String r1 = (java.lang.String) r1
            boolean r2 = android.text.TextUtils.isEmpty(r1)
            if (r2 != 0) goto L_0x027a
            java.lang.String r2 = "message"
            r0.put(r2, r1)
        L_0x027a:
            java.lang.Object r1 = r8.f643w
            com.google.android.gms.internal.ads.oe r1 = (com.google.android.gms.internal.ads.C1513oe) r1
            com.google.android.gms.internal.ads.C1513oe.i(r1, r0)
            return
        L_0x0282:
            java.lang.Object r0 = r8.f641u
            java.util.Collection r0 = (java.util.Collection) r0
            java.util.Iterator r0 = r0.iterator()
        L_0x028a:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L_0x02a4
            java.lang.Object r1 = r0.next()
            O4.K1 r1 = (O4.K1) r1
            java.lang.Object r2 = r8.f640t
            O4.K1 r2 = (O4.K1) r2
            if (r1 == r2) goto L_0x028a
            O4.t r1 = r1.f3763a
            M4.k0 r2 = O4.F0.f3678G
            r1.h(r2)
            goto L_0x028a
        L_0x02a4:
            java.lang.Object r0 = r8.f642v
            java.util.concurrent.Future r0 = (java.util.concurrent.Future) r0
            r1 = 0
            if (r0 == 0) goto L_0x02ae
            r0.cancel(r1)
        L_0x02ae:
            java.lang.Object r0 = r8.f643w
            java.util.concurrent.Future r0 = (java.util.concurrent.Future) r0
            if (r0 == 0) goto L_0x02b7
            r0.cancel(r1)
        L_0x02b7:
            java.lang.Object r0 = r8.f639s
            O4.F0 r0 = (O4.F0) r0
            f2.j r1 = r0.f3683D
            java.lang.Object r1 = r1.f19422r
            O4.Q0 r1 = (O4.Q0) r1
            com.google.firebase.messaging.u r1 = r1.I
            java.lang.Object r2 = r1.f18908s
            monitor-enter(r2)
            java.lang.Object r3 = r1.f18909t     // Catch:{ all -> 0x02e3 }
            java.util.HashSet r3 = (java.util.HashSet) r3     // Catch:{ all -> 0x02e3 }
            r3.remove(r0)     // Catch:{ all -> 0x02e3 }
            java.lang.Object r0 = r1.f18909t     // Catch:{ all -> 0x02e3 }
            java.util.HashSet r0 = (java.util.HashSet) r0     // Catch:{ all -> 0x02e3 }
            boolean r0 = r0.isEmpty()     // Catch:{ all -> 0x02e3 }
            if (r0 == 0) goto L_0x02e5
            java.lang.Object r0 = r1.f18910u     // Catch:{ all -> 0x02e3 }
            M4.k0 r0 = (M4.k0) r0     // Catch:{ all -> 0x02e3 }
            java.util.HashSet r3 = new java.util.HashSet     // Catch:{ all -> 0x02e3 }
            r3.<init>()     // Catch:{ all -> 0x02e3 }
            r1.f18909t = r3     // Catch:{ all -> 0x02e3 }
            goto L_0x02e6
        L_0x02e3:
            r0 = move-exception
            goto L_0x02f3
        L_0x02e5:
            r0 = 0
        L_0x02e6:
            monitor-exit(r2)     // Catch:{ all -> 0x02e3 }
            if (r0 == 0) goto L_0x02f2
            java.lang.Object r1 = r1.f18911v
            O4.Q0 r1 = (O4.Q0) r1
            O4.K r1 = r1.f3845H
            r1.d(r0)
        L_0x02f2:
            return
        L_0x02f3:
            monitor-exit(r2)     // Catch:{ all -> 0x02e3 }
            throw r0
        L_0x02f5:
            java.lang.Object r0 = r8.f642v
            com.google.android.gms.internal.measurement.L r0 = (com.google.android.gms.internal.measurement.L) r0
            java.lang.Object r1 = r8.f641u
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Object r2 = r8.f639s
            java.lang.String r2 = (java.lang.String) r2
            java.lang.Object r3 = r8.f643w
            B2.C1 r3 = (B2.C1) r3
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            B2.K r5 = r3.f589v     // Catch:{ RemoteException -> 0x0329 }
            if (r5 != 0) goto L_0x032b
            java.lang.Object r5 = r3.f768s     // Catch:{ RemoteException -> 0x0329 }
            B2.z0 r5 = (B2.C0088z0) r5     // Catch:{ RemoteException -> 0x0329 }
            B2.Z r6 = r5.f1414w     // Catch:{ RemoteException -> 0x0329 }
            B2.C0088z0.l(r6)     // Catch:{ RemoteException -> 0x0329 }
            B2.X r6 = r6.f910x     // Catch:{ RemoteException -> 0x0329 }
            java.lang.String r7 = "Failed to get conditional properties; not connected to service"
            r6.h(r2, r1, r7)     // Catch:{ RemoteException -> 0x0329 }
            B2.f2 r1 = r5.f1417z
        L_0x0320:
            B2.C0088z0.j(r1)
            r1.e0(r0, r4)
            goto L_0x0352
        L_0x0327:
            r1 = move-exception
            goto L_0x0353
        L_0x0329:
            r5 = move-exception
            goto L_0x033b
        L_0x032b:
            java.lang.Object r6 = r8.f640t     // Catch:{ RemoteException -> 0x0329 }
            B2.h2 r6 = (B2.h2) r6     // Catch:{ RemoteException -> 0x0329 }
            java.util.List r5 = r5.K3(r2, r1, r6)     // Catch:{ RemoteException -> 0x0329 }
            java.util.ArrayList r4 = B2.f2.f0(r5)     // Catch:{ RemoteException -> 0x0329 }
            r3.E()     // Catch:{ RemoteException -> 0x0329 }
            goto L_0x034b
        L_0x033b:
            java.lang.Object r6 = r3.f768s     // Catch:{ all -> 0x0327 }
            B2.z0 r6 = (B2.C0088z0) r6     // Catch:{ all -> 0x0327 }
            B2.Z r6 = r6.f1414w     // Catch:{ all -> 0x0327 }
            B2.C0088z0.l(r6)     // Catch:{ all -> 0x0327 }
            B2.X r6 = r6.f910x     // Catch:{ all -> 0x0327 }
            java.lang.String r7 = "Failed to get conditional properties; remote exception"
            r6.i(r7, r2, r1, r5)     // Catch:{ all -> 0x0327 }
        L_0x034b:
            java.lang.Object r1 = r3.f768s
            B2.z0 r1 = (B2.C0088z0) r1
            B2.f2 r1 = r1.f1417z
            goto L_0x0320
        L_0x0352:
            return
        L_0x0353:
            java.lang.Object r2 = r3.f768s
            B2.z0 r2 = (B2.C0088z0) r2
            B2.f2 r2 = r2.f1417z
            B2.C0088z0.j(r2)
            r2.e0(r0, r4)
            throw r1
        L_0x0360:
            java.lang.Object r0 = r8.f641u
            java.util.concurrent.atomic.AtomicReference r0 = (java.util.concurrent.atomic.AtomicReference) r0
            monitor-enter(r0)
            r1 = 0
            java.lang.Object r2 = r8.f643w     // Catch:{ RemoteException -> 0x0394 }
            B2.C1 r2 = (B2.C1) r2     // Catch:{ RemoteException -> 0x0394 }
            B2.K r3 = r2.f589v     // Catch:{ RemoteException -> 0x0394 }
            if (r3 != 0) goto L_0x0396
            java.lang.Object r2 = r2.f768s     // Catch:{ RemoteException -> 0x0394 }
            B2.z0 r2 = (B2.C0088z0) r2     // Catch:{ RemoteException -> 0x0394 }
            B2.Z r2 = r2.f1414w     // Catch:{ RemoteException -> 0x0394 }
            B2.C0088z0.l(r2)     // Catch:{ RemoteException -> 0x0394 }
            B2.X r2 = r2.f910x     // Catch:{ RemoteException -> 0x0394 }
            java.lang.String r3 = "(legacy) Failed to get conditional properties; not connected to service"
            java.lang.Object r4 = r8.f639s     // Catch:{ RemoteException -> 0x0394 }
            java.lang.String r4 = (java.lang.String) r4     // Catch:{ RemoteException -> 0x0394 }
            java.lang.Object r5 = r8.f642v     // Catch:{ RemoteException -> 0x0394 }
            java.lang.String r5 = (java.lang.String) r5     // Catch:{ RemoteException -> 0x0394 }
            r2.i(r3, r1, r4, r5)     // Catch:{ RemoteException -> 0x0394 }
            java.util.List r2 = java.util.Collections.EMPTY_LIST     // Catch:{ RemoteException -> 0x0394 }
            r0.set(r2)     // Catch:{ RemoteException -> 0x0394 }
            r0.notify()     // Catch:{ all -> 0x0390 }
            monitor-exit(r0)     // Catch:{ all -> 0x0390 }
            goto L_0x03f1
        L_0x0390:
            r1 = move-exception
            goto L_0x03fa
        L_0x0392:
            r1 = move-exception
            goto L_0x03f2
        L_0x0394:
            r2 = move-exception
            goto L_0x03ca
        L_0x0396:
            boolean r4 = android.text.TextUtils.isEmpty(r1)     // Catch:{ RemoteException -> 0x0394 }
            if (r4 == 0) goto L_0x03b0
            java.lang.Object r4 = r8.f640t     // Catch:{ RemoteException -> 0x0394 }
            B2.h2 r4 = (B2.h2) r4     // Catch:{ RemoteException -> 0x0394 }
            java.lang.Object r5 = r8.f639s     // Catch:{ RemoteException -> 0x0394 }
            java.lang.String r5 = (java.lang.String) r5     // Catch:{ RemoteException -> 0x0394 }
            java.lang.Object r6 = r8.f642v     // Catch:{ RemoteException -> 0x0394 }
            java.lang.String r6 = (java.lang.String) r6     // Catch:{ RemoteException -> 0x0394 }
            java.util.List r3 = r3.K3(r5, r6, r4)     // Catch:{ RemoteException -> 0x0394 }
            r0.set(r3)     // Catch:{ RemoteException -> 0x0394 }
            goto L_0x03bf
        L_0x03b0:
            java.lang.Object r4 = r8.f639s     // Catch:{ RemoteException -> 0x0394 }
            java.lang.String r4 = (java.lang.String) r4     // Catch:{ RemoteException -> 0x0394 }
            java.lang.Object r5 = r8.f642v     // Catch:{ RemoteException -> 0x0394 }
            java.lang.String r5 = (java.lang.String) r5     // Catch:{ RemoteException -> 0x0394 }
            java.util.List r3 = r3.z2(r1, r4, r5)     // Catch:{ RemoteException -> 0x0394 }
            r0.set(r3)     // Catch:{ RemoteException -> 0x0394 }
        L_0x03bf:
            r2.E()     // Catch:{ RemoteException -> 0x0394 }
            java.lang.Object r1 = r8.f641u     // Catch:{ all -> 0x0390 }
            java.util.concurrent.atomic.AtomicReference r1 = (java.util.concurrent.atomic.AtomicReference) r1     // Catch:{ all -> 0x0390 }
        L_0x03c6:
            r1.notify()     // Catch:{ all -> 0x0390 }
            goto L_0x03f0
        L_0x03ca:
            java.lang.Object r3 = r8.f643w     // Catch:{ all -> 0x0392 }
            B2.C1 r3 = (B2.C1) r3     // Catch:{ all -> 0x0392 }
            java.lang.Object r3 = r3.f768s     // Catch:{ all -> 0x0392 }
            B2.z0 r3 = (B2.C0088z0) r3     // Catch:{ all -> 0x0392 }
            B2.Z r3 = r3.f1414w     // Catch:{ all -> 0x0392 }
            B2.C0088z0.l(r3)     // Catch:{ all -> 0x0392 }
            B2.X r3 = r3.f910x     // Catch:{ all -> 0x0392 }
            java.lang.String r4 = "(legacy) Failed to get conditional properties; remote exception"
            java.lang.Object r5 = r8.f639s     // Catch:{ all -> 0x0392 }
            java.lang.String r5 = (java.lang.String) r5     // Catch:{ all -> 0x0392 }
            r3.i(r4, r1, r5, r2)     // Catch:{ all -> 0x0392 }
            java.lang.Object r1 = r8.f641u     // Catch:{ all -> 0x0392 }
            java.util.concurrent.atomic.AtomicReference r1 = (java.util.concurrent.atomic.AtomicReference) r1     // Catch:{ all -> 0x0392 }
            java.util.List r2 = java.util.Collections.EMPTY_LIST     // Catch:{ all -> 0x0392 }
            r1.set(r2)     // Catch:{ all -> 0x0392 }
            java.lang.Object r1 = r8.f641u     // Catch:{ all -> 0x0390 }
            java.util.concurrent.atomic.AtomicReference r1 = (java.util.concurrent.atomic.AtomicReference) r1     // Catch:{ all -> 0x0390 }
            goto L_0x03c6
        L_0x03f0:
            monitor-exit(r0)     // Catch:{ all -> 0x0390 }
        L_0x03f1:
            return
        L_0x03f2:
            java.lang.Object r2 = r8.f641u     // Catch:{ all -> 0x0390 }
            java.util.concurrent.atomic.AtomicReference r2 = (java.util.concurrent.atomic.AtomicReference) r2     // Catch:{ all -> 0x0390 }
            r2.notify()     // Catch:{ all -> 0x0390 }
            throw r1     // Catch:{ all -> 0x0390 }
        L_0x03fa:
            monitor-exit(r0)     // Catch:{ all -> 0x0390 }
            throw r1
        L_0x03fc:
            java.lang.Object r0 = r8.f643w
            B2.M r0 = (B2.M) r0
            java.lang.Object r1 = r8.f641u
            B2.I0 r1 = (B2.I0) r1
            B2.Z1 r1 = r1.f761r
            r1.A()
            java.lang.Object r2 = r8.f640t
            B2.h2 r2 = (B2.h2) r2
            java.lang.Object r3 = r8.f642v
            android.os.Bundle r3 = (android.os.Bundle) r3
            java.util.List r2 = r1.b0(r2, r3)
            r0.V2(r2)     // Catch:{ RemoteException -> 0x0419 }
            goto L_0x0429
        L_0x0419:
            r0 = move-exception
            B2.Z r1 = r1.a()
            B2.X r1 = r1.f910x
            java.lang.Object r2 = r8.f639s
            java.lang.String r2 = (java.lang.String) r2
            java.lang.String r3 = "Failed to return trigger URIs for app"
            r1.h(r2, r0, r3)
        L_0x0429:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: B2.G0.run():void");
    }

    public /* synthetic */ G0(u uVar, Throwable th, Qr qr, String str, C2940c cVar) {
        this.f638r = 5;
        this.f641u = uVar;
        this.f640t = th;
        this.f642v = qr;
        this.f639s = str;
        this.f643w = cVar;
    }

    public /* synthetic */ G0(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, int i6) {
        this.f638r = i6;
        this.f641u = obj;
        this.f640t = obj2;
        this.f642v = obj3;
        this.f643w = obj4;
        this.f639s = obj5;
    }

    public /* synthetic */ G0(Object obj, String str, String str2, Object obj2, Object obj3, int i6) {
        this.f638r = i6;
        this.f639s = str;
        this.f641u = str2;
        this.f640t = obj2;
        this.f642v = obj3;
        this.f643w = obj;
    }

    public G0(C1 c12, AtomicReference atomicReference, String str, String str2, h2 h2Var) {
        this.f638r = 1;
        this.f641u = atomicReference;
        this.f639s = str;
        this.f642v = str2;
        this.f640t = h2Var;
        this.f643w = c12;
    }

    public G0(F0 f02, Collection collection, K1 k12, Future future, Future future2) {
        this.f638r = 3;
        this.f639s = f02;
        this.f641u = collection;
        this.f640t = k12;
        this.f642v = future;
        this.f643w = future2;
    }
}
