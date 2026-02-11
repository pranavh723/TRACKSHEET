package com.google.android.gms.internal.ads;

import L1.m;
import M1.r;
import N2.c;
import P1.K;
import Q1.a;
import android.content.res.Resources;
import android.os.Bundle;
import com.stoopidideas.attendex.R;
import java.util.concurrent.Callable;
import n.C2477s;
import org.json.JSONObject;

/* renamed from: com.google.android.gms.internal.ads.kh  reason: case insensitive filesystem */
public final /* synthetic */ class C1340kh implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f14834a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f14835b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Object f14836c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ Object f14837d;

    public /* synthetic */ C1340kh(C1306jr jrVar, C1423mc mcVar, C1306jr jrVar2) {
        this.f14834a = 2;
        this.f14836c = jrVar;
        this.f14835b = mcVar;
        this.f14837d = jrVar2;
    }

    public final Object call() {
        String str;
        String str2;
        C1423mc mcVar;
        Bundle bundle;
        switch (this.f14834a) {
            case 0:
                C1384lh lhVar = (C1384lh) ((C1306jr) this.f14836c).f14729t.get();
                Bundle bundle2 = lhVar.f15077a;
                C1428mh mhVar = (C1428mh) this.f14835b;
                String str3 = (String) ((c) mhVar.f15235g.e()).get();
                boolean z3 = false;
                if (((Boolean) r.f3035d.f3038c.a(H7.J6)).booleanValue() && mhVar.j.k()) {
                    z3 = true;
                }
                boolean z6 = z3;
                boolean a6 = mhVar.f15238k.a();
                a aVar = mhVar.f15230b;
                Bundle bundle3 = lhVar.f15078b;
                a aVar2 = aVar;
                a aVar3 = aVar2;
                return new C1423mc(bundle2, aVar3, mhVar.f15231c, mhVar.f15232d, mhVar.f15233e, mhVar.f15234f, str3, mhVar.f15236h, (Tq) null, (String) null, z6, a6, (Bundle) this.f14837d, bundle3);
            case 1:
                C1562pj pjVar = new C1562pj();
                JSONObject jSONObject = (JSONObject) this.f14837d;
                int optInt = jSONObject.optInt("template_id", -1);
                synchronized (pjVar) {
                    pjVar.f15931a = optInt;
                }
                String optString = jSONObject.optString("custom_template_id");
                synchronized (pjVar) {
                    pjVar.f15950u = optString;
                }
                JSONObject optJSONObject = jSONObject.optJSONObject("omid_settings");
                if (optJSONObject != null) {
                    str = optJSONObject.optString("omid_partner_name");
                } else {
                    str = null;
                }
                C1964yq yqVar = (C1964yq) this.f14835b;
                synchronized (pjVar) {
                    pjVar.f15954y = str;
                }
                Dq dq = (Dq) yqVar.f17900a.f14604s;
                if (dq.f9377g.contains(Integer.toString(pjVar.g()))) {
                    if (pjVar.g() == 3) {
                        if (pjVar.a() == null) {
                            throw new Ll(1, "No custom template id for custom template ad response.");
                        } else if (!dq.f9378h.contains(pjVar.a())) {
                            throw new Ll(1, "Unexpected custom template id in the response.");
                        }
                    }
                    C1700sq sqVar = (C1700sq) this.f14836c;
                    double optDouble = jSONObject.optDouble("rating", -1.0d);
                    synchronized (pjVar) {
                        pjVar.f15947r = optDouble;
                    }
                    String optString2 = jSONObject.optString("headline", (String) null);
                    if (sqVar.f16582M) {
                        m mVar = m.f2706B;
                        K k5 = mVar.f2710c;
                        Resources b6 = mVar.f2714g.b();
                        if (b6 != null) {
                            str2 = b6.getString(R.string.s7);
                        } else {
                            str2 = "Test Ad";
                        }
                        optString2 = C2477s.e(str2, " : ", optString2);
                    }
                    pjVar.d("headline", optString2);
                    pjVar.d("body", jSONObject.optString("body", (String) null));
                    pjVar.d("call_to_action", jSONObject.optString("call_to_action", (String) null));
                    pjVar.d("store", jSONObject.optString("store", (String) null));
                    pjVar.d("price", jSONObject.optString("price", (String) null));
                    pjVar.d("advertiser", jSONObject.optString("advertiser", (String) null));
                    return pjVar;
                }
                throw new Ll(1, C2477s.c(pjVar.g(), "Invalid template ID: "));
            default:
                C1467nc ncVar = (C1467nc) ((C1306jr) this.f14836c).f14729t.get();
                if (((Boolean) r.f3035d.f3038c.a(H7.f10026f2)).booleanValue() && (bundle = mcVar.f15204D) != null) {
                    bundle.putLong("get-ad-dictionary-sdkcore-start", ncVar.j);
                    (mcVar = (C1423mc) this.f14835b).f15204D.putLong("get-ad-dictionary-sdkcore-end", ncVar.f15385k);
                }
                return new C1565pm((JSONObject) ((C1306jr) this.f14837d).f14729t.get(), ncVar);
        }
    }

    public /* synthetic */ C1340kh(Object obj, Object obj2, Object obj3, int i6) {
        this.f14834a = i6;
        this.f14835b = obj;
        this.f14836c = obj2;
        this.f14837d = obj3;
    }
}
