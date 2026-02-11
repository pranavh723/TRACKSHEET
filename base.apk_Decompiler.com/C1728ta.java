package com.google.android.gms.internal.ads;

import M1.C0159q;
import Q1.j;
import java.util.AbstractMap;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.google.android.gms.internal.ads.ta  reason: case insensitive filesystem */
public final class C1728ta implements C1028da, C1684sa {

    /* renamed from: r  reason: collision with root package name */
    public final C1203ha f16715r;

    /* renamed from: s  reason: collision with root package name */
    public final HashSet f16716s = new HashSet();

    public C1728ta(C1203ha haVar) {
        this.f16715r = haVar;
    }

    public final void a(String str, Map map) {
        try {
            j("openIntentAsync", C0159q.f3029f.f3030a.j((HashMap) map));
        } catch (JSONException unused) {
            j.i("Could not convert parameters to JSON.");
        }
    }

    public final void b(String str, C1852w9 w9Var) {
        this.f16715r.b(str, w9Var);
        this.f16716s.add(new AbstractMap.SimpleEntry(str, w9Var));
    }

    public final void e(String str) {
        this.f16715r.e(str);
    }

    public final void h(String str, String str2) {
        e(str + "(" + str2 + ");");
    }

    public final /* synthetic */ void j(String str, JSONObject jSONObject) {
        J7.D(this, jSONObject);
    }

    public final void k(String str, JSONObject jSONObject) {
        h(str, jSONObject.toString());
    }

    public final void p(String str, C1852w9 w9Var) {
        this.f16715r.p(str, w9Var);
        this.f16716s.remove(new AbstractMap.SimpleEntry(str, w9Var));
    }
}
