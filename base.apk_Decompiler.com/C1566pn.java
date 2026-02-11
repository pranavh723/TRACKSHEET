package com.google.android.gms.internal.ads;

import org.json.JSONObject;

/* renamed from: com.google.android.gms.internal.ads.pn  reason: case insensitive filesystem */
public final class C1566pn implements Qm {

    /* renamed from: a  reason: collision with root package name */
    public final Kk f15975a;

    public C1566pn(Kk kk) {
        this.f15975a = kk;
    }

    /* JADX WARNING: type inference failed for: r0v1, types: [com.google.android.gms.internal.ads.Na, com.google.android.gms.internal.ads.Jh] */
    public final Rm a(String str, JSONObject jSONObject) {
        return new Rm(this.f15975a.b(str, jSONObject), new C0784Na(), str);
    }
}
