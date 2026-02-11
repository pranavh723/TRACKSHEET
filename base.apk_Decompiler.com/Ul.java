package com.google.android.gms.internal.ads;

import A.d;
import L1.m;
import M1.r;
import Q1.a;
import Q1.j;
import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.C0564w;
import java.util.List;
import java.util.concurrent.ScheduledExecutorService;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public final class Ul {

    /* renamed from: n  reason: collision with root package name */
    public static final Pattern f12284n = Pattern.compile("\\?");

    /* renamed from: a  reason: collision with root package name */
    public final C1558pf f12285a;

    /* renamed from: b  reason: collision with root package name */
    public final Context f12286b;

    /* renamed from: c  reason: collision with root package name */
    public final a f12287c;

    /* renamed from: d  reason: collision with root package name */
    public final Dq f12288d;

    /* renamed from: e  reason: collision with root package name */
    public final C1838vw f12289e;

    /* renamed from: f  reason: collision with root package name */
    public final ScheduledExecutorService f12290f;

    /* renamed from: g  reason: collision with root package name */
    public final String f12291g;

    /* renamed from: h  reason: collision with root package name */
    public final C1745tr f12292h;

    /* renamed from: i  reason: collision with root package name */
    public final Wk f12293i;
    public final Qr j;

    /* renamed from: k  reason: collision with root package name */
    public final Object f12294k = new Object();

    /* renamed from: l  reason: collision with root package name */
    public String f12295l;

    /* renamed from: m  reason: collision with root package name */
    public List f12296m;

    public Ul(C1558pf pfVar, Context context, a aVar, Dq dq, C1838vw vwVar, String str, C1745tr trVar, Wk wk, C1509oa oaVar, ScheduledExecutorService scheduledExecutorService, Qr qr) {
        this.f12285a = pfVar;
        this.f12286b = context;
        this.f12287c = aVar;
        this.f12288d = dq;
        this.f12289e = vwVar;
        this.f12291g = str;
        this.f12292h = trVar;
        Hq hq = (Hq) pfVar.f15858M.e();
        this.f12293i = wk;
        this.f12290f = scheduledExecutorService;
        this.j = qr;
    }

    public static final String d(String str) {
        try {
            return new JSONObject(str).optString("request_id", "");
        } catch (JSONException unused) {
            return "";
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:18:0x008e  */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x0160  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.google.android.gms.internal.ads.Sv a(java.lang.String r19, java.lang.String r20) {
        /*
            r18 = this;
            r0 = r18
            java.lang.String r1 = ""
            boolean r2 = android.text.TextUtils.isEmpty(r19)
            if (r2 == 0) goto L_0x0018
            com.google.android.gms.internal.ads.En r1 = new com.google.android.gms.internal.ads.En
            r2 = 15
            java.lang.String r3 = "Invalid ad string."
            r1.<init>((int) r2, (java.lang.String) r3)
            com.google.android.gms.internal.ads.qw r1 = com.google.android.gms.internal.ads.C7.o0(r1)
            return r1
        L_0x0018:
            android.content.Context r2 = r0.f12286b
            r3 = 11
            com.google.android.gms.internal.ads.pr r3 = com.google.android.gms.internal.ads.J7.e(r2, r3)
            r3.d()
            L1.m r4 = L1.m.f2706B
            com.google.firebase.messaging.u r4 = r4.f2723q
            com.google.android.gms.internal.ads.pf r5 = r0.f12285a
            com.google.android.gms.internal.ads.ur r5 = r5.c()
            Q1.a r6 = r0.f12287c
            com.google.android.gms.internal.ads.xa r2 = r4.E(r2, r6, r5)
            java.lang.String r4 = "google.afma.response.normalize"
            com.google.android.gms.internal.ads.oa r5 = com.google.android.gms.internal.ads.C1860wa.f17355b
            L1.c r2 = r2.a(r4, r5, r5)
            com.google.android.gms.internal.ads.D7 r4 = com.google.android.gms.internal.ads.H7.N6
            M1.r r5 = M1.r.f3035d
            com.google.android.gms.internal.ads.F7 r5 = r5.f3038c
            java.lang.Object r4 = r5.a(r4)
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            boolean r4 = r4.booleanValue()
            java.lang.String r5 = "1"
            java.lang.String r6 = "sst"
            com.google.android.gms.internal.ads.Wk r7 = r0.f12293i
            com.google.android.gms.internal.ads.vw r8 = r0.f12289e
            if (r4 == 0) goto L_0x0168
            r4 = 0
            org.json.JSONObject r9 = new org.json.JSONObject     // Catch:{ JSONException -> 0x007d }
            r10 = r19
            r9.<init>(r10)     // Catch:{ JSONException -> 0x007f }
            java.lang.String r11 = "fetch_url"
            java.lang.String r11 = r9.optString(r11, r1)     // Catch:{ JSONException -> 0x007f }
            r0.f12295l = r11     // Catch:{ JSONException -> 0x007f }
            org.json.JSONObject r11 = new org.json.JSONObject     // Catch:{ JSONException -> 0x007f }
            java.lang.String r12 = "settings"
            java.lang.String r9 = r9.optString(r12, r1)     // Catch:{ JSONException -> 0x007f }
            r11.<init>(r9)     // Catch:{ JSONException -> 0x007f }
            java.lang.String r9 = "nofill_urls"
            org.json.JSONArray r9 = r11.getJSONArray(r9)     // Catch:{ JSONException -> 0x007f }
            java.util.List r9 = com.google.android.gms.internal.measurement.C2051g2.y(r9, r4)     // Catch:{ JSONException -> 0x007f }
            r0.f12296m = r9     // Catch:{ JSONException -> 0x007f }
            goto L_0x0084
        L_0x007d:
            r10 = r19
        L_0x007f:
            java.lang.String r9 = "Invalid ad response."
            Q1.j.i(r9)
        L_0x0084:
            java.lang.String r9 = r0.f12295l
            java.util.List r11 = r0.f12296m
            boolean r12 = android.text.TextUtils.isEmpty(r9)
            if (r12 != 0) goto L_0x0160
            java.lang.String r5 = "2"
            r7.a(r6, r5)
            com.google.android.gms.internal.ads.D7 r5 = com.google.android.gms.internal.ads.H7.P6
            M1.r r6 = M1.r.f3035d
            com.google.android.gms.internal.ads.F7 r7 = r6.f3038c
            java.lang.Object r5 = r7.a(r5)
            r17 = r5
            java.lang.String r17 = (java.lang.String) r17
            com.google.android.gms.internal.ads.D7 r5 = com.google.android.gms.internal.ads.H7.O6
            com.google.android.gms.internal.ads.F7 r6 = r6.f3038c
            java.lang.Object r5 = r6.a(r5)
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r5 = r5.booleanValue()
            if (r5 == 0) goto L_0x0107
            com.google.android.gms.internal.ads.Qt r5 = new com.google.android.gms.internal.ads.Qt
            java.util.regex.Pattern r7 = f12284n
            r5.<init>(r7)
            java.util.regex.Matcher r1 = r7.matcher(r1)
            r1.getClass()
            boolean r1 = r1.matches()
            if (r1 != 0) goto L_0x0109
            com.google.android.gms.internal.ads.iq r1 = new com.google.android.gms.internal.ads.iq
            com.google.android.gms.internal.ads.Wt r7 = new com.google.android.gms.internal.ads.Wt
            r7.<init>(r5)
            r5 = 5
            r1.<init>(r5, r7)
            java.util.List r1 = r1.g(r9)
            int r5 = r1.size()
            r7 = 2
            r10 = 1
            if (r5 >= r7) goto L_0x00e9
            com.google.android.gms.internal.ads.En r1 = new com.google.android.gms.internal.ads.En
            java.lang.String r4 = "Invalid fetch URL."
            r1.<init>((int) r10, (java.lang.String) r4)
            com.google.android.gms.internal.ads.qw r1 = com.google.android.gms.internal.ads.C7.o0(r1)
            goto L_0x0171
        L_0x00e9:
            java.lang.Object r1 = r1.get(r10)
            java.lang.String r1 = (java.lang.String) r1
            L1.m r5 = L1.m.f2706B
            P1.K r5 = r5.f2710c
            android.net.Uri r5 = android.net.Uri.parse(r9)
            android.net.Uri$Builder r5 = r5.buildUpon()
            android.net.Uri$Builder r4 = r5.query(r4)
            android.net.Uri r4 = r4.build()
            java.lang.String r9 = r4.toString()
        L_0x0107:
            r13 = r9
            goto L_0x0119
        L_0x0109:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.Object[] r2 = new java.lang.Object[]{r5}
            java.lang.String r3 = "The pattern may not match the empty string: %s"
            java.lang.String r2 = com.google.android.gms.internal.ads.J7.A(r3, r2)
            r1.<init>(r2)
            throw r1
        L_0x0119:
            com.google.android.gms.internal.ads.nm r12 = new com.google.android.gms.internal.ads.nm
            java.util.HashMap r15 = new java.util.HashMap
            r15.<init>()
            java.nio.charset.Charset r4 = java.nio.charset.StandardCharsets.UTF_8
            byte[] r16 = r1.getBytes(r4)
            r14 = 60000(0xea60, float:8.4078E-41)
            r12.<init>(r13, r14, r15, r16, r17)
            com.google.android.gms.internal.ads.Cd r1 = com.google.android.gms.internal.ads.C0724Ed.f9481a
            com.google.android.gms.internal.ads.E4 r4 = new com.google.android.gms.internal.ads.E4
            r5 = 7
            r4.<init>(r5, r0, r12)
            N2.c r1 = r1.b(r4)
            com.google.android.gms.internal.ads.mw r1 = com.google.android.gms.internal.ads.C1443mw.r(r1)
            com.google.android.gms.internal.ads.D7 r4 = com.google.android.gms.internal.ads.H7.Q6
            java.lang.Object r4 = r6.a(r4)
            java.lang.Integer r4 = (java.lang.Integer) r4
            int r4 = r4.intValue()
            long r4 = (long) r4
            java.util.concurrent.ScheduledExecutorService r6 = r0.f12290f
            java.util.concurrent.TimeUnit r7 = java.util.concurrent.TimeUnit.MILLISECONDS
            N2.c r1 = com.google.android.gms.internal.ads.C7.F0(r1, r4, r7, r6)
            com.google.android.gms.internal.ads.mw r1 = (com.google.android.gms.internal.ads.C1443mw) r1
            com.google.android.gms.internal.ads.Aa r4 = new com.google.android.gms.internal.ads.Aa
            r5 = 6
            r4.<init>(r5, r0, r11)
            java.lang.Class<java.lang.Exception> r5 = java.lang.Exception.class
            com.google.android.gms.internal.ads.Ev r1 = com.google.android.gms.internal.ads.C7.j0(r1, r5, r4, r8)
            goto L_0x0171
        L_0x0160:
            com.google.android.gms.internal.ads.rw r1 = com.google.android.gms.internal.ads.C7.t0(r10)
            r7.a(r6, r5)
            goto L_0x0171
        L_0x0168:
            r10 = r19
            com.google.android.gms.internal.ads.rw r1 = com.google.android.gms.internal.ads.C7.t0(r10)
            r7.a(r6, r5)
        L_0x0171:
            com.google.android.gms.internal.ads.M9 r4 = new com.google.android.gms.internal.ads.M9
            r5 = 8
            r6 = r20
            r4.<init>((int) r5, (java.lang.Object) r6)
            com.google.android.gms.internal.ads.Wv r1 = com.google.android.gms.internal.ads.C7.E0(r1, r4, r8)
            com.google.android.gms.internal.ads.M9 r4 = new com.google.android.gms.internal.ads.M9
            r5 = 9
            r4.<init>((int) r5, (java.lang.Object) r2)
            com.google.android.gms.internal.ads.Wv r1 = com.google.android.gms.internal.ads.C7.E0(r1, r4, r8)
            com.google.android.gms.internal.ads.M9 r2 = new com.google.android.gms.internal.ads.M9
            r4 = 10
            r2.<init>((int) r4, (java.lang.Object) r0)
            com.google.android.gms.internal.ads.Wv r1 = com.google.android.gms.internal.ads.C7.E0(r1, r2, r8)
            r2 = 0
            com.google.android.gms.internal.ads.tr r4 = r0.f12292h
            com.google.android.gms.internal.ads.C7.p0(r1, r4, r3, r2)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.Ul.a(java.lang.String, java.lang.String):com.google.android.gms.internal.ads.Sv");
    }

    public final String b(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            JSONArray jSONArray = jSONObject.getJSONArray("ad_types");
            if (jSONArray != null && "unknown".equals(jSONArray.getString(0))) {
                jSONObject.put("ad_types", new JSONArray().put(this.f12291g));
            }
            return jSONObject.toString();
        } catch (JSONException e4) {
            j.i("Failed to update the ad types for rendering. ".concat(e4.toString()));
            return str;
        }
    }

    public final void c(int i6) {
        Bundle bundle = this.f12293i.f12634d;
        if (((Boolean) r.f3035d.f3038c.a(H7.S6)).booleanValue()) {
            d.p(m.f2706B.j, bundle, C0564w.c(i6));
        }
    }
}
