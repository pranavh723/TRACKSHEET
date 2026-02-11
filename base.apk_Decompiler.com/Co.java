package com.google.android.gms.internal.ads;

import M1.C0159q;
import P1.F;
import android.os.Bundle;
import com.google.android.gms.internal.measurement.C2051g2;
import org.json.JSONException;
import org.json.JSONObject;

public final class Co implements C1612qp {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f9228a;

    /* renamed from: b  reason: collision with root package name */
    public final Bundle f9229b;

    public /* synthetic */ Co(int i6, Bundle bundle) {
        this.f9228a = i6;
        this.f9229b = bundle;
    }

    public final /* synthetic */ void k(Object obj) {
        switch (this.f9228a) {
            case 0:
            case 1:
                return;
            case 2:
                C1384lh lhVar = (C1384lh) obj;
                Bundle bundle = this.f9229b;
                if (bundle != null) {
                    lhVar.f15078b.putAll(bundle);
                    return;
                }
                return;
            case 3:
                C1384lh lhVar2 = (C1384lh) obj;
                Bundle bundle2 = this.f9229b;
                if (!bundle2.isEmpty()) {
                    lhVar2.f15078b.putBundle("shared_pref", bundle2);
                    return;
                }
                return;
            default:
                return;
        }
    }

    public final void p(Object obj) {
        switch (this.f9228a) {
            case 0:
                C1384lh lhVar = (C1384lh) obj;
                Bundle bundle = this.f9229b;
                if (!bundle.isEmpty()) {
                    lhVar.f15077a.putBundle("installed_adapter_data", bundle);
                    return;
                }
                return;
            case 1:
                Bundle bundle2 = ((C1384lh) obj).f15077a;
                Bundle d6 = J7.d(bundle2, "device");
                d6.putBundle("android_mem_info", this.f9229b);
                bundle2.putBundle("device", d6);
                return;
            case 2:
                C1384lh lhVar2 = (C1384lh) obj;
                Bundle bundle3 = this.f9229b;
                if (bundle3 != null) {
                    lhVar2.f15077a.putAll(bundle3);
                    return;
                }
                return;
            case 3:
                C1384lh lhVar3 = (C1384lh) obj;
                Bundle bundle4 = this.f9229b;
                if (!bundle4.isEmpty()) {
                    lhVar3.f15077a.putBundle("shared_pref", bundle4);
                    return;
                }
                return;
            default:
                JSONObject jSONObject = (JSONObject) obj;
                Bundle bundle5 = this.f9229b;
                if (bundle5 != null) {
                    try {
                        C2051g2.B("play_store", C2051g2.B("device", jSONObject)).put("parental_controls", C0159q.f3029f.f3030a.i(bundle5));
                        return;
                    } catch (JSONException unused) {
                        F.m("Failed putting parental controls bundle.");
                        return;
                    }
                } else {
                    return;
                }
        }
    }

    private final /* synthetic */ void a(Object obj) {
    }

    private final /* synthetic */ void b(Object obj) {
    }

    private final /* synthetic */ void c(Object obj) {
    }
}
