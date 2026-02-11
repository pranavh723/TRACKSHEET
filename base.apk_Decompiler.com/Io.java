package com.google.android.gms.internal.ads;

import M1.r;
import P1.F;
import android.os.Bundle;
import android.text.TextUtils;
import com.google.android.gms.internal.measurement.C2051g2;
import org.json.JSONException;
import org.json.JSONObject;

public final class Io implements C1612qp {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f10357a;

    /* renamed from: b  reason: collision with root package name */
    public final String f10358b;

    /* renamed from: c  reason: collision with root package name */
    public final int f10359c;

    public /* synthetic */ Io(String str, int i6, int i7) {
        this.f10357a = i7;
        this.f10358b = str;
        this.f10359c = i6;
    }

    public final /* synthetic */ void k(Object obj) {
        switch (this.f10357a) {
            case 0:
                return;
            case 1:
                ((C1384lh) obj).f15078b.putString("request_id", this.f10358b);
                return;
            default:
                return;
        }
    }

    public final void p(Object obj) {
        int i6;
        int i7;
        switch (this.f10357a) {
            case 0:
                Bundle bundle = ((C1384lh) obj).f15077a;
                String str = this.f10358b;
                if (!TextUtils.isEmpty(str) && (i6 = this.f10359c) != -1) {
                    Bundle d6 = J7.d(bundle, "pii");
                    bundle.putBundle("pii", d6);
                    d6.putString("pvid", str);
                    d6.putInt("pvid_s", i6);
                    return;
                }
                return;
            case 1:
                Bundle bundle2 = ((C1384lh) obj).f15077a;
                bundle2.putString("request_id", this.f10358b);
                if (this.f10359c == 2) {
                    bundle2.putInt("sod", 1);
                    return;
                }
                return;
            case 2:
                C1384lh lhVar = (C1384lh) obj;
                if (((Boolean) r.f3035d.f3038c.a(H7.ea)).booleanValue()) {
                    String str2 = this.f10358b;
                    boolean isEmpty = TextUtils.isEmpty(str2);
                    Bundle bundle3 = lhVar.f15077a;
                    if (!isEmpty) {
                        bundle3.putString("topics", str2);
                    }
                    int i8 = this.f10359c;
                    if (i8 != -1) {
                        bundle3.putInt("atps", i8);
                        return;
                    }
                    return;
                }
                return;
            default:
                JSONObject jSONObject = (JSONObject) obj;
                String str3 = this.f10358b;
                if (!TextUtils.isEmpty(str3) && (i7 = this.f10359c) != -1) {
                    try {
                        JSONObject B6 = C2051g2.B("pii", jSONObject);
                        B6.put("pvid", str3);
                        B6.put("pvid_s", i7);
                        return;
                    } catch (JSONException e4) {
                        F.n("Failed putting gms core app set ID info.", e4);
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
