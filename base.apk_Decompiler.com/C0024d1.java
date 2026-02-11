package B2;

import A1.e;
import android.app.Activity;
import android.app.Application;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.internal.measurement.C2089o0;
import com.google.android.gms.internal.measurement.W;
import com.google.android.gms.internal.measurement.X;
import f3.C2274g;
import io.flutter.plugins.firebase.analytics.Constants;
import j3.b;
import j3.c;
import java.util.ArrayDeque;
import java.util.Objects;
import k3.C2381a;
import w4.C2801C;

/* renamed from: B2.d1  reason: case insensitive filesystem */
public final class C0024d1 implements Application.ActivityLifecycleCallbacks {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f1017r;

    /* renamed from: s  reason: collision with root package name */
    public final Object f1018s;

    public C0024d1(C0033g1 g1Var) {
        this.f1017r = 0;
        this.f1018s = g1Var;
    }

    public void a(Intent intent) {
        boolean z3;
        Bundle bundle = null;
        try {
            Bundle extras = intent.getExtras();
            if (extras != null) {
                String string = extras.getString("google.message_id");
                if (string == null) {
                    string = extras.getString("message_id");
                }
                if (!TextUtils.isEmpty(string)) {
                    ArrayDeque arrayDeque = (ArrayDeque) this.f1018s;
                    if (!arrayDeque.contains(string)) {
                        arrayDeque.add(string);
                    } else {
                        return;
                    }
                }
                bundle = extras.getBundle("gcm.n.analytics_data");
            }
        } catch (RuntimeException e4) {
            Log.w("FirebaseMessaging", "Failed trying to get analytics data from Intent extras.", e4);
        }
        if (bundle == null) {
            z3 = false;
        } else {
            z3 = "1".equals(bundle.getString("google.c.a.e"));
        }
        if (z3) {
            if (bundle != null) {
                if ("1".equals(bundle.getString("google.c.a.tc"))) {
                    b bVar = (b) C2274g.e().c(b.class);
                    if (Log.isLoggable("FirebaseMessaging", 3)) {
                        Log.d("FirebaseMessaging", "Received event with track-conversion=true. Setting user property and reengagement event");
                    }
                    if (bVar != null) {
                        String string2 = bundle.getString("google.c.a.c_id");
                        c cVar = (c) bVar;
                        if (C2381a.a("fcm") && C2381a.c("fcm", "_ln")) {
                            C2089o0 o0Var = (C2089o0) cVar.f20229a.f3354r;
                            o0Var.getClass();
                            o0Var.c(new X(o0Var, "fcm", "_ln", (Object) string2, true));
                        }
                        Bundle bundle2 = new Bundle();
                        bundle2.putString("source", "Firebase");
                        bundle2.putString("medium", "notification");
                        bundle2.putString("campaign", string2);
                        cVar.a("fcm", "_cmp", bundle2);
                    } else {
                        Log.w("FirebaseMessaging", "Unable to set user property for conversion tracking:  analytics library is missing");
                    }
                } else if (Log.isLoggable("FirebaseMessaging", 3)) {
                    Log.d("FirebaseMessaging", "Received event with track-conversion=false. Do not set user property");
                }
            }
            C2801C.y(bundle, "_no");
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:21:0x0049 A[Catch:{ RuntimeException -> 0x002b, all -> 0x0028 }] */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x0083 A[Catch:{ RuntimeException -> 0x002b, all -> 0x0028 }] */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x0086 A[Catch:{ RuntimeException -> 0x002b, all -> 0x0028 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void j(com.google.android.gms.internal.measurement.W r9, android.os.Bundle r10) {
        /*
            r8 = this;
            java.lang.Object r0 = r8.f1018s
            r1 = r0
            B2.g1 r1 = (B2.C0033g1) r1
            java.lang.Object r0 = r1.f768s     // Catch:{ RuntimeException -> 0x002b }
            B2.z0 r0 = (B2.C0088z0) r0     // Catch:{ RuntimeException -> 0x002b }
            B2.Z r2 = r0.f1414w     // Catch:{ RuntimeException -> 0x002b }
            B2.C0088z0.l(r2)     // Catch:{ RuntimeException -> 0x002b }
            B2.X r2 = r2.f906F     // Catch:{ RuntimeException -> 0x002b }
            java.lang.String r3 = "onActivityCreated"
            r2.f(r3)     // Catch:{ RuntimeException -> 0x002b }
            android.content.Intent r2 = r9.f18268t     // Catch:{ RuntimeException -> 0x002b }
            if (r2 == 0) goto L_0x0097
            android.net.Uri r3 = r2.getData()     // Catch:{ RuntimeException -> 0x002b }
            if (r3 == 0) goto L_0x002e
            boolean r4 = r3.isHierarchical()     // Catch:{ RuntimeException -> 0x002b }
            if (r4 != 0) goto L_0x0026
            goto L_0x002e
        L_0x0026:
            r5 = r3
            goto L_0x0047
        L_0x0028:
            r0 = move-exception
            goto L_0x00c1
        L_0x002b:
            r0 = move-exception
            goto L_0x00a4
        L_0x002e:
            android.os.Bundle r3 = r2.getExtras()     // Catch:{ RuntimeException -> 0x002b }
            r4 = 0
            if (r3 == 0) goto L_0x0046
            java.lang.String r5 = "com.android.vending.referral_url"
            java.lang.String r3 = r3.getString(r5)     // Catch:{ RuntimeException -> 0x002b }
            boolean r5 = android.text.TextUtils.isEmpty(r3)     // Catch:{ RuntimeException -> 0x002b }
            if (r5 != 0) goto L_0x0046
            android.net.Uri r3 = android.net.Uri.parse(r3)     // Catch:{ RuntimeException -> 0x002b }
            goto L_0x0026
        L_0x0046:
            r5 = r4
        L_0x0047:
            if (r5 == 0) goto L_0x0097
            boolean r3 = r5.isHierarchical()     // Catch:{ RuntimeException -> 0x002b }
            if (r3 != 0) goto L_0x0050
            goto L_0x0097
        L_0x0050:
            B2.f2 r3 = r0.f1417z     // Catch:{ RuntimeException -> 0x002b }
            B2.C0088z0.j(r3)     // Catch:{ RuntimeException -> 0x002b }
            java.lang.String r3 = "android.intent.extra.REFERRER_NAME"
            java.lang.String r2 = r2.getStringExtra(r3)     // Catch:{ RuntimeException -> 0x002b }
            java.lang.String r3 = "android-app://com.google.android.googlequicksearchbox/https/www.google.com"
            boolean r3 = r3.equals(r2)     // Catch:{ RuntimeException -> 0x002b }
            if (r3 != 0) goto L_0x0078
            java.lang.String r3 = "https://www.google.com"
            boolean r3 = r3.equals(r2)     // Catch:{ RuntimeException -> 0x002b }
            if (r3 != 0) goto L_0x0078
            java.lang.String r3 = "android-app://com.google.appcrawler"
            boolean r2 = r3.equals(r2)     // Catch:{ RuntimeException -> 0x002b }
            if (r2 == 0) goto L_0x0074
            goto L_0x0078
        L_0x0074:
            java.lang.String r2 = "auto"
        L_0x0076:
            r6 = r2
            goto L_0x007b
        L_0x0078:
            java.lang.String r2 = "gs"
            goto L_0x0076
        L_0x007b:
            java.lang.String r2 = "referrer"
            java.lang.String r7 = r5.getQueryParameter(r2)     // Catch:{ RuntimeException -> 0x002b }
            if (r10 != 0) goto L_0x0086
            r2 = 1
        L_0x0084:
            r4 = r2
            goto L_0x0088
        L_0x0086:
            r2 = 0
            goto L_0x0084
        L_0x0088:
            B2.v0 r0 = r0.f1415x     // Catch:{ RuntimeException -> 0x002b }
            B2.C0088z0.l(r0)     // Catch:{ RuntimeException -> 0x002b }
            B2.Y0 r2 = new B2.Y0     // Catch:{ RuntimeException -> 0x002b }
            r3 = r8
            r2.<init>((B2.C0024d1) r3, (boolean) r4, (android.net.Uri) r5, (java.lang.String) r6, (java.lang.String) r7)     // Catch:{ RuntimeException -> 0x002b }
            r0.A(r2)     // Catch:{ RuntimeException -> 0x002b }
            goto L_0x00b4
        L_0x0097:
            java.lang.Object r0 = r1.f768s
            B2.z0 r0 = (B2.C0088z0) r0
            B2.s1 r0 = r0.f1393C
            B2.C0088z0.k(r0)
            r0.z(r9, r10)
            return
        L_0x00a4:
            java.lang.Object r2 = r1.f768s     // Catch:{ all -> 0x0028 }
            B2.z0 r2 = (B2.C0088z0) r2     // Catch:{ all -> 0x0028 }
            B2.Z r2 = r2.f1414w     // Catch:{ all -> 0x0028 }
            B2.C0088z0.l(r2)     // Catch:{ all -> 0x0028 }
            B2.X r2 = r2.f910x     // Catch:{ all -> 0x0028 }
            java.lang.String r3 = "Throwable caught in onActivityCreated"
            r2.g(r3, r0)     // Catch:{ all -> 0x0028 }
        L_0x00b4:
            java.lang.Object r0 = r1.f768s
            B2.z0 r0 = (B2.C0088z0) r0
            B2.s1 r0 = r0.f1393C
            B2.C0088z0.k(r0)
            r0.z(r9, r10)
            return
        L_0x00c1:
            java.lang.Object r1 = r1.f768s
            B2.z0 r1 = (B2.C0088z0) r1
            B2.s1 r1 = r1.f1393C
            B2.C0088z0.k(r1)
            r1.z(r9, r10)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: B2.C0024d1.j(com.google.android.gms.internal.measurement.W, android.os.Bundle):void");
    }

    public void k(W w6) {
        C0068s1 s1Var = ((C0088z0) ((C0033g1) this.f1018s).f768s).f1393C;
        C0088z0.k(s1Var);
        synchronized (s1Var.f1316D) {
            try {
                if (Objects.equals(s1Var.f1321y, w6)) {
                    s1Var.f1321y = null;
                }
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
        if (((C0088z0) s1Var.f768s).f1412u.F()) {
            s1Var.f1320x.remove(Integer.valueOf(w6.f18266r));
        }
    }

    public void l(W w6) {
        C0088z0 z0Var = (C0088z0) ((C0033g1) this.f1018s).f768s;
        C0068s1 s1Var = z0Var.f1393C;
        C0088z0.k(s1Var);
        synchronized (s1Var.f1316D) {
            s1Var.f1315C = false;
            s1Var.f1322z = true;
        }
        C0088z0 z0Var2 = (C0088z0) s1Var.f768s;
        z0Var2.f1392B.getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (!z0Var2.f1412u.F()) {
            s1Var.f1317u = null;
            C0076v0 v0Var = z0Var2.f1415x;
            C0088z0.l(v0Var);
            v0Var.A(new C0087z(s1Var, elapsedRealtime));
        } else {
            C0057o1 w7 = s1Var.w(w6);
            s1Var.f1318v = s1Var.f1317u;
            s1Var.f1317u = null;
            C0076v0 v0Var2 = z0Var2.f1415x;
            C0088z0.l(v0Var2);
            v0Var2.A(new C0065r1(s1Var, w7, elapsedRealtime));
        }
        K1 k12 = z0Var.f1416y;
        C0088z0.k(k12);
        C0088z0 z0Var3 = (C0088z0) k12.f768s;
        z0Var3.f1392B.getClass();
        long elapsedRealtime2 = SystemClock.elapsedRealtime();
        C0076v0 v0Var3 = z0Var3.f1415x;
        C0088z0.l(v0Var3);
        v0Var3.A(new G1(k12, elapsedRealtime2, 1));
    }

    /*  JADX ERROR: IndexOutOfBoundsException in pass: RegionMakerVisitor
        java.lang.IndexOutOfBoundsException: Index: 0, Size: 0
        	at java.util.ArrayList.rangeCheck(ArrayList.java:659)
        	at java.util.ArrayList.get(ArrayList.java:435)
        	at jadx.core.dex.nodes.InsnNode.getArg(InsnNode.java:101)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:611)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.processMonitorEnter(RegionMaker.java:561)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:133)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
        	at jadx.core.dex.visitors.regions.RegionMaker.processIf(RegionMaker.java:693)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:123)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
        	at jadx.core.dex.visitors.regions.RegionMaker.processMonitorEnter(RegionMaker.java:598)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:133)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:49)
        */
    public void m(com.google.android.gms.internal.measurement.W r8) {
        /*
            r7 = this;
            java.lang.Object r0 = r7.f1018s
            B2.g1 r0 = (B2.C0033g1) r0
            java.lang.Object r0 = r0.f768s
            B2.z0 r0 = (B2.C0088z0) r0
            B2.K1 r1 = r0.f1416y
            B2.C0088z0.k(r1)
            java.lang.Object r2 = r1.f768s
            B2.z0 r2 = (B2.C0088z0) r2
            m2.a r3 = r2.f1392B
            r3.getClass()
            long r3 = android.os.SystemClock.elapsedRealtime()
            B2.v0 r2 = r2.f1415x
            B2.C0088z0.l(r2)
            B2.G1 r5 = new B2.G1
            r6 = 0
            r5.<init>(r1, r3, r6)
            r2.A(r5)
            B2.s1 r0 = r0.f1393C
            B2.C0088z0.k(r0)
            java.lang.Object r1 = r0.f1316D
            monitor-enter(r1)
            r2 = 1
            r0.f1315C = r2     // Catch:{ all -> 0x0060 }
            com.google.android.gms.internal.measurement.W r2 = r0.f1321y     // Catch:{ all -> 0x0060 }
            boolean r2 = java.util.Objects.equals(r8, r2)     // Catch:{ all -> 0x0060 }
            r3 = 0
            if (r2 != 0) goto L_0x0065
            monitor-enter(r1)     // Catch:{ all -> 0x0060 }
            r0.f1321y = r8     // Catch:{ all -> 0x0062 }
            r0.f1322z = r3     // Catch:{ all -> 0x0062 }
            monitor-exit(r1)     // Catch:{ all -> 0x0062 }
            java.lang.Object r2 = r0.f768s     // Catch:{ all -> 0x0060 }
            B2.z0 r2 = (B2.C0088z0) r2     // Catch:{ all -> 0x0060 }
            B2.h r4 = r2.f1412u     // Catch:{ all -> 0x0060 }
            boolean r4 = r4.F()     // Catch:{ all -> 0x0060 }
            if (r4 == 0) goto L_0x0065
            r4 = 0
            r0.f1313A = r4     // Catch:{ all -> 0x0060 }
            B2.v0 r2 = r2.f1415x     // Catch:{ all -> 0x0060 }
            B2.C0088z0.l(r2)     // Catch:{ all -> 0x0060 }
            B2.q1 r4 = new B2.q1     // Catch:{ all -> 0x0060 }
            r5 = 1
            r4.<init>(r0, r5)     // Catch:{ all -> 0x0060 }
            r2.A(r4)     // Catch:{ all -> 0x0060 }
            goto L_0x0065
        L_0x0060:
            r8 = move-exception
            goto L_0x00b2
        L_0x0062:
            r8 = move-exception
            monitor-exit(r1)     // Catch:{ all -> 0x0062 }
            throw r8     // Catch:{ all -> 0x0060 }
        L_0x0065:
            monitor-exit(r1)     // Catch:{ all -> 0x0060 }
            java.lang.Object r1 = r0.f768s
            B2.z0 r1 = (B2.C0088z0) r1
            B2.h r2 = r1.f1412u
            boolean r2 = r2.F()
            if (r2 != 0) goto L_0x0085
            B2.o1 r8 = r0.f1313A
            r0.f1317u = r8
            B2.v0 r8 = r1.f1415x
            B2.C0088z0.l(r8)
            B2.q1 r1 = new B2.q1
            r2 = 0
            r1.<init>(r0, r2)
            r8.A(r1)
            return
        L_0x0085:
            B2.o1 r1 = r0.w(r8)
            java.lang.String r8 = r8.f18267s
            r0.A(r8, r1, r3)
            java.lang.Object r8 = r0.f768s
            B2.z0 r8 = (B2.C0088z0) r8
            B2.A r8 = r8.E
            B2.C0088z0.i(r8)
            java.lang.Object r0 = r8.f768s
            B2.z0 r0 = (B2.C0088z0) r0
            m2.a r1 = r0.f1392B
            r1.getClass()
            long r1 = android.os.SystemClock.elapsedRealtime()
            B2.v0 r0 = r0.f1415x
            B2.C0088z0.l(r0)
            B2.z r3 = new B2.z
            r3.<init>((B2.A) r8, (long) r1)
            r0.A(r3)
            return
        L_0x00b2:
            monitor-exit(r1)     // Catch:{ all -> 0x0060 }
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: B2.C0024d1.m(com.google.android.gms.internal.measurement.W):void");
    }

    public void n(W w6, Bundle bundle) {
        C0057o1 o1Var;
        C0068s1 s1Var = ((C0088z0) ((C0033g1) this.f1018s).f768s).f1393C;
        C0088z0.k(s1Var);
        if (((C0088z0) s1Var.f768s).f1412u.F() && bundle != null && (o1Var = (C0057o1) s1Var.f1320x.get(Integer.valueOf(w6.f18266r))) != null) {
            Bundle bundle2 = new Bundle();
            bundle2.putLong("id", o1Var.f1266c);
            bundle2.putString(Constants.NAME, o1Var.f1264a);
            bundle2.putString("referrer_name", o1Var.f1265b);
            bundle.putBundle("com.google.app_measurement.screen_service", bundle2);
        }
    }

    public final void onActivityCreated(Activity activity, Bundle bundle) {
        switch (this.f1017r) {
            case 0:
                j(W.b(activity), bundle);
                return;
            default:
                Intent intent = activity.getIntent();
                if (intent != null) {
                    if (Build.VERSION.SDK_INT <= 25) {
                        new Handler(Looper.getMainLooper()).post(new e(22, this, intent));
                        return;
                    } else {
                        a(intent);
                        return;
                    }
                } else {
                    return;
                }
        }
    }

    public final void onActivityDestroyed(Activity activity) {
        switch (this.f1017r) {
            case 0:
                k(W.b(activity));
                return;
            default:
                return;
        }
    }

    public final void onActivityPaused(Activity activity) {
        switch (this.f1017r) {
            case 0:
                l(W.b(activity));
                return;
            default:
                return;
        }
    }

    public final void onActivityResumed(Activity activity) {
        switch (this.f1017r) {
            case 0:
                m(W.b(activity));
                return;
            default:
                return;
        }
    }

    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        switch (this.f1017r) {
            case 0:
                n(W.b(activity), bundle);
                return;
            default:
                return;
        }
    }

    public final void onActivityStarted(Activity activity) {
        int i6 = this.f1017r;
    }

    public final void onActivityStopped(Activity activity) {
        int i6 = this.f1017r;
    }

    public C0024d1() {
        this.f1017r = 1;
        this.f1018s = new ArrayDeque(10);
    }

    private final void b(Activity activity) {
    }

    private final void c(Activity activity) {
    }

    private final void d(Activity activity) {
    }

    private final void f(Activity activity) {
    }

    private final void g(Activity activity) {
    }

    private final void h(Activity activity) {
    }

    private final void i(Activity activity) {
    }

    private final void e(Activity activity, Bundle bundle) {
    }
}
