package com.google.android.gms.internal.ads;

import android.util.JsonReader;
import com.google.android.gms.internal.measurement.C2051g2;
import org.json.JSONObject;

/* renamed from: com.google.android.gms.internal.ads.wq  reason: case insensitive filesystem */
public final class C1876wq {

    /* renamed from: a  reason: collision with root package name */
    public final String f17434a;

    /* renamed from: b  reason: collision with root package name */
    public final String f17435b;

    /* renamed from: c  reason: collision with root package name */
    public final JSONObject f17436c;

    /* renamed from: d  reason: collision with root package name */
    public final JSONObject f17437d;

    public C1876wq(JsonReader jsonReader) {
        JSONObject C6 = C2051g2.C(jsonReader);
        this.f17437d = C6;
        this.f17434a = C6.optString("ad_html", (String) null);
        this.f17435b = C6.optString("ad_base_url", (String) null);
        this.f17436c = C6.optJSONObject("ad_json");
    }
}
