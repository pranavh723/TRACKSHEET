package B2;

import android.net.Uri;
import android.text.TextUtils;

public final class W1 extends Q1 {
    public static final boolean u(String str) {
        String str2 = (String) H.f739t.a((Object) null);
        if (TextUtils.isEmpty(str2)) {
            return false;
        }
        for (String trim : str2.split(",")) {
            if (str.equalsIgnoreCase(trim.trim())) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:19:0x008e, code lost:
        if (java.lang.Math.abs(r5.hashCode() % 100) < r8.E().p()) goto L_0x0092;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final B2.V1 s(java.lang.String r14) {
        /*
            r13 = this;
            B2.Z1 r0 = r13.f835t
            B2.o r1 = r0.f948t
            B2.Z1.S(r1)
            B2.f0 r1 = r1.v0(r14)
            B2.n1 r2 = B2.C0054n1.GOOGLE_ANALYTICS
            r3 = 0
            if (r1 == 0) goto L_0x01d7
            boolean r4 = r1.y()
            if (r4 != 0) goto L_0x0018
            goto L_0x01d7
        L_0x0018:
            com.google.android.gms.internal.measurement.u1 r4 = com.google.android.gms.internal.measurement.C2124v1.q()
            r4.b()
            com.google.android.gms.internal.measurement.j2 r5 = r4.f18457s
            com.google.android.gms.internal.measurement.v1 r5 = (com.google.android.gms.internal.measurement.C2124v1) r5
            r6 = 2
            r5.v(r6)
            int r5 = r1.t()
            int r5 = androidx.fragment.app.C0564w.b(r5)
            if (r5 == 0) goto L_0x01cf
            r4.h(r5)
            java.lang.String r5 = r1.E()
            B2.r0 r7 = r0.f946r
            B2.Z1.S(r7)
            com.google.android.gms.internal.measurement.K0 r8 = r7.D(r14)
            r9 = 3
            if (r8 != 0) goto L_0x0046
            goto L_0x01b3
        L_0x0046:
            B2.o r0 = r0.f948t
            B2.Z1.S(r0)
            B2.f0 r0 = r0.v0(r14)
            if (r0 == 0) goto L_0x01b3
            boolean r10 = r8.D()
            r11 = 100
            java.lang.Object r12 = r13.f768s
            B2.z0 r12 = (B2.C0088z0) r12
            if (r10 == 0) goto L_0x0067
            com.google.android.gms.internal.measurement.P0 r10 = r8.E()
            int r10 = r10.p()
            if (r10 == r11) goto L_0x0092
        L_0x0067:
            B2.f2 r10 = r12.f1417z
            B2.C0088z0.j(r10)
            java.lang.String r0 = r0.C()
            boolean r0 = r10.Q(r14, r0)
            if (r0 == 0) goto L_0x0077
            goto L_0x0092
        L_0x0077:
            boolean r0 = android.text.TextUtils.isEmpty(r5)
            if (r0 != 0) goto L_0x01b3
            int r0 = r5.hashCode()
            int r0 = r0 % r11
            int r0 = java.lang.Math.abs(r0)
            com.google.android.gms.internal.measurement.P0 r5 = r8.E()
            int r5 = r5.p()
            if (r0 < r5) goto L_0x0092
            goto L_0x01b3
        L_0x0092:
            java.lang.String r0 = r1.D()
            r4.b()
            com.google.android.gms.internal.measurement.j2 r5 = r4.f18457s
            com.google.android.gms.internal.measurement.v1 r5 = (com.google.android.gms.internal.measurement.C2124v1) r5
            r5.v(r6)
            B2.Z1.S(r7)
            java.lang.String r5 = r1.D()
            com.google.android.gms.internal.measurement.K0 r5 = r7.D(r5)
            if (r5 == 0) goto L_0x0187
            boolean r7 = r5.D()
            if (r7 != 0) goto L_0x00b5
            goto L_0x0187
        L_0x00b5:
            java.util.HashMap r7 = new java.util.HashMap
            r7.<init>()
            java.lang.String r8 = r1.C()
            boolean r8 = android.text.TextUtils.isEmpty(r8)
            if (r8 != 0) goto L_0x00cd
            java.lang.String r8 = r1.C()
            java.lang.String r10 = "x-gtm-server-preview"
            r7.put(r10, r8)
        L_0x00cd:
            com.google.android.gms.internal.measurement.P0 r8 = r5.E()
            java.lang.String r8 = r8.q()
            int r10 = r1.t()
            int r10 = androidx.fragment.app.C0564w.b(r10)
            if (r10 == 0) goto L_0x00e5
            if (r10 == r6) goto L_0x00e5
            r4.h(r10)
            goto L_0x0100
        L_0x00e5:
            java.lang.String r10 = r1.D()
            boolean r10 = u(r10)
            if (r10 == 0) goto L_0x00f5
            r9 = 11
            r4.h(r9)
            goto L_0x0100
        L_0x00f5:
            boolean r10 = android.text.TextUtils.isEmpty(r8)
            if (r10 == 0) goto L_0x0160
            r9 = 12
            r4.h(r9)
        L_0x0100:
            com.google.android.gms.internal.measurement.P0 r9 = r5.E()
            r9.getClass()
            com.google.android.gms.internal.measurement.P0 r5 = r5.E()
            r5.getClass()
            r12.getClass()
            boolean r5 = android.text.TextUtils.isEmpty(r8)
            B2.Z r9 = r12.f1414w
            if (r5 != 0) goto L_0x0146
            B2.C0088z0.l(r9)
            java.lang.String r1 = "[sgtm] Eligible for local service direct upload. appId"
            B2.X r3 = r9.f906F
            r3.g(r1, r0)
            r4.b()
            com.google.android.gms.internal.measurement.j2 r0 = r4.f18457s
            com.google.android.gms.internal.measurement.v1 r0 = (com.google.android.gms.internal.measurement.C2124v1) r0
            r1 = 5
            r0.v(r1)
            r4.b()
            com.google.android.gms.internal.measurement.j2 r0 = r4.f18457s
            com.google.android.gms.internal.measurement.v1 r0 = (com.google.android.gms.internal.measurement.C2124v1) r0
            r0.w(r6)
            B2.V1 r3 = new B2.V1
            B2.n1 r0 = B2.C0054n1.SGTM
            com.google.android.gms.internal.measurement.j2 r1 = r4.e()
            com.google.android.gms.internal.measurement.v1 r1 = (com.google.android.gms.internal.measurement.C2124v1) r1
            r3.<init>(r8, r7, r0, r1)
            goto L_0x019e
        L_0x0146:
            r4.b()
            com.google.android.gms.internal.measurement.j2 r0 = r4.f18457s
            com.google.android.gms.internal.measurement.v1 r0 = (com.google.android.gms.internal.measurement.C2124v1) r0
            r5 = 6
            r0.w(r5)
            B2.C0088z0.l(r9)
            java.lang.String r0 = r1.D()
            java.lang.String r1 = "[sgtm] Local service, missing sgtm_server_url"
            B2.X r5 = r9.f906F
            r5.g(r1, r0)
            goto L_0x019e
        L_0x0160:
            B2.Z r1 = r12.f1414w
            B2.C0088z0.l(r1)
            java.lang.String r3 = "[sgtm] Eligible for client side upload. appId"
            B2.X r1 = r1.f906F
            r1.g(r3, r0)
            r4.b()
            com.google.android.gms.internal.measurement.j2 r0 = r4.f18457s
            com.google.android.gms.internal.measurement.v1 r0 = (com.google.android.gms.internal.measurement.C2124v1) r0
            r0.v(r9)
            r4.h(r6)
            B2.V1 r3 = new B2.V1
            B2.n1 r0 = B2.C0054n1.SGTM_CLIENT
            com.google.android.gms.internal.measurement.j2 r1 = r4.e()
            com.google.android.gms.internal.measurement.v1 r1 = (com.google.android.gms.internal.measurement.C2124v1) r1
            r3.<init>(r8, r7, r0, r1)
            goto L_0x019e
        L_0x0187:
            B2.Z r1 = r12.f1414w
            B2.C0088z0.l(r1)
            java.lang.String r5 = "[sgtm] Missing sgtm_setting in remote config. appId"
            B2.X r1 = r1.f906F
            r1.g(r5, r0)
            r4.b()
            com.google.android.gms.internal.measurement.j2 r0 = r4.f18457s
            com.google.android.gms.internal.measurement.v1 r0 = (com.google.android.gms.internal.measurement.C2124v1) r0
            r1 = 4
            r0.w(r1)
        L_0x019e:
            if (r3 == 0) goto L_0x01a1
            return r3
        L_0x01a1:
            B2.V1 r0 = new B2.V1
            java.lang.String r14 = r13.t(r14)
            java.util.Map r1 = java.util.Collections.EMPTY_MAP
            com.google.android.gms.internal.measurement.j2 r3 = r4.e()
            com.google.android.gms.internal.measurement.v1 r3 = (com.google.android.gms.internal.measurement.C2124v1) r3
            r0.<init>(r14, r1, r2, r3)
            return r0
        L_0x01b3:
            r4.b()
            com.google.android.gms.internal.measurement.j2 r0 = r4.f18457s
            com.google.android.gms.internal.measurement.v1 r0 = (com.google.android.gms.internal.measurement.C2124v1) r0
            r0.w(r9)
            B2.V1 r0 = new B2.V1
            java.lang.String r14 = r13.t(r14)
            java.util.Map r1 = java.util.Collections.EMPTY_MAP
            com.google.android.gms.internal.measurement.j2 r3 = r4.e()
            com.google.android.gms.internal.measurement.v1 r3 = (com.google.android.gms.internal.measurement.C2124v1) r3
            r0.<init>(r14, r1, r2, r3)
            return r0
        L_0x01cf:
            java.lang.NullPointerException r14 = new java.lang.NullPointerException
            java.lang.String r0 = "null reference"
            r14.<init>(r0)
            throw r14
        L_0x01d7:
            B2.V1 r0 = new B2.V1
            java.lang.String r14 = r13.t(r14)
            java.util.Map r1 = java.util.Collections.EMPTY_MAP
            r0.<init>(r14, r1, r2, r3)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: B2.W1.s(java.lang.String):B2.V1");
    }

    public final String t(String str) {
        C0064r0 r0Var = this.f835t.f946r;
        Z1.S(r0Var);
        String E = r0Var.E(str);
        if (TextUtils.isEmpty(E)) {
            return (String) H.f735r.a((Object) null);
        }
        Uri parse = Uri.parse((String) H.f735r.a((Object) null));
        Uri.Builder buildUpon = parse.buildUpon();
        String authority = parse.getAuthority();
        StringBuilder sb = new StringBuilder(String.valueOf(E).length() + 1 + String.valueOf(authority).length());
        sb.append(E);
        sb.append(".");
        sb.append(authority);
        buildUpon.authority(sb.toString());
        return buildUpon.build().toString();
    }
}
