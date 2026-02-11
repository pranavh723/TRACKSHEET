package com.google.android.gms.internal.ads;

import L1.m;
import M1.r;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONObject;

public final class Mk {

    /* renamed from: a  reason: collision with root package name */
    public final ConcurrentHashMap f10841a = new ConcurrentHashMap();

    /* renamed from: b  reason: collision with root package name */
    public JSONObject f10842b;

    /* renamed from: c  reason: collision with root package name */
    public final C1838vw f10843c;

    /* renamed from: d  reason: collision with root package name */
    public boolean f10844d;

    /* renamed from: e  reason: collision with root package name */
    public JSONObject f10845e;

    /* renamed from: f  reason: collision with root package name */
    public final AtomicBoolean f10846f = new AtomicBoolean(false);

    public Mk(C1838vw vwVar) {
        this.f10843c = vwVar;
    }

    public final synchronized void a() {
        JSONObject jSONObject;
        Map map;
        try {
            this.f10844d = true;
            C1819vd n6 = m.f2706B.f2714g.d().n();
            if (n6 != null) {
                JSONObject jSONObject2 = n6.f17216g;
                if (jSONObject2 != null) {
                    if (((Boolean) r.f3035d.f3038c.a(H7.f10002b4)).booleanValue()) {
                        jSONObject = jSONObject2.optJSONObject("common_settings");
                    } else {
                        jSONObject = null;
                    }
                    this.f10842b = jSONObject;
                    this.f10845e = jSONObject2.optJSONObject("ad_unit_patterns");
                    JSONArray optJSONArray = jSONObject2.optJSONArray("ad_unit_id_settings");
                    if (optJSONArray != null) {
                        for (int i6 = 0; i6 < optJSONArray.length(); i6++) {
                            JSONObject optJSONObject = optJSONArray.optJSONObject(i6);
                            if (optJSONObject != null) {
                                String optString = optJSONObject.optString("ad_unit_id");
                                String optString2 = optJSONObject.optString("format");
                                JSONObject optJSONObject2 = optJSONObject.optJSONObject("request_signals");
                                if (!(optString == null || optJSONObject2 == null || optString2 == null)) {
                                    if (this.f10841a.containsKey(optString2)) {
                                        map = (Map) this.f10841a.get(optString2);
                                    } else {
                                        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
                                        this.f10841a.put(optString2, concurrentHashMap);
                                        map = concurrentHashMap;
                                    }
                                    map.put(optString, optJSONObject2);
                                }
                            }
                        }
                    }
                }
            }
        } finally {
            while (true) {
            }
        }
    }
}
