package com.google.android.gms.internal.ads;

import P5.m;
import Q1.j;
import android.webkit.WebView;
import androidx.fragment.app.C0564w;
import java.io.Serializable;
import java.util.HashSet;
import java.util.UUID;
import o3.C2505b;
import o3.d;
import o3.h;
import o3.p;

public final /* synthetic */ class Im {

    /* renamed from: a  reason: collision with root package name */
    public String f10349a = null;

    /* renamed from: b  reason: collision with root package name */
    public int f10350b;

    /* renamed from: c  reason: collision with root package name */
    public int f10351c;

    /* renamed from: d  reason: collision with root package name */
    public Serializable f10352d;

    /* renamed from: e  reason: collision with root package name */
    public Serializable f10353e;

    /* renamed from: f  reason: collision with root package name */
    public Object f10354f;

    /* renamed from: g  reason: collision with root package name */
    public Object f10355g;

    public Im(Class cls, Class[] clsArr) {
        HashSet hashSet = new HashSet();
        this.f10352d = hashSet;
        this.f10353e = new HashSet();
        this.f10350b = 0;
        this.f10351c = 0;
        this.f10355g = new HashSet();
        hashSet.add(p.a(cls));
        for (Class cls2 : clsArr) {
            m.d("Null interface", cls2);
            ((HashSet) this.f10352d).add(p.a(cls2));
        }
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [com.google.android.gms.internal.ads.Im, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r2v13, types: [w2.r, java.lang.Object] */
    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Removed duplicated region for block: B:70:0x0113  */
    /* JADX WARNING: Removed duplicated region for block: B:73:0x0120  */
    /* JADX WARNING: Removed duplicated region for block: B:90:0x0159  */
    /* JADX WARNING: Removed duplicated region for block: B:96:0x016d  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static com.google.android.gms.internal.ads.Im d(android.util.JsonReader r12) {
        /*
            com.google.android.gms.internal.ads.Im r0 = new com.google.android.gms.internal.ads.Im
            r0.<init>()
            r1 = 1
            r0.f10350b = r1
            java.util.List r2 = java.util.Collections.EMPTY_LIST
            r0.f10354f = r2
            r0.f10355g = r2
            r0.f10351c = r1
            r12.beginObject()
        L_0x0013:
            boolean r2 = r12.hasNext()
            if (r2 == 0) goto L_0x0239
            java.lang.String r2 = r12.nextName()
            int r3 = r2.hashCode()
            r4 = 6
            r5 = 5
            r6 = 4
            r7 = -1
            r8 = 0
            r9 = 3
            r10 = 2
            switch(r3) {
                case -2001388947: goto L_0x0068;
                case -1938755376: goto L_0x005e;
                case -1851537225: goto L_0x0054;
                case -1324537865: goto L_0x004a;
                case -1161803523: goto L_0x0040;
                case -986806987: goto L_0x0036;
                case -790907624: goto L_0x002c;
                default: goto L_0x002b;
            }
        L_0x002b:
            goto L_0x0072
        L_0x002c:
            java.lang.String r3 = "consent_form_payload"
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L_0x0072
            r2 = r1
            goto L_0x0073
        L_0x0036:
            java.lang.String r3 = "request_info_keys"
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L_0x0072
            r2 = r6
            goto L_0x0073
        L_0x0040:
            java.lang.String r3 = "actions"
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L_0x0072
            r2 = r5
            goto L_0x0073
        L_0x004a:
            java.lang.String r3 = "privacy_options_required"
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L_0x0072
            r2 = r4
            goto L_0x0073
        L_0x0054:
            java.lang.String r3 = "consent_form_base_url"
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L_0x0072
            r2 = r10
            goto L_0x0073
        L_0x005e:
            java.lang.String r3 = "error_message"
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L_0x0072
            r2 = r9
            goto L_0x0073
        L_0x0068:
            java.lang.String r3 = "consent_signal"
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L_0x0072
            r2 = r8
            goto L_0x0073
        L_0x0072:
            r2 = r7
        L_0x0073:
            switch(r2) {
                case 0: goto L_0x01bc;
                case 1: goto L_0x01b4;
                case 2: goto L_0x01ac;
                case 3: goto L_0x01a4;
                case 4: goto L_0x0183;
                case 5: goto L_0x00c9;
                case 6: goto L_0x007a;
                default: goto L_0x0076;
            }
        L_0x0076:
            r12.skipValue()
            goto L_0x0013
        L_0x007a:
            java.lang.String r2 = r12.nextString()
            int r3 = r2.hashCode()
            r4 = -1888946261(0xffffffff8f68f7ab, float:-1.1486182E-29)
            if (r3 == r4) goto L_0x00a6
            r4 = 389487519(0x17371b9f, float:5.916535E-25)
            if (r3 == r4) goto L_0x009c
            r4 = 433141802(0x19d1382a, float:2.1632778E-23)
            if (r3 == r4) goto L_0x0092
            goto L_0x00af
        L_0x0092:
            java.lang.String r3 = "UNKNOWN"
            boolean r3 = r2.equals(r3)
            if (r3 == 0) goto L_0x00af
            r7 = r8
            goto L_0x00af
        L_0x009c:
            java.lang.String r3 = "REQUIRED"
            boolean r3 = r2.equals(r3)
            if (r3 == 0) goto L_0x00af
            r7 = r1
            goto L_0x00af
        L_0x00a6:
            java.lang.String r3 = "NOT_REQUIRED"
            boolean r3 = r2.equals(r3)
            if (r3 == 0) goto L_0x00af
            r7 = r10
        L_0x00af:
            if (r7 == 0) goto L_0x00c4
            if (r7 == r1) goto L_0x00c2
            if (r7 != r10) goto L_0x00b6
            goto L_0x00c5
        L_0x00b6:
            java.io.IOException r12 = new java.io.IOException
            java.lang.String r0 = "Failed to parse contentads.contributor.direct.serving.appswitchboard.proto.ApplicationGdprResponse.PrivacyOptionsRequirementStatusfrom: "
            java.lang.String r0 = r0.concat(r2)
            r12.<init>(r0)
            throw r12
        L_0x00c2:
            r9 = r10
            goto L_0x00c5
        L_0x00c4:
            r9 = r1
        L_0x00c5:
            r0.f10351c = r9
            goto L_0x0013
        L_0x00c9:
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            r0.f10355g = r2
            r12.beginArray()
        L_0x00d3:
            boolean r2 = r12.hasNext()
            if (r2 == 0) goto L_0x017e
            w2.r r2 = new w2.r
            r2.<init>()
            r2.f22244b = r1
            r12.beginObject()
        L_0x00e3:
            boolean r3 = r12.hasNext()
            if (r3 == 0) goto L_0x0172
            java.lang.String r3 = r12.nextName()
            int r4 = r3.hashCode()
            r5 = -2105551094(0xffffffff827fd70a, float:-1.8796154E-37)
            if (r4 == r5) goto L_0x0106
            r5 = 1583758243(0x5e663ba3, float:4.14750822E18)
            if (r4 == r5) goto L_0x00fc
            goto L_0x0110
        L_0x00fc:
            java.lang.String r4 = "action_type"
            boolean r3 = r3.equals(r4)
            if (r3 == 0) goto L_0x0110
            r3 = r8
            goto L_0x0111
        L_0x0106:
            java.lang.String r4 = "args_json"
            boolean r3 = r3.equals(r4)
            if (r3 == 0) goto L_0x0110
            r3 = r1
            goto L_0x0111
        L_0x0110:
            r3 = r7
        L_0x0111:
            if (r3 == 0) goto L_0x0120
            if (r3 == r1) goto L_0x0119
            r12.skipValue()
            goto L_0x00e3
        L_0x0119:
            java.lang.String r3 = r12.nextString()
            r2.f22243a = r3
            goto L_0x00e3
        L_0x0120:
            java.lang.String r3 = r12.nextString()
            int r4 = r3.hashCode()
            r5 = 64208429(0x3d3be2d, float:1.2445128E-36)
            if (r4 == r5) goto L_0x014c
            r5 = 82862015(0x4f05fbf, float:5.6511658E-36)
            if (r4 == r5) goto L_0x0142
            r5 = 1856333582(0x6ea5670e, float:2.5594806E28)
            if (r4 == r5) goto L_0x0138
            goto L_0x0156
        L_0x0138:
            java.lang.String r4 = "UNKNOWN_ACTION_TYPE"
            boolean r4 = r3.equals(r4)
            if (r4 == 0) goto L_0x0156
            r4 = r8
            goto L_0x0157
        L_0x0142:
            java.lang.String r4 = "WRITE"
            boolean r4 = r3.equals(r4)
            if (r4 == 0) goto L_0x0156
            r4 = r1
            goto L_0x0157
        L_0x014c:
            java.lang.String r4 = "CLEAR"
            boolean r4 = r3.equals(r4)
            if (r4 == 0) goto L_0x0156
            r4 = r10
            goto L_0x0157
        L_0x0156:
            r4 = r7
        L_0x0157:
            if (r4 == 0) goto L_0x016d
            if (r4 == r1) goto L_0x016b
            if (r4 != r10) goto L_0x015f
            r3 = r9
            goto L_0x016e
        L_0x015f:
            java.io.IOException r12 = new java.io.IOException
            java.lang.String r0 = "Failed to parse contentads.contributor.direct.serving.appswitchboard.proto.ApplicationGdprResponse.Action.ActionTypefrom: "
            java.lang.String r0 = r0.concat(r3)
            r12.<init>(r0)
            throw r12
        L_0x016b:
            r3 = r10
            goto L_0x016e
        L_0x016d:
            r3 = r1
        L_0x016e:
            r2.f22244b = r3
            goto L_0x00e3
        L_0x0172:
            r12.endObject()
            java.lang.Object r3 = r0.f10355g
            java.util.List r3 = (java.util.List) r3
            r3.add(r2)
            goto L_0x00d3
        L_0x017e:
            r12.endArray()
            goto L_0x0013
        L_0x0183:
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            r0.f10354f = r2
            r12.beginArray()
        L_0x018d:
            boolean r2 = r12.hasNext()
            if (r2 == 0) goto L_0x019f
            java.lang.String r2 = r12.nextString()
            java.lang.Object r3 = r0.f10354f
            java.util.List r3 = (java.util.List) r3
            r3.add(r2)
            goto L_0x018d
        L_0x019f:
            r12.endArray()
            goto L_0x0013
        L_0x01a4:
            java.lang.String r2 = r12.nextString()
            r0.f10353e = r2
            goto L_0x0013
        L_0x01ac:
            java.lang.String r2 = r12.nextString()
            r0.f10352d = r2
            goto L_0x0013
        L_0x01b4:
            java.lang.String r2 = r12.nextString()
            r0.f10349a = r2
            goto L_0x0013
        L_0x01bc:
            java.lang.String r2 = r12.nextString()
            int r3 = r2.hashCode()
            r11 = 7
            switch(r3) {
                case -2058725357: goto L_0x020f;
                case -1969035850: goto L_0x0205;
                case -1263695752: goto L_0x01fb;
                case -954325659: goto L_0x01f1;
                case -918677260: goto L_0x01e7;
                case 429411856: goto L_0x01dd;
                case 467888915: goto L_0x01d3;
                case 1725474845: goto L_0x01c9;
                default: goto L_0x01c8;
            }
        L_0x01c8:
            goto L_0x0218
        L_0x01c9:
            java.lang.String r3 = "CONSENT_SIGNAL_NOT_REQUIRED"
            boolean r3 = r2.equals(r3)
            if (r3 == 0) goto L_0x0218
            r7 = r5
            goto L_0x0218
        L_0x01d3:
            java.lang.String r3 = "CONSENT_SIGNAL_PERSONALIZED_ADS"
            boolean r3 = r2.equals(r3)
            if (r3 == 0) goto L_0x0218
            r7 = r1
            goto L_0x0218
        L_0x01dd:
            java.lang.String r3 = "CONSENT_SIGNAL_SUFFICIENT"
            boolean r3 = r2.equals(r3)
            if (r3 == 0) goto L_0x0218
            r7 = r9
            goto L_0x0218
        L_0x01e7:
            java.lang.String r3 = "CONSENT_SIGNAL_PUBLISHER_MISCONFIGURATION"
            boolean r3 = r2.equals(r3)
            if (r3 == 0) goto L_0x0218
            r7 = r11
            goto L_0x0218
        L_0x01f1:
            java.lang.String r3 = "CONSENT_SIGNAL_NON_PERSONALIZED_ADS"
            boolean r3 = r2.equals(r3)
            if (r3 == 0) goto L_0x0218
            r7 = r10
            goto L_0x0218
        L_0x01fb:
            java.lang.String r3 = "CONSENT_SIGNAL_UNKNOWN"
            boolean r3 = r2.equals(r3)
            if (r3 == 0) goto L_0x0218
            r7 = r8
            goto L_0x0218
        L_0x0205:
            java.lang.String r3 = "CONSENT_SIGNAL_ERROR"
            boolean r3 = r2.equals(r3)
            if (r3 == 0) goto L_0x0218
            r7 = r4
            goto L_0x0218
        L_0x020f:
            java.lang.String r3 = "CONSENT_SIGNAL_COLLECT_CONSENT"
            boolean r3 = r2.equals(r3)
            if (r3 == 0) goto L_0x0218
            r7 = r6
        L_0x0218:
            switch(r7) {
                case 0: goto L_0x0234;
                case 1: goto L_0x0232;
                case 2: goto L_0x0230;
                case 3: goto L_0x022e;
                case 4: goto L_0x022c;
                case 5: goto L_0x0235;
                case 6: goto L_0x022a;
                case 7: goto L_0x0227;
                default: goto L_0x021b;
            }
        L_0x021b:
            java.io.IOException r12 = new java.io.IOException
            java.lang.String r0 = "Failed to parse contentads.contributor.direct.serving.appswitchboard.proto.ApplicationGdprResponse.ConsentSignalfrom: "
            java.lang.String r0 = r0.concat(r2)
            r12.<init>(r0)
            throw r12
        L_0x0227:
            r4 = 8
            goto L_0x0235
        L_0x022a:
            r4 = r11
            goto L_0x0235
        L_0x022c:
            r4 = r5
            goto L_0x0235
        L_0x022e:
            r4 = r6
            goto L_0x0235
        L_0x0230:
            r4 = r9
            goto L_0x0235
        L_0x0232:
            r4 = r10
            goto L_0x0235
        L_0x0234:
            r4 = r1
        L_0x0235:
            r0.f10350b = r4
            goto L_0x0013
        L_0x0239:
            r12.endObject()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.Im.d(android.util.JsonReader):com.google.android.gms.internal.ads.Im");
    }

    public void a(h hVar) {
        if (!((HashSet) this.f10352d).contains(hVar.f20887a)) {
            ((HashSet) this.f10353e).add(hVar);
            return;
        }
        throw new IllegalArgumentException("Components are not allowed to depend on interfaces they themselves provide.");
    }

    public C2505b b() {
        boolean z3;
        if (((d) this.f10354f) != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z3) {
            return new C2505b(this.f10349a, new HashSet((HashSet) this.f10352d), new HashSet((HashSet) this.f10353e), this.f10350b, this.f10351c, (d) this.f10354f, (HashSet) this.f10355g);
        }
        throw new IllegalStateException("Missing required property: factory.");
    }

    public void c(int i6) {
        boolean z3;
        if (this.f10350b == 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z3) {
            this.f10350b = i6;
            return;
        }
        throw new IllegalStateException("Instantiation type has already been set.");
    }

    public Object e() {
        C1605qi a6 = C1605qi.a(this.f10349a, (String) this.f10352d);
        C1307js s6 = Fi.s("javascript");
        String str = (String) this.f10353e;
        C1307js s7 = Fi.s(str);
        int i6 = this.f10350b;
        C1177gs q6 = Fi.q(C0564w.d(i6));
        C1307js jsVar = C1307js.NONE;
        if (s6 == jsVar) {
            j.i("Omid js session error; Unable to parse impression owner: javascript");
            return null;
        } else if (q6 == null) {
            j.i("Omid js session error; Unable to parse creative type: ".concat(C0564w.z(i6)));
            return null;
        } else if (q6 == C1177gs.VIDEO && s7 == jsVar) {
            j.i("Omid js session error; Video events owner unknown for video creative: ".concat(String.valueOf(str)));
            return null;
        } else {
            C0967c2 c2Var = new C0967c2(a6, (WebView) this.f10355g, (String) this.f10354f, "", C1089es.JAVASCRIPT);
            C0913at a7 = C0913at.a(q6, Fi.r(C0564w.e(this.f10351c)), s6, s7, true);
            if (C1766uB.f16902x.f19456s) {
                return new Mm(new C1133fs(a7, c2Var, UUID.randomUUID().toString()), c2Var);
            }
            throw new IllegalStateException("Method called before OM SDK activation");
        }
    }
}
