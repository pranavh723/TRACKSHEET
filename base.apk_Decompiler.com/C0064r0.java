package B2;

import Z0.C0488j;
import android.text.TextUtils;
import com.google.android.gms.internal.measurement.A1;
import com.google.android.gms.internal.measurement.B0;
import com.google.android.gms.internal.measurement.C2110s2;
import com.google.android.gms.internal.measurement.C2135x2;
import com.google.android.gms.internal.measurement.C2144z1;
import com.google.android.gms.internal.measurement.D;
import com.google.android.gms.internal.measurement.F0;
import com.google.android.gms.internal.measurement.G0;
import com.google.android.gms.internal.measurement.H0;
import com.google.android.gms.internal.measurement.I0;
import com.google.android.gms.internal.measurement.J0;
import com.google.android.gms.internal.measurement.K0;
import com.google.android.gms.internal.measurement.O0;
import com.google.android.gms.internal.measurement.P;
import i2.y;
import i4.c;
import io.flutter.plugins.firebase.crashlytics.Constants;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import n5.h;
import s.e;
import s.i;
import s.j;

/* renamed from: B2.r0  reason: case insensitive filesystem */
public final class C0064r0 extends U1 implements C0031g {

    /* renamed from: A  reason: collision with root package name */
    public final e f1295A = new j(0);

    /* renamed from: B  reason: collision with root package name */
    public final C0056o0 f1296B = new C0056o0(this);

    /* renamed from: C  reason: collision with root package name */
    public final c f1297C = new c(this);

    /* renamed from: D  reason: collision with root package name */
    public final e f1298D = new j(0);
    public final e E = new j(0);

    /* renamed from: F  reason: collision with root package name */
    public final e f1299F = new j(0);

    /* renamed from: v  reason: collision with root package name */
    public final e f1300v = new j(0);

    /* renamed from: w  reason: collision with root package name */
    public final e f1301w = new j(0);

    /* renamed from: x  reason: collision with root package name */
    public final e f1302x = new j(0);

    /* renamed from: y  reason: collision with root package name */
    public final e f1303y = new j(0);

    /* renamed from: z  reason: collision with root package name */
    public final e f1304z = new j(0);

    /* JADX WARNING: type inference failed for: r2v1, types: [s.e, s.j] */
    /* JADX WARNING: type inference failed for: r2v2, types: [s.e, s.j] */
    /* JADX WARNING: type inference failed for: r2v3, types: [s.e, s.j] */
    /* JADX WARNING: type inference failed for: r2v4, types: [s.e, s.j] */
    /* JADX WARNING: type inference failed for: r2v5, types: [s.e, s.j] */
    /* JADX WARNING: type inference failed for: r2v6, types: [s.e, s.j] */
    /* JADX WARNING: type inference failed for: r2v7, types: [s.e, s.j] */
    /* JADX WARNING: type inference failed for: r2v8, types: [s.e, s.j] */
    /* JADX WARNING: type inference failed for: r2v9, types: [s.e, s.j] */
    public C0064r0(Z1 z12) {
        super(z12);
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [s.e, s.j] */
    public static final e B(K0 k0) {
        ? jVar = new j(0);
        for (O0 o02 : k0.t()) {
            jVar.put(o02.p(), o02.q());
        }
        return jVar;
    }

    public static final O0 C(int i6) {
        int i7 = i6 - 1;
        if (i7 == 1) {
            return O0.AD_STORAGE;
        }
        if (i7 == 2) {
            return O0.ANALYTICS_STORAGE;
        }
        if (i7 == 3) {
            return O0.AD_USER_DATA;
        }
        if (i7 != 4) {
            return null;
        }
        return O0.AD_PERSONALIZATION;
    }

    public final K0 A(String str, byte[] bArr) {
        Long l5;
        C0088z0 z0Var = (C0088z0) this.f768s;
        if (bArr == null) {
            return K0.G();
        }
        try {
            K0 k0 = (K0) ((J0) C0023d0.e0(K0.F(), bArr)).e();
            Z z3 = z0Var.f1414w;
            C0088z0.l(z3);
            X x6 = z3.f906F;
            String str2 = null;
            if (k0.p()) {
                l5 = Long.valueOf(k0.q());
            } else {
                l5 = null;
            }
            if (k0.r()) {
                str2 = k0.s();
            }
            x6.h(l5, str2, "Parsed config. version, gmp_app_id");
            return k0;
        } catch (C2110s2 e4) {
            Z z6 = z0Var.f1414w;
            C0088z0.l(z6);
            z6.f902A.h(Z.z(str), e4, "Unable to merge remote config. appId");
            return K0.G();
        } catch (RuntimeException e6) {
            Z z7 = z0Var.f1414w;
            C0088z0.l(z7);
            z7.f902A.h(Z.z(str), e6, "Unable to merge remote config. appId");
            return K0.G();
        }
    }

    public final K0 D(String str) {
        s();
        r();
        y.e(str);
        x(str);
        return (K0) this.f1304z.get(str);
    }

    public final String E(String str) {
        r();
        x(str);
        return (String) this.f1298D.get(str);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:100:0x03d5, code lost:
        r14 = r8.a();
        r22 = r7;
        r7 = new android.content.ContentValues();
        r7.put(r3, r2);
        r26 = r3;
        r7.put("audience_id", java.lang.Integer.valueOf(r25));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:101:0x03f0, code lost:
        if (r8.p() == false) goto L_0x03fb;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:102:0x03f2, code lost:
        r3 = java.lang.Integer.valueOf(r8.q());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:103:0x03fb, code lost:
        r3 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:104:0x03fc, code lost:
        r7.put(r0, r3);
        r27 = r0;
        r7.put("property_name", r8.r());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:105:0x040e, code lost:
        if (r8.v() == false) goto L_0x0419;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:106:0x0410, code lost:
        r0 = java.lang.Boolean.valueOf(r8.w());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:107:0x0419, code lost:
        r0 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:108:0x041a, code lost:
        r7.put("session_scoped", r0);
        r7.put("data", r14);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:111:0x042c, code lost:
        if (r9.i0().insertWithOnConflict("property_filters", (java.lang.String) null, r7, 5) != -1) goto L_0x0441;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:112:0x042e, code lost:
        r0 = r5.f1414w;
        B2.C0088z0.l(r0);
        r0.f910x.g("Failed to insert property filter (got -1). appId", B2.Z.z(r2));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:113:0x043f, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:114:0x0441, code lost:
        r7 = r22;
        r3 = r26;
        r0 = r27;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:116:?, code lost:
        r1 = r5.f1414w;
        B2.C0088z0.l(r1);
        r1.f910x.h(B2.Z.z(r2), r0, "Error storing property filter. appId");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:53:0x025e, code lost:
        r8 = r0.r().iterator();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:55:0x026a, code lost:
        if (r8.hasNext() == false) goto L_0x028e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:57:0x0276, code lost:
        if (((com.google.android.gms.internal.measurement.C2143z0) r8.next()).p() != false) goto L_0x0266;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:58:0x0278, code lost:
        r0 = r5.f1414w;
        B2.C0088z0.l(r0);
        r0.f902A.h(B2.Z.z(r2), java.lang.Integer.valueOf(r7), "Property filter with no ID. Audience definition ignored. appId, audienceId");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:59:0x028e, code lost:
        r8 = r0.u().iterator();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:61:0x029a, code lost:
        r22 = r0;
        r0 = "filter_id";
        r23 = r1;
        r24 = r3;
        r3 = "app_id";
     */
    /* JADX WARNING: Code restructure failed: missing block: B:62:0x02ac, code lost:
        if (r8.hasNext() == false) goto L_0x037f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:64:?, code lost:
        r14 = (com.google.android.gms.internal.measurement.C2108s0) r8.next();
        r9.s();
        r9.r();
        i2.y.e(r2);
        i2.y.h(r14);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:65:0x02c8, code lost:
        if (r14.r().isEmpty() == false) goto L_0x02f9;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:66:0x02ca, code lost:
        r0 = r5.f1414w;
        B2.C0088z0.l(r0);
        r0 = r0.f902A;
        r3 = B2.Z.z(r2);
        r4 = java.lang.Integer.valueOf(r7);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:67:0x02df, code lost:
        if (r14.p() == false) goto L_0x02ed;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:68:0x02e1, code lost:
        r5 = java.lang.Integer.valueOf(r14.q());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:69:0x02ea, code lost:
        r0 = th;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:71:0x02ed, code lost:
        r5 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:72:0x02ee, code lost:
        r0.i("Event filter had no event name. Audience definition ignored. appId, audienceId, filterId", r3, r4, java.lang.String.valueOf(r5));
        r25 = r7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:73:0x02f9, code lost:
        r25 = r7;
        r7 = r14.a();
        r26 = r8;
        r8 = new android.content.ContentValues();
        r8.put(r3, r2);
        r8.put("audience_id", java.lang.Integer.valueOf(r25));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:74:0x0314, code lost:
        if (r14.p() == false) goto L_0x031f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:75:0x0316, code lost:
        r1 = java.lang.Integer.valueOf(r14.q());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:76:0x031f, code lost:
        r1 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:77:0x0320, code lost:
        r8.put(r0, r1);
        r8.put("event_name", r14.r());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:78:0x0330, code lost:
        if (r14.z() == false) goto L_0x033b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:79:0x0332, code lost:
        r0 = java.lang.Boolean.valueOf(r14.A());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:80:0x033b, code lost:
        r0 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:81:0x033c, code lost:
        r8.put("session_scoped", r0);
        r8.put("data", r7);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:84:0x034e, code lost:
        if (r9.i0().insertWithOnConflict("event_filters", (java.lang.String) null, r8, 5) != -1) goto L_0x0360;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:85:0x0350, code lost:
        r0 = r5.f1414w;
        B2.C0088z0.l(r0);
        r0.f910x.g("Failed to insert event filter (got -1). appId", B2.Z.z(r2));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:86:0x0360, code lost:
        r0 = r22;
        r1 = r23;
        r3 = r24;
        r7 = r25;
        r8 = r26;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:87:0x036c, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:89:?, code lost:
        r1 = r5.f1414w;
        B2.C0088z0.l(r1);
        r1.f910x.h(B2.Z.z(r2), r0, "Error storing event filter. appId");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:90:0x037f, code lost:
        r25 = r7;
        r7 = r22.r().iterator();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:92:0x038d, code lost:
        if (r7.hasNext() == false) goto L_0x047c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:93:0x038f, code lost:
        r8 = (com.google.android.gms.internal.measurement.C2143z0) r7.next();
        r9.s();
        r9.r();
        i2.y.e(r2);
        i2.y.h(r8);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:94:0x03a9, code lost:
        if (r8.r().isEmpty() == false) goto L_0x03d5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:95:0x03ab, code lost:
        r0 = r5.f1414w;
        B2.C0088z0.l(r0);
        r0 = r0.f902A;
        r3 = B2.Z.z(r2);
        r4 = java.lang.Integer.valueOf(r25);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:96:0x03c0, code lost:
        if (r8.p() == false) goto L_0x03cb;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:97:0x03c2, code lost:
        r5 = java.lang.Integer.valueOf(r8.q());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:98:0x03cb, code lost:
        r5 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:99:0x03cc, code lost:
        r0.i("Property filter had no property name. Audience definition ignored. appId, audienceId, filterId", r3, r4, java.lang.String.valueOf(r5));
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void F(java.lang.String r29, java.lang.String r30, java.lang.String r31, byte[] r32) {
        /*
            r28 = this;
            r1 = r28
            r2 = r29
            r3 = r30
            r4 = r31
            r1.s()
            r1.r()
            i2.y.e(r2)
            r5 = r32
            com.google.android.gms.internal.measurement.K0 r0 = r1.A(r2, r5)
            com.google.android.gms.internal.measurement.i2 r0 = r0.i()
            r6 = r0
            com.google.android.gms.internal.measurement.J0 r6 = (com.google.android.gms.internal.measurement.J0) r6
            r1.y(r2, r6)
            com.google.android.gms.internal.measurement.j2 r0 = r6.e()
            com.google.android.gms.internal.measurement.K0 r0 = (com.google.android.gms.internal.measurement.K0) r0
            r1.z(r2, r0)
            com.google.android.gms.internal.measurement.j2 r0 = r6.e()
            com.google.android.gms.internal.measurement.K0 r0 = (com.google.android.gms.internal.measurement.K0) r0
            s.e r7 = r1.f1304z
            r7.put(r2, r0)
            com.google.android.gms.internal.measurement.j2 r0 = r6.f18457s
            com.google.android.gms.internal.measurement.K0 r0 = (com.google.android.gms.internal.measurement.K0) r0
            java.lang.String r0 = r0.A()
            s.e r8 = r1.f1298D
            r8.put(r2, r0)
            s.e r0 = r1.E
            r0.put(r2, r3)
            s.e r0 = r1.f1299F
            r0.put(r2, r4)
            com.google.android.gms.internal.measurement.j2 r0 = r6.e()
            com.google.android.gms.internal.measurement.K0 r0 = (com.google.android.gms.internal.measurement.K0) r0
            s.e r0 = B(r0)
            s.e r8 = r1.f1300v
            r8.put(r2, r0)
            B2.Z1 r8 = r1.f835t
            B2.o r9 = r8.f948t
            B2.Z1.S(r9)
            java.util.ArrayList r10 = new java.util.ArrayList
            com.google.android.gms.internal.measurement.j2 r0 = r6.f18457s
            com.google.android.gms.internal.measurement.K0 r0 = (com.google.android.gms.internal.measurement.K0) r0
            com.google.android.gms.internal.measurement.p2 r0 = r0.w()
            java.util.List r0 = java.util.Collections.unmodifiableList(r0)
            r10.<init>(r0)
            java.lang.String r11 = "app_id=? and audience_id=?"
            java.lang.String r0 = "app_id=?"
            java.lang.String r12 = "event_filters"
            java.lang.String r13 = "property_filters"
            r15 = 0
        L_0x007c:
            int r14 = r10.size()
            if (r15 >= r14) goto L_0x01be
            java.lang.Object r14 = r10.get(r15)
            com.google.android.gms.internal.measurement.q0 r14 = (com.google.android.gms.internal.measurement.C2099q0) r14
            com.google.android.gms.internal.measurement.i2 r14 = r14.i()
            com.google.android.gms.internal.measurement.p0 r14 = (com.google.android.gms.internal.measurement.C2094p0) r14
            com.google.android.gms.internal.measurement.j2 r5 = r14.f18457s
            com.google.android.gms.internal.measurement.q0 r5 = (com.google.android.gms.internal.measurement.C2099q0) r5
            int r5 = r5.v()
            r16 = r7
            if (r5 == 0) goto L_0x0155
            r5 = 0
        L_0x009b:
            com.google.android.gms.internal.measurement.j2 r7 = r14.f18457s
            com.google.android.gms.internal.measurement.q0 r7 = (com.google.android.gms.internal.measurement.C2099q0) r7
            int r7 = r7.v()
            if (r5 >= r7) goto L_0x0155
            com.google.android.gms.internal.measurement.j2 r7 = r14.f18457s
            com.google.android.gms.internal.measurement.q0 r7 = (com.google.android.gms.internal.measurement.C2099q0) r7
            com.google.android.gms.internal.measurement.s0 r7 = r7.w(r5)
            com.google.android.gms.internal.measurement.i2 r7 = r7.i()
            com.google.android.gms.internal.measurement.r0 r7 = (com.google.android.gms.internal.measurement.C2103r0) r7
            com.google.android.gms.internal.measurement.i2 r17 = r7.clone()
            r4 = r17
            com.google.android.gms.internal.measurement.r0 r4 = (com.google.android.gms.internal.measurement.C2103r0) r4
            com.google.android.gms.internal.measurement.j2 r3 = r7.f18457s
            com.google.android.gms.internal.measurement.s0 r3 = (com.google.android.gms.internal.measurement.C2108s0) r3
            java.lang.String r3 = r3.r()
            r17 = r8
            java.lang.String[] r8 = B2.Q0.f825a
            java.lang.String[] r1 = B2.Q0.f827c
            java.lang.String r1 = B2.Q0.g(r3, r8, r1)
            if (r1 == 0) goto L_0x00db
            r4.b()
            com.google.android.gms.internal.measurement.j2 r8 = r4.f18457s
            com.google.android.gms.internal.measurement.s0 r8 = (com.google.android.gms.internal.measurement.C2108s0) r8
            r8.C(r1)
            r1 = 1
            goto L_0x00dc
        L_0x00db:
            r1 = 0
        L_0x00dc:
            r8 = 0
        L_0x00dd:
            com.google.android.gms.internal.measurement.j2 r3 = r7.f18457s
            com.google.android.gms.internal.measurement.s0 r3 = (com.google.android.gms.internal.measurement.C2108s0) r3
            int r3 = r3.t()
            if (r8 >= r3) goto L_0x012c
            com.google.android.gms.internal.measurement.j2 r3 = r7.f18457s
            com.google.android.gms.internal.measurement.s0 r3 = (com.google.android.gms.internal.measurement.C2108s0) r3
            com.google.android.gms.internal.measurement.u0 r3 = r3.u(r8)
            r19 = r1
            java.lang.String r1 = r3.w()
            r20 = r3
            java.lang.String[] r3 = B2.Q0.f829e
            r21 = r7
            java.lang.String[] r7 = B2.Q0.f830f
            java.lang.String r1 = B2.Q0.g(r1, r3, r7)
            if (r1 == 0) goto L_0x0125
            com.google.android.gms.internal.measurement.i2 r3 = r20.i()
            com.google.android.gms.internal.measurement.t0 r3 = (com.google.android.gms.internal.measurement.C2113t0) r3
            r3.b()
            com.google.android.gms.internal.measurement.j2 r7 = r3.f18457s
            com.google.android.gms.internal.measurement.u0 r7 = (com.google.android.gms.internal.measurement.C2118u0) r7
            r7.y(r1)
            com.google.android.gms.internal.measurement.j2 r1 = r3.e()
            com.google.android.gms.internal.measurement.u0 r1 = (com.google.android.gms.internal.measurement.C2118u0) r1
            r4.b()
            com.google.android.gms.internal.measurement.j2 r3 = r4.f18457s
            com.google.android.gms.internal.measurement.s0 r3 = (com.google.android.gms.internal.measurement.C2108s0) r3
            r3.D(r8, r1)
            r1 = 1
            goto L_0x0127
        L_0x0125:
            r1 = r19
        L_0x0127:
            int r8 = r8 + 1
            r7 = r21
            goto L_0x00dd
        L_0x012c:
            r19 = r1
            if (r19 == 0) goto L_0x0149
            r14.b()
            com.google.android.gms.internal.measurement.j2 r1 = r14.f18457s
            com.google.android.gms.internal.measurement.q0 r1 = (com.google.android.gms.internal.measurement.C2099q0) r1
            com.google.android.gms.internal.measurement.j2 r3 = r4.e()
            com.google.android.gms.internal.measurement.s0 r3 = (com.google.android.gms.internal.measurement.C2108s0) r3
            r1.y(r5, r3)
            com.google.android.gms.internal.measurement.j2 r1 = r14.e()
            com.google.android.gms.internal.measurement.q0 r1 = (com.google.android.gms.internal.measurement.C2099q0) r1
            r10.set(r15, r1)
        L_0x0149:
            int r5 = r5 + 1
            r1 = r28
            r3 = r30
            r4 = r31
            r8 = r17
            goto L_0x009b
        L_0x0155:
            r17 = r8
            com.google.android.gms.internal.measurement.j2 r1 = r14.f18457s
            com.google.android.gms.internal.measurement.q0 r1 = (com.google.android.gms.internal.measurement.C2099q0) r1
            int r1 = r1.s()
            if (r1 == 0) goto L_0x01ae
            r1 = 0
        L_0x0162:
            com.google.android.gms.internal.measurement.j2 r3 = r14.f18457s
            com.google.android.gms.internal.measurement.q0 r3 = (com.google.android.gms.internal.measurement.C2099q0) r3
            int r3 = r3.s()
            if (r1 >= r3) goto L_0x01ae
            com.google.android.gms.internal.measurement.j2 r3 = r14.f18457s
            com.google.android.gms.internal.measurement.q0 r3 = (com.google.android.gms.internal.measurement.C2099q0) r3
            com.google.android.gms.internal.measurement.z0 r3 = r3.t(r1)
            java.lang.String r4 = r3.r()
            java.lang.String[] r5 = B2.Q0.f833i
            java.lang.String[] r7 = B2.Q0.j
            java.lang.String r4 = B2.Q0.g(r4, r5, r7)
            if (r4 == 0) goto L_0x01ab
            com.google.android.gms.internal.measurement.i2 r3 = r3.i()
            com.google.android.gms.internal.measurement.y0 r3 = (com.google.android.gms.internal.measurement.C2138y0) r3
            r3.b()
            com.google.android.gms.internal.measurement.j2 r5 = r3.f18457s
            com.google.android.gms.internal.measurement.z0 r5 = (com.google.android.gms.internal.measurement.C2143z0) r5
            r5.y(r4)
            r14.b()
            com.google.android.gms.internal.measurement.j2 r4 = r14.f18457s
            com.google.android.gms.internal.measurement.q0 r4 = (com.google.android.gms.internal.measurement.C2099q0) r4
            com.google.android.gms.internal.measurement.j2 r3 = r3.e()
            com.google.android.gms.internal.measurement.z0 r3 = (com.google.android.gms.internal.measurement.C2143z0) r3
            r4.x(r1, r3)
            com.google.android.gms.internal.measurement.j2 r3 = r14.e()
            com.google.android.gms.internal.measurement.q0 r3 = (com.google.android.gms.internal.measurement.C2099q0) r3
            r10.set(r15, r3)
        L_0x01ab:
            int r1 = r1 + 1
            goto L_0x0162
        L_0x01ae:
            int r15 = r15 + 1
            r1 = r28
            r3 = r30
            r4 = r31
            r5 = r32
            r7 = r16
            r8 = r17
            goto L_0x007c
        L_0x01be:
            r16 = r7
            r17 = r8
            r9.s()
            r9.r()
            i2.y.e(r2)
            android.database.sqlite.SQLiteDatabase r1 = r9.i0()
            r1.beginTransaction()
            r9.s()     // Catch:{ all -> 0x0224 }
            r9.r()     // Catch:{ all -> 0x0224 }
            i2.y.e(r2)     // Catch:{ all -> 0x0224 }
            android.database.sqlite.SQLiteDatabase r3 = r9.i0()     // Catch:{ all -> 0x0224 }
            java.lang.String[] r4 = new java.lang.String[]{r2}     // Catch:{ all -> 0x0224 }
            r3.delete(r13, r0, r4)     // Catch:{ all -> 0x0224 }
            java.lang.String[] r4 = new java.lang.String[]{r2}     // Catch:{ all -> 0x0224 }
            r3.delete(r12, r0, r4)     // Catch:{ all -> 0x0224 }
            java.util.Iterator r3 = r10.iterator()     // Catch:{ all -> 0x0224 }
        L_0x01f1:
            boolean r0 = r3.hasNext()     // Catch:{ all -> 0x0224 }
            java.lang.Object r5 = r9.f768s
            B2.z0 r5 = (B2.C0088z0) r5
            if (r0 == 0) goto L_0x0482
            java.lang.Object r0 = r3.next()     // Catch:{ all -> 0x0224 }
            com.google.android.gms.internal.measurement.q0 r0 = (com.google.android.gms.internal.measurement.C2099q0) r0     // Catch:{ all -> 0x0224 }
            r9.s()     // Catch:{ all -> 0x0224 }
            r9.r()     // Catch:{ all -> 0x0224 }
            i2.y.e(r2)     // Catch:{ all -> 0x0224 }
            i2.y.h(r0)     // Catch:{ all -> 0x0224 }
            boolean r7 = r0.p()     // Catch:{ all -> 0x0224 }
            if (r7 != 0) goto L_0x022b
            B2.Z r0 = r5.f1414w     // Catch:{ all -> 0x0224 }
            B2.C0088z0.l(r0)     // Catch:{ all -> 0x0224 }
            B2.X r0 = r0.f902A     // Catch:{ all -> 0x0224 }
            java.lang.String r4 = "Audience with no ID. appId"
            B2.Y r5 = B2.Z.z(r2)     // Catch:{ all -> 0x0224 }
            r0.g(r4, r5)     // Catch:{ all -> 0x0224 }
            goto L_0x01f1
        L_0x0224:
            r0 = move-exception
            r23 = r1
        L_0x0227:
            r1 = r28
            goto L_0x0614
        L_0x022b:
            int r7 = r0.q()     // Catch:{ all -> 0x0224 }
            com.google.android.gms.internal.measurement.p2 r8 = r0.u()     // Catch:{ all -> 0x0224 }
            java.util.Iterator r8 = r8.iterator()     // Catch:{ all -> 0x0224 }
        L_0x0237:
            boolean r14 = r8.hasNext()     // Catch:{ all -> 0x0224 }
            if (r14 == 0) goto L_0x025e
            java.lang.Object r14 = r8.next()     // Catch:{ all -> 0x0224 }
            com.google.android.gms.internal.measurement.s0 r14 = (com.google.android.gms.internal.measurement.C2108s0) r14     // Catch:{ all -> 0x0224 }
            boolean r14 = r14.p()     // Catch:{ all -> 0x0224 }
            if (r14 != 0) goto L_0x0237
            B2.Z r0 = r5.f1414w     // Catch:{ all -> 0x0224 }
            B2.C0088z0.l(r0)     // Catch:{ all -> 0x0224 }
            B2.X r0 = r0.f902A     // Catch:{ all -> 0x0224 }
            java.lang.String r4 = "Event filter with no ID. Audience definition ignored. appId, audienceId"
            B2.Y r5 = B2.Z.z(r2)     // Catch:{ all -> 0x0224 }
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)     // Catch:{ all -> 0x0224 }
            r0.h(r5, r7, r4)     // Catch:{ all -> 0x0224 }
            goto L_0x01f1
        L_0x025e:
            java.util.List r8 = r0.r()     // Catch:{ all -> 0x0224 }
            java.util.Iterator r8 = r8.iterator()     // Catch:{ all -> 0x0224 }
        L_0x0266:
            boolean r14 = r8.hasNext()     // Catch:{ all -> 0x0224 }
            if (r14 == 0) goto L_0x028e
            java.lang.Object r14 = r8.next()     // Catch:{ all -> 0x0224 }
            com.google.android.gms.internal.measurement.z0 r14 = (com.google.android.gms.internal.measurement.C2143z0) r14     // Catch:{ all -> 0x0224 }
            boolean r14 = r14.p()     // Catch:{ all -> 0x0224 }
            if (r14 != 0) goto L_0x0266
            B2.Z r0 = r5.f1414w     // Catch:{ all -> 0x0224 }
            B2.C0088z0.l(r0)     // Catch:{ all -> 0x0224 }
            B2.X r0 = r0.f902A     // Catch:{ all -> 0x0224 }
            java.lang.String r4 = "Property filter with no ID. Audience definition ignored. appId, audienceId"
            B2.Y r5 = B2.Z.z(r2)     // Catch:{ all -> 0x0224 }
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)     // Catch:{ all -> 0x0224 }
            r0.h(r5, r7, r4)     // Catch:{ all -> 0x0224 }
            goto L_0x01f1
        L_0x028e:
            com.google.android.gms.internal.measurement.p2 r8 = r0.u()     // Catch:{ all -> 0x0224 }
            java.util.Iterator r8 = r8.iterator()     // Catch:{ all -> 0x0224 }
        L_0x0296:
            boolean r14 = r8.hasNext()     // Catch:{ all -> 0x0224 }
            r18 = -1
            java.lang.String r4 = "data"
            java.lang.String r15 = "session_scoped"
            r22 = r0
            java.lang.String r0 = "filter_id"
            r23 = r1
            java.lang.String r1 = "audience_id"
            r24 = r3
            java.lang.String r3 = "app_id"
            if (r14 == 0) goto L_0x037f
            java.lang.Object r14 = r8.next()     // Catch:{ all -> 0x02ea }
            com.google.android.gms.internal.measurement.s0 r14 = (com.google.android.gms.internal.measurement.C2108s0) r14     // Catch:{ all -> 0x02ea }
            r9.s()     // Catch:{ all -> 0x02ea }
            r9.r()     // Catch:{ all -> 0x02ea }
            i2.y.e(r2)     // Catch:{ all -> 0x02ea }
            i2.y.h(r14)     // Catch:{ all -> 0x02ea }
            java.lang.String r25 = r14.r()     // Catch:{ all -> 0x02ea }
            boolean r25 = r25.isEmpty()     // Catch:{ all -> 0x02ea }
            if (r25 == 0) goto L_0x02f9
            B2.Z r0 = r5.f1414w     // Catch:{ all -> 0x02ea }
            B2.C0088z0.l(r0)     // Catch:{ all -> 0x02ea }
            B2.X r0 = r0.f902A     // Catch:{ all -> 0x02ea }
            java.lang.String r1 = "Event filter had no event name. Audience definition ignored. appId, audienceId, filterId"
            B2.Y r3 = B2.Z.z(r2)     // Catch:{ all -> 0x02ea }
            java.lang.Integer r4 = java.lang.Integer.valueOf(r7)     // Catch:{ all -> 0x02ea }
            boolean r5 = r14.p()     // Catch:{ all -> 0x02ea }
            if (r5 == 0) goto L_0x02ed
            int r5 = r14.q()     // Catch:{ all -> 0x02ea }
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)     // Catch:{ all -> 0x02ea }
            goto L_0x02ee
        L_0x02ea:
            r0 = move-exception
            goto L_0x0227
        L_0x02ed:
            r5 = 0
        L_0x02ee:
            java.lang.String r5 = java.lang.String.valueOf(r5)     // Catch:{ all -> 0x02ea }
            r0.i(r1, r3, r4, r5)     // Catch:{ all -> 0x02ea }
            r25 = r7
            goto L_0x0459
        L_0x02f9:
            r25 = r7
            byte[] r7 = r14.a()     // Catch:{ all -> 0x02ea }
            r26 = r8
            android.content.ContentValues r8 = new android.content.ContentValues     // Catch:{ all -> 0x02ea }
            r8.<init>()     // Catch:{ all -> 0x02ea }
            r8.put(r3, r2)     // Catch:{ all -> 0x02ea }
            java.lang.Integer r3 = java.lang.Integer.valueOf(r25)     // Catch:{ all -> 0x02ea }
            r8.put(r1, r3)     // Catch:{ all -> 0x02ea }
            boolean r1 = r14.p()     // Catch:{ all -> 0x02ea }
            if (r1 == 0) goto L_0x031f
            int r1 = r14.q()     // Catch:{ all -> 0x02ea }
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)     // Catch:{ all -> 0x02ea }
            goto L_0x0320
        L_0x031f:
            r1 = 0
        L_0x0320:
            r8.put(r0, r1)     // Catch:{ all -> 0x02ea }
            java.lang.String r0 = "event_name"
            java.lang.String r1 = r14.r()     // Catch:{ all -> 0x02ea }
            r8.put(r0, r1)     // Catch:{ all -> 0x02ea }
            boolean r0 = r14.z()     // Catch:{ all -> 0x02ea }
            if (r0 == 0) goto L_0x033b
            boolean r0 = r14.A()     // Catch:{ all -> 0x02ea }
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)     // Catch:{ all -> 0x02ea }
            goto L_0x033c
        L_0x033b:
            r0 = 0
        L_0x033c:
            r8.put(r15, r0)     // Catch:{ all -> 0x02ea }
            r8.put(r4, r7)     // Catch:{ all -> 0x02ea }
            android.database.sqlite.SQLiteDatabase r0 = r9.i0()     // Catch:{ SQLiteException -> 0x036c }
            r1 = 0
            r3 = 5
            long r3 = r0.insertWithOnConflict(r12, r1, r8, r3)     // Catch:{ SQLiteException -> 0x036c }
            int r0 = (r3 > r18 ? 1 : (r3 == r18 ? 0 : -1))
            if (r0 != 0) goto L_0x0360
            B2.Z r0 = r5.f1414w     // Catch:{ SQLiteException -> 0x036c }
            B2.C0088z0.l(r0)     // Catch:{ SQLiteException -> 0x036c }
            B2.X r0 = r0.f910x     // Catch:{ SQLiteException -> 0x036c }
            java.lang.String r1 = "Failed to insert event filter (got -1). appId"
            B2.Y r3 = B2.Z.z(r2)     // Catch:{ SQLiteException -> 0x036c }
            r0.g(r1, r3)     // Catch:{ SQLiteException -> 0x036c }
        L_0x0360:
            r0 = r22
            r1 = r23
            r3 = r24
            r7 = r25
            r8 = r26
            goto L_0x0296
        L_0x036c:
            r0 = move-exception
            B2.Z r1 = r5.f1414w     // Catch:{ all -> 0x02ea }
            B2.C0088z0.l(r1)     // Catch:{ all -> 0x02ea }
            B2.X r1 = r1.f910x     // Catch:{ all -> 0x02ea }
            java.lang.String r3 = "Error storing event filter. appId"
            B2.Y r4 = B2.Z.z(r2)     // Catch:{ all -> 0x02ea }
            r1.h(r4, r0, r3)     // Catch:{ all -> 0x02ea }
            goto L_0x0459
        L_0x037f:
            r25 = r7
            java.util.List r7 = r22.r()     // Catch:{ all -> 0x02ea }
            java.util.Iterator r7 = r7.iterator()     // Catch:{ all -> 0x02ea }
        L_0x0389:
            boolean r8 = r7.hasNext()     // Catch:{ all -> 0x02ea }
            if (r8 == 0) goto L_0x047c
            java.lang.Object r8 = r7.next()     // Catch:{ all -> 0x02ea }
            com.google.android.gms.internal.measurement.z0 r8 = (com.google.android.gms.internal.measurement.C2143z0) r8     // Catch:{ all -> 0x02ea }
            r9.s()     // Catch:{ all -> 0x02ea }
            r9.r()     // Catch:{ all -> 0x02ea }
            i2.y.e(r2)     // Catch:{ all -> 0x02ea }
            i2.y.h(r8)     // Catch:{ all -> 0x02ea }
            java.lang.String r14 = r8.r()     // Catch:{ all -> 0x02ea }
            boolean r14 = r14.isEmpty()     // Catch:{ all -> 0x02ea }
            if (r14 == 0) goto L_0x03d5
            B2.Z r0 = r5.f1414w     // Catch:{ all -> 0x02ea }
            B2.C0088z0.l(r0)     // Catch:{ all -> 0x02ea }
            B2.X r0 = r0.f902A     // Catch:{ all -> 0x02ea }
            java.lang.String r1 = "Property filter had no property name. Audience definition ignored. appId, audienceId, filterId"
            B2.Y r3 = B2.Z.z(r2)     // Catch:{ all -> 0x02ea }
            java.lang.Integer r4 = java.lang.Integer.valueOf(r25)     // Catch:{ all -> 0x02ea }
            boolean r5 = r8.p()     // Catch:{ all -> 0x02ea }
            if (r5 == 0) goto L_0x03cb
            int r5 = r8.q()     // Catch:{ all -> 0x02ea }
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)     // Catch:{ all -> 0x02ea }
            goto L_0x03cc
        L_0x03cb:
            r5 = 0
        L_0x03cc:
            java.lang.String r5 = java.lang.String.valueOf(r5)     // Catch:{ all -> 0x02ea }
            r0.i(r1, r3, r4, r5)     // Catch:{ all -> 0x02ea }
            goto L_0x0459
        L_0x03d5:
            byte[] r14 = r8.a()     // Catch:{ all -> 0x02ea }
            r22 = r7
            android.content.ContentValues r7 = new android.content.ContentValues     // Catch:{ all -> 0x02ea }
            r7.<init>()     // Catch:{ all -> 0x02ea }
            r7.put(r3, r2)     // Catch:{ all -> 0x02ea }
            r26 = r3
            java.lang.Integer r3 = java.lang.Integer.valueOf(r25)     // Catch:{ all -> 0x02ea }
            r7.put(r1, r3)     // Catch:{ all -> 0x02ea }
            boolean r3 = r8.p()     // Catch:{ all -> 0x02ea }
            if (r3 == 0) goto L_0x03fb
            int r3 = r8.q()     // Catch:{ all -> 0x02ea }
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)     // Catch:{ all -> 0x02ea }
            goto L_0x03fc
        L_0x03fb:
            r3 = 0
        L_0x03fc:
            r7.put(r0, r3)     // Catch:{ all -> 0x02ea }
            java.lang.String r3 = "property_name"
            r27 = r0
            java.lang.String r0 = r8.r()     // Catch:{ all -> 0x02ea }
            r7.put(r3, r0)     // Catch:{ all -> 0x02ea }
            boolean r0 = r8.v()     // Catch:{ all -> 0x02ea }
            if (r0 == 0) goto L_0x0419
            boolean r0 = r8.w()     // Catch:{ all -> 0x02ea }
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)     // Catch:{ all -> 0x02ea }
            goto L_0x041a
        L_0x0419:
            r0 = 0
        L_0x041a:
            r7.put(r15, r0)     // Catch:{ all -> 0x02ea }
            r7.put(r4, r14)     // Catch:{ all -> 0x02ea }
            android.database.sqlite.SQLiteDatabase r0 = r9.i0()     // Catch:{ SQLiteException -> 0x043f }
            r3 = 0
            r8 = 5
            long r20 = r0.insertWithOnConflict(r13, r3, r7, r8)     // Catch:{ SQLiteException -> 0x043f }
            int r0 = (r20 > r18 ? 1 : (r20 == r18 ? 0 : -1))
            if (r0 != 0) goto L_0x0441
            B2.Z r0 = r5.f1414w     // Catch:{ SQLiteException -> 0x043f }
            B2.C0088z0.l(r0)     // Catch:{ SQLiteException -> 0x043f }
            B2.X r0 = r0.f910x     // Catch:{ SQLiteException -> 0x043f }
            java.lang.String r1 = "Failed to insert property filter (got -1). appId"
            B2.Y r3 = B2.Z.z(r2)     // Catch:{ SQLiteException -> 0x043f }
            r0.g(r1, r3)     // Catch:{ SQLiteException -> 0x043f }
            goto L_0x0459
        L_0x043f:
            r0 = move-exception
            goto L_0x0449
        L_0x0441:
            r7 = r22
            r3 = r26
            r0 = r27
            goto L_0x0389
        L_0x0449:
            B2.Z r1 = r5.f1414w     // Catch:{ all -> 0x02ea }
            B2.C0088z0.l(r1)     // Catch:{ all -> 0x02ea }
            B2.X r1 = r1.f910x     // Catch:{ all -> 0x02ea }
            java.lang.String r3 = "Error storing property filter. appId"
            B2.Y r4 = B2.Z.z(r2)     // Catch:{ all -> 0x02ea }
            r1.h(r4, r0, r3)     // Catch:{ all -> 0x02ea }
        L_0x0459:
            r9.s()     // Catch:{ all -> 0x02ea }
            r9.r()     // Catch:{ all -> 0x02ea }
            i2.y.e(r2)     // Catch:{ all -> 0x02ea }
            android.database.sqlite.SQLiteDatabase r0 = r9.i0()     // Catch:{ all -> 0x02ea }
            java.lang.String r1 = java.lang.String.valueOf(r25)     // Catch:{ all -> 0x02ea }
            java.lang.String[] r1 = new java.lang.String[]{r2, r1}     // Catch:{ all -> 0x02ea }
            r0.delete(r13, r11, r1)     // Catch:{ all -> 0x02ea }
            java.lang.String r1 = java.lang.String.valueOf(r25)     // Catch:{ all -> 0x02ea }
            java.lang.String[] r1 = new java.lang.String[]{r2, r1}     // Catch:{ all -> 0x02ea }
            r0.delete(r12, r11, r1)     // Catch:{ all -> 0x02ea }
        L_0x047c:
            r1 = r23
            r3 = r24
            goto L_0x01f1
        L_0x0482:
            r23 = r1
            r3 = 0
            java.util.ArrayList r0 = new java.util.ArrayList     // Catch:{ all -> 0x02ea }
            r0.<init>()     // Catch:{ all -> 0x02ea }
            java.util.Iterator r1 = r10.iterator()     // Catch:{ all -> 0x02ea }
        L_0x048e:
            boolean r4 = r1.hasNext()     // Catch:{ all -> 0x02ea }
            if (r4 == 0) goto L_0x04ae
            java.lang.Object r4 = r1.next()     // Catch:{ all -> 0x02ea }
            com.google.android.gms.internal.measurement.q0 r4 = (com.google.android.gms.internal.measurement.C2099q0) r4     // Catch:{ all -> 0x02ea }
            boolean r7 = r4.p()     // Catch:{ all -> 0x02ea }
            if (r7 == 0) goto L_0x04a9
            int r4 = r4.q()     // Catch:{ all -> 0x02ea }
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)     // Catch:{ all -> 0x02ea }
            goto L_0x04aa
        L_0x04a9:
            r4 = r3
        L_0x04aa:
            r0.add(r4)     // Catch:{ all -> 0x02ea }
            goto L_0x048e
        L_0x04ae:
            java.lang.String r1 = "("
            java.lang.String r3 = ")"
            java.lang.String r4 = "audience_id in (select audience_id from audience_filter_values where app_id=? and audience_id not in "
            java.lang.String r7 = " order by rowid desc limit -1 offset ?)"
            i2.y.e(r2)     // Catch:{ all -> 0x02ea }
            r9.s()     // Catch:{ all -> 0x02ea }
            r9.r()     // Catch:{ all -> 0x02ea }
            android.database.sqlite.SQLiteDatabase r8 = r9.i0()     // Catch:{ all -> 0x02ea }
            java.lang.String r10 = "select count(1) from audience_filter_values where app_id=?"
            java.lang.String[] r11 = new java.lang.String[]{r2}     // Catch:{ SQLiteException -> 0x0551 }
            long r9 = r9.N(r10, r11)     // Catch:{ SQLiteException -> 0x0551 }
            B2.h r5 = r5.f1412u     // Catch:{ all -> 0x02ea }
            B2.G r11 = B2.H.U     // Catch:{ all -> 0x02ea }
            int r5 = r5.z(r2, r11)     // Catch:{ all -> 0x02ea }
            r11 = 2000(0x7d0, float:2.803E-42)
            int r5 = java.lang.Math.min(r11, r5)     // Catch:{ all -> 0x02ea }
            r11 = 0
            int r5 = java.lang.Math.max(r11, r5)     // Catch:{ all -> 0x02ea }
            long r12 = (long) r5     // Catch:{ all -> 0x02ea }
            int r9 = (r9 > r12 ? 1 : (r9 == r12 ? 0 : -1))
            if (r9 > 0) goto L_0x04e7
            goto L_0x0562
        L_0x04e7:
            java.util.ArrayList r9 = new java.util.ArrayList     // Catch:{ all -> 0x02ea }
            r9.<init>()     // Catch:{ all -> 0x02ea }
            r14 = r11
        L_0x04ed:
            int r10 = r0.size()     // Catch:{ all -> 0x02ea }
            if (r14 >= r10) goto L_0x0509
            java.lang.Object r10 = r0.get(r14)     // Catch:{ all -> 0x02ea }
            java.lang.Integer r10 = (java.lang.Integer) r10     // Catch:{ all -> 0x02ea }
            if (r10 == 0) goto L_0x0562
            int r10 = r10.intValue()     // Catch:{ all -> 0x02ea }
            java.lang.String r10 = java.lang.Integer.toString(r10)     // Catch:{ all -> 0x02ea }
            r9.add(r10)     // Catch:{ all -> 0x02ea }
            int r14 = r14 + 1
            goto L_0x04ed
        L_0x0509:
            java.lang.String r0 = ","
            java.lang.String r0 = android.text.TextUtils.join(r0, r9)     // Catch:{ all -> 0x02ea }
            java.lang.String r9 = java.lang.String.valueOf(r0)     // Catch:{ all -> 0x02ea }
            int r9 = r9.length()     // Catch:{ all -> 0x02ea }
            int r9 = r9 + 2
            java.lang.StringBuilder r10 = new java.lang.StringBuilder     // Catch:{ all -> 0x02ea }
            r10.<init>(r9)     // Catch:{ all -> 0x02ea }
            r10.append(r1)     // Catch:{ all -> 0x02ea }
            r10.append(r0)     // Catch:{ all -> 0x02ea }
            r10.append(r3)     // Catch:{ all -> 0x02ea }
            java.lang.String r0 = r10.toString()     // Catch:{ all -> 0x02ea }
            java.lang.String r1 = "audience_filter_values"
            int r3 = r0.length()     // Catch:{ all -> 0x02ea }
            int r3 = r3 + 140
            java.lang.StringBuilder r9 = new java.lang.StringBuilder     // Catch:{ all -> 0x02ea }
            r9.<init>(r3)     // Catch:{ all -> 0x02ea }
            r9.append(r4)     // Catch:{ all -> 0x02ea }
            r9.append(r0)     // Catch:{ all -> 0x02ea }
            r9.append(r7)     // Catch:{ all -> 0x02ea }
            java.lang.String r0 = r9.toString()     // Catch:{ all -> 0x02ea }
            java.lang.String r3 = java.lang.Integer.toString(r5)     // Catch:{ all -> 0x02ea }
            java.lang.String[] r3 = new java.lang.String[]{r2, r3}     // Catch:{ all -> 0x02ea }
            r8.delete(r1, r0, r3)     // Catch:{ all -> 0x02ea }
            goto L_0x0562
        L_0x0551:
            r0 = move-exception
            B2.Z r1 = r5.f1414w     // Catch:{ all -> 0x02ea }
            B2.C0088z0.l(r1)     // Catch:{ all -> 0x02ea }
            B2.X r1 = r1.f910x     // Catch:{ all -> 0x02ea }
            java.lang.String r3 = "Database error querying filters. appId"
            B2.Y r4 = B2.Z.z(r2)     // Catch:{ all -> 0x02ea }
            r1.h(r4, r0, r3)     // Catch:{ all -> 0x02ea }
        L_0x0562:
            r23.setTransactionSuccessful()     // Catch:{ all -> 0x02ea }
            r23.endTransaction()
            r6.b()     // Catch:{ RuntimeException -> 0x0581 }
            com.google.android.gms.internal.measurement.j2 r0 = r6.f18457s     // Catch:{ RuntimeException -> 0x0581 }
            com.google.android.gms.internal.measurement.K0 r0 = (com.google.android.gms.internal.measurement.K0) r0     // Catch:{ RuntimeException -> 0x0581 }
            r0.I()     // Catch:{ RuntimeException -> 0x0581 }
            com.google.android.gms.internal.measurement.j2 r0 = r6.e()     // Catch:{ RuntimeException -> 0x0581 }
            com.google.android.gms.internal.measurement.K0 r0 = (com.google.android.gms.internal.measurement.K0) r0     // Catch:{ RuntimeException -> 0x0581 }
            byte[] r0 = r0.a()     // Catch:{ RuntimeException -> 0x0581 }
            r1 = r28
        L_0x057e:
            r3 = r17
            goto L_0x059b
        L_0x0581:
            r0 = move-exception
            r1 = r28
            java.lang.Object r3 = r1.f768s
            B2.z0 r3 = (B2.C0088z0) r3
            B2.Z r3 = r3.f1414w
            B2.C0088z0.l(r3)
            B2.Y r4 = B2.Z.z(r2)
            java.lang.String r5 = "Unable to serialize reduced-size config. Storing full config instead. appId"
            B2.X r3 = r3.f902A
            r3.h(r4, r0, r5)
            r0 = r32
            goto L_0x057e
        L_0x059b:
            B2.o r3 = r3.f948t
            B2.Z1.S(r3)
            java.lang.Object r4 = r3.f768s
            B2.z0 r4 = (B2.C0088z0) r4
            i2.y.e(r2)
            r3.r()
            r3.s()
            android.content.ContentValues r5 = new android.content.ContentValues
            r5.<init>()
            java.lang.String r7 = "remote_config"
            r5.put(r7, r0)
            java.lang.String r0 = "config_last_modified_time"
            r7 = r30
            r5.put(r0, r7)
            java.lang.String r0 = "e_tag"
            r7 = r31
            r5.put(r0, r7)
            android.database.sqlite.SQLiteDatabase r0 = r3.i0()     // Catch:{ SQLiteException -> 0x05ed }
            java.lang.String r3 = "apps"
            java.lang.String r7 = "app_id = ?"
            java.lang.String[] r8 = new java.lang.String[]{r2}     // Catch:{ SQLiteException -> 0x05ed }
            int r0 = r0.update(r3, r5, r7, r8)     // Catch:{ SQLiteException -> 0x05ed }
            long r7 = (long) r0     // Catch:{ SQLiteException -> 0x05ed }
            r9 = 0
            int r0 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r0 != 0) goto L_0x05fe
            B2.Z r0 = r4.f1414w     // Catch:{ SQLiteException -> 0x05ed }
            B2.C0088z0.l(r0)     // Catch:{ SQLiteException -> 0x05ed }
            B2.X r0 = r0.f910x     // Catch:{ SQLiteException -> 0x05ed }
            java.lang.String r3 = "Failed to update remote config (got 0). appId"
            B2.Y r5 = B2.Z.z(r2)     // Catch:{ SQLiteException -> 0x05ed }
            r0.g(r3, r5)     // Catch:{ SQLiteException -> 0x05ed }
            goto L_0x05fe
        L_0x05ed:
            r0 = move-exception
            B2.Z r3 = r4.f1414w
            B2.C0088z0.l(r3)
            B2.Y r4 = B2.Z.z(r2)
            java.lang.String r5 = "Error storing remote config. appId"
            B2.X r3 = r3.f910x
            r3.h(r4, r0, r5)
        L_0x05fe:
            r6.b()
            com.google.android.gms.internal.measurement.j2 r0 = r6.f18457s
            com.google.android.gms.internal.measurement.K0 r0 = (com.google.android.gms.internal.measurement.K0) r0
            r0.J()
            com.google.android.gms.internal.measurement.j2 r0 = r6.e()
            com.google.android.gms.internal.measurement.K0 r0 = (com.google.android.gms.internal.measurement.K0) r0
            r3 = r16
            r3.put(r2, r0)
            return
        L_0x0614:
            r23.endTransaction()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: B2.C0064r0.F(java.lang.String, java.lang.String, java.lang.String, byte[]):void");
    }

    public final boolean G(String str, String str2) {
        Boolean bool;
        r();
        x(str);
        if ("1".equals(b(str, "measurement.upload.blacklist_internal")) && f2.O(str2)) {
            return true;
        }
        if ("1".equals(b(str, "measurement.upload.blacklist_public")) && f2.o0(str2)) {
            return true;
        }
        Map map = (Map) this.f1302x.get(str);
        if (map == null || (bool = (Boolean) map.get(str2)) == null) {
            return false;
        }
        return bool.booleanValue();
    }

    public final boolean H(String str, String str2) {
        Boolean bool;
        r();
        x(str);
        if ("ecommerce_purchase".equals(str2) || "purchase".equals(str2) || "refund".equals(str2)) {
            return true;
        }
        Map map = (Map) this.f1303y.get(str);
        if (map == null || (bool = (Boolean) map.get(str2)) == null) {
            return false;
        }
        return bool.booleanValue();
    }

    public final int I(String str, String str2) {
        Integer num;
        r();
        x(str);
        Map map = (Map) this.f1295A.get(str);
        if (map == null || (num = (Integer) map.get(str2)) == null) {
            return 1;
        }
        return num.intValue();
    }

    public final boolean J(String str) {
        r();
        x(str);
        e eVar = this.f1301w;
        if (eVar.get(str) == null) {
            return false;
        }
        if (((Set) eVar.get(str)).contains("os_version") || ((Set) eVar.get(str)).contains("device_info")) {
            return true;
        }
        return false;
    }

    public final boolean K(String str) {
        r();
        x(str);
        e eVar = this.f1301w;
        if (eVar.get(str) == null || !((Set) eVar.get(str)).contains("app_instance_id")) {
            return false;
        }
        return true;
    }

    public final boolean L(String str, O0 o02) {
        r();
        x(str);
        F0 M6 = M(str);
        if (M6 == null) {
            return false;
        }
        for (B0 b02 : M6.p()) {
            if (o02 == C(b02.p())) {
                if (b02.q() == 2) {
                    return true;
                }
                return false;
            }
        }
        return false;
    }

    public final F0 M(String str) {
        r();
        x(str);
        K0 D5 = D(str);
        if (D5 == null || !D5.B()) {
            return null;
        }
        return D5.C();
    }

    public final String b(String str, String str2) {
        r();
        x(str);
        Map map = (Map) this.f1300v.get(str);
        if (map != null) {
            return (String) map.get(str2);
        }
        return null;
    }

    public final M0 v(String str, O0 o02) {
        r();
        x(str);
        F0 M6 = M(str);
        M0 m02 = M0.UNINITIALIZED;
        if (M6 != null) {
            Iterator it = M6.u().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                B0 b02 = (B0) it.next();
                if (C(b02.p()) == o02) {
                    int q6 = b02.q() - 1;
                    if (q6 == 1) {
                        return M0.GRANTED;
                    }
                    if (q6 == 2) {
                        return M0.DENIED;
                    }
                }
            }
        }
        return m02;
    }

    public final boolean w(String str) {
        r();
        x(str);
        F0 M6 = M(str);
        if (M6 == null) {
            return false;
        }
        for (B0 b02 : M6.p()) {
            if (b02.p() == 3 && b02.r() == 3) {
                return true;
            }
        }
        return false;
    }

    public final void x(String str) {
        s();
        r();
        y.e(str);
        e eVar = this.f1304z;
        if (eVar.get(str) == null) {
            C0055o oVar = this.f835t.f948t;
            Z1.S(oVar);
            s2.e z02 = oVar.z0(str);
            e eVar2 = this.f1299F;
            e eVar3 = this.E;
            e eVar4 = this.f1298D;
            e eVar5 = this.f1300v;
            if (z02 == null) {
                eVar5.put(str, (Object) null);
                this.f1302x.put(str, (Object) null);
                this.f1301w.put(str, (Object) null);
                this.f1303y.put(str, (Object) null);
                eVar.put(str, (Object) null);
                eVar4.put(str, (Object) null);
                eVar3.put(str, (Object) null);
                eVar2.put(str, (Object) null);
                this.f1295A.put(str, (Object) null);
                return;
            }
            J0 j02 = (J0) A(str, (byte[]) z02.f21360s).i();
            y(str, j02);
            eVar5.put(str, B((K0) j02.e()));
            eVar.put(str, (K0) j02.e());
            z(str, (K0) j02.e());
            eVar4.put(str, ((K0) j02.f18457s).A());
            eVar3.put(str, (String) z02.f21361t);
            eVar2.put(str, (String) z02.f21362u);
        }
    }

    public final void y(String str, J0 j02) {
        HashSet hashSet = new HashSet();
        j jVar = new j(0);
        j jVar2 = new j(0);
        j jVar3 = new j(0);
        for (G0 p6 : Collections.unmodifiableList(((K0) j02.f18457s).z())) {
            hashSet.add(p6.p());
        }
        for (int i6 = 0; i6 < ((K0) j02.f18457s).u(); i6++) {
            H0 h02 = (H0) ((K0) j02.f18457s).v(i6).i();
            boolean isEmpty = h02.h().isEmpty();
            C0088z0 z0Var = (C0088z0) this.f768s;
            if (isEmpty) {
                Z z3 = z0Var.f1414w;
                C0088z0.l(z3);
                z3.f902A.f("EventConfig contained null event name");
            } else {
                String h6 = h02.h();
                String g6 = Q0.g(h02.h(), Q0.f825a, Q0.f827c);
                if (!TextUtils.isEmpty(g6)) {
                    h02.b();
                    ((I0) h02.f18457s).w(g6);
                    j02.b();
                    ((K0) j02.f18457s).H(i6, (I0) h02.e());
                }
                if (((I0) h02.f18457s).q() && ((I0) h02.f18457s).r()) {
                    jVar.put(h6, Boolean.TRUE);
                }
                if (((I0) h02.f18457s).s() && ((I0) h02.f18457s).t()) {
                    jVar2.put(h02.h(), Boolean.TRUE);
                }
                if (((I0) h02.f18457s).u()) {
                    if (((I0) h02.f18457s).v() < 2 || ((I0) h02.f18457s).v() > 65535) {
                        Z z6 = z0Var.f1414w;
                        C0088z0.l(z6);
                        z6.f902A.h(h02.h(), Integer.valueOf(((I0) h02.f18457s).v()), "Invalid sampling rate. Event name, sample rate");
                    } else {
                        jVar3.put(h02.h(), Integer.valueOf(((I0) h02.f18457s).v()));
                    }
                }
            }
        }
        this.f1301w.put(str, hashSet);
        this.f1302x.put(str, jVar);
        this.f1303y.put(str, jVar2);
        this.f1295A.put(str, jVar3);
    }

    public final void z(String str, K0 k0) {
        if (k0.y() != 0) {
            C0088z0 z0Var = (C0088z0) this.f768s;
            Z z3 = z0Var.f1414w;
            C0088z0.l(z3);
            z3.f906F.g("EES programs found", Integer.valueOf(k0.y()));
            A1 a12 = (A1) k0.x().get(0);
            try {
                D d6 = new D();
                ((HashMap) ((C2135x2) d6.f18108a.f13674v).f18634r).put("internal.remoteConfig", new C0059p0(this, str, 2));
                ((HashMap) ((C2135x2) d6.f18108a.f13674v).f18634r).put("internal.appMetadata", new C0059p0(this, str, 0));
                ((HashMap) ((C2135x2) d6.f18108a.f13674v).f18634r).put("internal.logger", new C0062q0(0, this));
                d6.b(a12);
                this.f1296B.c(str, d6);
                Z z6 = z0Var.f1414w;
                C0088z0.l(z6);
                z6.f906F.h(str, Integer.valueOf(a12.q().q()), "EES program loaded for appId, activities");
                for (C2144z1 p6 : a12.q().p()) {
                    Z z7 = z0Var.f1414w;
                    C0088z0.l(z7);
                    z7.f906F.g("EES program activity", p6.p());
                }
            } catch (P unused) {
                Z z8 = ((C0088z0) this.f768s).f1414w;
                C0088z0.l(z8);
                z8.f910x.g("Failed to load EES program. appId", str);
            }
        } else {
            C0056o0 o0Var = this.f1296B;
            o0Var.getClass();
            h.e(Constants.KEY, str);
            synchronized (o0Var.f21300c) {
                C0488j jVar = o0Var.f21299b;
                jVar.getClass();
                Object remove = jVar.f7060a.remove(str);
                if (remove != null) {
                    int i6 = o0Var.f21301d;
                    i.d(str, remove);
                    o0Var.f21301d = i6 - 1;
                }
            }
        }
    }

    public final void u() {
    }
}
