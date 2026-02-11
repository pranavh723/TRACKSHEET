package com.google.android.gms.internal.ads;

import I1.a;
import I1.d;
import M1.X0;
import M1.b1;
import N2.c;
import android.location.Location;
import android.os.Bundle;
import android.text.TextUtils;
import com.google.ads.mediation.AbstractAdViewAdapter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* renamed from: com.google.android.gms.internal.ads.xn  reason: case insensitive filesystem */
public abstract class C1917xn implements Om {
    public final c a(C1964yq yqVar, C1700sq sqVar) {
        Bundle bundle;
        Bundle bundle2;
        C1964yq yqVar2 = yqVar;
        C1700sq sqVar2 = sqVar;
        JSONObject jSONObject = sqVar2.f16634v;
        String optString = jSONObject.optString(AbstractAdViewAdapter.AD_UNIT_ID_PARAMETER, "");
        Dq dq = (Dq) yqVar2.f17900a.f14604s;
        Bq bq = new Bq();
        bq.f9027o.f1671s = dq.f9384o.f1671s;
        b1 b1Var = dq.f9374d;
        bq.f9014a = b1Var;
        bq.f9015b = dq.f9375e;
        bq.f9033u = dq.f9389t;
        bq.f9016c = dq.f9376f;
        bq.f9017d = dq.f9371a;
        bq.f9019f = dq.f9377g;
        bq.f9020g = dq.f9378h;
        bq.f9021h = dq.f9379i;
        bq.f9022i = dq.j;
        a aVar = dq.f9381l;
        bq.j = aVar;
        if (aVar != null) {
            bq.f9018e = aVar.f2354r;
        }
        d dVar = dq.f9382m;
        bq.f9023k = dVar;
        if (dVar != null) {
            bq.f9018e = dVar.f2362r;
            bq.f9024l = dVar.f2363s;
        }
        bq.f9028p = dq.f9385p;
        bq.f9029q = dq.f9386q;
        bq.f9030r = dq.f9373c;
        bq.f9031s = dq.f9387r;
        bq.f9032t = dq.f9388s;
        bq.f9016c = optString;
        Bundle bundle3 = b1Var.f2934D;
        if (bundle3 == null) {
            bundle = new Bundle();
        } else {
            bundle = new Bundle(bundle3);
        }
        Bundle bundle4 = bundle.getBundle("com.google.ads.mediation.admob.AdMobAdapter");
        if (bundle4 == null) {
            bundle2 = new Bundle();
        } else {
            bundle2 = new Bundle(bundle4);
        }
        bundle2.putInt("gw", 1);
        String optString2 = jSONObject.optString("mad_hac", (String) null);
        if (optString2 != null) {
            bundle2.putString("mad_hac", optString2);
        }
        String optString3 = jSONObject.optString("adJson", (String) null);
        if (optString3 != null) {
            bundle2.putString("_ad", optString3);
        }
        bundle2.putBoolean("_noRefresh", true);
        JSONObject jSONObject2 = sqVar2.f16575D;
        Iterator<String> keys = jSONObject2.keys();
        while (keys.hasNext()) {
            String next = keys.next();
            String optString4 = jSONObject2.optString(next, (String) null);
            if (next != null) {
                bundle2.putString(next, optString4);
            }
        }
        bundle.putBundle("com.google.ads.mediation.admob.AdMobAdapter", bundle2);
        int i6 = b1Var.f2944P;
        long j = b1Var.f2945Q;
        int i7 = b1Var.f2946r;
        long j5 = b1Var.f2947s;
        int i8 = b1Var.f2949u;
        List list = b1Var.f2950v;
        boolean z3 = b1Var.f2951w;
        int i9 = b1Var.f2952x;
        boolean z6 = b1Var.f2953y;
        String str = b1Var.f2954z;
        X0 x02 = b1Var.f2931A;
        Location location = b1Var.f2932B;
        String str2 = b1Var.f2933C;
        boolean z7 = z6;
        bq.f9014a = new b1(i7, j5, bundle2, i8, list, z3, i9, z7, str, x02, location, str2, bundle, b1Var.E, b1Var.f2935F, b1Var.f2936G, b1Var.f2937H, b1Var.I, b1Var.f2938J, b1Var.f2939K, b1Var.f2940L, b1Var.f2941M, b1Var.f2942N, b1Var.f2943O, i6, j);
        Dq a6 = bq.a();
        Bundle bundle5 = new Bundle();
        C0986cd cdVar = yqVar2.f17901b;
        Bundle bundle6 = new Bundle();
        C1788uq uqVar = (C1788uq) cdVar.f13672t;
        bundle6.putStringArrayList("nofill_urls", new ArrayList(uqVar.f17076a));
        bundle6.putInt("refresh_interval", uqVar.f17078c);
        bundle6.putString("gws_query_id", uqVar.f17077b);
        bundle5.putBundle("parent_common_config", bundle6);
        Bundle bundle7 = new Bundle();
        bundle7.putString("initial_ad_unit_id", ((Dq) yqVar2.f17900a.f14604s).f9376f);
        bundle7.putString("allocation_id", sqVar2.f16636w);
        bundle7.putString("ad_source_name", sqVar2.f16576F);
        bundle7.putStringArrayList("click_urls", new ArrayList(sqVar2.f16599c));
        bundle7.putStringArrayList("imp_urls", new ArrayList(sqVar2.f16601d));
        bundle7.putStringArrayList("manual_tracking_urls", new ArrayList(sqVar2.f16622p));
        bundle7.putStringArrayList("fill_urls", new ArrayList(sqVar2.f16617m));
        bundle7.putStringArrayList("video_start_urls", new ArrayList(sqVar2.f16607g));
        bundle7.putStringArrayList("video_reward_urls", new ArrayList(sqVar2.f16609h));
        bundle7.putStringArrayList("video_complete_urls", new ArrayList(sqVar2.f16611i));
        bundle7.putString("transaction_id", sqVar2.j);
        bundle7.putString("valid_from_timestamp", sqVar2.f16614k);
        bundle7.putBoolean("is_closable_area_disabled", sqVar2.f16585P);
        bundle7.putString("recursive_server_response_data", sqVar2.f16621o0);
        bundle7.putBoolean("is_analytics_logging_enabled", sqVar2.f16591W);
        C0695Ac ac = sqVar2.f16615l;
        if (ac != null) {
            Bundle bundle8 = new Bundle();
            bundle8.putInt("rb_amount", ac.f8766s);
            bundle8.putString("rb_type", ac.f8765r);
            bundle7.putParcelableArray("rewards", new Bundle[]{bundle8});
        }
        bundle5.putBundle("parent_ad_config", bundle7);
        return c(a6, bundle5, sqVar2, yqVar2);
    }

    public final boolean b(C1964yq yqVar, C1700sq sqVar) {
        if (!TextUtils.isEmpty(sqVar.f16634v.optString(AbstractAdViewAdapter.AD_UNIT_ID_PARAMETER, ""))) {
            return true;
        }
        return false;
    }

    public abstract C1306jr c(Dq dq, Bundle bundle, C1700sq sqVar, C1964yq yqVar);
}
