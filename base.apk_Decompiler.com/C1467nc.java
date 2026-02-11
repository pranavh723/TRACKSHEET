package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import java.util.Arrays;
import java.util.List;
import org.json.JSONObject;

/* renamed from: com.google.android.gms.internal.ads.nc  reason: case insensitive filesystem */
public final class C1467nc {

    /* renamed from: a  reason: collision with root package name */
    public final List f15376a;

    /* renamed from: b  reason: collision with root package name */
    public final String f15377b;

    /* renamed from: c  reason: collision with root package name */
    public final String f15378c;

    /* renamed from: d  reason: collision with root package name */
    public final boolean f15379d;

    /* renamed from: e  reason: collision with root package name */
    public final boolean f15380e;

    /* renamed from: f  reason: collision with root package name */
    public final String f15381f;

    /* renamed from: g  reason: collision with root package name */
    public final int f15382g;

    /* renamed from: h  reason: collision with root package name */
    public final JSONObject f15383h;

    /* renamed from: i  reason: collision with root package name */
    public final String f15384i;
    public final long j;

    /* renamed from: k  reason: collision with root package name */
    public final long f15385k;

    public C1467nc(JSONObject jSONObject) {
        boolean z3;
        boolean z6;
        List list;
        this.f15381f = jSONObject.optString("url");
        this.f15377b = jSONObject.optString("base_uri");
        this.f15378c = jSONObject.optString("post_parameters");
        String optString = jSONObject.optString("drt_include");
        int i6 = 1;
        if (optString == null || (!optString.equals("1") && !optString.equals("true"))) {
            z3 = false;
        } else {
            z3 = true;
        }
        this.f15379d = z3;
        String optString2 = jSONObject.optString("cookies_include", "true");
        if (optString2 == null || (!optString2.equals("1") && !optString2.equals("true"))) {
            z6 = false;
        } else {
            z6 = true;
        }
        this.f15380e = z6;
        jSONObject.optString("request_id");
        jSONObject.optString("type");
        String optString3 = jSONObject.optString("errors");
        if (optString3 == null) {
            list = null;
        } else {
            list = Arrays.asList(optString3.split(","));
        }
        this.f15376a = list;
        this.f15382g = jSONObject.optInt("valid", 0) == 1 ? -2 : i6;
        jSONObject.optString("fetched_ad");
        jSONObject.optBoolean("render_test_ad_label");
        JSONObject optJSONObject = jSONObject.optJSONObject("preprocessor_flags");
        this.f15383h = optJSONObject == null ? new JSONObject() : optJSONObject;
        jSONObject.optString("analytics_query_ad_event_id");
        jSONObject.optBoolean("is_analytics_logging_enabled");
        this.f15384i = jSONObject.optString("pool_key");
        String optString4 = jSONObject.optString("start_time");
        Long l5 = -1L;
        if (!TextUtils.isEmpty(optString4)) {
            try {
                l5 = Long.valueOf(optString4);
            } catch (NumberFormatException unused) {
            }
        }
        this.j = l5.longValue();
        String optString5 = jSONObject.optString("end_time");
        Long l6 = -1L;
        if (!TextUtils.isEmpty(optString5)) {
            try {
                l6 = Long.valueOf(optString5);
            } catch (NumberFormatException unused2) {
            }
        }
        this.f15385k = l6.longValue();
    }
}
