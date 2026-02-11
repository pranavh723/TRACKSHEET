package com.google.android.gms.internal.ads;

import Q1.j;
import org.json.JSONObject;

/* renamed from: com.google.android.gms.internal.ads.hg  reason: case insensitive filesystem */
public final /* synthetic */ class C1209hg implements Runnable {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f14417r = 1;

    /* renamed from: s  reason: collision with root package name */
    public final /* synthetic */ C0767Ke f14418s;

    /* renamed from: t  reason: collision with root package name */
    public final /* synthetic */ JSONObject f14419t;

    public /* synthetic */ C1209hg(C0767Ke ke, JSONObject jSONObject) {
        this.f14418s = ke;
        this.f14419t = jSONObject;
    }

    public final void run() {
        C0767Ke ke = this.f14418s;
        JSONObject jSONObject = this.f14419t;
        switch (this.f14417r) {
            case 0:
                String obj = jSONObject.toString();
                j.d("Calling AFMA_updateActiveView(" + obj + ")");
                ke.k("AFMA_updateActiveView", jSONObject);
                return;
            default:
                int i6 = C1386lj.f15079G;
                ke.j("onVideoEvent", jSONObject);
                return;
        }
    }

    public /* synthetic */ C1209hg(JSONObject jSONObject, C0767Ke ke) {
        this.f14419t = jSONObject;
        this.f14418s = ke;
    }
}
