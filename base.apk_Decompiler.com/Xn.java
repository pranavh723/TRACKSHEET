package com.google.android.gms.internal.ads;

import L1.m;
import M1.r;
import P1.F;
import android.os.Bundle;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public final class Xn {

    /* renamed from: a  reason: collision with root package name */
    public final HashMap f12750a = new HashMap();

    /* renamed from: b  reason: collision with root package name */
    public final HashMap f12751b = new HashMap();

    /* renamed from: c  reason: collision with root package name */
    public final HashMap f12752c = new HashMap();

    /* renamed from: d  reason: collision with root package name */
    public final HashMap f12753d = new HashMap();

    /* renamed from: e  reason: collision with root package name */
    public final HashMap f12754e = new HashMap();

    /* renamed from: f  reason: collision with root package name */
    public final C1838vw f12755f;

    /* renamed from: g  reason: collision with root package name */
    public JSONObject f12756g;

    public Xn(C1838vw vwVar) {
        this.f12755f = vwVar;
    }

    public static final Bundle i(JSONObject jSONObject) {
        Bundle bundle = new Bundle();
        if (jSONObject != null) {
            Iterator<String> keys = jSONObject.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                bundle.putString(next, jSONObject.optString(next, ""));
            }
        }
        return bundle;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v7, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v9, resolved type: java.util.List} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized com.google.android.gms.internal.ads.C1180gv a(java.lang.String r4, java.lang.String r5) {
        /*
            r3 = this;
            monitor-enter(r3)
            boolean r0 = android.text.TextUtils.isEmpty(r4)     // Catch:{ all -> 0x0054 }
            if (r0 != 0) goto L_0x0096
            boolean r0 = android.text.TextUtils.isEmpty(r5)     // Catch:{ all -> 0x0054 }
            if (r0 != 0) goto L_0x0096
            L1.m r0 = L1.m.f2706B     // Catch:{ all -> 0x0054 }
            com.google.android.gms.internal.ads.xd r0 = r0.f2714g     // Catch:{ all -> 0x0054 }
            P1.H r0 = r0.d()     // Catch:{ all -> 0x0054 }
            com.google.android.gms.internal.ads.vd r0 = r0.n()     // Catch:{ all -> 0x0054 }
            java.lang.String r0 = r0.f17214e     // Catch:{ all -> 0x0054 }
            boolean r0 = android.text.TextUtils.isEmpty(r0)     // Catch:{ all -> 0x0054 }
            if (r0 == 0) goto L_0x0023
            goto L_0x0096
        L_0x0023:
            java.util.HashMap r0 = r3.f12752c     // Catch:{ all -> 0x0054 }
            java.lang.Object r0 = r0.get(r4)     // Catch:{ all -> 0x0054 }
            java.util.Map r0 = (java.util.Map) r0     // Catch:{ all -> 0x0054 }
            if (r0 == 0) goto L_0x0096
            java.lang.Object r1 = r0.get(r5)     // Catch:{ all -> 0x0054 }
            java.util.List r1 = (java.util.List) r1     // Catch:{ all -> 0x0054 }
            if (r1 != 0) goto L_0x005d
            org.json.JSONObject r1 = r3.f12756g     // Catch:{ all -> 0x0054 }
            java.lang.String r4 = com.google.android.gms.internal.ads.J7.m(r1, r5, r4)     // Catch:{ all -> 0x0054 }
            com.google.android.gms.internal.ads.D7 r5 = com.google.android.gms.internal.ads.H7.Ea     // Catch:{ all -> 0x0054 }
            M1.r r1 = M1.r.f3035d     // Catch:{ all -> 0x0054 }
            com.google.android.gms.internal.ads.F7 r1 = r1.f3038c     // Catch:{ all -> 0x0054 }
            java.lang.Object r5 = r1.a(r5)     // Catch:{ all -> 0x0054 }
            java.lang.Boolean r5 = (java.lang.Boolean) r5     // Catch:{ all -> 0x0054 }
            boolean r5 = r5.booleanValue()     // Catch:{ all -> 0x0054 }
            if (r5 == 0) goto L_0x0056
            java.util.Locale r5 = java.util.Locale.ROOT     // Catch:{ all -> 0x0054 }
            java.lang.String r4 = r4.toLowerCase(r5)     // Catch:{ all -> 0x0054 }
            goto L_0x0056
        L_0x0054:
            r4 = move-exception
            goto L_0x009a
        L_0x0056:
            java.lang.Object r4 = r0.get(r4)     // Catch:{ all -> 0x0054 }
            r1 = r4
            java.util.List r1 = (java.util.List) r1     // Catch:{ all -> 0x0054 }
        L_0x005d:
            if (r1 == 0) goto L_0x0096
            java.util.HashMap r4 = new java.util.HashMap     // Catch:{ all -> 0x0054 }
            r4.<init>()     // Catch:{ all -> 0x0054 }
            java.util.Iterator r5 = r1.iterator()     // Catch:{ all -> 0x0054 }
        L_0x0068:
            boolean r0 = r5.hasNext()     // Catch:{ all -> 0x0054 }
            if (r0 == 0) goto L_0x0090
            java.lang.Object r0 = r5.next()     // Catch:{ all -> 0x0054 }
            com.google.android.gms.internal.ads.Zn r0 = (com.google.android.gms.internal.ads.Zn) r0     // Catch:{ all -> 0x0054 }
            java.lang.String r1 = r0.f13099a     // Catch:{ all -> 0x0054 }
            boolean r2 = r4.containsKey(r1)     // Catch:{ all -> 0x0054 }
            if (r2 != 0) goto L_0x0084
            java.util.ArrayList r2 = new java.util.ArrayList     // Catch:{ all -> 0x0054 }
            r2.<init>()     // Catch:{ all -> 0x0054 }
            r4.put(r1, r2)     // Catch:{ all -> 0x0054 }
        L_0x0084:
            java.lang.Object r1 = r4.get(r1)     // Catch:{ all -> 0x0054 }
            java.util.List r1 = (java.util.List) r1     // Catch:{ all -> 0x0054 }
            android.os.Bundle r0 = r0.f13100b     // Catch:{ all -> 0x0054 }
            r1.add(r0)     // Catch:{ all -> 0x0054 }
            goto L_0x0068
        L_0x0090:
            com.google.android.gms.internal.ads.gv r4 = com.google.android.gms.internal.ads.C1180gv.a(r4)     // Catch:{ all -> 0x0054 }
            monitor-exit(r3)
            return r4
        L_0x0096:
            com.google.android.gms.internal.ads.gv r4 = com.google.android.gms.internal.ads.C1180gv.f14330x     // Catch:{ all -> 0x0054 }
            monitor-exit(r3)
            return r4
        L_0x009a:
            monitor-exit(r3)     // Catch:{ all -> 0x0054 }
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.Xn.a(java.lang.String, java.lang.String):com.google.android.gms.internal.ads.gv");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0024, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized void b(java.lang.String r4) {
        /*
            r3 = this;
            monitor-enter(r3)
            boolean r0 = android.text.TextUtils.isEmpty(r4)     // Catch:{ all -> 0x0021 }
            if (r0 == 0) goto L_0x0008
            goto L_0x0023
        L_0x0008:
            java.util.HashMap r0 = r3.f12750a     // Catch:{ all -> 0x0021 }
            boolean r0 = r0.containsKey(r4)     // Catch:{ all -> 0x0021 }
            if (r0 != 0) goto L_0x0023
            java.util.HashMap r0 = r3.f12750a     // Catch:{ all -> 0x0021 }
            com.google.android.gms.internal.ads.Zn r1 = new com.google.android.gms.internal.ads.Zn     // Catch:{ all -> 0x0021 }
            android.os.Bundle r2 = new android.os.Bundle     // Catch:{ all -> 0x0021 }
            r2.<init>()     // Catch:{ all -> 0x0021 }
            r1.<init>(r2, r4)     // Catch:{ all -> 0x0021 }
            r0.put(r4, r1)     // Catch:{ all -> 0x0021 }
            monitor-exit(r3)
            return
        L_0x0021:
            r4 = move-exception
            goto L_0x0025
        L_0x0023:
            monitor-exit(r3)
            return
        L_0x0025:
            monitor-exit(r3)     // Catch:{ all -> 0x0021 }
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.Xn.b(java.lang.String):void");
    }

    public final synchronized C1180gv c(String str) {
        HashMap hashMap;
        try {
            if (!TextUtils.isEmpty(str)) {
                if (!TextUtils.isEmpty(m.f2706B.f2714g.d().n().f17214e)) {
                    D7 d7 = H7.f10054j3;
                    r rVar = r.f3035d;
                    boolean matches = Pattern.matches((String) rVar.f3038c.a(d7), str);
                    boolean matches2 = Pattern.matches((String) rVar.f3038c.a(H7.f10059k3), str);
                    if (matches) {
                        hashMap = new HashMap(this.f12754e);
                    } else if (matches2) {
                        hashMap = new HashMap(this.f12753d);
                    }
                    return C1180gv.a(hashMap);
                }
            }
            return C1180gv.f14330x;
        } catch (Throwable th) {
            while (true) {
                throw th;
            }
        }
    }

    public final synchronized ArrayList d(JSONObject jSONObject) {
        ArrayList arrayList;
        try {
            arrayList = new ArrayList();
            if (jSONObject != null) {
                Bundle i6 = i(jSONObject.optJSONObject("data"));
                JSONArray optJSONArray = jSONObject.optJSONArray("rtb_adapters");
                if (optJSONArray != null) {
                    ArrayList arrayList2 = new ArrayList();
                    for (int i7 = 0; i7 < optJSONArray.length(); i7++) {
                        String optString = optJSONArray.optString(i7, "");
                        if (!TextUtils.isEmpty(optString)) {
                            arrayList2.add(optString);
                        }
                    }
                    int size = arrayList2.size();
                    for (int i8 = 0; i8 < size; i8++) {
                        String str = (String) arrayList2.get(i8);
                        b(str);
                        if (((Zn) this.f12750a.get(str)) != null) {
                            arrayList.add(new Zn(i6, str));
                        }
                    }
                }
            }
        } finally {
            while (true) {
            }
        }
        return arrayList;
    }

    public final synchronized void e() {
        try {
            if (!((Boolean) C1544p8.f15760b.p()).booleanValue()) {
                if (((Boolean) r.f3035d.f3038c.a(H7.f9915O1)).booleanValue()) {
                    JSONObject jSONObject = m.f2706B.f2714g.d().n().f17216g;
                    if (jSONObject != null) {
                        JSONArray jSONArray = jSONObject.getJSONArray("adapter_settings");
                        for (int i6 = 0; i6 < jSONArray.length(); i6++) {
                            JSONObject jSONObject2 = jSONArray.getJSONObject(i6);
                            String optString = jSONObject2.optString("adapter_class_name");
                            JSONArray optJSONArray = jSONObject2.optJSONArray("permission_set");
                            if (!TextUtils.isEmpty(optString) && optJSONArray != null) {
                                for (int i7 = 0; i7 < optJSONArray.length(); i7++) {
                                    JSONObject jSONObject3 = optJSONArray.getJSONObject(i7);
                                    boolean optBoolean = jSONObject3.optBoolean("enable_rendering", false);
                                    boolean optBoolean2 = jSONObject3.optBoolean("collect_secure_signals", false);
                                    boolean optBoolean3 = jSONObject3.optBoolean("collect_secure_signals_on_full_app", false);
                                    String optString2 = jSONObject3.optString("platform");
                                    C0953bo boVar = new C0953bo(optString, optBoolean2, optBoolean, optBoolean3, new Bundle());
                                    if (optString2.equals("ADMOB")) {
                                        this.f12753d.put(optString, boVar);
                                    } else if (optString2.equals("AD_MANAGER")) {
                                        this.f12754e.put(optString, boVar);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        } catch (JSONException e4) {
            F.n("Malformed config loading JSON.", e4);
        } catch (Throwable th) {
            while (true) {
                throw th;
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:18:0x003a, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized void f(java.util.ArrayList r3, java.lang.String r4, java.lang.String r5) {
        /*
            r2 = this;
            monitor-enter(r2)
            boolean r0 = android.text.TextUtils.isEmpty(r4)     // Catch:{ all -> 0x001d }
            if (r0 != 0) goto L_0x0039
            boolean r0 = android.text.TextUtils.isEmpty(r5)     // Catch:{ all -> 0x001d }
            if (r0 != 0) goto L_0x0039
            java.util.HashMap r0 = r2.f12752c     // Catch:{ all -> 0x001d }
            java.lang.Object r0 = r0.get(r4)     // Catch:{ all -> 0x001d }
            java.util.Map r0 = (java.util.Map) r0     // Catch:{ all -> 0x001d }
            if (r0 != 0) goto L_0x001f
            java.util.HashMap r0 = new java.util.HashMap     // Catch:{ all -> 0x001d }
            r0.<init>()     // Catch:{ all -> 0x001d }
            goto L_0x001f
        L_0x001d:
            r3 = move-exception
            goto L_0x003b
        L_0x001f:
            java.util.HashMap r1 = r2.f12752c     // Catch:{ all -> 0x001d }
            r1.put(r4, r0)     // Catch:{ all -> 0x001d }
            java.lang.Object r4 = r0.get(r5)     // Catch:{ all -> 0x001d }
            java.util.List r4 = (java.util.List) r4     // Catch:{ all -> 0x001d }
            if (r4 != 0) goto L_0x0031
            java.util.ArrayList r4 = new java.util.ArrayList     // Catch:{ all -> 0x001d }
            r4.<init>()     // Catch:{ all -> 0x001d }
        L_0x0031:
            r4.addAll(r3)     // Catch:{ all -> 0x001d }
            r0.put(r5, r4)     // Catch:{ all -> 0x001d }
            monitor-exit(r2)
            return
        L_0x0039:
            monitor-exit(r2)
            return
        L_0x003b:
            monitor-exit(r2)     // Catch:{ all -> 0x001d }
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.Xn.f(java.util.ArrayList, java.lang.String, java.lang.String):void");
    }

    public final synchronized void g() {
        String str;
        try {
            JSONObject jSONObject = m.f2706B.f2714g.d().n().f17216g;
            if (jSONObject != null) {
                JSONArray optJSONArray = jSONObject.optJSONArray("ad_unit_id_settings");
                this.f12756g = jSONObject.optJSONObject("ad_unit_patterns");
                if (optJSONArray != null) {
                    for (int i6 = 0; i6 < optJSONArray.length(); i6++) {
                        JSONObject jSONObject2 = optJSONArray.getJSONObject(i6);
                        if (((Boolean) r.f3035d.f3038c.a(H7.Ea)).booleanValue()) {
                            str = jSONObject2.optString("ad_unit_id", "").toLowerCase(Locale.ROOT);
                        } else {
                            str = jSONObject2.optString("ad_unit_id", "");
                        }
                        String optString = jSONObject2.optString("format", "");
                        ArrayList arrayList = new ArrayList();
                        JSONObject optJSONObject = jSONObject2.optJSONObject("mediation_config");
                        if (optJSONObject != null) {
                            JSONArray optJSONArray2 = optJSONObject.optJSONArray("ad_networks");
                            if (optJSONArray2 != null) {
                                for (int i7 = 0; i7 < optJSONArray2.length(); i7++) {
                                    arrayList.addAll(d(optJSONArray2.getJSONObject(i7)));
                                }
                            }
                        }
                        f(arrayList, optString, str);
                    }
                }
            }
        } catch (JSONException e4) {
            F.n("Malformed config loading JSON.", e4);
        } catch (Throwable th) {
            while (true) {
                throw th;
            }
        }
    }

    public final synchronized void h() {
        if (!((Boolean) C1544p8.f15763e.p()).booleanValue()) {
            if (((Boolean) r.f3035d.f3038c.a(H7.f9909N1)).booleanValue()) {
                JSONObject jSONObject = m.f2706B.f2714g.d().n().f17216g;
                if (jSONObject != null) {
                    try {
                        JSONArray jSONArray = jSONObject.getJSONArray("signal_adapters");
                        for (int i6 = 0; i6 < jSONArray.length(); i6++) {
                            JSONObject jSONObject2 = jSONArray.getJSONObject(i6);
                            Bundle i7 = i(jSONObject2.optJSONObject("data"));
                            String optString = jSONObject2.optString("adapter_class_name");
                            boolean optBoolean = jSONObject2.optBoolean("render", false);
                            boolean optBoolean2 = jSONObject2.optBoolean("collect_signals", false);
                            if (!TextUtils.isEmpty(optString)) {
                                this.f12751b.put(optString, new C0953bo(optString, optBoolean2, optBoolean, true, i7));
                            }
                        }
                    } catch (JSONException e4) {
                        F.n("Malformed config loading JSON.", e4);
                    }
                }
            }
        }
    }
}
