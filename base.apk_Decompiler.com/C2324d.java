package h2;

import V4.i;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.util.SparseIntArray;
import com.google.android.gms.common.api.GoogleApiActivity;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.internal.ads.C1440mt;
import f2.C2267b;
import f2.e;
import g2.C2305f;
import i2.C2347k;
import i2.C2348l;
import i2.C2349m;
import i2.J;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import k2.C2379b;
import m2.b;
import o2.C2502a;
import s.f;
import t2.c;

/* renamed from: h2.d  reason: case insensitive filesystem */
public final class C2324d implements Handler.Callback {

    /* renamed from: F  reason: collision with root package name */
    public static final Status f19698F = new Status(4, "Sign-out occurred while this API call was in progress.", (PendingIntent) null, (C2267b) null);

    /* renamed from: G  reason: collision with root package name */
    public static final Status f19699G = new Status(4, "The user must be signed in to make this API call.", (PendingIntent) null, (C2267b) null);

    /* renamed from: H  reason: collision with root package name */
    public static final Object f19700H = new Object();
    public static C2324d I;

    /* renamed from: A  reason: collision with root package name */
    public final ConcurrentHashMap f19701A;

    /* renamed from: B  reason: collision with root package name */
    public final f f19702B;

    /* renamed from: C  reason: collision with root package name */
    public final f f19703C;

    /* renamed from: D  reason: collision with root package name */
    public final C1440mt f19704D;
    public volatile boolean E;

    /* renamed from: r  reason: collision with root package name */
    public long f19705r = 10000;

    /* renamed from: s  reason: collision with root package name */
    public boolean f19706s = false;

    /* renamed from: t  reason: collision with root package name */
    public C2349m f19707t;

    /* renamed from: u  reason: collision with root package name */
    public C2379b f19708u;

    /* renamed from: v  reason: collision with root package name */
    public final Context f19709v;

    /* renamed from: w  reason: collision with root package name */
    public final e f19710w;

    /* renamed from: x  reason: collision with root package name */
    public final i f19711x;

    /* renamed from: y  reason: collision with root package name */
    public final AtomicInteger f19712y;

    /* renamed from: z  reason: collision with root package name */
    public final AtomicInteger f19713z;

    public C2324d(Context context, Looper looper) {
        e eVar = e.f19413d;
        boolean z3 = true;
        this.f19712y = new AtomicInteger(1);
        this.f19713z = new AtomicInteger(0);
        this.f19701A = new ConcurrentHashMap(5, 0.75f, 1);
        this.f19702B = new f(0);
        this.f19703C = new f(0);
        this.E = true;
        this.f19709v = context;
        C1440mt mtVar = new C1440mt(looper, (Handler.Callback) this, 2);
        Looper.getMainLooper();
        this.f19704D = mtVar;
        this.f19710w = eVar;
        this.f19711x = new i(19);
        PackageManager packageManager = context.getPackageManager();
        if (b.f20541g == null) {
            b.f20541g = Boolean.valueOf((!b.h() || !packageManager.hasSystemFeature("android.hardware.type.automotive")) ? false : z3);
        }
        if (b.f20541g.booleanValue()) {
            this.E = false;
        }
        mtVar.sendMessage(mtVar.obtainMessage(6));
    }

    public static Status c(C2321a aVar, C2267b bVar) {
        String valueOf = String.valueOf(bVar);
        return new Status(17, "API: " + ((String) aVar.f19690b.f6148t) + " is not available on this device. Connection failed with: " + valueOf, bVar.f19404t, bVar);
    }

    public static C2324d e(Context context) {
        C2324d dVar;
        HandlerThread handlerThread;
        synchronized (f19700H) {
            if (I == null) {
                synchronized (J.f19826g) {
                    try {
                        handlerThread = J.f19828i;
                        if (handlerThread == null) {
                            HandlerThread handlerThread2 = new HandlerThread("GoogleApiHandler", 9);
                            J.f19828i = handlerThread2;
                            handlerThread2.start();
                            handlerThread = J.f19828i;
                        }
                    } catch (Throwable th) {
                        while (true) {
                            throw th;
                        }
                    }
                }
                Looper looper = handlerThread.getLooper();
                Context applicationContext = context.getApplicationContext();
                Object obj = e.f19412c;
                I = new C2324d(applicationContext, looper);
            }
            dVar = I;
        }
        return dVar;
    }

    public final boolean a() {
        if (this.f19706s) {
            return false;
        }
        C2348l lVar = (C2348l) C2347k.b().f19894r;
        if (lVar != null && !lVar.f19896s) {
            return false;
        }
        int i6 = ((SparseIntArray) this.f19711x.f6147s).get(203400000, -1);
        if (i6 == -1 || i6 == 0) {
            return true;
        }
        return false;
    }

    public final boolean b(C2267b bVar, int i6) {
        boolean z3;
        e eVar = this.f19710w;
        eVar.getClass();
        Context context = this.f19709v;
        if (!C2502a.g(context)) {
            int i7 = bVar.f19403s;
            PendingIntent pendingIntent = bVar.f19404t;
            if (i7 == 0 || pendingIntent == null) {
                z3 = false;
            } else {
                z3 = true;
            }
            if (!z3) {
                pendingIntent = null;
                Intent b6 = eVar.b(i7, context, (String) null);
                if (b6 != null) {
                    pendingIntent = PendingIntent.getActivity(context, 0, b6, 201326592);
                }
            }
            if (pendingIntent != null) {
                int i8 = GoogleApiActivity.f8681s;
                Intent intent = new Intent(context, GoogleApiActivity.class);
                intent.putExtra("pending_intent", pendingIntent);
                intent.putExtra("failing_client_id", i6);
                intent.putExtra("notify_manager", true);
                eVar.g(context, i7, PendingIntent.getActivity(context, 0, intent, c.f21526a | 134217728));
                return true;
            }
        }
        return false;
    }

    public final C2331k d(C2305f fVar) {
        ConcurrentHashMap concurrentHashMap = this.f19701A;
        C2321a aVar = fVar.f19616v;
        C2331k kVar = (C2331k) concurrentHashMap.get(aVar);
        if (kVar == null) {
            kVar = new C2331k(this, fVar);
            concurrentHashMap.put(aVar, kVar);
        }
        if (kVar.f19720s.m()) {
            this.f19703C.add(aVar);
        }
        kVar.j();
        return kVar;
    }

    public final void f(C2267b bVar, int i6) {
        if (!b(bVar, i6)) {
            C1440mt mtVar = this.f19704D;
            mtVar.sendMessage(mtVar.obtainMessage(5, i6, 0, bVar));
        }
    }

    /* JADX WARNING: type inference failed for: r2v58, types: [k2.b, g2.f] */
    /* JADX WARNING: type inference failed for: r9v4, types: [k2.b, g2.f] */
    /* JADX WARNING: type inference failed for: r2v74, types: [k2.b, g2.f] */
    /* JADX WARNING: Removed duplicated region for block: B:157:0x0311  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean handleMessage(android.os.Message r18) {
        /*
            r17 = this;
            r0 = r17
            r1 = r18
            int r2 = r1.what
            com.google.android.gms.internal.ads.mt r3 = r0.f19704D
            java.util.concurrent.ConcurrentHashMap r4 = r0.f19701A
            V4.i r5 = k2.C2379b.f20260z
            i2.n r6 = i2.n.f19902c
            android.content.Context r7 = r0.f19709v
            r8 = 300000(0x493e0, double:1.482197E-318)
            java.lang.String r10 = "GoogleApiManager"
            r11 = 17
            r12 = 0
            r13 = 0
            r14 = 1
            switch(r2) {
                case 1: goto L_0x03dc;
                case 2: goto L_0x03d5;
                case 3: goto L_0x03b4;
                case 4: goto L_0x037d;
                case 5: goto L_0x0315;
                case 6: goto L_0x0294;
                case 7: goto L_0x028c;
                case 8: goto L_0x037d;
                case 9: goto L_0x026d;
                case 10: goto L_0x0247;
                case 11: goto L_0x01ea;
                case 12: goto L_0x01a6;
                case 13: goto L_0x037d;
                case 14: goto L_0x019f;
                case 15: goto L_0x016d;
                case 16: goto L_0x00ef;
                case 17: goto L_0x00cc;
                case 18: goto L_0x0032;
                case 19: goto L_0x002f;
                default: goto L_0x001d;
            }
        L_0x001d:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r3 = "Unknown message id: "
            r1.<init>(r3)
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            android.util.Log.w(r10, r1)
            return r12
        L_0x002f:
            r0.f19706s = r12
            return r14
        L_0x0032:
            java.lang.Object r1 = r1.obj
            h2.p r1 = (h2.p) r1
            long r8 = r1.f19738c
            r15 = 0
            int r2 = (r8 > r15 ? 1 : (r8 == r15 ? 0 : -1))
            i2.j r4 = r1.f19736a
            int r8 = r1.f19737b
            if (r2 != 0) goto L_0x0062
            i2.m r1 = new i2.m
            i2.j[] r2 = new i2.C2346j[]{r4}
            java.util.List r2 = java.util.Arrays.asList(r2)
            r1.<init>(r8, r2)
            k2.b r2 = r0.f19708u
            if (r2 != 0) goto L_0x005c
            k2.b r2 = new k2.b
            g2.e r3 = g2.C2304e.f19610b
            r2.<init>(r7, r5, r6, r3)
            r0.f19708u = r2
        L_0x005c:
            k2.b r2 = r0.f19708u
            r2.c(r1)
            return r14
        L_0x0062:
            i2.m r2 = r0.f19707t
            if (r2 == 0) goto L_0x00af
            java.util.List r9 = r2.f19901s
            int r2 = r2.f19900r
            if (r2 != r8) goto L_0x008a
            if (r9 == 0) goto L_0x0077
            int r2 = r9.size()
            int r9 = r1.f19739d
            if (r2 < r9) goto L_0x0077
            goto L_0x008a
        L_0x0077:
            i2.m r2 = r0.f19707t
            java.util.List r5 = r2.f19901s
            if (r5 != 0) goto L_0x0084
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            r2.f19901s = r5
        L_0x0084:
            java.util.List r2 = r2.f19901s
            r2.add(r4)
            goto L_0x00af
        L_0x008a:
            r3.removeMessages(r11)
            i2.m r2 = r0.f19707t
            if (r2 == 0) goto L_0x00af
            int r9 = r2.f19900r
            if (r9 > 0) goto L_0x009b
            boolean r9 = r0.a()
            if (r9 == 0) goto L_0x00ad
        L_0x009b:
            k2.b r9 = r0.f19708u
            if (r9 != 0) goto L_0x00a8
            k2.b r9 = new k2.b
            g2.e r10 = g2.C2304e.f19610b
            r9.<init>(r7, r5, r6, r10)
            r0.f19708u = r9
        L_0x00a8:
            k2.b r5 = r0.f19708u
            r5.c(r2)
        L_0x00ad:
            r0.f19707t = r13
        L_0x00af:
            i2.m r2 = r0.f19707t
            if (r2 != 0) goto L_0x040e
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            r2.add(r4)
            i2.m r4 = new i2.m
            r4.<init>(r8, r2)
            r0.f19707t = r4
            android.os.Message r2 = r3.obtainMessage(r11)
            long r4 = r1.f19738c
            r3.sendMessageDelayed(r2, r4)
            return r14
        L_0x00cc:
            i2.m r1 = r0.f19707t
            if (r1 == 0) goto L_0x040e
            int r2 = r1.f19900r
            if (r2 > 0) goto L_0x00da
            boolean r2 = r0.a()
            if (r2 == 0) goto L_0x00ec
        L_0x00da:
            k2.b r2 = r0.f19708u
            if (r2 != 0) goto L_0x00e7
            k2.b r2 = new k2.b
            g2.e r3 = g2.C2304e.f19610b
            r2.<init>(r7, r5, r6, r3)
            r0.f19708u = r2
        L_0x00e7:
            k2.b r2 = r0.f19708u
            r2.c(r1)
        L_0x00ec:
            r0.f19707t = r13
            return r14
        L_0x00ef:
            java.lang.Object r1 = r1.obj
            h2.l r1 = (h2.C2332l) r1
            h2.a r2 = r1.f19728a
            boolean r2 = r4.containsKey(r2)
            if (r2 == 0) goto L_0x040e
            h2.a r2 = r1.f19728a
            java.lang.Object r2 = r4.get(r2)
            h2.k r2 = (h2.C2331k) r2
            java.util.ArrayList r3 = r2.f19715A
            boolean r3 = r3.remove(r1)
            if (r3 == 0) goto L_0x040e
            h2.d r3 = r2.f19718D
            com.google.android.gms.internal.ads.mt r4 = r3.f19704D
            r5 = 15
            r4.removeMessages(r5, r1)
            com.google.android.gms.internal.ads.mt r3 = r3.f19704D
            r4 = 16
            r3.removeMessages(r4, r1)
            java.util.LinkedList r3 = r2.f19719r
            java.util.ArrayList r4 = new java.util.ArrayList
            int r5 = r3.size()
            r4.<init>(r5)
            java.util.Iterator r5 = r3.iterator()
        L_0x012a:
            boolean r6 = r5.hasNext()
            f2.d r7 = r1.f19729b
            if (r6 == 0) goto L_0x0154
            java.lang.Object r6 = r5.next()
            h2.n r6 = (h2.n) r6
            if (r6 == 0) goto L_0x012a
            f2.d[] r8 = r6.b(r2)
            if (r8 == 0) goto L_0x012a
            int r9 = r8.length
            r10 = r12
        L_0x0142:
            if (r10 >= r9) goto L_0x012a
            r11 = r8[r10]
            boolean r11 = i2.y.l(r11, r7)
            if (r11 == 0) goto L_0x0152
            if (r10 < 0) goto L_0x012a
            r4.add(r6)
            goto L_0x012a
        L_0x0152:
            int r10 = r10 + r14
            goto L_0x0142
        L_0x0154:
            int r1 = r4.size()
        L_0x0158:
            if (r12 >= r1) goto L_0x040e
            java.lang.Object r2 = r4.get(r12)
            h2.n r2 = (h2.n) r2
            r3.remove(r2)
            g2.k r5 = new g2.k
            r5.<init>(r7)
            r2.d(r5)
            int r12 = r12 + r14
            goto L_0x0158
        L_0x016d:
            java.lang.Object r1 = r1.obj
            h2.l r1 = (h2.C2332l) r1
            h2.a r2 = r1.f19728a
            boolean r2 = r4.containsKey(r2)
            if (r2 == 0) goto L_0x040e
            h2.a r2 = r1.f19728a
            java.lang.Object r2 = r4.get(r2)
            h2.k r2 = (h2.C2331k) r2
            java.util.ArrayList r3 = r2.f19715A
            boolean r1 = r3.contains(r1)
            if (r1 != 0) goto L_0x018b
            goto L_0x040e
        L_0x018b:
            boolean r1 = r2.f19727z
            if (r1 != 0) goto L_0x040e
            g2.c r1 = r2.f19720s
            boolean r1 = r1.a()
            if (r1 != 0) goto L_0x019b
            r2.j()
            return r14
        L_0x019b:
            r2.d()
            return r14
        L_0x019f:
            java.lang.Object r1 = r1.obj
            java.lang.ClassCastException r1 = androidx.fragment.app.C0564w.l(r1)
            throw r1
        L_0x01a6:
            java.lang.Object r2 = r1.obj
            boolean r2 = r4.containsKey(r2)
            if (r2 == 0) goto L_0x040e
            java.lang.Object r1 = r1.obj
            java.lang.Object r1 = r4.get(r1)
            h2.k r1 = (h2.C2331k) r1
            h2.d r2 = r1.f19718D
            com.google.android.gms.internal.ads.mt r2 = r2.f19704D
            i2.y.c(r2)
            g2.c r2 = r1.f19720s
            boolean r3 = r2.a()
            if (r3 == 0) goto L_0x01e9
            java.util.HashMap r3 = r1.f19724w
            boolean r3 = r3.isEmpty()
            if (r3 == 0) goto L_0x01e9
            X2.b r3 = r1.f19722u
            java.util.Map r4 = r3.f6654a
            boolean r4 = r4.isEmpty()
            if (r4 == 0) goto L_0x01e6
            java.util.Map r3 = r3.f6655b
            boolean r3 = r3.isEmpty()
            if (r3 != 0) goto L_0x01e0
            goto L_0x01e6
        L_0x01e0:
            java.lang.String r1 = "Timing out service connection."
            r2.c(r1)
            return r14
        L_0x01e6:
            r1.g()
        L_0x01e9:
            return r14
        L_0x01ea:
            java.lang.Object r2 = r1.obj
            boolean r2 = r4.containsKey(r2)
            if (r2 == 0) goto L_0x040e
            java.lang.Object r1 = r1.obj
            java.lang.Object r1 = r4.get(r1)
            h2.k r1 = (h2.C2331k) r1
            h2.d r2 = r1.f19718D
            com.google.android.gms.internal.ads.mt r3 = r2.f19704D
            i2.y.c(r3)
            boolean r3 = r1.f19727z
            if (r3 == 0) goto L_0x040e
            if (r3 == 0) goto L_0x021b
            h2.d r3 = r1.f19718D
            com.google.android.gms.internal.ads.mt r4 = r3.f19704D
            r5 = 11
            h2.a r6 = r1.f19721t
            r4.removeMessages(r5, r6)
            com.google.android.gms.internal.ads.mt r3 = r3.f19704D
            r4 = 9
            r3.removeMessages(r4, r6)
            r1.f19727z = r12
        L_0x021b:
            int r3 = f2.f.f19414a
            android.content.Context r4 = r2.f19709v
            f2.e r2 = r2.f19710w
            int r2 = r2.c(r4, r3)
            r3 = 18
            if (r2 != r3) goto L_0x0233
            com.google.android.gms.common.api.Status r2 = new com.google.android.gms.common.api.Status
            r3 = 21
            java.lang.String r4 = "Connection timed out waiting for Google Play services update to complete."
            r2.<init>(r3, r4, r13, r13)
            goto L_0x023c
        L_0x0233:
            com.google.android.gms.common.api.Status r2 = new com.google.android.gms.common.api.Status
            r3 = 22
            java.lang.String r4 = "API failed to connect while resuming due to an unknown error."
            r2.<init>(r3, r4, r13, r13)
        L_0x023c:
            r1.b(r2)
            g2.c r1 = r1.f19720s
            java.lang.String r2 = "Timing out connection while resuming."
            r1.c(r2)
            return r14
        L_0x0247:
            s.f r1 = r0.f19703C
            r1.getClass()
            s.a r2 = new s.a
            r2.<init>((s.f) r1)
        L_0x0251:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L_0x0269
            java.lang.Object r3 = r2.next()
            h2.a r3 = (h2.C2321a) r3
            java.lang.Object r3 = r4.remove(r3)
            h2.k r3 = (h2.C2331k) r3
            if (r3 == 0) goto L_0x0251
            r3.n()
            goto L_0x0251
        L_0x0269:
            r1.clear()
            return r14
        L_0x026d:
            java.lang.Object r2 = r1.obj
            boolean r2 = r4.containsKey(r2)
            if (r2 == 0) goto L_0x040e
            java.lang.Object r1 = r1.obj
            java.lang.Object r1 = r4.get(r1)
            h2.k r1 = (h2.C2331k) r1
            h2.d r2 = r1.f19718D
            com.google.android.gms.internal.ads.mt r2 = r2.f19704D
            i2.y.c(r2)
            boolean r2 = r1.f19727z
            if (r2 == 0) goto L_0x040e
            r1.j()
            return r14
        L_0x028c:
            java.lang.Object r1 = r1.obj
            g2.f r1 = (g2.C2305f) r1
            r0.d(r1)
            return r14
        L_0x0294:
            android.content.Context r1 = r7.getApplicationContext()
            boolean r1 = r1 instanceof android.app.Application
            if (r1 == 0) goto L_0x040e
            android.content.Context r1 = r7.getApplicationContext()
            android.app.Application r1 = (android.app.Application) r1
            h2.C2323c.b(r1)
            h2.c r1 = h2.C2323c.f19693v
            h2.j r2 = new h2.j
            r2.<init>(r0)
            r1.a(r2)
            java.util.concurrent.atomic.AtomicBoolean r2 = r1.f19695s
            boolean r3 = r2.get()
            java.util.concurrent.atomic.AtomicBoolean r1 = r1.f19694r
            if (r3 != 0) goto L_0x030b
            java.lang.Boolean r3 = m2.b.f20544k
            if (r3 != 0) goto L_0x02eb
            int r3 = android.os.Build.VERSION.SDK_INT
            r4 = 28
            if (r3 < r4) goto L_0x02cc
            boolean r3 = android.os.Process.isIsolated()
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)
            goto L_0x02e9
        L_0x02cc:
            java.lang.Class<android.os.Process> r3 = android.os.Process.class
            u3.i[] r4 = new u3.C2694i[r12]     // Catch:{ ReflectiveOperationException -> 0x02e7 }
            java.lang.String r5 = "isIsolated"
            java.lang.Object r3 = w4.C2801C.E(r3, r5, r4)     // Catch:{ ReflectiveOperationException -> 0x02e7 }
            java.lang.Object[] r4 = new java.lang.Object[r12]     // Catch:{ ReflectiveOperationException -> 0x02e7 }
            if (r3 == 0) goto L_0x02dd
            java.lang.Boolean r3 = (java.lang.Boolean) r3     // Catch:{ ReflectiveOperationException -> 0x02e7 }
            goto L_0x02e9
        L_0x02dd:
            H0.c r3 = new H0.c     // Catch:{ ReflectiveOperationException -> 0x02e7 }
            java.lang.String r4 = q2.C2600e.o(r4)     // Catch:{ ReflectiveOperationException -> 0x02e7 }
            r3.<init>(r4)     // Catch:{ ReflectiveOperationException -> 0x02e7 }
            throw r3     // Catch:{ ReflectiveOperationException -> 0x02e7 }
        L_0x02e7:
            java.lang.Boolean r3 = java.lang.Boolean.FALSE
        L_0x02e9:
            m2.b.f20544k = r3
        L_0x02eb:
            boolean r3 = r3.booleanValue()
            if (r3 != 0) goto L_0x0309
            android.app.ActivityManager$RunningAppProcessInfo r3 = new android.app.ActivityManager$RunningAppProcessInfo
            r3.<init>()
            android.app.ActivityManager.getMyMemoryState(r3)
            boolean r2 = r2.getAndSet(r14)
            if (r2 != 0) goto L_0x030b
            int r2 = r3.importance
            r3 = 100
            if (r2 <= r3) goto L_0x030b
            r1.set(r14)
            goto L_0x030b
        L_0x0309:
            r1 = r14
            goto L_0x030f
        L_0x030b:
            boolean r1 = r1.get()
        L_0x030f:
            if (r1 != 0) goto L_0x040e
            r0.f19705r = r8
            goto L_0x040e
        L_0x0315:
            int r2 = r1.arg1
            java.lang.Object r1 = r1.obj
            f2.b r1 = (f2.C2267b) r1
            java.util.Collection r3 = r4.values()
            java.util.Iterator r3 = r3.iterator()
        L_0x0323:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L_0x0334
            java.lang.Object r4 = r3.next()
            h2.k r4 = (h2.C2331k) r4
            int r5 = r4.f19725x
            if (r5 != r2) goto L_0x0323
            goto L_0x0335
        L_0x0334:
            r4 = r13
        L_0x0335:
            if (r4 == 0) goto L_0x036c
            int r2 = r1.f19403s
            r3 = 13
            if (r2 != r3) goto L_0x0362
            com.google.android.gms.common.api.Status r3 = new com.google.android.gms.common.api.Status
            f2.e r5 = r0.f19710w
            r5.getClass()
            java.util.concurrent.atomic.AtomicBoolean r5 = f2.i.f19416a
            java.lang.String r2 = f2.C2267b.b(r2)
            java.lang.String r5 = "Error resolution was canceled by the user, original error message: "
            java.lang.String r6 = ": "
            java.lang.StringBuilder r2 = androidx.fragment.app.C0564w.n(r5, r2, r6)
            java.lang.String r1 = r1.f19405u
            r2.append(r1)
            java.lang.String r1 = r2.toString()
            r3.<init>(r11, r1, r13, r13)
            r4.b(r3)
            return r14
        L_0x0362:
            h2.a r2 = r4.f19721t
            com.google.android.gms.common.api.Status r1 = c(r2, r1)
            r4.b(r1)
            return r14
        L_0x036c:
            java.lang.String r1 = "Could not find API instance "
            java.lang.String r3 = " while trying to fail enqueued calls."
            java.lang.String r1 = A.d.h(r2, r1, r3)
            java.lang.Exception r2 = new java.lang.Exception
            r2.<init>()
            android.util.Log.wtf(r10, r1, r2)
            return r14
        L_0x037d:
            java.lang.Object r1 = r1.obj
            h2.q r1 = (h2.q) r1
            g2.f r2 = r1.f19742c
            h2.a r2 = r2.f19616v
            java.lang.Object r2 = r4.get(r2)
            h2.k r2 = (h2.C2331k) r2
            if (r2 != 0) goto L_0x0393
            g2.f r2 = r1.f19742c
            h2.k r2 = r0.d(r2)
        L_0x0393:
            g2.c r3 = r2.f19720s
            boolean r3 = r3.m()
            h2.s r4 = r1.f19740a
            if (r3 == 0) goto L_0x03b0
            java.util.concurrent.atomic.AtomicInteger r3 = r0.f19713z
            int r3 = r3.get()
            int r1 = r1.f19741b
            if (r3 == r1) goto L_0x03b0
            com.google.android.gms.common.api.Status r1 = f19698F
            r4.c(r1)
            r2.n()
            return r14
        L_0x03b0:
            r2.k(r4)
            return r14
        L_0x03b4:
            java.util.Collection r1 = r4.values()
            java.util.Iterator r1 = r1.iterator()
        L_0x03bc:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L_0x040e
            java.lang.Object r2 = r1.next()
            h2.k r2 = (h2.C2331k) r2
            h2.d r3 = r2.f19718D
            com.google.android.gms.internal.ads.mt r3 = r3.f19704D
            i2.y.c(r3)
            r2.f19716B = r13
            r2.j()
            goto L_0x03bc
        L_0x03d5:
            java.lang.Object r1 = r1.obj
            java.lang.ClassCastException r1 = androidx.fragment.app.C0564w.l(r1)
            throw r1
        L_0x03dc:
            java.lang.Object r1 = r1.obj
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            if (r14 == r1) goto L_0x03e7
            goto L_0x03e9
        L_0x03e7:
            r8 = 10000(0x2710, double:4.9407E-320)
        L_0x03e9:
            r0.f19705r = r8
            r1 = 12
            r3.removeMessages(r1)
            java.util.Set r2 = r4.keySet()
            java.util.Iterator r2 = r2.iterator()
        L_0x03f8:
            boolean r4 = r2.hasNext()
            if (r4 == 0) goto L_0x040e
            java.lang.Object r4 = r2.next()
            h2.a r4 = (h2.C2321a) r4
            android.os.Message r4 = r3.obtainMessage(r1, r4)
            long r5 = r0.f19705r
            r3.sendMessageDelayed(r4, r5)
            goto L_0x03f8
        L_0x040e:
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: h2.C2324d.handleMessage(android.os.Message):boolean");
    }
}
