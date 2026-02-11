package com.google.android.gms.internal.ads;

import P1.F;
import Q1.j;
import android.text.TextUtils;
import com.google.android.gms.internal.measurement.C2051g2;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.google.android.gms.internal.ads.xo  reason: case insensitive filesystem */
public final class C1918xo implements C1612qp {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f17649a;

    /* renamed from: b  reason: collision with root package name */
    public final String f17650b;

    public /* synthetic */ C1918xo(String str, int i6) {
        this.f17649a = i6;
        this.f17650b = str;
    }

    public final /* synthetic */ void k(Object obj) {
        int i6 = this.f17649a;
    }

    public final /* bridge */ /* synthetic */ void p(Object obj) {
        switch (this.f17649a) {
            case 0:
                C1384lh lhVar = (C1384lh) obj;
                String str = this.f17650b;
                if (str != null) {
                    lhVar.f15077a.putString("arek", str);
                    return;
                }
                return;
            case 1:
                ((C1384lh) obj).f15077a.putString("ms", this.f17650b);
                return;
            case 2:
                J7.J("key_schema", this.f17650b, ((C1384lh) obj).f15077a);
                return;
            case 3:
                J7.J("omid_v", this.f17650b, ((C1384lh) obj).f15077a);
                return;
            case 4:
                try {
                    ((JSONObject) obj).put("ms", this.f17650b);
                    return;
                } catch (JSONException e4) {
                    F.n("Failed putting Ad ID.", e4);
                    return;
                }
            default:
                String str2 = this.f17650b;
                JSONObject jSONObject = (JSONObject) obj;
                try {
                    if (!TextUtils.isEmpty(str2)) {
                        C2051g2.B("pii", jSONObject).put("adsid", str2);
                        return;
                    }
                    return;
                } catch (JSONException e6) {
                    j.j("Failed putting trustless token.", e6);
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

    private final /* synthetic */ void d(Object obj) {
    }

    private final /* synthetic */ void e(Object obj) {
    }

    private final /* synthetic */ void f(Object obj) {
    }
}
