package com.google.android.gms.internal.ads;

import org.json.JSONObject;

/* renamed from: com.google.android.gms.internal.ads.dj  reason: case insensitive filesystem */
public final class C1037dj implements C1461nD {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f13910a;

    /* renamed from: b  reason: collision with root package name */
    public final Xi f13911b;

    public /* synthetic */ C1037dj(Xi xi, int i6) {
        this.f13910a = i6;
        this.f13911b = xi;
    }

    public final Object e() {
        switch (this.f13910a) {
            case 0:
                JSONObject jSONObject = (JSONObject) this.f13911b.f12733s;
                I7.A(jSONObject);
                return jSONObject;
            default:
                C1563pk pkVar = (C1563pk) this.f13911b.f12734t;
                I7.A(pkVar);
                return pkVar;
        }
    }
}
