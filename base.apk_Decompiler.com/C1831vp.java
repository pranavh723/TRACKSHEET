package com.google.android.gms.internal.ads;

import M1.r;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import java.util.ArrayList;

/* renamed from: com.google.android.gms.internal.ads.vp  reason: case insensitive filesystem */
public final class C1831vp implements C1612qp {

    /* renamed from: a  reason: collision with root package name */
    public final boolean f17291a;

    /* renamed from: b  reason: collision with root package name */
    public final boolean f17292b;

    /* renamed from: c  reason: collision with root package name */
    public final String f17293c;

    /* renamed from: d  reason: collision with root package name */
    public final boolean f17294d;

    /* renamed from: e  reason: collision with root package name */
    public final boolean f17295e;

    /* renamed from: f  reason: collision with root package name */
    public final boolean f17296f;

    /* renamed from: g  reason: collision with root package name */
    public final String f17297g;

    /* renamed from: h  reason: collision with root package name */
    public final ArrayList f17298h;

    /* renamed from: i  reason: collision with root package name */
    public final String f17299i;
    public final String j;

    /* renamed from: k  reason: collision with root package name */
    public final boolean f17300k;

    /* renamed from: l  reason: collision with root package name */
    public final long f17301l;

    /* renamed from: m  reason: collision with root package name */
    public final boolean f17302m;

    /* renamed from: n  reason: collision with root package name */
    public final String f17303n;

    /* renamed from: o  reason: collision with root package name */
    public final int f17304o;

    public C1831vp(boolean z3, boolean z6, String str, boolean z7, boolean z8, boolean z9, String str2, ArrayList arrayList, String str3, String str4, boolean z10, long j5, boolean z11, String str5, int i6) {
        String str6 = Build.FINGERPRINT;
        String str7 = Build.MODEL;
        this.f17291a = z3;
        this.f17292b = z6;
        this.f17293c = str;
        this.f17294d = z7;
        this.f17295e = z8;
        this.f17296f = z9;
        this.f17297g = str2;
        this.f17298h = arrayList;
        this.f17299i = str3;
        this.j = str4;
        this.f17300k = z10;
        this.f17301l = j5;
        this.f17302m = z11;
        this.f17303n = str5;
        this.f17304o = i6;
    }

    public final /* bridge */ /* synthetic */ void k(Object obj) {
        Bundle bundle = ((C1384lh) obj).f15078b;
        bundle.putBoolean("simulator", this.f17294d);
        bundle.putInt("build_api_level", this.f17304o);
        ArrayList arrayList = this.f17298h;
        if (!arrayList.isEmpty()) {
            bundle.putStringArrayList("hl_list", arrayList);
        }
        bundle.putString("submodel", Build.MODEL);
    }

    public final void p(Object obj) {
        Bundle bundle = ((C1384lh) obj).f15077a;
        bundle.putBoolean("cog", this.f17291a);
        bundle.putBoolean("coh", this.f17292b);
        bundle.putString("gl", this.f17293c);
        bundle.putBoolean("simulator", this.f17294d);
        bundle.putBoolean("is_latchsky", this.f17295e);
        bundle.putInt("build_api_level", this.f17304o);
        D7 d7 = H7.La;
        r rVar = r.f3035d;
        if (!((Boolean) rVar.f3038c.a(d7)).booleanValue()) {
            bundle.putBoolean("is_sidewinder", this.f17296f);
        }
        bundle.putString("hl", this.f17297g);
        ArrayList arrayList = this.f17298h;
        if (!arrayList.isEmpty()) {
            bundle.putStringArrayList("hl_list", arrayList);
        }
        bundle.putString("mv", this.f17299i);
        bundle.putString("submodel", Build.MODEL);
        Bundle d6 = J7.d(bundle, "device");
        bundle.putBundle("device", d6);
        d6.putString("build", Build.FINGERPRINT);
        d6.putLong("remaining_data_partition_space", this.f17301l);
        Bundle d8 = J7.d(d6, "browser");
        d6.putBundle("browser", d8);
        d8.putBoolean("is_browser_custom_tabs_capable", this.f17300k);
        String str = this.j;
        if (!TextUtils.isEmpty(str)) {
            Bundle d9 = J7.d(d6, "play_store");
            d6.putBundle("play_store", d9);
            d9.putString("package_version", str);
        }
        D7 d72 = H7.bb;
        F7 f7 = rVar.f3038c;
        if (((Boolean) f7.a(d72)).booleanValue()) {
            bundle.putBoolean("is_bstar", this.f17302m);
        }
        String str2 = this.f17303n;
        if (!TextUtils.isEmpty(str2)) {
            bundle.putString("v_unity", str2);
        }
        if (((Boolean) f7.a(H7.Va)).booleanValue()) {
            J7.b0(bundle, "gotmt_l", true, ((Boolean) f7.a(H7.Sa)).booleanValue());
            J7.b0(bundle, "gotmt_i", true, ((Boolean) f7.a(H7.Ra)).booleanValue());
        }
    }
}
