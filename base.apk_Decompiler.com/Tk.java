package com.google.android.gms.internal.ads;

import A.d;
import L1.m;
import M0.e;
import M1.C0171w0;
import M1.r;
import android.os.Bundle;
import androidx.fragment.app.C0564w;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

public final class Tk implements Yh, Lh, C1911xh, Ii {

    /* renamed from: r  reason: collision with root package name */
    public final Wk f12006r;

    /* renamed from: s  reason: collision with root package name */
    public final C0950bl f12007s;

    /* renamed from: t  reason: collision with root package name */
    public final int f12008t;

    public Tk(Wk wk, C0950bl blVar, int i6) {
        this.f12006r = wk;
        this.f12007s = blVar;
        this.f12008t = i6;
    }

    public final void E(C1964yq yqVar) {
        String str;
        Wk wk = this.f12006r;
        wk.getClass();
        boolean isEmpty = ((List) yqVar.f17901b.f13671s).isEmpty();
        C0986cd cdVar = yqVar.f17901b;
        if (!isEmpty) {
            C1700sq sqVar = (C1700sq) ((List) cdVar.f13671s).get(0);
            wk.a("ad_format", C1700sq.a(sqVar.f16597b));
            if (sqVar.f16597b == 6) {
                ConcurrentHashMap concurrentHashMap = wk.f12631a;
                if (true != wk.f12632b.f18019g) {
                    str = "0";
                } else {
                    str = "1";
                }
                concurrentHashMap.put("as", str);
            }
        }
        wk.a("gqi", ((C1788uq) cdVar.f13672t).f17077b);
    }

    public final void E0(C1423mc mcVar) {
        this.f12006r.b(mcVar.f15205r);
    }

    public final void O(C0171w0 w0Var) {
        Wk wk = this.f12006r;
        wk.f12631a.put("action", "ftl");
        wk.a("ftl", String.valueOf(w0Var.f3040r));
        wk.a("ed", w0Var.f3042t);
        if (((Boolean) r.f3035d.f3038c.a(H7.T6)).booleanValue()) {
            wk.a("emsg", w0Var.f3041s);
        }
        this.f12007s.b(wk.f12631a, false);
    }

    public final void a(String str) {
        D7 d7 = H7.F6;
        r rVar = r.f3035d;
        if (((Boolean) rVar.f3038c.a(d7)).booleanValue()) {
            boolean booleanValue = ((Boolean) rVar.f3038c.a(H7.l7)).booleanValue();
            Wk wk = this.f12006r;
            if (booleanValue) {
                wk.f12631a.put("sgw", String.valueOf(this.f12008t));
            }
            wk.f12631a.put("action", "sgf");
            wk.a("sgf_reason", str);
            this.f12007s.b(wk.f12631a, false);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:36:0x00b4  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void b(W1.t r10) {
        /*
            r9 = this;
            com.google.android.gms.internal.ads.D7 r0 = com.google.android.gms.internal.ads.H7.F6
            M1.r r1 = M1.r.f3035d
            com.google.android.gms.internal.ads.F7 r2 = r1.f3038c
            java.lang.Object r0 = r2.a(r0)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto L_0x0014
            goto L_0x00d0
        L_0x0014:
            com.google.android.gms.internal.ads.D7 r0 = com.google.android.gms.internal.ads.H7.l7
            com.google.android.gms.internal.ads.F7 r1 = r1.f3038c
            java.lang.Object r0 = r1.a(r0)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            com.google.android.gms.internal.ads.Wk r2 = r9.f12006r
            if (r0 == 0) goto L_0x0033
            java.util.concurrent.ConcurrentHashMap r0 = r2.f12631a
            int r3 = r9.f12008t
            java.lang.String r3 = java.lang.String.valueOf(r3)
            java.lang.String r4 = "sgw"
            r0.put(r4, r3)
        L_0x0033:
            java.lang.String r0 = "sgs"
            r3 = 0
            com.google.android.gms.internal.ads.bl r4 = r9.f12007s
            java.lang.String r5 = "action"
            if (r10 != 0) goto L_0x004e
            java.util.concurrent.ConcurrentHashMap r10 = r2.f12631a
            r10.put(r5, r0)
            java.util.concurrent.ConcurrentHashMap r10 = r2.f12631a
            java.lang.String r0 = "request_id"
            java.lang.String r1 = "-1"
            r10.put(r0, r1)
            r4.b(r10, r3)
            return
        L_0x004e:
            android.os.Bundle r6 = r10.f6375e
            com.google.android.gms.internal.ads.mc r7 = r10.f6374d
            if (r7 == 0) goto L_0x005c
            com.google.android.gms.internal.ads.bv r6 = com.google.android.gms.internal.ads.Vk.f12460d
            android.os.Bundle r8 = r7.f15204D
            r9.d(r8, r6)
            goto L_0x0069
        L_0x005c:
            if (r6 == 0) goto L_0x0069
            boolean r8 = r6.isEmpty()
            if (r8 != 0) goto L_0x0069
            com.google.android.gms.internal.ads.bv r8 = com.google.android.gms.internal.ads.Vk.f12460d
            r9.d(r6, r8)
        L_0x0069:
            java.lang.String r6 = r10.f6373c     // Catch:{ JSONException -> 0x00bd }
            boolean r6 = android.text.TextUtils.isEmpty(r6)     // Catch:{ JSONException -> 0x00bd }
            if (r6 == 0) goto L_0x0074
            java.lang.String r10 = r10.f6372b     // Catch:{ JSONException -> 0x00bd }
            goto L_0x0076
        L_0x0074:
            java.lang.String r10 = r10.f6373c     // Catch:{ JSONException -> 0x00bd }
        L_0x0076:
            org.json.JSONObject r6 = new org.json.JSONObject     // Catch:{ JSONException -> 0x00bd }
            r6.<init>(r10)     // Catch:{ JSONException -> 0x00bd }
            java.util.concurrent.ConcurrentHashMap r10 = r2.f12631a
            r10.put(r5, r0)
            java.util.concurrent.ConcurrentHashMap r10 = r2.f12631a
            com.google.android.gms.internal.ads.D7 r0 = com.google.android.gms.internal.ads.H7.s9
            java.lang.Object r0 = r1.a(r0)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L_0x00ab
            java.lang.String r0 = "extras"
            org.json.JSONObject r0 = r6.getJSONObject(r0)     // Catch:{ JSONException -> 0x00a1 }
            java.lang.String r1 = "accept_3p_cookie"
            boolean r0 = r0.getBoolean(r1)     // Catch:{ JSONException -> 0x00a1 }
            if (r0 == 0) goto L_0x00a3
            java.lang.String r0 = "1"
            goto L_0x00ad
        L_0x00a1:
            r0 = move-exception
            goto L_0x00a6
        L_0x00a3:
            java.lang.String r0 = "0"
            goto L_0x00ad
        L_0x00a6:
            java.lang.String r1 = "Error retrieving JSONObject from the requestJson, "
            Q1.j.g(r1, r0)
        L_0x00ab:
            java.lang.String r0 = "na"
        L_0x00ad:
            java.lang.String r1 = "tpc"
            r10.put(r1, r0)
            if (r7 == 0) goto L_0x00b9
            android.os.Bundle r0 = r7.f15205r
            r2.b(r0)
        L_0x00b9:
            r4.b(r10, r3)
            goto L_0x00d0
        L_0x00bd:
            java.util.concurrent.ConcurrentHashMap r10 = r2.f12631a
            java.lang.String r0 = "sgf"
            r10.put(r5, r0)
            java.util.concurrent.ConcurrentHashMap r10 = r2.f12631a
            java.lang.String r0 = "sgf_reason"
            java.lang.String r1 = "request_invalid"
            r10.put(r0, r1)
            r4.b(r10, r3)
        L_0x00d0:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.Tk.b(W1.t):void");
    }

    public final void c(Bundle bundle) {
        if (bundle != null) {
            for (String next : bundle.keySet()) {
                long j = bundle.getLong(next);
                if (j >= 0) {
                    this.f12006r.a(next, String.valueOf(j));
                }
            }
        }
    }

    public final void d(Bundle bundle, C0960bv bvVar) {
        String str;
        String str2;
        Bundle bundle2 = bundle;
        C0960bv bvVar2 = bvVar;
        D7 d7 = H7.f10026f2;
        r rVar = r.f3035d;
        if (((Boolean) rVar.f3038c.a(d7)).booleanValue() && bundle2 != null) {
            d.p(m.f2706B.j, bundle2, "public-api-callback");
            Wk wk = this.f12006r;
            wk.getClass();
            String str3 = "1";
            if (((Boolean) rVar.f3038c.a(H7.Tc)).booleanValue()) {
                if (true != wk.f12633c.f9385p) {
                    str2 = "0";
                } else {
                    str2 = str3;
                }
                wk.a("brr", str2);
            }
            if (bundle2.containsKey("ls")) {
                if (true != bundle2.getBoolean("ls")) {
                    str = "0";
                } else {
                    str = str3;
                }
                wk.a("ls", str);
            }
            int i6 = bvVar2.f13575u;
            for (int i7 = 0; i7 < i6; i7++) {
                Vk vk = (Vk) bvVar2.get(i7);
                long j = bundle2.getLong(C0564w.c(vk.f12463b), -1);
                long j5 = bundle2.getLong(C0564w.c(vk.f12464c), -1);
                if (j > 0 && j5 > 0) {
                    wk.a(vk.f12462a, String.valueOf(j5 - j));
                }
            }
            c(bundle2.getBundle("client_sig_latency_key"));
            c(bundle2.getBundle("gms_sig_latency_key"));
            if (((Boolean) r.f3035d.f3038c.a(H7.l7)).booleanValue()) {
                if (bundle2.containsKey("sod_h")) {
                    if (true != bundle2.getBoolean("sod_h")) {
                        str3 = "0";
                    }
                    wk.a("sod_h", str3);
                }
                if (bundle2.containsKey("cmr")) {
                    wk.a("cmr", String.valueOf(bundle2.getInt("cmr")));
                }
            }
        }
    }

    public final void j0() {
        String str;
        Wk wk = this.f12006r;
        wk.f12631a.put("action", "loaded");
        d(wk.f12634d, Vk.f12461e);
        boolean booleanValue = ((Boolean) r.f3035d.f3038c.a(H7.nc)).booleanValue();
        ConcurrentHashMap concurrentHashMap = wk.f12631a;
        if (booleanValue) {
            if (true != e.a("MUTE_AUDIO")) {
                str = "0";
            } else {
                str = "1";
            }
            concurrentHashMap.put("mafe", str);
        }
        this.f12007s.b(concurrentHashMap, false);
    }
}
