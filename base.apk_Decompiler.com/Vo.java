package com.google.android.gms.internal.ads;

import P1.F;
import android.os.Bundle;
import com.google.android.gms.internal.measurement.C2051g2;
import org.json.JSONException;
import org.json.JSONObject;

public final class Vo implements C1612qp {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f12472a;

    /* renamed from: b  reason: collision with root package name */
    public final Object f12473b;

    /* renamed from: c  reason: collision with root package name */
    public final Object f12474c;

    public /* synthetic */ Vo(int i6, Object obj, Object obj2) {
        this.f12472a = i6;
        this.f12473b = obj;
        this.f12474c = obj2;
    }

    public final /* synthetic */ void k(Object obj) {
        switch (this.f12472a) {
            case 0:
                C1384lh lhVar = (C1384lh) obj;
                JSONObject jSONObject = (JSONObject) this.f12474c;
                if (jSONObject != null) {
                    lhVar.f15078b.putString("fwd_common_cld", jSONObject.toString());
                    return;
                }
                return;
            default:
                return;
        }
    }

    public final /* bridge */ /* synthetic */ void p(Object obj) {
        switch (this.f12472a) {
            case 0:
                Bundle bundle = ((C1384lh) obj).f15077a;
                JSONObject jSONObject = (JSONObject) this.f12473b;
                if (jSONObject != null) {
                    bundle.putString("fwd_cld", jSONObject.toString());
                }
                JSONObject jSONObject2 = (JSONObject) this.f12474c;
                if (jSONObject2 != null) {
                    bundle.putString("fwd_common_cld", jSONObject2.toString());
                    return;
                }
                return;
            case 1:
                Bundle bundle2 = ((C1384lh) obj).f15077a;
                bundle2.putString("rtb", (String) this.f12473b);
                Bundle bundle3 = (Bundle) this.f12474c;
                if (!bundle3.isEmpty()) {
                    bundle2.putBundle("adapter_initialization_status", bundle3);
                    return;
                }
                return;
            default:
                try {
                    JSONObject B6 = C2051g2.B("pii", (JSONObject) obj);
                    B6.put("doritos", (String) this.f12473b);
                    B6.put("doritos_v2", (String) this.f12474c);
                    return;
                } catch (JSONException unused) {
                    F.m("Failed putting doritos string.");
                    return;
                }
        }
    }

    private final /* synthetic */ void a(Object obj) {
    }

    private final /* synthetic */ void b(Object obj) {
    }
}
