package com.google.android.gms.internal.ads;

import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.google.android.gms.internal.ads.mg  reason: case insensitive filesystem */
public final class C1427mg implements C1461nD {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f15227a;

    /* renamed from: b  reason: collision with root package name */
    public final C0825Sg f15228b;

    public /* synthetic */ C1427mg(C0825Sg sg, int i6) {
        this.f15227a = i6;
        this.f15228b = sg;
    }

    public final /* bridge */ /* synthetic */ Object e() {
        switch (this.f15227a) {
            case 0:
                try {
                    return new JSONObject(this.f15228b.a().f16642z);
                } catch (JSONException unused) {
                    return null;
                }
            default:
                return new C1649rj(this.f15228b.a());
        }
    }
}
