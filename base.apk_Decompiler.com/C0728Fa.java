package com.google.android.gms.internal.ads;

import L1.m;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: com.google.android.gms.internal.ads.Fa  reason: case insensitive filesystem */
public final class C0728Fa {

    /* renamed from: a  reason: collision with root package name */
    public final List f9627a;

    /* renamed from: b  reason: collision with root package name */
    public final String f9628b;

    /* renamed from: c  reason: collision with root package name */
    public final String f9629c;

    public C0728Fa(JSONObject jSONObject) {
        String str;
        jSONObject.optString("id");
        JSONArray jSONArray = jSONObject.getJSONArray("adapters");
        ArrayList arrayList = new ArrayList(jSONArray.length());
        for (int i6 = 0; i6 < jSONArray.length(); i6++) {
            arrayList.add(jSONArray.getString(i6));
        }
        this.f9627a = Collections.unmodifiableList(arrayList);
        jSONObject.optString("allocation_id", (String) null);
        C1509oa oaVar = m.f2706B.f2727u;
        C1509oa.g("clickurl", jSONObject);
        C1509oa.g("imp_urls", jSONObject);
        C1509oa.g("downloaded_imp_urls", jSONObject);
        C1509oa.g("fill_urls", jSONObject);
        C1509oa.g("video_start_urls", jSONObject);
        C1509oa.g("video_complete_urls", jSONObject);
        C1509oa.g("video_reward_urls", jSONObject);
        jSONObject.optString("transaction_id");
        jSONObject.optString("valid_from_timestamp");
        JSONObject optJSONObject = jSONObject.optJSONObject("ad");
        if (optJSONObject != null) {
            C1509oa.g("manual_impression_urls", optJSONObject);
        }
        if (optJSONObject != null) {
            optJSONObject.toString();
        }
        JSONObject optJSONObject2 = jSONObject.optJSONObject("data");
        if (optJSONObject2 != null) {
            str = optJSONObject2.toString();
        } else {
            str = null;
        }
        this.f9628b = str;
        if (optJSONObject2 != null) {
            optJSONObject2.optString("class_name");
        }
        jSONObject.optString("html_template", (String) null);
        jSONObject.optString("ad_base_url", (String) null);
        JSONObject optJSONObject3 = jSONObject.optJSONObject("assets");
        if (optJSONObject3 != null) {
            optJSONObject3.toString();
        }
        C1509oa.g("template_ids", jSONObject);
        JSONObject optJSONObject4 = jSONObject.optJSONObject("ad_loader_options");
        if (optJSONObject4 != null) {
            optJSONObject4.toString();
        }
        this.f9629c = jSONObject.optString("response_type", (String) null);
        jSONObject.optLong("ad_network_timeout_millis", -1);
    }
}
