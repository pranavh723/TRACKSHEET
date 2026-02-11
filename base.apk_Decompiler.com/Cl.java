package com.google.android.gms.internal.ads;

import L1.m;
import M1.C0148k0;
import M1.C0171w0;
import M1.H0;
import M1.r;
import P1.H;
import Q1.a;
import Q1.j;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.RemoteException;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public final class Cl {

    /* renamed from: a  reason: collision with root package name */
    public final Dl f9193a;

    /* renamed from: b  reason: collision with root package name */
    public final Kl f9194b;

    /* renamed from: c  reason: collision with root package name */
    public final C1783ul f9195c;

    /* renamed from: d  reason: collision with root package name */
    public final C2003zl f9196d;

    /* renamed from: e  reason: collision with root package name */
    public final C1739tl f9197e;

    /* renamed from: f  reason: collision with root package name */
    public final Jl f9198f;

    /* renamed from: g  reason: collision with root package name */
    public final C1206hd f9199g;

    /* renamed from: h  reason: collision with root package name */
    public final C1206hd f9200h;

    /* renamed from: i  reason: collision with root package name */
    public final String f9201i;
    public final Context j;

    /* renamed from: k  reason: collision with root package name */
    public final String f9202k;

    /* renamed from: l  reason: collision with root package name */
    public final HashMap f9203l = new HashMap();

    /* renamed from: m  reason: collision with root package name */
    public final HashMap f9204m = new HashMap();

    /* renamed from: n  reason: collision with root package name */
    public final HashMap f9205n = new HashMap();

    /* renamed from: o  reason: collision with root package name */
    public String f9206o = "{}";

    /* renamed from: p  reason: collision with root package name */
    public JSONObject f9207p;

    /* renamed from: q  reason: collision with root package name */
    public long f9208q = Long.MAX_VALUE;

    /* renamed from: r  reason: collision with root package name */
    public Al f9209r = Al.f8885r;

    /* renamed from: s  reason: collision with root package name */
    public boolean f9210s;

    /* renamed from: t  reason: collision with root package name */
    public int f9211t;

    /* renamed from: u  reason: collision with root package name */
    public boolean f9212u;

    /* renamed from: v  reason: collision with root package name */
    public Bl f9213v = Bl.f8999r;

    /* renamed from: w  reason: collision with root package name */
    public long f9214w = 0;

    /* renamed from: x  reason: collision with root package name */
    public String f9215x = "";

    public Cl(Dl dl, Kl kl, C1783ul ulVar, Context context, a aVar, C2003zl zlVar, Jl jl, C1206hd hdVar, C1206hd hdVar2, String str) {
        this.f9193a = dl;
        this.f9194b = kl;
        this.f9195c = ulVar;
        this.f9197e = new C1739tl(context, 0);
        this.f9201i = aVar.f5011r;
        this.f9202k = str;
        this.f9196d = zlVar;
        this.f9198f = jl;
        this.f9199g = hdVar;
        this.f9200h = hdVar2;
        this.j = context;
        m.f2706B.f2720n.f4578g = this;
    }

    public final synchronized C0731Fd a(String str) {
        C0731Fd fd;
        try {
            fd = new C0731Fd();
            if (this.f9204m.containsKey(str)) {
                fd.b((C1871wl) this.f9204m.get(str));
            } else {
                if (!this.f9205n.containsKey(str)) {
                    this.f9205n.put(str, new ArrayList());
                }
                ((List) this.f9205n.get(str)).add(fd);
            }
        } catch (Throwable th) {
            while (true) {
                throw th;
            }
        }
        return fd;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:29:0x009a, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized void b(java.lang.String r5, com.google.android.gms.internal.ads.C1871wl r6) {
        /*
            r4 = this;
            monitor-enter(r4)
            com.google.android.gms.internal.ads.D7 r0 = com.google.android.gms.internal.ads.H7.G8     // Catch:{ all -> 0x0034 }
            M1.r r1 = M1.r.f3035d     // Catch:{ all -> 0x0034 }
            com.google.android.gms.internal.ads.F7 r2 = r1.f3038c     // Catch:{ all -> 0x0034 }
            java.lang.Object r0 = r2.a(r0)     // Catch:{ all -> 0x0034 }
            java.lang.Boolean r0 = (java.lang.Boolean) r0     // Catch:{ all -> 0x0034 }
            boolean r0 = r0.booleanValue()     // Catch:{ all -> 0x0034 }
            if (r0 == 0) goto L_0x0099
            boolean r0 = r4.f()     // Catch:{ all -> 0x0034 }
            if (r0 != 0) goto L_0x001b
            goto L_0x0099
        L_0x001b:
            int r0 = r4.f9211t     // Catch:{ all -> 0x0034 }
            com.google.android.gms.internal.ads.D7 r2 = com.google.android.gms.internal.ads.H7.I8     // Catch:{ all -> 0x0034 }
            com.google.android.gms.internal.ads.F7 r3 = r1.f3038c     // Catch:{ all -> 0x0034 }
            java.lang.Object r2 = r3.a(r2)     // Catch:{ all -> 0x0034 }
            java.lang.Integer r2 = (java.lang.Integer) r2     // Catch:{ all -> 0x0034 }
            int r2 = r2.intValue()     // Catch:{ all -> 0x0034 }
            if (r0 < r2) goto L_0x0036
            java.lang.String r5 = "Maximum number of ad requests stored reached. Dropping the current request."
            Q1.j.i(r5)     // Catch:{ all -> 0x0034 }
            monitor-exit(r4)
            return
        L_0x0034:
            r5 = move-exception
            goto L_0x009b
        L_0x0036:
            java.util.HashMap r0 = r4.f9203l     // Catch:{ all -> 0x0034 }
            boolean r0 = r0.containsKey(r5)     // Catch:{ all -> 0x0034 }
            if (r0 != 0) goto L_0x0048
            java.util.HashMap r0 = r4.f9203l     // Catch:{ all -> 0x0034 }
            java.util.ArrayList r2 = new java.util.ArrayList     // Catch:{ all -> 0x0034 }
            r2.<init>()     // Catch:{ all -> 0x0034 }
            r0.put(r5, r2)     // Catch:{ all -> 0x0034 }
        L_0x0048:
            int r0 = r4.f9211t     // Catch:{ all -> 0x0034 }
            int r0 = r0 + 1
            r4.f9211t = r0     // Catch:{ all -> 0x0034 }
            java.util.HashMap r0 = r4.f9203l     // Catch:{ all -> 0x0034 }
            java.lang.Object r5 = r0.get(r5)     // Catch:{ all -> 0x0034 }
            java.util.List r5 = (java.util.List) r5     // Catch:{ all -> 0x0034 }
            r5.add(r6)     // Catch:{ all -> 0x0034 }
            com.google.android.gms.internal.ads.D7 r5 = com.google.android.gms.internal.ads.H7.e9     // Catch:{ all -> 0x0034 }
            com.google.android.gms.internal.ads.F7 r0 = r1.f3038c     // Catch:{ all -> 0x0034 }
            java.lang.Object r5 = r0.a(r5)     // Catch:{ all -> 0x0034 }
            java.lang.Boolean r5 = (java.lang.Boolean) r5     // Catch:{ all -> 0x0034 }
            boolean r5 = r5.booleanValue()     // Catch:{ all -> 0x0034 }
            if (r5 == 0) goto L_0x0099
            java.lang.String r5 = r6.f17408t     // Catch:{ all -> 0x0034 }
            java.util.HashMap r0 = r4.f9204m     // Catch:{ all -> 0x0034 }
            r0.put(r5, r6)     // Catch:{ all -> 0x0034 }
            java.util.HashMap r0 = r4.f9205n     // Catch:{ all -> 0x0034 }
            boolean r0 = r0.containsKey(r5)     // Catch:{ all -> 0x0034 }
            if (r0 == 0) goto L_0x0099
            java.util.HashMap r0 = r4.f9205n     // Catch:{ all -> 0x0034 }
            java.lang.Object r5 = r0.get(r5)     // Catch:{ all -> 0x0034 }
            java.util.List r5 = (java.util.List) r5     // Catch:{ all -> 0x0034 }
            java.util.Iterator r0 = r5.iterator()     // Catch:{ all -> 0x0034 }
        L_0x0084:
            boolean r1 = r0.hasNext()     // Catch:{ all -> 0x0034 }
            if (r1 == 0) goto L_0x0094
            java.lang.Object r1 = r0.next()     // Catch:{ all -> 0x0034 }
            com.google.android.gms.internal.ads.Fd r1 = (com.google.android.gms.internal.ads.C0731Fd) r1     // Catch:{ all -> 0x0034 }
            r1.b(r6)     // Catch:{ all -> 0x0034 }
            goto L_0x0084
        L_0x0094:
            r5.clear()     // Catch:{ all -> 0x0034 }
            monitor-exit(r4)
            return
        L_0x0099:
            monitor-exit(r4)
            return
        L_0x009b:
            monitor-exit(r4)     // Catch:{ all -> 0x0034 }
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.Cl.b(java.lang.String, com.google.android.gms.internal.ads.wl):void");
    }

    public final void c() {
        String str;
        boolean z3;
        D7 d7 = H7.G8;
        r rVar = r.f3035d;
        if (((Boolean) rVar.f3038c.a(d7)).booleanValue()) {
            if (((Boolean) rVar.f3038c.a(H7.V8)).booleanValue()) {
                H d6 = m.f2706B.f2714g.d();
                d6.l();
                synchronized (d6.f4491a) {
                    z3 = d6.f4514y;
                }
                if (z3) {
                    h();
                    return;
                }
            }
            H d8 = m.f2706B.f2714g.d();
            d8.l();
            synchronized (d8.f4491a) {
                str = d8.f4513x;
            }
            if (!TextUtils.isEmpty(str)) {
                try {
                    if (new JSONObject(str).optBoolean("isTestMode", false)) {
                        h();
                    }
                } catch (JSONException unused) {
                }
            }
        }
    }

    public final synchronized void d(C0148k0 k0Var, Bl bl) {
        if (!f()) {
            try {
                k0Var.v3(I7.K(18, (String) null, (C0171w0) null));
            } catch (RemoteException unused) {
                j.i("Ad inspector cannot be opened because the device is not in test mode. See https://developers.google.com/admob/android/test-ads#enable_test_devices for more information.");
            }
        } else {
            if (!((Boolean) r.f3035d.f3038c.a(H7.G8)).booleanValue()) {
                try {
                    k0Var.v3(I7.K(1, (String) null, (C0171w0) null));
                } catch (RemoteException unused2) {
                    j.i("Ad inspector had an internal error.");
                }
            } else {
                this.f9213v = bl;
                this.f9193a.a(k0Var, new C1896x9(this, 1), new C1457n9(3, this.f9198f), new C1896x9(this, 0));
            }
        }
    }

    public final void e(boolean z3) {
        if (!this.f9212u && z3) {
            h();
        }
        k(z3, true);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0028, code lost:
        return true;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized boolean f() {
        /*
            r2 = this;
            monitor-enter(r2)
            com.google.android.gms.internal.ads.D7 r0 = com.google.android.gms.internal.ads.H7.V8     // Catch:{ all -> 0x0025 }
            M1.r r1 = M1.r.f3035d     // Catch:{ all -> 0x0025 }
            com.google.android.gms.internal.ads.F7 r1 = r1.f3038c     // Catch:{ all -> 0x0025 }
            java.lang.Object r0 = r1.a(r0)     // Catch:{ all -> 0x0025 }
            java.lang.Boolean r0 = (java.lang.Boolean) r0     // Catch:{ all -> 0x0025 }
            boolean r0 = r0.booleanValue()     // Catch:{ all -> 0x0025 }
            if (r0 == 0) goto L_0x002a
            boolean r0 = r2.f9210s     // Catch:{ all -> 0x0025 }
            if (r0 != 0) goto L_0x0027
            L1.m r0 = L1.m.f2706B     // Catch:{ all -> 0x0025 }
            P1.m r0 = r0.f2720n     // Catch:{ all -> 0x0025 }
            boolean r0 = r0.n()     // Catch:{ all -> 0x0025 }
            if (r0 == 0) goto L_0x0022
            goto L_0x0027
        L_0x0022:
            monitor-exit(r2)
            r0 = 0
            return r0
        L_0x0025:
            r0 = move-exception
            goto L_0x002e
        L_0x0027:
            monitor-exit(r2)
            r0 = 1
            return r0
        L_0x002a:
            boolean r0 = r2.f9210s     // Catch:{ all -> 0x0025 }
            monitor-exit(r2)
            return r0
        L_0x002e:
            monitor-exit(r2)     // Catch:{ all -> 0x0025 }
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.Cl.f():boolean");
    }

    public final synchronized JSONObject g() {
        JSONObject jSONObject;
        try {
            jSONObject = new JSONObject();
            for (Map.Entry entry : this.f9203l.entrySet()) {
                JSONArray jSONArray = new JSONArray();
                for (C1871wl wlVar : (List) entry.getValue()) {
                    if (wlVar.f17410v != C1827vl.f17268r) {
                        jSONArray.put(wlVar.a());
                    }
                }
                if (jSONArray.length() > 0) {
                    jSONObject.put((String) entry.getKey(), jSONArray);
                }
            }
        } finally {
            while (true) {
            }
        }
        return jSONObject;
    }

    public final void h() {
        String str;
        String str2;
        this.f9212u = true;
        C2003zl zlVar = this.f9196d;
        zlVar.getClass();
        H0 h02 = new H0(1, zlVar);
        C1651rl rlVar = zlVar.f18055a;
        rlVar.getClass();
        rlVar.f16287e.f9630r.a(new C1575pw(24, rlVar, h02), rlVar.j);
        this.f9193a.f9357t = this;
        this.f9194b.f10568f = this;
        this.f9195c.f17070i = this;
        this.f9198f.f10445w = this;
        D7 d7 = H7.j9;
        r rVar = r.f3035d;
        if (!TextUtils.isEmpty((CharSequence) rVar.f3038c.a(d7))) {
            SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(this.j);
            List<String> asList = Arrays.asList(((String) rVar.f3038c.a(d7)).split(","));
            C1206hd hdVar = this.f9199g;
            hdVar.f14408c = asList;
            defaultSharedPreferences.registerOnSharedPreferenceChangeListener(hdVar);
            for (String onSharedPreferenceChanged : asList) {
                hdVar.onSharedPreferenceChanged(defaultSharedPreferences, onSharedPreferenceChanged);
            }
        }
        D7 d72 = H7.k9;
        if (!TextUtils.isEmpty((CharSequence) rVar.f3038c.a(d72))) {
            SharedPreferences sharedPreferences = this.j.getSharedPreferences("admob", 0);
            List<String> asList2 = Arrays.asList(((String) rVar.f3038c.a(d72)).split(","));
            C1206hd hdVar2 = this.f9200h;
            hdVar2.f14408c = asList2;
            sharedPreferences.registerOnSharedPreferenceChangeListener(hdVar2);
            for (String onSharedPreferenceChanged2 : asList2) {
                hdVar2.onSharedPreferenceChanged(sharedPreferences, onSharedPreferenceChanged2);
            }
        }
        H d6 = m.f2706B.f2714g.d();
        d6.l();
        synchronized (d6.f4491a) {
            str = d6.f4513x;
        }
        synchronized (this) {
            if (!TextUtils.isEmpty(str)) {
                try {
                    JSONObject jSONObject = new JSONObject(str);
                    k(jSONObject.optBoolean("isTestMode", false), false);
                    j((Al) Enum.valueOf(Al.class, jSONObject.optString("gesture", "NONE")), false);
                    this.f9206o = jSONObject.optString("networkExtras", "{}");
                    this.f9208q = jSONObject.optLong("networkExtrasExpirationSecs", Long.MAX_VALUE);
                } catch (JSONException unused) {
                }
            }
        }
        H d8 = m.f2706B.f2714g.d();
        d8.l();
        synchronized (d8.f4491a) {
            str2 = d8.f4487A;
        }
        this.f9215x = str2;
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(9:2|3|4|5|6|(1:8)|10|11|12) */
    /* JADX WARNING: Missing exception handler attribute for start block: B:10:0x003f */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x005a  */
    /* JADX WARNING: Removed duplicated region for block: B:40:? A[Catch:{ all -> 0x006a }, RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void i() {
        /*
            r9 = this;
            L1.m r0 = L1.m.f2706B
            com.google.android.gms.internal.ads.xd r1 = r0.f2714g
            P1.H r1 = r1.d()
            monitor-enter(r9)
            org.json.JSONObject r2 = new org.json.JSONObject     // Catch:{ all -> 0x003d }
            r2.<init>()     // Catch:{ all -> 0x003d }
            java.lang.String r3 = "isTestMode"
            boolean r4 = r9.f9210s     // Catch:{ JSONException -> 0x003f }
            r2.put(r3, r4)     // Catch:{ JSONException -> 0x003f }
            java.lang.String r3 = "gesture"
            com.google.android.gms.internal.ads.Al r4 = r9.f9209r     // Catch:{ JSONException -> 0x003f }
            r2.put(r3, r4)     // Catch:{ JSONException -> 0x003f }
            long r3 = r9.f9208q     // Catch:{ JSONException -> 0x003f }
            m2.a r0 = r0.j     // Catch:{ JSONException -> 0x003f }
            r0.getClass()     // Catch:{ JSONException -> 0x003f }
            long r5 = java.lang.System.currentTimeMillis()     // Catch:{ JSONException -> 0x003f }
            r7 = 1000(0x3e8, double:4.94E-321)
            long r5 = r5 / r7
            int r0 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r0 <= 0) goto L_0x003f
            java.lang.String r0 = "networkExtras"
            java.lang.String r3 = r9.f9206o     // Catch:{ JSONException -> 0x003f }
            r2.put(r0, r3)     // Catch:{ JSONException -> 0x003f }
            java.lang.String r0 = "networkExtrasExpirationSecs"
            long r3 = r9.f9208q     // Catch:{ JSONException -> 0x003f }
            r2.put(r0, r3)     // Catch:{ JSONException -> 0x003f }
            goto L_0x003f
        L_0x003d:
            r0 = move-exception
            goto L_0x0083
        L_0x003f:
            java.lang.String r0 = r2.toString()     // Catch:{ all -> 0x003d }
            monitor-exit(r9)
            r1.getClass()
            com.google.android.gms.internal.ads.D7 r2 = com.google.android.gms.internal.ads.H7.G8
            M1.r r3 = M1.r.f3035d
            com.google.android.gms.internal.ads.F7 r3 = r3.f3038c
            java.lang.Object r2 = r3.a(r2)
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            if (r2 != 0) goto L_0x005a
            goto L_0x0080
        L_0x005a:
            r1.l()
            java.lang.Object r2 = r1.f4491a
            monitor-enter(r2)
            java.lang.String r3 = r1.f4513x     // Catch:{ all -> 0x006a }
            boolean r3 = r3.equals(r0)     // Catch:{ all -> 0x006a }
            if (r3 == 0) goto L_0x006c
            monitor-exit(r2)     // Catch:{ all -> 0x006a }
            goto L_0x0080
        L_0x006a:
            r0 = move-exception
            goto L_0x0081
        L_0x006c:
            r1.f4513x = r0     // Catch:{ all -> 0x006a }
            android.content.SharedPreferences$Editor r3 = r1.f4497g     // Catch:{ all -> 0x006a }
            if (r3 == 0) goto L_0x007c
            java.lang.String r4 = "inspector_info"
            r3.putString(r4, r0)     // Catch:{ all -> 0x006a }
            android.content.SharedPreferences$Editor r0 = r1.f4497g     // Catch:{ all -> 0x006a }
            r0.apply()     // Catch:{ all -> 0x006a }
        L_0x007c:
            r1.m()     // Catch:{ all -> 0x006a }
            monitor-exit(r2)     // Catch:{ all -> 0x006a }
        L_0x0080:
            return
        L_0x0081:
            monitor-exit(r2)     // Catch:{ all -> 0x006a }
            throw r0
        L_0x0083:
            monitor-exit(r9)     // Catch:{ all -> 0x003d }
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.Cl.i():void");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0025, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized void j(com.google.android.gms.internal.ads.Al r2, boolean r3) {
        /*
            r1 = this;
            monitor-enter(r1)
            com.google.android.gms.internal.ads.Al r0 = r1.f9209r     // Catch:{ all -> 0x0010 }
            if (r0 != r2) goto L_0x0006
            goto L_0x0024
        L_0x0006:
            boolean r0 = r1.f()     // Catch:{ all -> 0x0010 }
            if (r0 == 0) goto L_0x0012
            r1.l()     // Catch:{ all -> 0x0010 }
            goto L_0x0012
        L_0x0010:
            r2 = move-exception
            goto L_0x0026
        L_0x0012:
            r1.f9209r = r2     // Catch:{ all -> 0x0010 }
            boolean r2 = r1.f()     // Catch:{ all -> 0x0010 }
            if (r2 == 0) goto L_0x001d
            r1.m()     // Catch:{ all -> 0x0010 }
        L_0x001d:
            if (r3 == 0) goto L_0x0024
            r1.i()     // Catch:{ all -> 0x0010 }
            monitor-exit(r1)
            return
        L_0x0024:
            monitor-exit(r1)
            return
        L_0x0026:
            monitor-exit(r1)     // Catch:{ all -> 0x0010 }
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.Cl.j(com.google.android.gms.internal.ads.Al, boolean):void");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:23:0x003e, code lost:
        return;
     */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x0038 A[Catch:{ all -> 0x0027 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized void k(boolean r2, boolean r3) {
        /*
            r1 = this;
            monitor-enter(r1)
            boolean r0 = r1.f9210s     // Catch:{ all -> 0x0027 }
            if (r0 != r2) goto L_0x0006
            goto L_0x003d
        L_0x0006:
            r1.f9210s = r2     // Catch:{ all -> 0x0027 }
            if (r2 == 0) goto L_0x002d
            com.google.android.gms.internal.ads.D7 r2 = com.google.android.gms.internal.ads.H7.V8     // Catch:{ all -> 0x0027 }
            M1.r r0 = M1.r.f3035d     // Catch:{ all -> 0x0027 }
            com.google.android.gms.internal.ads.F7 r0 = r0.f3038c     // Catch:{ all -> 0x0027 }
            java.lang.Object r2 = r0.a(r2)     // Catch:{ all -> 0x0027 }
            java.lang.Boolean r2 = (java.lang.Boolean) r2     // Catch:{ all -> 0x0027 }
            boolean r2 = r2.booleanValue()     // Catch:{ all -> 0x0027 }
            if (r2 == 0) goto L_0x0029
            L1.m r2 = L1.m.f2706B     // Catch:{ all -> 0x0027 }
            P1.m r2 = r2.f2720n     // Catch:{ all -> 0x0027 }
            boolean r2 = r2.n()     // Catch:{ all -> 0x0027 }
            if (r2 != 0) goto L_0x002d
            goto L_0x0029
        L_0x0027:
            r2 = move-exception
            goto L_0x003f
        L_0x0029:
            r1.m()     // Catch:{ all -> 0x0027 }
            goto L_0x0036
        L_0x002d:
            boolean r2 = r1.f()     // Catch:{ all -> 0x0027 }
            if (r2 != 0) goto L_0x0036
            r1.l()     // Catch:{ all -> 0x0027 }
        L_0x0036:
            if (r3 == 0) goto L_0x003d
            r1.i()     // Catch:{ all -> 0x0027 }
            monitor-exit(r1)
            return
        L_0x003d:
            monitor-exit(r1)
            return
        L_0x003f:
            monitor-exit(r1)     // Catch:{ all -> 0x0027 }
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.Cl.k(boolean, boolean):void");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:39:0x0049, code lost:
        r1 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:48:?, code lost:
        throw r1;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized void l() {
        /*
            r4 = this;
            monitor-enter(r4)
            com.google.android.gms.internal.ads.Al r0 = r4.f9209r     // Catch:{ all -> 0x0031 }
            int r0 = r0.ordinal()     // Catch:{ all -> 0x0031 }
            r1 = 1
            r2 = 0
            if (r0 == r1) goto L_0x0033
            r1 = 2
            if (r0 == r1) goto L_0x0010
            monitor-exit(r4)
            return
        L_0x0010:
            com.google.android.gms.internal.ads.ul r0 = r4.f9195c     // Catch:{ all -> 0x0031 }
            monitor-enter(r0)     // Catch:{ all -> 0x0031 }
            boolean r1 = r0.j     // Catch:{ all -> 0x002a }
            if (r1 == 0) goto L_0x002c
            android.hardware.SensorManager r1 = r0.f17062a     // Catch:{ all -> 0x002a }
            if (r1 == 0) goto L_0x002c
            android.hardware.Sensor r3 = r0.f17063b     // Catch:{ all -> 0x002a }
            if (r3 == 0) goto L_0x002c
            r1.unregisterListener(r0, r3)     // Catch:{ all -> 0x002a }
            r0.j = r2     // Catch:{ all -> 0x002a }
            java.lang.String r1 = "Stopped listening for flick gestures."
            P1.F.m(r1)     // Catch:{ all -> 0x002a }
            goto L_0x002c
        L_0x002a:
            r1 = move-exception
            goto L_0x002f
        L_0x002c:
            monitor-exit(r0)     // Catch:{ all -> 0x002a }
            monitor-exit(r4)
            return
        L_0x002f:
            monitor-exit(r0)     // Catch:{ all -> 0x002a }
            throw r1     // Catch:{ all -> 0x0031 }
        L_0x0031:
            r0 = move-exception
            goto L_0x0052
        L_0x0033:
            com.google.android.gms.internal.ads.Kl r0 = r4.f9194b     // Catch:{ all -> 0x0031 }
            monitor-enter(r0)     // Catch:{ all -> 0x0031 }
            boolean r1 = r0.f10569g     // Catch:{ all -> 0x0049 }
            if (r1 == 0) goto L_0x004d
            android.hardware.SensorManager r1 = r0.f10564b     // Catch:{ all -> 0x0049 }
            if (r1 == 0) goto L_0x004b
            android.hardware.Sensor r3 = r0.f10565c     // Catch:{ all -> 0x0049 }
            r1.unregisterListener(r0, r3)     // Catch:{ all -> 0x0049 }
            java.lang.String r1 = "Stopped listening for shake gestures."
            P1.F.m(r1)     // Catch:{ all -> 0x0049 }
            goto L_0x004b
        L_0x0049:
            r1 = move-exception
            goto L_0x0050
        L_0x004b:
            r0.f10569g = r2     // Catch:{ all -> 0x0049 }
        L_0x004d:
            monitor-exit(r0)     // Catch:{ all -> 0x0049 }
            monitor-exit(r4)
            return
        L_0x0050:
            monitor-exit(r0)     // Catch:{ all -> 0x0049 }
            throw r1     // Catch:{ all -> 0x0031 }
        L_0x0052:
            monitor-exit(r4)     // Catch:{ all -> 0x0031 }
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.Cl.l():void");
    }

    public final synchronized void m() {
        int ordinal = this.f9209r.ordinal();
        if (ordinal == 1) {
            this.f9194b.b();
        } else if (ordinal == 2) {
            this.f9195c.b();
        }
    }
}
