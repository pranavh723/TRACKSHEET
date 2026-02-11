package com.google.android.gms.internal.ads;

import M1.r;
import android.os.Bundle;
import android.text.TextUtils;

/* renamed from: com.google.android.gms.internal.ads.np  reason: case insensitive filesystem */
public final class C1480np implements C1612qp {

    /* renamed from: a  reason: collision with root package name */
    public final boolean f15443a;

    /* renamed from: b  reason: collision with root package name */
    public final boolean f15444b;

    /* renamed from: c  reason: collision with root package name */
    public final String f15445c;

    /* renamed from: d  reason: collision with root package name */
    public final boolean f15446d;

    /* renamed from: e  reason: collision with root package name */
    public final int f15447e;

    /* renamed from: f  reason: collision with root package name */
    public final int f15448f;

    /* renamed from: g  reason: collision with root package name */
    public final int f15449g;

    /* renamed from: h  reason: collision with root package name */
    public final String f15450h;

    public C1480np(boolean z3, boolean z6, String str, boolean z7, int i6, int i7, int i8, String str2) {
        this.f15443a = z3;
        this.f15444b = z6;
        this.f15445c = str;
        this.f15446d = z7;
        this.f15447e = i6;
        this.f15448f = i7;
        this.f15449g = i8;
        this.f15450h = str2;
    }

    public final /* bridge */ /* synthetic */ void k(Object obj) {
        Bundle bundle = ((C1384lh) obj).f15078b;
        bundle.putString("js", this.f15445c);
        bundle.putInt("target_api", this.f15447e);
    }

    public final void p(Object obj) {
        Bundle bundle = ((C1384lh) obj).f15077a;
        bundle.putString("js", this.f15445c);
        bundle.putBoolean("is_nonagon", true);
        D7 d7 = H7.f9897L3;
        r rVar = r.f3035d;
        bundle.putString("extra_caps", (String) rVar.f3038c.a(d7));
        bundle.putInt("target_api", this.f15447e);
        bundle.putInt("dv", this.f15448f);
        bundle.putInt("lv", this.f15449g);
        if (((Boolean) rVar.f3038c.a(H7.f9874H5)).booleanValue()) {
            String str = this.f15450h;
            if (!TextUtils.isEmpty(str)) {
                bundle.putString("ev", str);
            }
        }
        Bundle d6 = J7.d(bundle, "sdk_env");
        d6.putBoolean("mf", ((Boolean) C1280j8.f14663c.p()).booleanValue());
        d6.putBoolean("instant_app", this.f15443a);
        d6.putBoolean("lite", this.f15444b);
        d6.putBoolean("is_privileged_process", this.f15446d);
        bundle.putBundle("sdk_env", d6);
        Bundle d8 = J7.d(d6, "build_meta");
        d8.putString("cl", "730675337");
        d8.putString("rapid_rc", "dev");
        d8.putString("rapid_rollup", "HEAD");
        d6.putBundle("build_meta", d8);
    }
}
