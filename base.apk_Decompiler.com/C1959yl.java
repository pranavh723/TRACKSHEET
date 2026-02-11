package com.google.android.gms.internal.ads;

import M1.r;
import org.json.JSONObject;

/* renamed from: com.google.android.gms.internal.ads.yl  reason: case insensitive filesystem */
public final class C1959yl {

    /* renamed from: a  reason: collision with root package name */
    public final String f17875a;

    /* renamed from: b  reason: collision with root package name */
    public final String f17876b;

    /* renamed from: c  reason: collision with root package name */
    public final String f17877c;

    /* renamed from: d  reason: collision with root package name */
    public final int f17878d;

    /* renamed from: e  reason: collision with root package name */
    public final String f17879e;

    /* renamed from: f  reason: collision with root package name */
    public final int f17880f;

    /* renamed from: g  reason: collision with root package name */
    public final boolean f17881g;

    public C1959yl(String str, String str2, String str3, int i6, String str4, int i7, boolean z3) {
        this.f17875a = str;
        this.f17876b = str2;
        this.f17877c = str3;
        this.f17878d = i6;
        this.f17879e = str4;
        this.f17880f = i7;
        this.f17881g = z3;
    }

    public final JSONObject a() {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("adapterClassName", this.f17875a);
        jSONObject.put("version", this.f17877c);
        D7 d7 = H7.c9;
        r rVar = r.f3035d;
        if (((Boolean) rVar.f3038c.a(d7)).booleanValue()) {
            jSONObject.put("sdkVersion", this.f17876b);
        }
        jSONObject.put("status", this.f17878d);
        jSONObject.put("description", this.f17879e);
        jSONObject.put("initializationLatencyMillis", this.f17880f);
        if (((Boolean) rVar.f3038c.a(H7.d9)).booleanValue()) {
            jSONObject.put("supportsInitialization", this.f17881g);
        }
        return jSONObject;
    }
}
