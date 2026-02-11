package com.google.android.gms.internal.ads;

import M1.b1;
import M1.r;
import android.location.Location;
import android.os.Bundle;
import android.text.TextUtils;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.HashSet;
import java.util.Locale;

/* renamed from: com.google.android.gms.internal.ads.vo  reason: case insensitive filesystem */
public final class C1830vo implements C1612qp {

    /* renamed from: a  reason: collision with root package name */
    public final Dq f17289a;

    /* renamed from: b  reason: collision with root package name */
    public final long f17290b;

    public C1830vo(Dq dq, long j) {
        this.f17289a = dq;
        this.f17290b = j;
    }

    public final void k(Object obj) {
        boolean z3;
        Bundle bundle = ((C1384lh) obj).f15078b;
        Dq dq = this.f17289a;
        bundle.putString("slotname", dq.f9376f);
        b1 b1Var = dq.f9374d;
        boolean z6 = true;
        if (b1Var.f2951w) {
            bundle.putBoolean("test_request", true);
        }
        int i6 = b1Var.f2952x;
        if (i6 != -1) {
            z3 = true;
        } else {
            z3 = false;
        }
        J7.V(bundle, "tag_for_child_directed_treatment", i6, z3);
        if (b1Var.f2946r >= 8) {
            int i7 = b1Var.f2939K;
            if (i7 == -1) {
                z6 = false;
            }
            J7.V(bundle, "tag_for_under_age_of_consent", i7, z6);
        }
        J7.J("url", b1Var.f2933C, bundle);
        J7.Q(bundle, "neighboring_content_urls", b1Var.f2941M);
        Bundle bundle2 = b1Var.f2948t;
        Bundle bundle3 = (Bundle) bundle2.clone();
        HashSet hashSet = new HashSet(Arrays.asList(((String) r.f3035d.f3038c.a(H7.n7)).split(",", -1)));
        for (String next : bundle2.keySet()) {
            if (!hashSet.contains(next)) {
                bundle3.remove(next);
            }
        }
        if (bundle3 != null) {
            bundle.putBundle("extras", bundle3);
        }
    }

    public final void p(Object obj) {
        boolean z3;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        boolean z10;
        Bundle bundle = ((C1384lh) obj).f15077a;
        Dq dq = this.f17289a;
        b1 b1Var = dq.f9374d;
        bundle.putInt("http_timeout_millis", b1Var.f2942N);
        bundle.putString("slotname", dq.f9376f);
        int i6 = dq.f9384o.f1671s;
        if (i6 != 0) {
            int i7 = i6 - 1;
            boolean z11 = true;
            if (i7 == 1) {
                bundle.putBoolean("is_new_rewarded", true);
            } else if (i7 == 2) {
                bundle.putBoolean("is_rewarded_interstitial", true);
            }
            bundle.putLong("start_signals_timestamp", this.f17290b);
            Bundle bundle2 = b1Var.f2948t;
            J7.b0(bundle, "is_sdk_preload", true, bundle2.getBoolean("is_sdk_preload", false));
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyyMMdd", Locale.US);
            long j = b1Var.f2947s;
            String format = simpleDateFormat.format(new Date(j));
            if (j != -1) {
                z3 = true;
            } else {
                z3 = false;
            }
            J7.Y(bundle, "cust_age", format, z3);
            if (bundle2 != null) {
                bundle.putBundle("extras", bundle2);
            }
            int i8 = b1Var.f2949u;
            if (i8 != -1) {
                z6 = true;
            } else {
                z6 = false;
            }
            J7.V(bundle, "cust_gender", i8, z6);
            J7.Q(bundle, "kw", b1Var.f2950v);
            int i9 = b1Var.f2952x;
            if (i9 != -1) {
                z7 = true;
            } else {
                z7 = false;
            }
            J7.V(bundle, "tag_for_child_directed_treatment", i9, z7);
            if (b1Var.f2951w) {
                bundle.putBoolean("test_request", true);
            }
            bundle.putInt("ppt_p13n", b1Var.f2944P);
            int i10 = b1Var.f2946r;
            if (i10 < 2 || !b1Var.f2953y) {
                z8 = false;
            } else {
                z8 = true;
            }
            J7.V(bundle, "d_imp_hdr", 1, z8);
            String str = b1Var.f2954z;
            if (i10 < 2 || TextUtils.isEmpty(str)) {
                z9 = false;
            } else {
                z9 = true;
            }
            J7.Y(bundle, "ppid", str, z9);
            Location location = b1Var.f2932B;
            if (location != null) {
                Bundle bundle3 = new Bundle();
                bundle3.putFloat("radius", location.getAccuracy() * 1000.0f);
                bundle3.putLong("lat", (long) (location.getLatitude() * 1.0E7d));
                bundle3.putLong("long", (long) (1.0E7d * location.getLongitude()));
                bundle3.putLong("time", location.getTime() * 1000);
                bundle.putBundle("uule", bundle3);
            }
            J7.J("url", b1Var.f2933C, bundle);
            J7.Q(bundle, "neighboring_content_urls", b1Var.f2941M);
            Bundle bundle4 = b1Var.E;
            if (bundle4 != null) {
                bundle.putBundle("custom_targeting", bundle4);
            }
            J7.Q(bundle, "category_exclusions", b1Var.f2935F);
            J7.J("request_agent", b1Var.f2936G, bundle);
            J7.J("request_pkg", b1Var.f2937H, bundle);
            if (i10 >= 7) {
                z10 = true;
            } else {
                z10 = false;
            }
            J7.b0(bundle, "is_designed_for_families", b1Var.I, z10);
            if (i10 >= 8) {
                int i11 = b1Var.f2939K;
                if (i11 == -1) {
                    z11 = false;
                }
                J7.V(bundle, "tag_for_under_age_of_consent", i11, z11);
                J7.J("max_ad_content_rating", b1Var.f2940L, bundle);
                return;
            }
            return;
        }
        throw null;
    }
}
