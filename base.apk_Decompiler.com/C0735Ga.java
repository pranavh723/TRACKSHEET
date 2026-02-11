package com.google.android.gms.internal.ads;

import L1.m;
import P1.F;
import Q1.j;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.google.android.gms.internal.ads.Ga  reason: case insensitive filesystem */
public final class C0735Ga {

    /* renamed from: a  reason: collision with root package name */
    public final List f9742a;

    public C0735Ga(JSONObject jSONObject) {
        if (j.l(2)) {
            F.m("Mediation Response JSON: ".concat(String.valueOf(jSONObject.toString(2))));
        }
        JSONArray jSONArray = jSONObject.getJSONArray("ad_networks");
        ArrayList arrayList = new ArrayList(jSONArray.length());
        int i6 = -1;
        for (int i7 = 0; i7 < jSONArray.length(); i7++) {
            try {
                C0728Fa fa = new C0728Fa(jSONArray.getJSONObject(i7));
                "banner".equalsIgnoreCase(fa.f9629c);
                arrayList.add(fa);
                if (i6 < 0) {
                    Iterator it = fa.f9627a.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            if (((String) it.next()).equals("com.google.ads.mediation.admob.AdMobAdapter")) {
                                i6 = i7;
                                break;
                            }
                        } else {
                            break;
                        }
                    }
                }
            } catch (JSONException unused) {
            }
        }
        jSONArray.length();
        this.f9742a = Collections.unmodifiableList(arrayList);
        jSONObject.optString("qdata");
        jSONObject.optInt("fs_model_type", -1);
        jSONObject.optLong("timeout_ms", -1);
        JSONObject optJSONObject = jSONObject.optJSONObject("settings");
        if (optJSONObject != null) {
            optJSONObject.optLong("ad_network_timeout_millis", -1);
            C1509oa oaVar = m.f2706B.f2727u;
            C1509oa.g("click_urls", optJSONObject);
            C1509oa.g("imp_urls", optJSONObject);
            C1509oa.g("downloaded_imp_urls", optJSONObject);
            C1509oa.g("nofill_urls", optJSONObject);
            C1509oa.g("remote_ping_urls", optJSONObject);
            optJSONObject.optBoolean("render_in_browser", false);
            optJSONObject.optLong("refresh", -1);
            C0695Ac.b(optJSONObject.optJSONArray("rewards"));
            optJSONObject.optBoolean("use_displayed_impression", false);
            optJSONObject.optBoolean("allow_pub_rendered_attribution", false);
            optJSONObject.optBoolean("allow_pub_owned_ad_view", false);
            optJSONObject.optBoolean("allow_custom_click_gesture", false);
        }
    }
}
