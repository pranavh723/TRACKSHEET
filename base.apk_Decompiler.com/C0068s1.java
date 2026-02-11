package B2;

import android.os.Bundle;
import android.os.SystemClock;
import com.google.android.gms.internal.measurement.W;
import i2.y;
import io.flutter.plugins.firebase.analytics.Constants;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: B2.s1  reason: case insensitive filesystem */
public final class C0068s1 extends J {

    /* renamed from: A  reason: collision with root package name */
    public volatile C0057o1 f1313A;

    /* renamed from: B  reason: collision with root package name */
    public C0057o1 f1314B;

    /* renamed from: C  reason: collision with root package name */
    public boolean f1315C;

    /* renamed from: D  reason: collision with root package name */
    public final Object f1316D = new Object();

    /* renamed from: u  reason: collision with root package name */
    public volatile C0057o1 f1317u;

    /* renamed from: v  reason: collision with root package name */
    public volatile C0057o1 f1318v;

    /* renamed from: w  reason: collision with root package name */
    public C0057o1 f1319w;

    /* renamed from: x  reason: collision with root package name */
    public final ConcurrentHashMap f1320x = new ConcurrentHashMap();

    /* renamed from: y  reason: collision with root package name */
    public W f1321y;

    /* renamed from: z  reason: collision with root package name */
    public volatile boolean f1322z;

    public C0068s1(C0088z0 z0Var) {
        super(z0Var);
    }

    public final void A(String str, C0057o1 o1Var, boolean z3) {
        C0057o1 o1Var2;
        C0057o1 o1Var3;
        String str2;
        if (this.f1317u == null) {
            o1Var2 = this.f1318v;
        } else {
            o1Var2 = this.f1317u;
        }
        C0057o1 o1Var4 = o1Var2;
        if (o1Var.f1265b == null) {
            if (str != null) {
                str2 = y(str);
            } else {
                str2 = null;
            }
            o1Var3 = new C0057o1(o1Var.f1264a, str2, o1Var.f1266c, o1Var.f1268e, o1Var.f1269f);
        } else {
            o1Var3 = o1Var;
        }
        this.f1318v = this.f1317u;
        this.f1317u = o1Var3;
        C0088z0 z0Var = (C0088z0) this.f768s;
        z0Var.f1392B.getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        C0076v0 v0Var = z0Var.f1415x;
        C0088z0.l(v0Var);
        v0Var.A(new C0060p1(this, o1Var3, o1Var4, elapsedRealtime, z3));
    }

    /* JADX WARNING: Removed duplicated region for block: B:16:0x003f  */
    /* JADX WARNING: Removed duplicated region for block: B:49:0x00c5  */
    /* JADX WARNING: Removed duplicated region for block: B:52:0x00cf  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void B(B2.C0057o1 r18, B2.C0057o1 r19, long r20, boolean r22, android.os.Bundle r23) {
        /*
            r17 = this;
            r0 = r17
            r1 = r18
            r2 = r19
            r3 = r20
            r5 = r23
            r0.r()
            r6 = 0
            r7 = 1
            if (r2 == 0) goto L_0x002d
            long r8 = r1.f1266c
            long r10 = r2.f1266c
            int r8 = (r10 > r8 ? 1 : (r10 == r8 ? 0 : -1))
            if (r8 != 0) goto L_0x002d
            java.lang.String r8 = r2.f1265b
            java.lang.String r9 = r1.f1265b
            boolean r8 = java.util.Objects.equals(r8, r9)
            if (r8 == 0) goto L_0x002d
            java.lang.String r8 = r2.f1264a
            java.lang.String r9 = r1.f1264a
            boolean r8 = java.util.Objects.equals(r8, r9)
            if (r8 != 0) goto L_0x002f
        L_0x002d:
            r8 = r7
            goto L_0x0030
        L_0x002f:
            r8 = r6
        L_0x0030:
            if (r22 == 0) goto L_0x0037
            B2.o1 r9 = r0.f1319w
            if (r9 == 0) goto L_0x0037
            r6 = r7
        L_0x0037:
            boolean r9 = r1.f1268e
            java.lang.Object r10 = r0.f768s
            B2.z0 r10 = (B2.C0088z0) r10
            if (r8 == 0) goto L_0x00c3
            if (r5 == 0) goto L_0x0048
            android.os.Bundle r8 = new android.os.Bundle
            r8.<init>(r5)
        L_0x0046:
            r14 = r8
            goto L_0x004e
        L_0x0048:
            android.os.Bundle r8 = new android.os.Bundle
            r8.<init>()
            goto L_0x0046
        L_0x004e:
            B2.f2.h0(r1, r14, r7)
            if (r2 == 0) goto L_0x006c
            java.lang.String r5 = r2.f1264a
            if (r5 == 0) goto L_0x005c
            java.lang.String r8 = "_pn"
            r14.putString(r8, r5)
        L_0x005c:
            java.lang.String r5 = r2.f1265b
            if (r5 == 0) goto L_0x0065
            java.lang.String r8 = "_pc"
            r14.putString(r8, r5)
        L_0x0065:
            long r11 = r2.f1266c
            java.lang.String r2 = "_pi"
            r14.putLong(r2, r11)
        L_0x006c:
            if (r6 == 0) goto L_0x008a
            B2.K1 r2 = r10.f1416y
            B2.C0088z0.k(r2)
            B2.J1 r2 = r2.f777x
            r22 = 0
            long r11 = r2.f770s
            long r11 = r3 - r11
            r2.f770s = r3
            int r2 = (r11 > r22 ? 1 : (r11 == r22 ? 0 : -1))
            if (r2 <= 0) goto L_0x008c
            B2.f2 r2 = r10.f1417z
            B2.C0088z0.j(r2)
            r2.X(r14, r11)
            goto L_0x008c
        L_0x008a:
            r22 = 0
        L_0x008c:
            B2.h r2 = r10.f1412u
            boolean r2 = r2.F()
            if (r2 != 0) goto L_0x009b
            java.lang.String r2 = "_mst"
            r11 = 1
            r14.putLong(r2, r11)
        L_0x009b:
            if (r7 == r9) goto L_0x00a1
            java.lang.String r2 = "auto"
        L_0x009f:
            r15 = r2
            goto L_0x00a4
        L_0x00a1:
            java.lang.String r2 = "app"
            goto L_0x009f
        L_0x00a4:
            m2.a r2 = r10.f1392B
            r2.getClass()
            long r11 = java.lang.System.currentTimeMillis()
            if (r9 == 0) goto L_0x00b8
            long r7 = r1.f1269f
            int r5 = (r7 > r22 ? 1 : (r7 == r22 ? 0 : -1))
            if (r5 != 0) goto L_0x00b6
            goto L_0x00b8
        L_0x00b6:
            r12 = r7
            goto L_0x00b9
        L_0x00b8:
            r12 = r11
        L_0x00b9:
            B2.g1 r11 = r10.f1394D
            B2.C0088z0.k(r11)
            java.lang.String r16 = "_vs"
            r11.z(r12, r14, r15, r16)
        L_0x00c3:
            if (r6 == 0) goto L_0x00cb
            B2.o1 r5 = r0.f1319w
            r2 = 1
            r0.v(r5, r2, r3)
        L_0x00cb:
            r0.f1319w = r1
            if (r9 == 0) goto L_0x00d1
            r0.f1314B = r1
        L_0x00d1:
            B2.C1 r2 = r10.o()
            r2.r()
            r2.s()
            B2.p r3 = new B2.p
            r3.<init>((B2.C1) r2, (B2.C0057o1) r1)
            r2.F(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: B2.C0068s1.B(B2.o1, B2.o1, long, boolean, android.os.Bundle):void");
    }

    public final boolean u() {
        return false;
    }

    public final void v(C0057o1 o1Var, boolean z3, long j) {
        boolean z6;
        C0088z0 z0Var = (C0088z0) this.f768s;
        A a6 = z0Var.E;
        C0088z0.i(a6);
        z0Var.f1392B.getClass();
        a6.u(SystemClock.elapsedRealtime());
        if (o1Var == null || !o1Var.f1267d) {
            z6 = false;
        } else {
            z6 = true;
        }
        K1 k12 = z0Var.f1416y;
        C0088z0.k(k12);
        if (k12.f777x.a(z6, z3, j) && o1Var != null) {
            o1Var.f1267d = false;
        }
    }

    public final C0057o1 w(W w6) {
        y.h(w6);
        Integer valueOf = Integer.valueOf(w6.f18266r);
        ConcurrentHashMap concurrentHashMap = this.f1320x;
        C0057o1 o1Var = (C0057o1) concurrentHashMap.get(valueOf);
        if (o1Var == null) {
            String y2 = y(w6.f18267s);
            f2 f2Var = ((C0088z0) this.f768s).f1417z;
            C0088z0.j(f2Var);
            C0057o1 o1Var2 = new C0057o1(f2Var.m0(), (String) null, y2);
            concurrentHashMap.put(valueOf, o1Var2);
            o1Var = o1Var2;
        }
        if (this.f1313A != null) {
            return this.f1313A;
        }
        return o1Var;
    }

    public final C0057o1 x(boolean z3) {
        s();
        r();
        if (!z3) {
            return this.f1319w;
        }
        C0057o1 o1Var = this.f1319w;
        if (o1Var != null) {
            return o1Var;
        }
        return this.f1314B;
    }

    public final String y(String str) {
        String str2;
        if (str == null) {
            return "Activity";
        }
        String[] split = str.split("\\.");
        int length = split.length;
        if (length > 0) {
            str2 = split[length - 1];
        } else {
            str2 = "";
        }
        int length2 = str2.length();
        C0088z0 z0Var = (C0088z0) this.f768s;
        z0Var.f1412u.getClass();
        if (length2 <= 500) {
            return str2;
        }
        z0Var.f1412u.getClass();
        return str2.substring(0, 500);
    }

    public final void z(W w6, Bundle bundle) {
        Bundle bundle2;
        if (((C0088z0) this.f768s).f1412u.F() && bundle != null && (bundle2 = bundle.getBundle("com.google.app_measurement.screen_service")) != null) {
            this.f1320x.put(Integer.valueOf(w6.f18266r), new C0057o1(bundle2.getLong("id"), bundle2.getString(Constants.NAME), bundle2.getString("referrer_name")));
        }
    }
}
