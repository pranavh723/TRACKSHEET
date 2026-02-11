package B2;

import A.j;
import B0.i;
import H2.a;
import K2.g;
import K2.l;
import K2.m;
import K2.n;
import K2.p;
import K2.q;
import N0.h;
import N2.b;
import N2.c;
import N3.W;
import android.app.Application;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.text.TextUtils;
import com.google.android.gms.internal.measurement.O3;
import com.google.android.gms.internal.measurement.T1;
import com.google.android.gms.internal.measurement.U1;
import i2.y;
import io.flutter.plugins.firebase.analytics.Constants;
import j2.C2371a;
import java.util.AbstractMap;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.PriorityQueue;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import m2.C2399a;
import o0.d;

/* renamed from: B2.g1  reason: case insensitive filesystem */
public final class C0033g1 extends J {

    /* renamed from: A  reason: collision with root package name */
    public boolean f1093A = false;

    /* renamed from: B  reason: collision with root package name */
    public int f1094B = 1;

    /* renamed from: C  reason: collision with root package name */
    public U0 f1095C;

    /* renamed from: D  reason: collision with root package name */
    public U0 f1096D;
    public PriorityQueue E;

    /* renamed from: F  reason: collision with root package name */
    public boolean f1097F;

    /* renamed from: G  reason: collision with root package name */
    public P0 f1098G;

    /* renamed from: H  reason: collision with root package name */
    public final AtomicLong f1099H;
    public long I;

    /* renamed from: J  reason: collision with root package name */
    public final C0082x0 f1100J;

    /* renamed from: K  reason: collision with root package name */
    public boolean f1101K = true;

    /* renamed from: L  reason: collision with root package name */
    public U0 f1102L;

    /* renamed from: M  reason: collision with root package name */
    public C0030f1 f1103M;

    /* renamed from: N  reason: collision with root package name */
    public U0 f1104N;

    /* renamed from: O  reason: collision with root package name */
    public final h f1105O;

    /* renamed from: u  reason: collision with root package name */
    public C0024d1 f1106u;

    /* renamed from: v  reason: collision with root package name */
    public j f1107v;

    /* renamed from: w  reason: collision with root package name */
    public final CopyOnWriteArraySet f1108w = new CopyOnWriteArraySet();

    /* renamed from: x  reason: collision with root package name */
    public boolean f1109x;

    /* renamed from: y  reason: collision with root package name */
    public final AtomicReference f1110y;

    /* renamed from: z  reason: collision with root package name */
    public final Object f1111z = new Object();

    /* JADX WARNING: type inference failed for: r0v4, types: [N0.h, java.lang.Object] */
    public C0033g1(C0088z0 z0Var) {
        super(z0Var);
        ? obj = new Object();
        Objects.requireNonNull(this);
        obj.f3354r = this;
        this.f1105O = obj;
        this.f1110y = new AtomicReference();
        this.f1098G = P0.f816c;
        this.I = -1;
        this.f1099H = new AtomicLong(0);
        this.f1100J = new C0082x0(z0Var);
    }

    /* JADX WARNING: type inference failed for: r5v9, types: [java.lang.Object[]] */
    /* JADX WARNING: type inference failed for: r5v11, types: [java.lang.Object[]] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:193:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:85:0x01ce  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void A(java.lang.String r32, java.lang.String r33, long r34, android.os.Bundle r36, boolean r37, boolean r38, boolean r39) {
        /*
            r31 = this;
            r1 = r31
            r7 = r32
            r8 = r33
            r9 = r36
            r10 = r39
            r11 = 1
            i2.y.e(r7)
            i2.y.h(r9)
            r1.r()
            r1.s()
            java.lang.Object r0 = r1.f768s
            r12 = r0
            B2.z0 r12 = (B2.C0088z0) r12
            boolean r0 = r12.b()
            B2.Z r13 = r12.f1414w
            if (r0 == 0) goto L_0x04d7
            B2.P r0 = r12.q()
            java.util.List r0 = r0.f805C
            if (r0 == 0) goto L_0x003e
            boolean r0 = r0.contains(r8)
            if (r0 == 0) goto L_0x0033
            goto L_0x003e
        L_0x0033:
            B2.C0088z0.l(r13)
            java.lang.String r0 = "Dropping non-safelisted event. event name, origin"
            B2.X r2 = r13.E
            r2.h(r8, r7, r0)
            return
        L_0x003e:
            boolean r0 = r1.f1109x
            r14 = 0
            if (r0 != 0) goto L_0x0084
            r1.f1109x = r11
            boolean r0 = r12.f1410s     // Catch:{ ClassNotFoundException -> 0x007a }
            android.content.Context r2 = r12.f1409r
            java.lang.String r3 = "com.google.android.gms.tagmanager.TagManagerService"
            if (r0 != 0) goto L_0x0056
            java.lang.ClassLoader r0 = r2.getClassLoader()     // Catch:{ ClassNotFoundException -> 0x007a }
            java.lang.Class r0 = java.lang.Class.forName(r3, r11, r0)     // Catch:{ ClassNotFoundException -> 0x007a }
            goto L_0x005a
        L_0x0056:
            java.lang.Class r0 = java.lang.Class.forName(r3)     // Catch:{ ClassNotFoundException -> 0x007a }
        L_0x005a:
            java.lang.String r3 = "initialize"
            java.lang.Class<android.content.Context> r4 = android.content.Context.class
            java.lang.Class[] r4 = new java.lang.Class[]{r4}     // Catch:{ Exception -> 0x006e }
            java.lang.reflect.Method r0 = r0.getDeclaredMethod(r3, r4)     // Catch:{ Exception -> 0x006e }
            java.lang.Object[] r2 = new java.lang.Object[]{r2}     // Catch:{ Exception -> 0x006e }
            r0.invoke(r14, r2)     // Catch:{ Exception -> 0x006e }
            goto L_0x0084
        L_0x006e:
            r0 = move-exception
            B2.C0088z0.l(r13)     // Catch:{ ClassNotFoundException -> 0x007a }
            B2.X r2 = r13.f902A     // Catch:{ ClassNotFoundException -> 0x007a }
            java.lang.String r3 = "Failed to invoke Tag Manager's initialize() method"
            r2.g(r3, r0)     // Catch:{ ClassNotFoundException -> 0x007a }
            goto L_0x0084
        L_0x007a:
            B2.C0088z0.l(r13)
            java.lang.String r0 = "Tag Manager is not found and thus will not be used"
            B2.X r2 = r13.f905D
            r2.f(r0)
        L_0x0084:
            B2.G r0 = B2.H.f714g1
            B2.h r15 = r12.f1412u
            boolean r0 = r15.B(r14, r0)
            m2.a r2 = r12.f1392B
            if (r0 != 0) goto L_0x00b7
            java.lang.String r0 = "_cmp"
            boolean r0 = r0.equals(r8)
            if (r0 == 0) goto L_0x00b7
            java.lang.String r0 = "gclid"
            boolean r3 = r9.containsKey(r0)
            if (r3 == 0) goto L_0x00b7
            java.lang.String r4 = r9.getString(r0)
            r2.getClass()
            r0 = r2
            long r2 = java.lang.System.currentTimeMillis()
            java.lang.String r5 = "auto"
            java.lang.String r6 = "_lgclid"
            r16 = r0
            r1.C(r2, r4, r5, r6)
            r6 = r1
            goto L_0x00ba
        L_0x00b7:
            r6 = r1
            r16 = r2
        L_0x00ba:
            B2.f2 r0 = r12.f1417z
            r1 = 0
            B2.l0 r2 = r12.f1413v
            if (r37 == 0) goto L_0x00da
            java.lang.String[] r3 = B2.f2.f1083B
            r3 = r3[r1]
            boolean r3 = r3.equals(r8)
            if (r3 != 0) goto L_0x00da
            B2.C0088z0.j(r0)
            B2.C0088z0.j(r2)
            com.google.firebase.messaging.u r3 = r2.f1220Q
            android.os.Bundle r3 = r3.D()
            r0.C(r9, r3)
        L_0x00da:
            N0.h r3 = r6.f1105O
            r4 = 40
            B2.T r5 = r12.f1391A
            if (r10 != 0) goto L_0x0148
            java.lang.String r14 = "_iap"
            boolean r14 = r14.equals(r8)
            if (r14 != 0) goto L_0x0148
            B2.C0088z0.j(r0)
            java.lang.String r14 = "event"
            boolean r18 = r0.q0(r14, r8)
            r19 = 2
            if (r18 != 0) goto L_0x00f8
            goto L_0x0115
        L_0x00f8:
            java.lang.String[] r1 = B2.Q0.f825a
            java.lang.String[] r11 = B2.Q0.f826b
            boolean r1 = r0.s0(r14, r1, r11, r8)
            if (r1 != 0) goto L_0x0105
            r19 = 13
            goto L_0x0115
        L_0x0105:
            java.lang.Object r1 = r0.f768s
            B2.z0 r1 = (B2.C0088z0) r1
            r1.getClass()
            boolean r1 = r0.t0(r4, r14, r8)
            if (r1 != 0) goto L_0x0113
            goto L_0x0115
        L_0x0113:
            r19 = 0
        L_0x0115:
            if (r19 == 0) goto L_0x0148
            B2.C0088z0.l(r13)
            java.lang.String r1 = r5.a(r8)
            java.lang.String r2 = "Invalid public event name. Event will not be logged (FE)"
            B2.X r5 = r13.f912z
            r5.g(r2, r1)
            B2.C0088z0.j(r0)
            r1 = 1
            java.lang.String r0 = B2.f2.w(r4, r8, r1)
            if (r8 == 0) goto L_0x0134
            int r1 = r8.length()
            goto L_0x0135
        L_0x0134:
            r1 = 0
        L_0x0135:
            r2 = 0
            java.lang.String r4 = "_ev"
            r36 = r0
            r37 = r1
            r33 = r2
            r32 = r3
            r35 = r4
            r34 = r19
            B2.f2.H(r32, r33, r34, r35, r36, r37)
            return
        L_0x0148:
            r1 = r3
            B2.s1 r11 = r12.f1393C
            B2.C0088z0.k(r11)
            r3 = 0
            B2.o1 r14 = r11.x(r3)
            java.lang.String r3 = "_sc"
            if (r14 == 0) goto L_0x0160
            boolean r19 = r9.containsKey(r3)
            if (r19 != 0) goto L_0x0160
            r4 = 1
            r14.f1267d = r4
        L_0x0160:
            if (r37 == 0) goto L_0x0166
            if (r10 != 0) goto L_0x0166
            r4 = 1
            goto L_0x0167
        L_0x0166:
            r4 = 0
        L_0x0167:
            B2.f2.h0(r14, r9, r4)
            java.lang.String r4 = "am"
            boolean r4 = r4.equals(r7)
            boolean r14 = B2.f2.O(r8)
            if (r37 == 0) goto L_0x01c3
            r21 = r1
            A.j r1 = r6.f1107v
            if (r1 == 0) goto L_0x01c5
            if (r14 != 0) goto L_0x01c5
            if (r4 == 0) goto L_0x0182
            r14 = 1
            goto L_0x01c6
        L_0x0182:
            B2.C0088z0.l(r13)
            java.lang.String r0 = r5.a(r8)
            java.lang.String r1 = r5.e(r9)
            java.lang.String r2 = "Passing event to registered event handler (FE)"
            B2.X r3 = r13.E
            r3.h(r0, r1, r2)
            A.j r0 = r6.f1107v
            i2.y.h(r0)
            A.j r10 = r6.f1107v
            r10.getClass()
            java.lang.Object r0 = r10.f99s     // Catch:{ RemoteException -> 0x01ac }
            com.google.android.gms.internal.measurement.Q r0 = (com.google.android.gms.internal.measurement.Q) r0     // Catch:{ RemoteException -> 0x01ac }
            r1 = r34
            r4 = r7
            r5 = r8
            r3 = r9
            r0.E1(r1, r3, r4, r5)     // Catch:{ RemoteException -> 0x01ac }
            goto L_0x04d6
        L_0x01ac:
            r0 = move-exception
            java.lang.Object r1 = r10.f100t
            com.google.android.gms.measurement.internal.AppMeasurementDynamiteService r1 = (com.google.android.gms.measurement.internal.AppMeasurementDynamiteService) r1
            B2.z0 r1 = r1.f18647r
            if (r1 == 0) goto L_0x04d6
            B2.Z r1 = r1.f1414w
            B2.C0088z0.l(r1)
            java.lang.String r2 = "Event interceptor threw exception"
            B2.X r1 = r1.f902A
            r1.g(r2, r0)
            goto L_0x04d6
        L_0x01c3:
            r21 = r1
        L_0x01c5:
            r14 = r4
        L_0x01c6:
            boolean r1 = r12.h()
            if (r1 != 0) goto L_0x01ce
            goto L_0x04d6
        L_0x01ce:
            B2.C0088z0.j(r0)
            int r1 = r0.u0(r8)
            if (r1 == 0) goto L_0x020d
            B2.C0088z0.l(r13)
            java.lang.String r2 = r5.a(r8)
            java.lang.String r3 = "Invalid event name. Event will not be logged (FE)"
            B2.X r4 = r13.f912z
            r4.g(r3, r2)
            r2 = 40
            r4 = 1
            java.lang.String r2 = B2.f2.w(r2, r8, r4)
            if (r8 == 0) goto L_0x01f5
            int r3 = r8.length()
            r18 = r3
            goto L_0x01f7
        L_0x01f5:
            r18 = 0
        L_0x01f7:
            B2.C0088z0.j(r0)
            java.lang.String r0 = "_ev"
            r3 = 0
            r35 = r0
            r34 = r1
            r36 = r2
            r33 = r3
            r37 = r18
            r32 = r21
            B2.f2.H(r32, r33, r34, r35, r36, r37)
            return
        L_0x020d:
            java.lang.String r1 = "_o"
            java.lang.String r4 = "_sn"
            java.lang.String r5 = "_si"
            java.lang.String[] r3 = new java.lang.String[]{r1, r4, r3, r5}
            java.util.List r3 = java.util.Arrays.asList(r3)
            java.util.List r3 = java.util.Collections.unmodifiableList(r3)
            android.os.Bundle r9 = r0.z(r8, r9, r3, r10)
            i2.y.h(r9)
            B2.C0088z0.k(r11)
            r3 = 0
            B2.o1 r4 = r11.x(r3)
            B2.K1 r10 = r12.f1416y
            java.lang.String r5 = "_ae"
            r19 = r11
            r18 = r12
            if (r4 == 0) goto L_0x0268
            boolean r4 = r5.equals(r8)
            if (r4 == 0) goto L_0x0268
            B2.C0088z0.k(r10)
            B2.J1 r4 = r10.f777x
            java.lang.Object r3 = r4.f772u
            B2.K1 r3 = (B2.K1) r3
            java.lang.Object r3 = r3.f768s
            B2.z0 r3 = (B2.C0088z0) r3
            m2.a r3 = r3.f1392B
            r3.getClass()
            r36 = 0
            long r11 = android.os.SystemClock.elapsedRealtime()
            r23 = r13
            r22 = r14
            long r13 = r4.f770s
            long r13 = r11 - r13
            r4.f770s = r11
            int r3 = (r13 > r36 ? 1 : (r13 == r36 ? 0 : -1))
            if (r3 <= 0) goto L_0x026e
            r0.X(r9, r13)
            goto L_0x026e
        L_0x0268:
            r23 = r13
            r22 = r14
            r36 = 0
        L_0x026e:
            java.lang.String r3 = "auto"
            boolean r3 = r3.equals(r7)
            java.lang.String r4 = "_ffr"
            java.lang.Object r11 = r0.f768s
            B2.z0 r11 = (B2.C0088z0) r11
            if (r3 != 0) goto L_0x02bf
            java.lang.String r3 = "_ssr"
            boolean r3 = r3.equals(r8)
            if (r3 == 0) goto L_0x02bf
            java.lang.String r3 = r9.getString(r4)
            boolean r4 = m2.c.a(r3)
            if (r4 == 0) goto L_0x0290
            r3 = 0
            goto L_0x0296
        L_0x0290:
            if (r3 == 0) goto L_0x0296
            java.lang.String r3 = r3.trim()
        L_0x0296:
            B2.l0 r4 = r11.f1413v
            B2.C0088z0.j(r4)
            B2.k0 r4 = r4.f1217N
            java.lang.String r4 = r4.k()
            boolean r4 = java.util.Objects.equals(r3, r4)
            if (r4 != 0) goto L_0x02b2
            B2.l0 r4 = r11.f1413v
            B2.C0088z0.j(r4)
            B2.k0 r4 = r4.f1217N
            r4.l(r3)
            goto L_0x02d9
        L_0x02b2:
            B2.Z r0 = r11.f1414w
            B2.C0088z0.l(r0)
            java.lang.String r1 = "Not logging duplicate session_start_with_rollout event"
            B2.X r0 = r0.E
            r0.f(r1)
            return
        L_0x02bf:
            boolean r3 = r5.equals(r8)
            if (r3 == 0) goto L_0x02d9
            B2.l0 r3 = r11.f1413v
            B2.C0088z0.j(r3)
            B2.k0 r3 = r3.f1217N
            java.lang.String r3 = r3.k()
            boolean r11 = android.text.TextUtils.isEmpty(r3)
            if (r11 != 0) goto L_0x02d9
            r9.putString(r4, r3)
        L_0x02d9:
            java.util.ArrayList r11 = new java.util.ArrayList
            r11.<init>()
            r11.add(r9)
            B2.G r3 = B2.H.f684U0
            r12 = 0
            boolean r3 = r15.B(r12, r3)
            if (r3 == 0) goto L_0x02f3
            B2.C0088z0.k(r10)
            r10.r()
            boolean r3 = r10.f775v
            goto L_0x02fc
        L_0x02f3:
            B2.C0088z0.j(r2)
            B2.h0 r3 = r2.f1214K
            boolean r3 = r3.c()
        L_0x02fc:
            B2.C0088z0.j(r2)
            B2.i0 r4 = r2.f1212H
            long r13 = r4.a()
            int r4 = (r13 > r36 ? 1 : (r13 == r36 ? 0 : -1))
            r13 = r34
            if (r4 <= 0) goto L_0x0367
            boolean r4 = r2.B(r13)
            if (r4 == 0) goto L_0x0367
            if (r3 == 0) goto L_0x0367
            B2.C0088z0.l(r23)
            java.lang.String r3 = "Current session is expired, remove the session number, ID, and engagement time"
            r15 = r23
            B2.X r4 = r15.f906F
            r4.f(r3)
            r16.getClass()
            r4 = r2
            long r2 = java.lang.System.currentTimeMillis()
            r17 = r4
            r4 = 0
            r23 = r5
            java.lang.String r5 = "auto"
            java.lang.String r6 = "_sid"
            r21 = 0
            r8 = r1
            r12 = r17
            r24 = r23
            r1 = r31
            r1.C(r2, r4, r5, r6)
            r16.getClass()
            long r2 = java.lang.System.currentTimeMillis()
            r4 = 0
            java.lang.String r5 = "auto"
            java.lang.String r6 = "_sno"
            r1 = r31
            r1.C(r2, r4, r5, r6)
            r16.getClass()
            long r2 = java.lang.System.currentTimeMillis()
            r4 = 0
            java.lang.String r5 = "auto"
            java.lang.String r6 = "_se"
            r1 = r31
            r1.C(r2, r4, r5, r6)
            r6 = r1
            B2.i0 r1 = r12.I
            r2 = r36
            r1.b(r2)
            goto L_0x0370
        L_0x0367:
            r2 = r36
            r8 = r1
            r24 = r5
            r15 = r23
            r21 = 0
        L_0x0370:
            java.lang.String r1 = "extend_session"
            long r1 = r9.getLong(r1, r2)
            r3 = 1
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 != 0) goto L_0x038e
            B2.C0088z0.l(r15)
            java.lang.String r1 = "EXTEND_SESSION param attached: initiate a new session or extend the current active session"
            B2.X r2 = r15.f906F
            r2.f(r1)
            B2.C0088z0.k(r10)
            N0.h r1 = r10.f776w
            r1.v(r13)
        L_0x038e:
            java.util.ArrayList r1 = new java.util.ArrayList
            java.util.Set r2 = r9.keySet()
            r1.<init>(r2)
            java.util.Collections.sort(r1)
            int r2 = r1.size()
            r3 = r21
        L_0x03a0:
            if (r3 >= r2) goto L_0x03ed
            java.lang.Object r4 = r1.get(r3)
            java.lang.String r4 = (java.lang.String) r4
            if (r4 == 0) goto L_0x03e8
            B2.C0088z0.j(r0)
            java.lang.Object r5 = r9.get(r4)
            boolean r12 = r5 instanceof android.os.Bundle
            if (r12 == 0) goto L_0x03bd
            r12 = 1
            android.os.Bundle[] r15 = new android.os.Bundle[r12]
            android.os.Bundle r5 = (android.os.Bundle) r5
            r15[r21] = r5
            goto L_0x03e3
        L_0x03bd:
            boolean r12 = r5 instanceof android.os.Parcelable[]
            if (r12 == 0) goto L_0x03ce
            android.os.Parcelable[] r5 = (android.os.Parcelable[]) r5
            int r12 = r5.length
            java.lang.Class<android.os.Bundle[]> r15 = android.os.Bundle[].class
            java.lang.Object[] r5 = java.util.Arrays.copyOf(r5, r12, r15)
            r15 = r5
            android.os.Bundle[] r15 = (android.os.Bundle[]) r15
            goto L_0x03e3
        L_0x03ce:
            boolean r12 = r5 instanceof java.util.ArrayList
            if (r12 == 0) goto L_0x03e2
            java.util.ArrayList r5 = (java.util.ArrayList) r5
            int r12 = r5.size()
            android.os.Bundle[] r12 = new android.os.Bundle[r12]
            java.lang.Object[] r5 = r5.toArray(r12)
            r15 = r5
            android.os.Bundle[] r15 = (android.os.Bundle[]) r15
            goto L_0x03e3
        L_0x03e2:
            r15 = 0
        L_0x03e3:
            if (r15 == 0) goto L_0x03e8
            r9.putParcelableArray(r4, r15)
        L_0x03e8:
            r20 = 1
            int r3 = r3 + 1
            goto L_0x03a0
        L_0x03ed:
            r9 = r21
        L_0x03ef:
            int r1 = r11.size()
            if (r9 >= r1) goto L_0x04b0
            java.lang.Object r1 = r11.get(r9)
            android.os.Bundle r1 = (android.os.Bundle) r1
            if (r9 == 0) goto L_0x0400
            java.lang.String r2 = "_ep"
            goto L_0x0402
        L_0x0400:
            r2 = r33
        L_0x0402:
            r1.putString(r8, r7)
            if (r38 == 0) goto L_0x040b
            android.os.Bundle r1 = r0.R(r1)
        L_0x040b:
            r12 = r1
            B2.x r29 = new B2.x
            r1 = r2
            B2.w r2 = new B2.w
            r2.<init>(r12)
            r3 = r7
            r4 = r13
            r7 = r0
            r0 = r29
            r0.<init>(r1, r2, r3, r4)
            B2.C1 r1 = r18.o()
            r1.getClass()
            r1.r()
            r1.s()
            r1.D()
            java.lang.Object r2 = r1.f768s
            B2.z0 r2 = (B2.C0088z0) r2
            B2.S r2 = r2.n()
            r2.getClass()
            android.os.Parcel r3 = android.os.Parcel.obtain()
            r4 = r21
            B2.C0025e.a(r0, r3, r4)
            byte[] r4 = r3.marshall()
            r3.recycle()
            int r3 = r4.length
            r5 = 131072(0x20000, float:1.83671E-40)
            if (r3 <= r5) goto L_0x0460
            java.lang.Object r2 = r2.f768s
            B2.z0 r2 = (B2.C0088z0) r2
            B2.Z r2 = r2.f1414w
            B2.C0088z0.l(r2)
            java.lang.String r3 = "Event is too long for local database. Sending event directly to service"
            B2.X r2 = r2.f911y
            r2.f(r3)
            r28 = 0
        L_0x045e:
            r4 = 1
            goto L_0x0468
        L_0x0460:
            r3 = 0
            boolean r2 = r2.y(r3, r4)
            r28 = r2
            goto L_0x045e
        L_0x0468:
            B2.h2 r27 = r1.H(r4)
            B2.w1 r25 = new B2.w1
            r30 = 1
            r29 = r0
            r26 = r1
            r25.<init>((B2.C1) r26, (B2.h2) r27, (boolean) r28, (j2.C2371a) r29, (int) r30)
            r1 = r25
            r0 = r26
            r0.F(r1)
            if (r22 != 0) goto L_0x04a1
            java.util.concurrent.CopyOnWriteArraySet r0 = r6.f1108w
            java.util.Iterator r13 = r0.iterator()
        L_0x0486:
            boolean r0 = r13.hasNext()
            if (r0 == 0) goto L_0x04a1
            java.lang.Object r0 = r13.next()
            B2.R0 r0 = (B2.R0) r0
            android.os.Bundle r3 = new android.os.Bundle
            r3.<init>(r12)
            r4 = r32
            r5 = r33
            r1 = r34
            r0.a(r1, r3, r4, r5)
            goto L_0x0486
        L_0x04a1:
            r5 = r33
            r20 = 1
            int r9 = r9 + 1
            r13 = r34
            r0 = r7
            r21 = 0
            r7 = r32
            goto L_0x03ef
        L_0x04b0:
            r5 = r33
            B2.C0088z0.k(r19)
            r0 = r19
            r3 = 0
            B2.o1 r0 = r0.x(r3)
            if (r0 == 0) goto L_0x04d6
            r0 = r24
            boolean r0 = r0.equals(r5)
            if (r0 == 0) goto L_0x04d6
            B2.C0088z0.k(r10)
            r16.getClass()
            long r0 = android.os.SystemClock.elapsedRealtime()
            B2.J1 r2 = r10.f777x
            r4 = 1
            r2.a(r4, r4, r0)
        L_0x04d6:
            return
        L_0x04d7:
            r6 = r1
            r15 = r13
            B2.C0088z0.l(r15)
            java.lang.String r0 = "Event not sent since app measurement is disabled"
            B2.X r1 = r15.E
            r1.f(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: B2.C0033g1.A(java.lang.String, java.lang.String, long, android.os.Bundle, boolean, boolean, boolean):void");
    }

    public final void B(String str, String str2, Object obj, boolean z3, long j) {
        int i6;
        String str3;
        int i7 = 0;
        C0088z0 z0Var = (C0088z0) this.f768s;
        if (z3) {
            f2 f2Var = z0Var.f1417z;
            C0088z0.j(f2Var);
            i6 = f2Var.v0(str2);
        } else {
            f2 f2Var2 = z0Var.f1417z;
            C0088z0.j(f2Var2);
            if (f2Var2.q0("user property", str2)) {
                if (!f2Var2.s0("user property", Q0.f833i, (String[]) null, str2)) {
                    i6 = 15;
                } else {
                    ((C0088z0) f2Var2.f768s).getClass();
                    if (f2Var2.t0(24, "user property", str2)) {
                        i6 = 0;
                    }
                }
            }
            i6 = 6;
        }
        h hVar = this.f1105O;
        if (i6 != 0) {
            C0088z0.j(z0Var.f1417z);
            String w6 = f2.w(24, str2, true);
            if (str2 != null) {
                i7 = str2.length();
            }
            C0088z0.j(z0Var.f1417z);
            h hVar2 = hVar;
            f2.H(hVar2, (String) null, i6, "_ev", w6, i7);
            return;
        }
        h hVar3 = hVar;
        if (str == null) {
            str3 = "app";
        } else {
            str3 = str;
        }
        if (obj != null) {
            f2 f2Var3 = z0Var.f1417z;
            C0088z0.j(f2Var3);
            int E6 = f2Var3.E(str2, obj);
            f2 f2Var4 = z0Var.f1417z;
            if (E6 != 0) {
                C0088z0.j(f2Var4);
                String w7 = f2.w(24, str2, true);
                if ((obj instanceof String) || (obj instanceof CharSequence)) {
                    i7 = obj.toString().length();
                }
                C0088z0.j(f2Var4);
                h hVar4 = hVar3;
                int i8 = E6;
                f2.H(hVar4, (String) null, i8, "_ev", w7, i7);
                return;
            }
            C0088z0.j(f2Var4);
            Object F6 = f2Var4.F(str2, obj);
            if (F6 != null) {
                C0076v0 v0Var = z0Var.f1415x;
                C0088z0.l(v0Var);
                v0Var.A(new C0(this, str3, str2, F6, j));
                return;
            }
            return;
        }
        String str4 = str3;
        C0076v0 v0Var2 = z0Var.f1415x;
        C0088z0.l(v0Var2);
        v0Var2.A(new C0(this, str4, str2, (Object) null, j));
    }

    public final void C(long j, Object obj, String str, String str2) {
        String str3;
        boolean y2;
        long j5;
        Object obj2 = obj;
        y.e(str);
        y.e(str2);
        r();
        s();
        String str4 = str2;
        boolean equals = "allow_personalized_ads".equals(str4);
        C0088z0 z0Var = (C0088z0) this.f768s;
        if (equals) {
            String str5 = "_npa";
            if (obj2 instanceof String) {
                String str6 = (String) obj2;
                if (!TextUtils.isEmpty(str6)) {
                    String lowerCase = str6.toLowerCase(Locale.ENGLISH);
                    String str7 = "false";
                    if (true != str7.equals(lowerCase)) {
                        j5 = 0;
                    } else {
                        j5 = 1;
                    }
                    obj2 = Long.valueOf(j5);
                    C0047l0 l0Var = z0Var.f1413v;
                    C0088z0.j(l0Var);
                    if (j5 == 1) {
                        str7 = "true";
                    }
                    l0Var.E.l(str7);
                    Z z3 = z0Var.f1414w;
                    C0088z0.l(z3);
                    z3.f906F.h("non_personalized_ads(_npa)", obj2, "Setting user property(FE)");
                    str3 = str5;
                }
            }
            if (obj2 == null) {
                C0047l0 l0Var2 = z0Var.f1413v;
                C0088z0.j(l0Var2);
                l0Var2.E.l("unset");
            } else {
                str5 = str4;
            }
            Z z32 = z0Var.f1414w;
            C0088z0.l(z32);
            z32.f906F.h("non_personalized_ads(_npa)", obj2, "Setting user property(FE)");
            str3 = str5;
        } else {
            str3 = str4;
        }
        Object obj3 = obj2;
        if (!z0Var.b()) {
            Z z6 = z0Var.f1414w;
            C0088z0.l(z6);
            z6.f906F.f("User property not set since app measurement is disabled");
        } else if (z0Var.h()) {
            c2 c2Var = new c2(j, obj3, str3, str);
            C1 o6 = z0Var.o();
            o6.r();
            o6.s();
            o6.D();
            S n6 = ((C0088z0) o6.f768s).n();
            n6.getClass();
            Parcel obtain = Parcel.obtain();
            C0025e.b(c2Var, obtain);
            byte[] marshall = obtain.marshall();
            obtain.recycle();
            if (marshall.length > 131072) {
                Z z7 = ((C0088z0) n6.f768s).f1414w;
                C0088z0.l(z7);
                z7.f911y.f("User property too long for local database. Sending directly to service");
                y2 = false;
            } else {
                y2 = n6.y(1, marshall);
            }
            o6.F(new C0080w1(o6, o6.H(true), y2, (C2371a) c2Var, 0));
        }
    }

    public final void D() {
        r();
        s();
        C0088z0 z0Var = (C0088z0) this.f768s;
        if (z0Var.h()) {
            C0034h hVar = z0Var.f1412u;
            ((C0088z0) hVar.f768s).getClass();
            Boolean D5 = hVar.D("google_analytics_deferred_deep_link_enabled");
            if (D5 != null && D5.booleanValue()) {
                Z z3 = z0Var.f1414w;
                C0088z0.l(z3);
                z3.E.f("Deferred Deep Link feature enabled.");
                C0076v0 v0Var = z0Var.f1415x;
                C0088z0.l(v0Var);
                v0Var.A(new T0(this, 2));
            }
            C1 o6 = z0Var.o();
            o6.r();
            o6.s();
            h2 H3 = o6.H(true);
            o6.D();
            C0088z0 z0Var2 = (C0088z0) o6.f768s;
            z0Var2.f1412u.B((String) null, H.f702c1);
            z0Var2.n().y(3, new byte[0]);
            o6.F(new C0083x1(o6, H3, 1));
            this.f1101K = false;
            C0047l0 l0Var = z0Var.f1413v;
            C0088z0.j(l0Var);
            l0Var.r();
            String string = l0Var.v().getString("previous_os_version", (String) null);
            ((C0088z0) l0Var.f768s).p().t();
            String str = Build.VERSION.RELEASE;
            if (!TextUtils.isEmpty(str) && !str.equals(string)) {
                SharedPreferences.Editor edit = l0Var.v().edit();
                edit.putString("previous_os_version", str);
                edit.apply();
            }
            if (!TextUtils.isEmpty(string)) {
                z0Var.p().t();
                if (!string.equals(str)) {
                    Bundle bundle = new Bundle();
                    bundle.putString("_po", string);
                    y("auto", "_ou", bundle);
                }
            }
        }
    }

    public final void E(Bundle bundle, long j) {
        y.h(bundle);
        Bundle bundle2 = new Bundle(bundle);
        boolean isEmpty = TextUtils.isEmpty(bundle2.getString("app_id"));
        C0088z0 z0Var = (C0088z0) this.f768s;
        if (!isEmpty) {
            Z z3 = z0Var.f1414w;
            C0088z0.l(z3);
            z3.f902A.f("Package name should be null when calling setConditionalUserProperty");
        }
        bundle2.remove("app_id");
        Class<String> cls = String.class;
        Q0.e(bundle2, "app_id", cls, (Object) null);
        Q0.e(bundle2, "origin", cls, (Object) null);
        Q0.e(bundle2, Constants.NAME, cls, (Object) null);
        Q0.e(bundle2, "value", Object.class, (Object) null);
        Q0.e(bundle2, "trigger_event_name", cls, (Object) null);
        Class<Long> cls2 = Long.class;
        Q0.e(bundle2, "trigger_timeout", cls2, 0L);
        Q0.e(bundle2, "timed_out_event_name", cls, (Object) null);
        Class<Bundle> cls3 = Bundle.class;
        Q0.e(bundle2, "timed_out_event_params", cls3, (Object) null);
        Q0.e(bundle2, "triggered_event_name", cls, (Object) null);
        Q0.e(bundle2, "triggered_event_params", cls3, (Object) null);
        Q0.e(bundle2, "time_to_live", cls2, 0L);
        Q0.e(bundle2, "expired_event_name", cls, (Object) null);
        Q0.e(bundle2, "expired_event_params", cls3, (Object) null);
        y.e(bundle2.getString(Constants.NAME));
        y.e(bundle2.getString("origin"));
        y.h(bundle2.get("value"));
        bundle2.putLong("creation_timestamp", j);
        String string = bundle2.getString(Constants.NAME);
        Object obj = bundle2.get("value");
        f2 f2Var = z0Var.f1417z;
        C0088z0.j(f2Var);
        int v02 = f2Var.v0(string);
        T t4 = z0Var.f1391A;
        Z z6 = z0Var.f1414w;
        if (v02 == 0) {
            f2 f2Var2 = z0Var.f1417z;
            C0088z0.j(f2Var2);
            if (f2Var2.E(string, obj) == 0) {
                Object F6 = f2Var2.F(string, obj);
                if (F6 == null) {
                    C0088z0.l(z6);
                    z6.f910x.h(t4.c(string), obj, "Unable to normalize conditional user property value");
                    return;
                }
                Q0.d(bundle2, F6);
                long j5 = bundle2.getLong("trigger_timeout");
                if (TextUtils.isEmpty(bundle2.getString("trigger_event_name")) || (j5 <= 15552000000L && j5 >= 1)) {
                    long j6 = bundle2.getLong("time_to_live");
                    if (j6 > 15552000000L || j6 < 1) {
                        C0088z0.l(z6);
                        z6.f910x.h(t4.c(string), Long.valueOf(j6), "Invalid conditional user property time to live");
                        return;
                    }
                    C0076v0 v0Var = z0Var.f1415x;
                    C0088z0.l(v0Var);
                    v0Var.A(new C0018b1(this, bundle2, 0));
                    return;
                }
                C0088z0.l(z6);
                z6.f910x.h(t4.c(string), Long.valueOf(j5), "Invalid conditional user property timeout");
                return;
            }
            C0088z0.l(z6);
            z6.f910x.h(t4.c(string), obj, "Invalid conditional user property value");
            return;
        }
        C0088z0.l(z6);
        z6.f910x.g("Invalid conditional user property name", t4.c(string));
    }

    public final void F(String str, String str2, Bundle bundle) {
        C0088z0 z0Var = (C0088z0) this.f768s;
        z0Var.f1392B.getClass();
        long currentTimeMillis = System.currentTimeMillis();
        y.e(str);
        Bundle bundle2 = new Bundle();
        bundle2.putString(Constants.NAME, str);
        bundle2.putLong("creation_timestamp", currentTimeMillis);
        if (str2 != null) {
            bundle2.putString("expired_event_name", str2);
            bundle2.putBundle("expired_event_params", bundle);
        }
        C0076v0 v0Var = z0Var.f1415x;
        C0088z0.l(v0Var);
        v0Var.A(new C0018b1(this, bundle2, 1));
    }

    public final void G(P0 p02, long j, boolean z3) {
        r();
        s();
        C0088z0 z0Var = (C0088z0) this.f768s;
        C0047l0 l0Var = z0Var.f1413v;
        C0088z0.j(l0Var);
        P0 y2 = l0Var.y();
        int i6 = (j > this.I ? 1 : (j == this.I ? 0 : -1));
        int i7 = p02.f818b;
        Z z6 = z0Var.f1414w;
        if (i6 > 0 || !P0.l(y2.f818b, i7)) {
            C0047l0 l0Var2 = z0Var.f1413v;
            C0088z0.j(l0Var2);
            l0Var2.r();
            if (P0.l(i7, l0Var2.v().getInt("consent_source", 100))) {
                SharedPreferences.Editor edit = l0Var2.v().edit();
                edit.putString("consent_settings", p02.g());
                edit.putInt("consent_source", i7);
                edit.apply();
                C0088z0.l(z6);
                z6.f906F.g("Setting storage consent(FE)", p02);
                this.I = j;
                if (z0Var.o().B()) {
                    C1 o6 = z0Var.o();
                    o6.r();
                    o6.s();
                    o6.F(new A1(o6, 2));
                } else {
                    C1 o7 = z0Var.o();
                    o7.r();
                    o7.s();
                    if (o7.A()) {
                        o7.F(new C0083x1(o7, o7.H(false)));
                    }
                }
                if (z3) {
                    z0Var.o().v(new AtomicReference());
                    return;
                }
                return;
            }
            C0088z0.l(z6);
            z6.f905D.g("Lower precedence consent source ignored, proposed source", Integer.valueOf(i7));
            return;
        }
        C0088z0.l(z6);
        z6.f905D.g("Dropped out-of-date consent setting, proposed settings", p02);
    }

    public final void H(Boolean bool, boolean z3) {
        r();
        s();
        C0088z0 z0Var = (C0088z0) this.f768s;
        Z z6 = z0Var.f1414w;
        C0088z0.l(z6);
        z6.E.g("Setting app measurement enabled (FE)", bool);
        C0047l0 l0Var = z0Var.f1413v;
        C0088z0.j(l0Var);
        l0Var.r();
        SharedPreferences.Editor edit = l0Var.v().edit();
        if (bool != null) {
            edit.putBoolean("measurement_enabled", bool.booleanValue());
        } else {
            edit.remove("measurement_enabled");
        }
        edit.apply();
        if (z3) {
            l0Var.r();
            SharedPreferences.Editor edit2 = l0Var.v().edit();
            if (bool != null) {
                edit2.putBoolean("measurement_enabled_from_api", bool.booleanValue());
            } else {
                edit2.remove("measurement_enabled_from_api");
            }
            edit2.apply();
        }
        C0076v0 v0Var = z0Var.f1415x;
        C0088z0.l(v0Var);
        v0Var.r();
        if (z0Var.f1405Q || (bool != null && !bool.booleanValue())) {
            I();
        }
    }

    public final void I() {
        long j;
        r();
        C0088z0 z0Var = (C0088z0) this.f768s;
        C0047l0 l0Var = z0Var.f1413v;
        C0088z0.j(l0Var);
        String k5 = l0Var.E.k();
        if (k5 != null) {
            boolean equals = "unset".equals(k5);
            C2399a aVar = z0Var.f1392B;
            if (equals) {
                aVar.getClass();
                C(System.currentTimeMillis(), (Object) null, "app", "_npa");
            } else {
                if (true != "true".equals(k5)) {
                    j = 0;
                } else {
                    j = 1;
                }
                Long valueOf = Long.valueOf(j);
                aVar.getClass();
                Long l5 = valueOf;
                C(System.currentTimeMillis(), l5, "app", "_npa");
            }
        }
        boolean b6 = z0Var.b();
        Z z3 = z0Var.f1414w;
        if (!b6 || !this.f1101K) {
            C0088z0.l(z3);
            z3.E.f("Updating Scion state (FE)");
            C1 o6 = z0Var.o();
            o6.r();
            o6.s();
            o6.F(new C0083x1(o6, o6.H(true), 3));
            return;
        }
        C0088z0.l(z3);
        z3.E.f("Recording app launch after enabling measurement for the first time (FE)");
        D();
        K1 k12 = z0Var.f1416y;
        C0088z0.k(k12);
        k12.f776w.t();
        C0076v0 v0Var = z0Var.f1415x;
        C0088z0.l(v0Var);
        v0Var.A(new T0(this));
    }

    public final void J() {
        C0088z0 z0Var = (C0088z0) this.f768s;
        if ((z0Var.f1409r.getApplicationContext() instanceof Application) && this.f1106u != null) {
            ((Application) z0Var.f1409r.getApplicationContext()).unregisterActivityLifecycleCallbacks(this.f1106u);
        }
    }

    public final void K(Bundle bundle, int i6, long j) {
        Boolean bool;
        String str;
        M0 m02;
        String str2;
        Boolean bool2;
        s();
        P0 p02 = P0.f816c;
        O0[] o0Arr = N0.STORAGE.f792r;
        int length = o0Arr.length;
        int i7 = 0;
        while (true) {
            bool = null;
            if (i7 >= length) {
                str = null;
                break;
            }
            String str3 = o0Arr[i7].f799r;
            if (bundle.containsKey(str3) && (str = bundle.getString(str3)) != null) {
                if (str.equals("granted")) {
                    bool2 = Boolean.TRUE;
                } else if (str.equals("denied")) {
                    bool2 = Boolean.FALSE;
                } else {
                    bool2 = null;
                }
                if (bool2 == null) {
                    break;
                }
            }
            i7++;
        }
        C0088z0 z0Var = (C0088z0) this.f768s;
        if (str != null) {
            Z z3 = z0Var.f1414w;
            C0088z0.l(z3);
            z3.f904C.g("Ignoring invalid consent setting", str);
            Z z6 = z0Var.f1414w;
            C0088z0.l(z6);
            z6.f904C.f("Valid consent values are 'granted', 'denied'");
        }
        C0076v0 v0Var = z0Var.f1415x;
        C0088z0.l(v0Var);
        boolean x6 = v0Var.x();
        P0 b6 = P0.b(i6, bundle);
        Iterator it = b6.f817a.values().iterator();
        while (true) {
            boolean hasNext = it.hasNext();
            m02 = M0.UNINITIALIZED;
            if (hasNext) {
                if (((M0) it.next()) != m02) {
                    M(b6, x6);
                    break;
                }
            } else {
                break;
            }
        }
        r c2 = r.c(i6, bundle);
        Iterator it2 = c2.f1294e.values().iterator();
        while (true) {
            if (it2.hasNext()) {
                if (((M0) it2.next()) != m02) {
                    L(c2, x6);
                    break;
                }
            } else {
                break;
            }
        }
        if (bundle != null) {
            int ordinal = P0.d(bundle.getString("ad_personalization")).ordinal();
            if (ordinal == 2) {
                bool = Boolean.FALSE;
            } else if (ordinal == 3) {
                bool = Boolean.TRUE;
            }
        }
        if (bool != null) {
            if (i6 == -30) {
                str2 = "tcf";
            } else {
                str2 = "app";
            }
            String str4 = str2;
            if (x6) {
                C(j, bool.toString(), str4, "allow_personalized_ads");
                return;
            }
            B(str4, "allow_personalized_ads", bool.toString(), false, j);
        }
    }

    public final void L(r rVar, boolean z3) {
        C0058p pVar = new C0058p(this, rVar);
        if (z3) {
            r();
            pVar.run();
            return;
        }
        C0076v0 v0Var = ((C0088z0) this.f768s).f1415x;
        C0088z0.l(v0Var);
        v0Var.A(pVar);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:42:0x00a2, code lost:
        if (r4 != false) goto L_0x00b5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:43:0x00a4, code lost:
        r14 = ((B2.C0088z0) r13.f768s).f1414w;
        B2.C0088z0.l(r14);
        r14.f905D.g("Ignoring lower-priority consent settings, proposed settings", r5);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:44:0x00b4, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:45:0x00b5, code lost:
        r6 = r13.f1099H.getAndIncrement();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:46:0x00bb, code lost:
        if (r3 == false) goto L_0x00e0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:47:0x00bd, code lost:
        r13.f1110y.set((java.lang.Object) null);
        r4 = r13;
        r3 = new B2.C0021c1(r4, r5, r6, r8, 0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:48:0x00ca, code lost:
        if (r15 == false) goto L_0x00d3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:49:0x00cc, code lost:
        r();
        r3.run();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:50:0x00d2, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:51:0x00d3, code lost:
        r14 = ((B2.C0088z0) r4.f768s).f1415x;
        B2.C0088z0.l(r14);
        r14.C(r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:52:0x00df, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:53:0x00e0, code lost:
        r4 = r13;
        r3 = new B2.C0021c1(r4, r5, r6, r8, 1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:54:0x00e7, code lost:
        if (r15 == false) goto L_0x00f0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:55:0x00e9, code lost:
        r();
        r3.run();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:56:0x00ef, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:58:0x00f2, code lost:
        if (r0 == 30) goto L_0x0104;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:59:0x00f4, code lost:
        if (r0 != -10) goto L_0x00f7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:60:0x00f7, code lost:
        r14 = ((B2.C0088z0) r4.f768s).f1415x;
        B2.C0088z0.l(r14);
        r14.A(r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:61:0x0103, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:62:0x0104, code lost:
        r14 = ((B2.C0088z0) r4.f768s).f1415x;
        B2.C0088z0.l(r14);
        r14.C(r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:63:0x0110, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void M(B2.P0 r14, boolean r15) {
        /*
            r13 = this;
            r13.s()
            int r0 = r14.f818b
            r1 = -10
            if (r0 == r1) goto L_0x003c
            B2.O0 r2 = B2.O0.AD_STORAGE
            java.util.EnumMap r3 = r14.f817a
            java.lang.Object r2 = r3.get(r2)
            B2.M0 r2 = (B2.M0) r2
            if (r2 != 0) goto L_0x0017
            B2.M0 r2 = B2.M0.UNINITIALIZED
        L_0x0017:
            B2.M0 r3 = B2.M0.UNINITIALIZED
            if (r2 != r3) goto L_0x003c
            B2.O0 r2 = B2.O0.ANALYTICS_STORAGE
            java.util.EnumMap r4 = r14.f817a
            java.lang.Object r2 = r4.get(r2)
            B2.M0 r2 = (B2.M0) r2
            if (r2 != 0) goto L_0x0028
            r2 = r3
        L_0x0028:
            if (r2 == r3) goto L_0x002b
            goto L_0x003c
        L_0x002b:
            java.lang.Object r14 = r13.f768s
            B2.z0 r14 = (B2.C0088z0) r14
            B2.Z r14 = r14.f1414w
            B2.C0088z0.l(r14)
            B2.X r14 = r14.f904C
            java.lang.String r15 = "Ignoring empty consent settings"
            r14.f(r15)
            return
        L_0x003c:
            java.lang.Object r2 = r13.f1111z
            monitor-enter(r2)
            B2.P0 r3 = r13.f1098G     // Catch:{ all -> 0x0111 }
            int r3 = r3.f818b     // Catch:{ all -> 0x0111 }
            boolean r3 = B2.P0.l(r0, r3)     // Catch:{ all -> 0x0111 }
            r4 = 0
            if (r3 == 0) goto L_0x009e
            B2.P0 r3 = r13.f1098G     // Catch:{ all -> 0x008d }
            java.util.EnumMap r5 = r14.f817a     // Catch:{ all -> 0x008d }
            java.util.Set r6 = r5.keySet()     // Catch:{ all -> 0x008d }
            B2.O0[] r7 = new B2.O0[r4]     // Catch:{ all -> 0x008d }
            java.lang.Object[] r6 = r6.toArray(r7)     // Catch:{ all -> 0x008d }
            B2.O0[] r6 = (B2.O0[]) r6     // Catch:{ all -> 0x008d }
            int r7 = r6.length     // Catch:{ all -> 0x008d }
            r8 = r4
        L_0x005c:
            r9 = 1
            if (r8 >= r7) goto L_0x007a
            r10 = r6[r8]     // Catch:{ all -> 0x008d }
            java.lang.Object r11 = r5.get(r10)     // Catch:{ all -> 0x008d }
            B2.M0 r11 = (B2.M0) r11     // Catch:{ all -> 0x008d }
            java.util.EnumMap r12 = r3.f817a     // Catch:{ all -> 0x008d }
            java.lang.Object r10 = r12.get(r10)     // Catch:{ all -> 0x008d }
            B2.M0 r10 = (B2.M0) r10     // Catch:{ all -> 0x008d }
            B2.M0 r12 = B2.M0.DENIED     // Catch:{ all -> 0x008d }
            if (r11 != r12) goto L_0x0077
            if (r10 == r12) goto L_0x0077
            r3 = r9
            goto L_0x007b
        L_0x0077:
            int r8 = r8 + 1
            goto L_0x005c
        L_0x007a:
            r3 = r4
        L_0x007b:
            B2.O0 r5 = B2.O0.ANALYTICS_STORAGE     // Catch:{ all -> 0x008d }
            boolean r6 = r14.i(r5)     // Catch:{ all -> 0x008d }
            if (r6 == 0) goto L_0x0092
            B2.P0 r6 = r13.f1098G     // Catch:{ all -> 0x008d }
            boolean r5 = r6.i(r5)     // Catch:{ all -> 0x008d }
            if (r5 != 0) goto L_0x0092
            r4 = r9
            goto L_0x0092
        L_0x008d:
            r0 = move-exception
            r14 = r0
            r4 = r13
            goto L_0x0114
        L_0x0092:
            B2.P0 r5 = r13.f1098G     // Catch:{ all -> 0x008d }
            B2.P0 r14 = r14.k(r5)     // Catch:{ all -> 0x008d }
            r13.f1098G = r14     // Catch:{ all -> 0x008d }
            r8 = r4
            r4 = r9
        L_0x009c:
            r5 = r14
            goto L_0x00a1
        L_0x009e:
            r3 = r4
            r8 = r3
            goto L_0x009c
        L_0x00a1:
            monitor-exit(r2)     // Catch:{ all -> 0x0111 }
            if (r4 != 0) goto L_0x00b5
            java.lang.Object r14 = r13.f768s
            B2.z0 r14 = (B2.C0088z0) r14
            B2.Z r14 = r14.f1414w
            B2.C0088z0.l(r14)
            B2.X r14 = r14.f905D
            java.lang.String r15 = "Ignoring lower-priority consent settings, proposed settings"
            r14.g(r15, r5)
            return
        L_0x00b5:
            java.util.concurrent.atomic.AtomicLong r14 = r13.f1099H
            long r6 = r14.getAndIncrement()
            if (r3 == 0) goto L_0x00e0
            java.util.concurrent.atomic.AtomicReference r14 = r13.f1110y
            r0 = 0
            r14.set(r0)
            B2.c1 r3 = new B2.c1
            r9 = 0
            r4 = r13
            r3.<init>(r4, r5, r6, r8, r9)
            if (r15 == 0) goto L_0x00d3
            r13.r()
            r3.run()
            return
        L_0x00d3:
            java.lang.Object r14 = r4.f768s
            B2.z0 r14 = (B2.C0088z0) r14
            B2.v0 r14 = r14.f1415x
            B2.C0088z0.l(r14)
            r14.C(r3)
            return
        L_0x00e0:
            r4 = r13
            B2.c1 r3 = new B2.c1
            r9 = 1
            r3.<init>(r4, r5, r6, r8, r9)
            if (r15 == 0) goto L_0x00f0
            r13.r()
            r3.run()
            return
        L_0x00f0:
            r14 = 30
            if (r0 == r14) goto L_0x0104
            if (r0 != r1) goto L_0x00f7
            goto L_0x0104
        L_0x00f7:
            java.lang.Object r14 = r4.f768s
            B2.z0 r14 = (B2.C0088z0) r14
            B2.v0 r14 = r14.f1415x
            B2.C0088z0.l(r14)
            r14.A(r3)
            return
        L_0x0104:
            java.lang.Object r14 = r4.f768s
            B2.z0 r14 = (B2.C0088z0) r14
            B2.v0 r14 = r14.f1415x
            B2.C0088z0.l(r14)
            r14.C(r3)
            return
        L_0x0111:
            r0 = move-exception
            r4 = r13
        L_0x0113:
            r14 = r0
        L_0x0114:
            monitor-exit(r2)     // Catch:{ all -> 0x0116 }
            throw r14
        L_0x0116:
            r0 = move-exception
            goto L_0x0113
        */
        throw new UnsupportedOperationException("Method not decompiled: B2.C0033g1.M(B2.P0, boolean):void");
    }

    public final void N() {
        O3.a();
        C0088z0 z0Var = (C0088z0) this.f768s;
        if (z0Var.f1412u.B((String) null, H.f677Q0)) {
            C0076v0 v0Var = z0Var.f1415x;
            C0088z0.l(v0Var);
            boolean x6 = v0Var.x();
            Z z3 = z0Var.f1414w;
            if (x6) {
                C0088z0.l(z3);
                z3.f910x.f("Cannot get trigger URIs from analytics worker thread");
            } else if (!W.b()) {
                s();
                C0088z0.l(z3);
                z3.f906F.f("Getting trigger URIs (FE)");
                AtomicReference atomicReference = new AtomicReference();
                C0088z0.l(v0Var);
                v0Var.B(atomicReference, 10000, "get trigger URIs", new C0015a1(this, atomicReference, 5, false));
                List list = (List) atomicReference.get();
                if (list == null) {
                    C0088z0.l(z3);
                    z3.f912z.f("Timed out waiting for get trigger URIs");
                    return;
                }
                C0088z0.l(v0Var);
                v0Var.A(new C0058p(8, (Object) this, (Object) list));
            } else {
                C0088z0.l(z3);
                z3.f910x.f("Cannot get trigger URIs from main thread");
            }
        }
    }

    public final PriorityQueue O() {
        if (this.E == null) {
            this.E = new PriorityQueue(Comparator.comparing(C0027e1.f1027a, i.f488s));
        }
        return this.E;
    }

    public final void P() {
        O1 o1;
        r();
        this.f1097F = false;
        if (!O().isEmpty() && !this.f1093A && (o1 = (O1) O().poll()) != null) {
            C0088z0 z0Var = (C0088z0) this.f768s;
            f2 f2Var = z0Var.f1417z;
            C0088z0.j(f2Var);
            if (f2Var.f1087x == null) {
                f2Var.f1087x = d.b(((C0088z0) f2Var.f768s).f1409r);
            }
            d dVar = f2Var.f1087x;
            if (dVar != null) {
                this.f1093A = true;
                Z z3 = z0Var.f1414w;
                C0088z0.l(z3);
                X x6 = z3.f906F;
                String str = o1.f800r;
                x6.g("Registering trigger URI", str);
                c f6 = dVar.f(Uri.parse(str));
                if (f6 == null) {
                    this.f1093A = false;
                    O().add(o1);
                    return;
                }
                f6.a(new b(0, f6, new j(this, o1)), new V0(this));
            }
        }
    }

    public final boolean u() {
        return false;
    }

    public final void v(P0 p02) {
        boolean z3;
        Boolean bool;
        r();
        if ((!p02.i(O0.ANALYTICS_STORAGE) || !p02.i(O0.AD_STORAGE)) && !((C0088z0) this.f768s).o().A()) {
            z3 = false;
        } else {
            z3 = true;
        }
        C0088z0 z0Var = (C0088z0) this.f768s;
        C0076v0 v0Var = z0Var.f1415x;
        C0088z0.l(v0Var);
        v0Var.r();
        if (z3 != z0Var.f1405Q) {
            C0076v0 v0Var2 = z0Var.f1415x;
            C0088z0.l(v0Var2);
            v0Var2.r();
            z0Var.f1405Q = z3;
            C0047l0 l0Var = ((C0088z0) this.f768s).f1413v;
            C0088z0.j(l0Var);
            l0Var.r();
            if (l0Var.v().contains("measurement_enabled_from_api")) {
                bool = Boolean.valueOf(l0Var.v().getBoolean("measurement_enabled_from_api", true));
            } else {
                bool = null;
            }
            if (!z3 || bool == null || bool.booleanValue()) {
                H(Boolean.valueOf(z3), false);
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:20:0x0055, code lost:
        if (r4 > 500) goto L_0x0057;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:0x008c, code lost:
        if (r6 > 500) goto L_0x008e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:49:0x00e6, code lost:
        r1 = (B2.C0088z0) r13.f768s;
        r2 = r1.f1414w;
        B2.C0088z0.l(r2);
        r2 = r2.f906F;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:50:0x00f1, code lost:
        if (r5 != null) goto L_0x00f6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:51:0x00f3, code lost:
        r3 = "null";
     */
    /* JADX WARNING: Code restructure failed: missing block: B:52:0x00f6, code lost:
        r3 = r5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:53:0x00f7, code lost:
        if (r6 != null) goto L_0x00fc;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:54:0x00f9, code lost:
        r4 = "null";
     */
    /* JADX WARNING: Code restructure failed: missing block: B:55:0x00fc, code lost:
        r4 = r6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:56:0x00fd, code lost:
        r2.h(r3, r4, "Logging screen view with name, class");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:57:0x0104, code lost:
        if (r13.f1317u != null) goto L_0x0109;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:58:0x0106, code lost:
        r2 = r13.f1318v;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:59:0x0109, code lost:
        r2 = r13.f1317u;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:60:0x010b, code lost:
        r3 = r1.f1417z;
        B2.C0088z0.j(r3);
        r4 = new B2.C0057o1(r5, r6, r3.m0(), true, r18);
        r13.f1317u = r4;
        r13.f1318v = r2;
        r13.f1313A = r4;
        r1.f1392B.getClass();
        r5 = android.os.SystemClock.elapsedRealtime();
        r1 = r1.f1415x;
        B2.C0088z0.l(r1);
        r1.A(new B2.C0(r13, r0, r4, r2, r5));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:61:0x0141, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void w(java.lang.String r13, java.lang.String r14, android.os.Bundle r15, boolean r16, boolean r17, long r18) {
        /*
            r12 = this;
            if (r15 != 0) goto L_0x0008
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
            goto L_0x0009
        L_0x0008:
            r0 = r15
        L_0x0009:
            java.lang.String r1 = "screen_view"
            boolean r1 = java.util.Objects.equals(r14, r1)
            r2 = 0
            if (r1 == 0) goto L_0x0144
            java.lang.Object r13 = r12.f768s
            B2.z0 r13 = (B2.C0088z0) r13
            B2.s1 r13 = r13.f1393C
            B2.C0088z0.k(r13)
            java.lang.Object r1 = r13.f1316D
            monitor-enter(r1)
            boolean r3 = r13.f1315C     // Catch:{ all -> 0x0034 }
            if (r3 != 0) goto L_0x0038
            java.lang.Object r13 = r13.f768s     // Catch:{ all -> 0x0034 }
            B2.z0 r13 = (B2.C0088z0) r13     // Catch:{ all -> 0x0034 }
            B2.Z r13 = r13.f1414w     // Catch:{ all -> 0x0034 }
            B2.C0088z0.l(r13)     // Catch:{ all -> 0x0034 }
            B2.X r13 = r13.f904C     // Catch:{ all -> 0x0034 }
            java.lang.String r0 = "Cannot log screen view event when the app is in the background."
            r13.f(r0)     // Catch:{ all -> 0x0034 }
            monitor-exit(r1)     // Catch:{ all -> 0x0034 }
            return
        L_0x0034:
            r0 = move-exception
            r13 = r0
            goto L_0x0142
        L_0x0038:
            java.lang.String r3 = "screen_name"
            java.lang.String r5 = r0.getString(r3)     // Catch:{ all -> 0x0034 }
            r3 = 500(0x1f4, float:7.0E-43)
            if (r5 == 0) goto L_0x0071
            int r4 = r5.length()     // Catch:{ all -> 0x0034 }
            if (r4 <= 0) goto L_0x0057
            int r4 = r5.length()     // Catch:{ all -> 0x0034 }
            java.lang.Object r6 = r13.f768s     // Catch:{ all -> 0x0034 }
            B2.z0 r6 = (B2.C0088z0) r6     // Catch:{ all -> 0x0034 }
            B2.h r6 = r6.f1412u     // Catch:{ all -> 0x0034 }
            r6.getClass()     // Catch:{ all -> 0x0034 }
            if (r4 <= r3) goto L_0x0071
        L_0x0057:
            java.lang.Object r13 = r13.f768s     // Catch:{ all -> 0x0034 }
            B2.z0 r13 = (B2.C0088z0) r13     // Catch:{ all -> 0x0034 }
            B2.Z r13 = r13.f1414w     // Catch:{ all -> 0x0034 }
            B2.C0088z0.l(r13)     // Catch:{ all -> 0x0034 }
            B2.X r13 = r13.f904C     // Catch:{ all -> 0x0034 }
            java.lang.String r0 = "Invalid screen name length for screen view. Length"
            int r2 = r5.length()     // Catch:{ all -> 0x0034 }
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch:{ all -> 0x0034 }
            r13.g(r0, r2)     // Catch:{ all -> 0x0034 }
            monitor-exit(r1)     // Catch:{ all -> 0x0034 }
            return
        L_0x0071:
            java.lang.String r4 = "screen_class"
            java.lang.String r4 = r0.getString(r4)     // Catch:{ all -> 0x0034 }
            if (r4 == 0) goto L_0x00a8
            int r6 = r4.length()     // Catch:{ all -> 0x0034 }
            if (r6 <= 0) goto L_0x008e
            int r6 = r4.length()     // Catch:{ all -> 0x0034 }
            java.lang.Object r7 = r13.f768s     // Catch:{ all -> 0x0034 }
            B2.z0 r7 = (B2.C0088z0) r7     // Catch:{ all -> 0x0034 }
            B2.h r7 = r7.f1412u     // Catch:{ all -> 0x0034 }
            r7.getClass()     // Catch:{ all -> 0x0034 }
            if (r6 <= r3) goto L_0x00a8
        L_0x008e:
            java.lang.Object r13 = r13.f768s     // Catch:{ all -> 0x0034 }
            B2.z0 r13 = (B2.C0088z0) r13     // Catch:{ all -> 0x0034 }
            B2.Z r13 = r13.f1414w     // Catch:{ all -> 0x0034 }
            B2.C0088z0.l(r13)     // Catch:{ all -> 0x0034 }
            B2.X r13 = r13.f904C     // Catch:{ all -> 0x0034 }
            java.lang.String r0 = "Invalid screen class length for screen view. Length"
            int r2 = r4.length()     // Catch:{ all -> 0x0034 }
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch:{ all -> 0x0034 }
            r13.g(r0, r2)     // Catch:{ all -> 0x0034 }
            monitor-exit(r1)     // Catch:{ all -> 0x0034 }
            return
        L_0x00a8:
            if (r4 != 0) goto L_0x00b4
            com.google.android.gms.internal.measurement.W r3 = r13.f1321y     // Catch:{ all -> 0x0034 }
            if (r3 == 0) goto L_0x00b6
            java.lang.String r3 = r3.f18267s     // Catch:{ all -> 0x0034 }
            java.lang.String r4 = r13.y(r3)     // Catch:{ all -> 0x0034 }
        L_0x00b4:
            r6 = r4
            goto L_0x00b9
        L_0x00b6:
            java.lang.String r4 = "Activity"
            goto L_0x00b4
        L_0x00b9:
            B2.o1 r3 = r13.f1317u     // Catch:{ all -> 0x0034 }
            boolean r4 = r13.f1322z     // Catch:{ all -> 0x0034 }
            if (r4 == 0) goto L_0x00e5
            if (r3 == 0) goto L_0x00e5
            r13.f1322z = r2     // Catch:{ all -> 0x0034 }
            java.lang.String r2 = r3.f1265b     // Catch:{ all -> 0x0034 }
            boolean r2 = java.util.Objects.equals(r2, r6)     // Catch:{ all -> 0x0034 }
            java.lang.String r3 = r3.f1264a     // Catch:{ all -> 0x0034 }
            boolean r3 = java.util.Objects.equals(r3, r5)     // Catch:{ all -> 0x0034 }
            if (r2 == 0) goto L_0x00e5
            if (r3 == 0) goto L_0x00e5
            java.lang.Object r13 = r13.f768s     // Catch:{ all -> 0x0034 }
            B2.z0 r13 = (B2.C0088z0) r13     // Catch:{ all -> 0x0034 }
            B2.Z r13 = r13.f1414w     // Catch:{ all -> 0x0034 }
            B2.C0088z0.l(r13)     // Catch:{ all -> 0x0034 }
            B2.X r13 = r13.f904C     // Catch:{ all -> 0x0034 }
            java.lang.String r0 = "Ignoring call to log screen view event with duplicate parameters."
            r13.f(r0)     // Catch:{ all -> 0x0034 }
            monitor-exit(r1)     // Catch:{ all -> 0x0034 }
            return
        L_0x00e5:
            monitor-exit(r1)     // Catch:{ all -> 0x0034 }
            java.lang.Object r1 = r13.f768s
            B2.z0 r1 = (B2.C0088z0) r1
            B2.Z r2 = r1.f1414w
            B2.C0088z0.l(r2)
            B2.X r2 = r2.f906F
            if (r5 != 0) goto L_0x00f6
            java.lang.String r3 = "null"
            goto L_0x00f7
        L_0x00f6:
            r3 = r5
        L_0x00f7:
            if (r6 != 0) goto L_0x00fc
            java.lang.String r4 = "null"
            goto L_0x00fd
        L_0x00fc:
            r4 = r6
        L_0x00fd:
            java.lang.String r7 = "Logging screen view with name, class"
            r2.h(r3, r4, r7)
            B2.o1 r2 = r13.f1317u
            if (r2 != 0) goto L_0x0109
            B2.o1 r2 = r13.f1318v
            goto L_0x010b
        L_0x0109:
            B2.o1 r2 = r13.f1317u
        L_0x010b:
            B2.o1 r4 = new B2.o1
            B2.f2 r3 = r1.f1417z
            B2.C0088z0.j(r3)
            long r7 = r3.m0()
            r9 = 1
            r10 = r18
            r4.<init>(r5, r6, r7, r9, r10)
            r13.f1317u = r4
            r13.f1318v = r2
            r13.f1313A = r4
            m2.a r3 = r1.f1392B
            r3.getClass()
            long r5 = android.os.SystemClock.elapsedRealtime()
            B2.v0 r1 = r1.f1415x
            B2.C0088z0.l(r1)
            B2.C0 r3 = new B2.C0
            r14 = r13
            r15 = r0
            r17 = r2
            r13 = r3
            r16 = r4
            r18 = r5
            r13.<init>((B2.C0068s1) r14, (android.os.Bundle) r15, (B2.C0057o1) r16, (B2.C0057o1) r17, (long) r18)
            r1.A(r13)
            return
        L_0x0142:
            monitor-exit(r1)     // Catch:{ all -> 0x0034 }
            throw r13
        L_0x0144:
            r1 = 1
            if (r17 == 0) goto L_0x0151
            A.j r3 = r12.f1107v
            if (r3 == 0) goto L_0x0151
            boolean r3 = B2.f2.O(r14)
            if (r3 == 0) goto L_0x0153
        L_0x0151:
            r10 = r1
            goto L_0x0154
        L_0x0153:
            r10 = r2
        L_0x0154:
            if (r13 != 0) goto L_0x0158
            java.lang.String r13 = "app"
        L_0x0158:
            r4 = r13
            android.os.Bundle r8 = new android.os.Bundle
            r8.<init>(r0)
            java.util.Set r13 = r8.keySet()
            java.util.Iterator r13 = r13.iterator()
        L_0x0166:
            boolean r0 = r13.hasNext()
            if (r0 == 0) goto L_0x01c3
            java.lang.Object r0 = r13.next()
            java.lang.String r0 = (java.lang.String) r0
            java.lang.Object r1 = r8.get(r0)
            boolean r3 = r1 instanceof android.os.Bundle
            if (r3 == 0) goto L_0x0185
            android.os.Bundle r3 = new android.os.Bundle
            android.os.Bundle r1 = (android.os.Bundle) r1
            r3.<init>(r1)
            r8.putBundle(r0, r3)
            goto L_0x0166
        L_0x0185:
            boolean r0 = r1 instanceof android.os.Parcelable[]
            if (r0 == 0) goto L_0x01a1
            android.os.Parcelable[] r1 = (android.os.Parcelable[]) r1
            r0 = r2
        L_0x018c:
            int r3 = r1.length
            if (r0 >= r3) goto L_0x0166
            r3 = r1[r0]
            boolean r6 = r3 instanceof android.os.Bundle
            if (r6 == 0) goto L_0x019e
            android.os.Bundle r6 = new android.os.Bundle
            android.os.Bundle r3 = (android.os.Bundle) r3
            r6.<init>(r3)
            r1[r0] = r6
        L_0x019e:
            int r0 = r0 + 1
            goto L_0x018c
        L_0x01a1:
            boolean r0 = r1 instanceof java.util.List
            if (r0 == 0) goto L_0x0166
            java.util.List r1 = (java.util.List) r1
            r0 = r2
        L_0x01a8:
            int r3 = r1.size()
            if (r0 >= r3) goto L_0x0166
            java.lang.Object r3 = r1.get(r0)
            boolean r6 = r3 instanceof android.os.Bundle
            if (r6 == 0) goto L_0x01c0
            android.os.Bundle r6 = new android.os.Bundle
            android.os.Bundle r3 = (android.os.Bundle) r3
            r6.<init>(r3)
            r1.set(r0, r6)
        L_0x01c0:
            int r0 = r0 + 1
            goto L_0x01a8
        L_0x01c3:
            java.lang.Object r13 = r12.f768s
            B2.z0 r13 = (B2.C0088z0) r13
            B2.v0 r13 = r13.f1415x
            B2.C0088z0.l(r13)
            B2.Z0 r2 = new B2.Z0
            r3 = r12
            r5 = r14
            r11 = r16
            r9 = r17
            r6 = r18
            r2.<init>(r3, r4, r5, r6, r8, r9, r10, r11)
            r13.A(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: B2.C0033g1.w(java.lang.String, java.lang.String, android.os.Bundle, boolean, boolean, long):void");
    }

    public final void x() {
        C0088z0 z0Var;
        String str;
        L1 l12;
        L1 l13;
        C0033g1 g1Var;
        String str2;
        String str3;
        int i6;
        int i7;
        String str4;
        U1 u12;
        boolean z3;
        boolean z6;
        n nVar;
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        int a6;
        int i8;
        int i9;
        int i10;
        Object obj6;
        Object obj7;
        Object obj8;
        Object obj9;
        r();
        C0088z0 z0Var2 = (C0088z0) this.f768s;
        Z z7 = z0Var2.f1414w;
        C0088z0.l(z7);
        z7.E.f("Handle tcf update.");
        C0047l0 l0Var = z0Var2.f1413v;
        C0088z0.j(l0Var);
        SharedPreferences w6 = l0Var.w();
        HashMap hashMap = new HashMap();
        G g6 = H.f693Z0;
        int i11 = 2;
        C0047l0 l0Var2 = l0Var;
        G g7 = g6;
        if (((Boolean) g6.a((Object) null)).booleanValue()) {
            K2.i iVar = N1.f793a;
            T1 t12 = T1.IAB_TCF_PURPOSE_STORE_AND_ACCESS_INFORMATION_ON_A_DEVICE;
            M1 m1 = M1.f786r;
            z0Var = z0Var2;
            AbstractMap.SimpleImmutableEntry simpleImmutableEntry = new AbstractMap.SimpleImmutableEntry(t12, m1);
            T1 t13 = T1.IAB_TCF_PURPOSE_SELECT_BASIC_ADS;
            String str5 = "";
            M1 m12 = M1.f787s;
            Object obj10 = "CmpSdkID";
            AbstractMap.SimpleImmutableEntry simpleImmutableEntry2 = new AbstractMap.SimpleImmutableEntry(t13, m12);
            T1 t14 = T1.IAB_TCF_PURPOSE_CREATE_A_PERSONALISED_ADS_PROFILE;
            AbstractMap.SimpleImmutableEntry simpleImmutableEntry3 = simpleImmutableEntry2;
            AbstractMap.SimpleImmutableEntry simpleImmutableEntry4 = new AbstractMap.SimpleImmutableEntry(t14, m1);
            T1 t15 = T1.IAB_TCF_PURPOSE_SELECT_PERSONALISED_ADS;
            Object obj11 = "PolicyVersion";
            AbstractMap.SimpleImmutableEntry simpleImmutableEntry5 = new AbstractMap.SimpleImmutableEntry(t15, m1);
            T1 t16 = T1.IAB_TCF_PURPOSE_MEASURE_AD_PERFORMANCE;
            Object obj12 = "EnableAdvertiserConsentMode";
            List asList = Arrays.asList(new Map.Entry[]{simpleImmutableEntry, simpleImmutableEntry3, simpleImmutableEntry4, simpleImmutableEntry5, new AbstractMap.SimpleImmutableEntry(t16, m12), new AbstractMap.SimpleImmutableEntry(T1.IAB_TCF_PURPOSE_APPLY_MARKET_RESEARCH_TO_GENERATE_AUDIENCE_INSIGHTS, m12), new AbstractMap.SimpleImmutableEntry(T1.IAB_TCF_PURPOSE_DEVELOP_AND_IMPROVE_PRODUCTS, m12)});
            if (asList != null) {
                i6 = asList.size();
            } else {
                i6 = 4;
            }
            Object obj13 = "gdprApplies";
            a aVar = new a(i6, 1);
            aVar.h(asList);
            n d6 = aVar.d();
            int i12 = g.f2570t;
            p pVar = new p("CH");
            boolean contains = w6.contains("IABTCF_TCString");
            int b6 = N1.b(w6, "IABTCF_CmpSdkID");
            int b7 = N1.b(w6, "IABTCF_PolicyVersion");
            int b8 = N1.b(w6, "IABTCF_gdprApplies");
            int i13 = b6;
            int b9 = N1.b(w6, "IABTCF_PurposeOneTreatment");
            int b10 = N1.b(w6, "IABTCF_EnableAdvertiserConsentMode");
            p pVar2 = pVar;
            String a7 = N1.a(w6, "IABTCF_PublisherCC");
            int i14 = b7;
            boolean z8 = contains;
            char[] cArr = new char[5];
            a aVar2 = new a(4, 1);
            l lVar = d6.f2588s;
            if (lVar == null) {
                str4 = a7;
                i7 = b9;
                l lVar2 = new l(d6, new m(d6.f2591v, 0, d6.f2592w));
                d6.f2588s = lVar2;
                lVar = lVar2;
            } else {
                i7 = b9;
                str4 = a7;
            }
            q p6 = lVar.iterator();
            while (true) {
                boolean hasNext = p6.hasNext();
                u12 = U1.PURPOSE_RESTRICTION_UNDEFINED;
                if (!hasNext) {
                    break;
                }
                T1 t17 = (T1) p6.next();
                int a8 = t17.a();
                q qVar = p6;
                n nVar2 = d6;
                StringBuilder sb = new StringBuilder(String.valueOf(a8).length() + 28);
                sb.append("IABTCF_PublisherRestrictions");
                sb.append(a8);
                String a9 = N1.a(w6, sb.toString());
                if (!TextUtils.isEmpty(a9) && a9.length() >= 755) {
                    int digit = Character.digit(a9.charAt(754), 10);
                    U1 u13 = U1.PURPOSE_RESTRICTION_NOT_ALLOWED;
                    if (digit < 0 || digit > U1.values().length || digit == 0) {
                        u12 = u13;
                    } else if (digit == 1) {
                        u12 = U1.PURPOSE_RESTRICTION_REQUIRE_CONSENT;
                    } else if (digit == i11) {
                        u12 = U1.PURPOSE_RESTRICTION_REQUIRE_LEGITIMATE_INTEREST;
                    }
                }
                aVar2.g(t17, u12);
                p6 = qVar;
                d6 = nVar2;
                i11 = 2;
            }
            n nVar3 = d6;
            n d7 = aVar2.d();
            String a10 = N1.a(w6, "IABTCF_PurposeConsents");
            String a11 = N1.a(w6, "IABTCF_VendorConsents");
            if (TextUtils.isEmpty(a11) || a11.length() < 755 || a11.charAt(754) != '1') {
                z3 = false;
            } else {
                z3 = true;
            }
            String a12 = N1.a(w6, "IABTCF_PurposeLegitimateInterests");
            String a13 = N1.a(w6, "IABTCF_VendorLegitimateInterests");
            if (TextUtils.isEmpty(a13) || a13.length() < 755 || a13.charAt(754) != '1') {
                z6 = false;
            } else {
                z6 = true;
            }
            cArr[0] = '2';
            if (!((Boolean) H.f696a1.a((Object) null)).booleanValue() || z8) {
                U1 u14 = (U1) d7.get(t14);
                U1 u15 = (U1) d7.get(t15);
                U1 u16 = (U1) d7.get(t16);
                n nVar4 = d7;
                U1 u17 = (U1) d7.get(t12);
                U1 u18 = u12;
                a aVar3 = new a(4, 1);
                aVar3.g("Version", "2");
                if (true != z3) {
                    obj = "0";
                } else {
                    obj = "1";
                }
                boolean z9 = z3;
                aVar3.g("VendorConsent", obj);
                if (true != z6) {
                    obj2 = "0";
                } else {
                    obj2 = "1";
                }
                aVar3.g("VendorLegitimateInterest", obj2);
                if (b8 != 1) {
                    obj3 = "0";
                } else {
                    obj3 = "1";
                }
                aVar3.g(obj13, obj3);
                if (b10 != 1) {
                    obj4 = "0";
                } else {
                    obj4 = "1";
                }
                aVar3.g(obj12, obj4);
                aVar3.g(obj11, String.valueOf(i14));
                aVar3.g(obj10, String.valueOf(i13));
                int i15 = i7;
                if (i15 != 1) {
                    obj5 = "0";
                } else {
                    obj5 = "1";
                }
                aVar3.g("PurposeOneTreatment", obj5);
                String str6 = str4;
                aVar3.g("PublisherCC", str6);
                if (u17 != null) {
                    a6 = u17.a();
                } else {
                    a6 = u18.a();
                }
                int i16 = b10;
                aVar3.g("PublisherRestrictions1", String.valueOf(a6));
                if (u14 != null) {
                    i8 = u14.a();
                } else {
                    i8 = u18.a();
                }
                aVar3.g("PublisherRestrictions3", String.valueOf(i8));
                if (u15 != null) {
                    i9 = u15.a();
                } else {
                    i9 = u18.a();
                }
                aVar3.g("PublisherRestrictions4", String.valueOf(i9));
                if (u16 != null) {
                    i10 = u16.a();
                } else {
                    i10 = u18.a();
                }
                aVar3.g("PublisherRestrictions7", String.valueOf(i10));
                String e4 = N1.e(t12, a10, a12);
                String e6 = N1.e(t14, a10, a12);
                String e7 = N1.e(t15, a10, a12);
                int i17 = i15;
                String e8 = N1.e(t16, a10, a12);
                String str7 = a10;
                P5.m.b("Purpose1", e4);
                P5.m.b("Purpose3", e6);
                P5.m.b("Purpose4", e7);
                P5.m.b("Purpose7", e8);
                aVar3.h(n.a(4, new Object[]{"Purpose1", e4, "Purpose3", e6, "Purpose4", e7, "Purpose7", e8}, (a) null).entrySet());
                int i18 = b8;
                String str8 = a12;
                boolean z10 = z6;
                String str9 = str6;
                n nVar5 = nVar3;
                n nVar6 = nVar4;
                char[] cArr2 = cArr;
                n nVar7 = nVar5;
                n nVar8 = nVar6;
                p pVar3 = pVar2;
                char[] cArr3 = cArr2;
                int i19 = i16;
                int i20 = i18;
                int i21 = i17;
                String str10 = str9;
                String str11 = str7;
                String str12 = str8;
                boolean z11 = z9;
                boolean z12 = z10;
                if (true != N1.c(t12, nVar5, nVar6, pVar2, cArr2, i16, i18, i17, str9, str7, str8, z9, z10)) {
                    obj6 = "0";
                } else {
                    obj6 = "1";
                }
                if (true != N1.c(t14, nVar7, nVar8, pVar3, cArr3, i19, i20, i21, str10, str11, str12, z11, z12)) {
                    obj7 = "0";
                } else {
                    obj7 = "1";
                }
                if (true != N1.c(t15, nVar7, nVar8, pVar3, cArr3, i19, i20, i21, str10, str11, str12, z11, z12)) {
                    obj8 = "0";
                } else {
                    obj8 = "1";
                }
                char[] cArr4 = cArr3;
                if (true != N1.c(t16, nVar7, nVar8, pVar3, cArr3, i19, i20, i21, str10, str11, str12, z11, z12)) {
                    obj9 = "0";
                } else {
                    obj9 = "1";
                }
                aVar3.h(n.a(5, new Object[]{"AuthorizePurpose1", obj6, "AuthorizePurpose3", obj7, "AuthorizePurpose4", obj8, "AuthorizePurpose7", obj9, "PurposeDiagnostics", new String(cArr4)}, (a) null).entrySet());
                nVar = aVar3.d();
            } else {
                nVar = n.f2586x;
            }
            l12 = new L1(nVar);
            str = str5;
        } else {
            z0Var = z0Var2;
            Object obj14 = "CmpSdkID";
            Object obj15 = "PolicyVersion";
            Object obj16 = "EnableAdvertiserConsentMode";
            Object obj17 = "gdprApplies";
            String a14 = N1.a(w6, "IABTCF_VendorConsents");
            str = "";
            if (!str.equals(a14) && a14.length() > 754) {
                hashMap.put("GoogleConsent", String.valueOf(a14.charAt(754)));
            }
            int b11 = N1.b(w6, "IABTCF_gdprApplies");
            if (b11 != -1) {
                hashMap.put(obj17, String.valueOf(b11));
            }
            int b12 = N1.b(w6, "IABTCF_EnableAdvertiserConsentMode");
            if (b12 != -1) {
                hashMap.put(obj16, String.valueOf(b12));
            }
            int b13 = N1.b(w6, "IABTCF_PolicyVersion");
            if (b13 != -1) {
                hashMap.put(obj15, String.valueOf(b13));
            }
            String a15 = N1.a(w6, "IABTCF_PurposeConsents");
            if (!str.equals(a15)) {
                hashMap.put("PurposeConsents", a15);
            }
            int b14 = N1.b(w6, "IABTCF_CmpSdkID");
            if (b14 != -1) {
                hashMap.put(obj14, String.valueOf(b14));
            }
            l12 = new L1(hashMap);
        }
        C0088z0 z0Var3 = z0Var;
        Z z13 = z0Var3.f1414w;
        C0088z0.l(z13);
        X x6 = z13.f906F;
        x6.g("Tcf preferences read", l12);
        boolean B6 = z0Var3.f1412u.B((String) null, g7);
        C2399a aVar4 = z0Var3.f1392B;
        if (B6) {
            l0Var2.r();
            String string = l0Var2.v().getString("stored_tcf_param", str);
            HashMap hashMap2 = new HashMap();
            if (TextUtils.isEmpty(string)) {
                l13 = new L1(hashMap2);
            } else {
                for (String split : string.split(";")) {
                    String[] split2 = split.split("=");
                    if (split2.length >= 2) {
                        if (N1.f793a.contains(split2[0])) {
                            hashMap2.put(split2[0], split2[1]);
                        }
                    }
                }
                l13 = new L1(hashMap2);
            }
            if (l0Var2.z(l12)) {
                Bundle b15 = l12.b();
                C0088z0.l(z13);
                x6.g("Consent generated from Tcf", b15);
                if (b15 != Bundle.EMPTY) {
                    aVar4.getClass();
                    g1Var = this;
                    g1Var.K(b15, -30, System.currentTimeMillis());
                } else {
                    g1Var = this;
                }
                Bundle bundle = new Bundle();
                HashMap hashMap3 = l13.f779a;
                if (hashMap3.isEmpty() || ((String) hashMap3.get("Version")) != null) {
                    str2 = "0";
                } else {
                    str2 = "1";
                }
                Bundle b16 = l12.b();
                Bundle b17 = l13.b();
                if (b16.size() == b17.size() && Objects.equals(b16.getString("ad_storage"), b17.getString("ad_storage")) && Objects.equals(b16.getString("ad_personalization"), b17.getString("ad_personalization")) && Objects.equals(b16.getString("ad_user_data"), b17.getString("ad_user_data"))) {
                    str3 = "0";
                } else {
                    str3 = "1";
                }
                bundle.putString("_tcfm", str2.concat(str3));
                String str13 = (String) l12.f779a.get("PurposeDiagnostics");
                if (TextUtils.isEmpty(str13)) {
                    str13 = "200000";
                }
                bundle.putString("_tcfd2", str13);
                bundle.putString("_tcfd", l12.c());
                g1Var.y("auto", "_tcf", bundle);
                return;
            }
            return;
        }
        if (l0Var2.z(l12)) {
            Bundle b18 = l12.b();
            C0088z0.l(z13);
            x6.g("Consent generated from Tcf", b18);
            if (b18 != Bundle.EMPTY) {
                aVar4.getClass();
                K(b18, -30, System.currentTimeMillis());
            }
            Bundle bundle2 = new Bundle();
            bundle2.putString("_tcfd", l12.c());
            y("auto", "_tcf", bundle2);
        }
    }

    public final void y(String str, String str2, Bundle bundle) {
        r();
        ((C0088z0) this.f768s).f1392B.getClass();
        z(System.currentTimeMillis(), bundle, str, str2);
    }

    public final void z(long j, Bundle bundle, String str, String str2) {
        r();
        boolean z3 = true;
        if (this.f1107v != null && !f2.O(str2)) {
            z3 = false;
        }
        boolean z6 = z3;
        A(str, str2, j, bundle, true, z6, true);
    }
}
