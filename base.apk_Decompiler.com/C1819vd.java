package com.google.android.gms.internal.ads;

import L1.m;
import M1.r;
import Q1.j;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.google.android.gms.internal.ads.vd  reason: case insensitive filesystem */
public final class C1819vd {

    /* renamed from: a  reason: collision with root package name */
    public final ArrayList f17210a = new ArrayList();

    /* renamed from: b  reason: collision with root package name */
    public final ArrayList f17211b = new ArrayList();

    /* renamed from: c  reason: collision with root package name */
    public final HashMap f17212c = new HashMap();

    /* renamed from: d  reason: collision with root package name */
    public String f17213d = "";

    /* renamed from: e  reason: collision with root package name */
    public String f17214e;

    /* renamed from: f  reason: collision with root package name */
    public long f17215f;

    /* renamed from: g  reason: collision with root package name */
    public JSONObject f17216g;

    /* renamed from: h  reason: collision with root package name */
    public boolean f17217h = false;

    /* renamed from: i  reason: collision with root package name */
    public final ArrayList f17218i = new ArrayList();
    public boolean j = false;

    public C1819vd(String str, long j5) {
        JSONObject optJSONObject;
        JSONArray optJSONArray;
        JSONObject optJSONObject2;
        this.f17214e = str;
        this.f17215f = j5;
        if (!TextUtils.isEmpty(str)) {
            try {
                this.f17216g = new JSONObject(str);
                if (((Boolean) r.f3035d.f3038c.a(H7.qb)).booleanValue()) {
                    if (a()) {
                        return;
                    }
                }
                if (this.f17216g.optInt("status", -1) != 1) {
                    this.f17217h = false;
                    j.i("App settings could not be fetched successfully.");
                    return;
                }
                this.f17217h = true;
                this.f17213d = this.f17216g.optString("app_id");
                JSONArray optJSONArray2 = this.f17216g.optJSONArray("ad_unit_id_settings");
                if (optJSONArray2 != null) {
                    for (int i6 = 0; i6 < optJSONArray2.length(); i6++) {
                        JSONObject jSONObject = optJSONArray2.getJSONObject(i6);
                        String optString = jSONObject.optString("format");
                        String optString2 = jSONObject.optString("ad_unit_id");
                        if (!TextUtils.isEmpty(optString)) {
                            if (!TextUtils.isEmpty(optString2)) {
                                if ("interstitial".equalsIgnoreCase(optString)) {
                                    this.f17211b.add(optString2);
                                } else if (("rewarded".equalsIgnoreCase(optString) || "rewarded_interstitial".equals(optString)) && (optJSONObject2 = jSONObject.optJSONObject("mediation_config")) != null) {
                                    this.f17212c.put(optString2, new C0735Ga(optJSONObject2));
                                }
                            }
                        }
                    }
                }
                JSONArray optJSONArray3 = this.f17216g.optJSONArray("persistable_banner_ad_unit_ids");
                if (optJSONArray3 != null) {
                    for (int i7 = 0; i7 < optJSONArray3.length(); i7++) {
                        this.f17210a.add(optJSONArray3.optString(i7));
                    }
                }
                if (((Boolean) r.f3035d.f3038c.a(H7.B6)).booleanValue()) {
                    JSONObject optJSONObject3 = this.f17216g.optJSONObject("common_settings");
                    if (!(optJSONObject3 == null || (optJSONArray = optJSONObject3.optJSONArray("loeid")) == null)) {
                        for (int i8 = 0; i8 < optJSONArray.length(); i8++) {
                            this.f17218i.add(optJSONArray.get(i8).toString());
                        }
                    }
                }
                if (((Boolean) r.f3035d.f3038c.a(H7.X5)).booleanValue() && (optJSONObject = this.f17216g.optJSONObject("common_settings")) != null) {
                    this.j = optJSONObject.optBoolean("is_prefetching_enabled", false);
                }
            } catch (JSONException e4) {
                j.j("Exception occurred while processing app setting json", e4);
                m.f2706B.f2714g.h("AppSettings.parseAppSettingsJson", e4);
            }
        }
    }

    public final boolean a() {
        if (!TextUtils.isEmpty(this.f17214e) && this.f17216g != null) {
            D7 d7 = H7.tb;
            r rVar = r.f3035d;
            long longValue = ((Long) rVar.f3038c.a(d7)).longValue();
            D7 d72 = H7.sb;
            F7 f7 = rVar.f3038c;
            if (((Boolean) f7.a(d72)).booleanValue() && !TextUtils.isEmpty(this.f17214e)) {
                longValue = this.f17216g.optLong("cache_ttl_sec", ((Long) f7.a(d7)).longValue());
            }
            m.f2706B.j.getClass();
            long currentTimeMillis = System.currentTimeMillis();
            if (longValue >= 0) {
                long j5 = this.f17215f;
                if (j5 > currentTimeMillis || TimeUnit.MILLISECONDS.toSeconds(currentTimeMillis - j5) > longValue) {
                    this.f17210a.clear();
                    this.f17211b.clear();
                    this.f17212c.clear();
                    this.f17213d = "";
                    this.f17214e = "";
                    this.f17216g = null;
                    this.f17217h = false;
                    this.f17218i.clear();
                    this.j = false;
                    return true;
                }
            }
        }
        return false;
    }
}
