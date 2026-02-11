package com.google.android.gms.internal.ads;

import P1.F;
import android.text.TextUtils;
import java.util.ArrayList;
import org.json.JSONException;
import org.json.JSONObject;

public final class Ao implements C1612qp {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f8894a;

    /* renamed from: b  reason: collision with root package name */
    public final ArrayList f8895b;

    public /* synthetic */ Ao(int i6, ArrayList arrayList) {
        this.f8894a = i6;
        this.f8895b = arrayList;
    }

    public final /* synthetic */ void k(Object obj) {
        switch (this.f8894a) {
            case 0:
                ((C1384lh) obj).f15078b.putStringArrayList("ad_types", this.f8895b);
                return;
            default:
                return;
        }
    }

    public final /* bridge */ /* synthetic */ void p(Object obj) {
        switch (this.f8894a) {
            case 0:
                ((C1384lh) obj).f15077a.putStringArrayList("ad_types", this.f8895b);
                return;
            case 1:
                J7.Q(((C1384lh) obj).f15077a, "android_permissions", this.f8895b);
                return;
            default:
                try {
                    ((JSONObject) obj).put("eid", TextUtils.join(",", this.f8895b));
                    return;
                } catch (JSONException unused) {
                    F.m("Failed putting experiment ids.");
                    return;
                }
        }
    }

    private final /* synthetic */ void a(Object obj) {
    }

    private final /* synthetic */ void b(Object obj) {
    }
}
