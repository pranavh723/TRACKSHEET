package com.google.android.gms.internal.ads;

import com.google.android.gms.internal.measurement.C2051g2;
import org.json.JSONObject;

/* renamed from: com.google.android.gms.internal.ads.qj  reason: case insensitive filesystem */
public final class C1606qj extends C1649rj {

    /* renamed from: b  reason: collision with root package name */
    public final JSONObject f16133b;

    /* renamed from: c  reason: collision with root package name */
    public final boolean f16134c;

    /* renamed from: d  reason: collision with root package name */
    public final boolean f16135d;

    /* renamed from: e  reason: collision with root package name */
    public final boolean f16136e;

    /* renamed from: f  reason: collision with root package name */
    public final boolean f16137f;

    /* renamed from: g  reason: collision with root package name */
    public final String f16138g;

    /* renamed from: h  reason: collision with root package name */
    public final JSONObject f16139h;

    public C1606qj(C1700sq sqVar, JSONObject jSONObject) {
        super(sqVar);
        JSONObject jSONObject2;
        boolean z3;
        boolean z6;
        boolean z7;
        String[] strArr = {"tracking_urls_and_actions", "active_view"};
        JSONObject G6 = C2051g2.G(jSONObject, strArr);
        boolean z8 = true;
        if (G6 == null) {
            jSONObject2 = null;
        } else {
            jSONObject2 = G6.optJSONObject(strArr[1]);
        }
        this.f16133b = jSONObject2;
        String[] strArr2 = {"allow_pub_owned_ad_view"};
        JSONObject G7 = C2051g2.G(jSONObject, strArr2);
        if (G7 == null) {
            z3 = false;
        } else {
            z3 = G7.optBoolean(strArr2[0], false);
        }
        this.f16134c = z3;
        String[] strArr3 = {"attribution", "allow_pub_rendering"};
        JSONObject G8 = C2051g2.G(jSONObject, strArr3);
        if (G8 == null) {
            z6 = false;
        } else {
            z6 = G8.optBoolean(strArr3[1], false);
        }
        this.f16135d = z6;
        String[] strArr4 = {"enable_omid"};
        JSONObject G9 = C2051g2.G(jSONObject, strArr4);
        if (G9 == null) {
            z7 = false;
        } else {
            z7 = G9.optBoolean(strArr4[0], false);
        }
        this.f16136e = z7;
        String[] strArr5 = {"watermark_overlay_png_base64"};
        JSONObject G10 = C2051g2.G(jSONObject, strArr5);
        String str = "";
        this.f16138g = G10 != null ? G10.optString(strArr5[0], str) : str;
        this.f16137f = jSONObject.optJSONObject("overlay") == null ? false : z8;
        this.f16139h = jSONObject.optJSONObject("omid_settings");
    }

    public final C1437mq a() {
        JSONObject jSONObject = this.f16139h;
        if (jSONObject != null) {
            return new C1437mq(1, (Object) jSONObject);
        }
        return this.f16273a.f16590V;
    }

    public final String b() {
        return this.f16138g;
    }

    public final boolean c() {
        return this.f16136e;
    }

    public final boolean d() {
        return this.f16134c;
    }

    public final boolean e() {
        return this.f16135d;
    }

    public final boolean f() {
        return this.f16137f;
    }
}
