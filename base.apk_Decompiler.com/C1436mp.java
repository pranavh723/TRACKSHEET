package com.google.android.gms.internal.ads;

import android.os.Bundle;

/* renamed from: com.google.android.gms.internal.ads.mp  reason: case insensitive filesystem */
public final class C1436mp implements C1612qp {

    /* renamed from: a  reason: collision with root package name */
    public final String f15299a;

    /* renamed from: b  reason: collision with root package name */
    public final String f15300b;

    /* renamed from: c  reason: collision with root package name */
    public final String f15301c;

    /* renamed from: d  reason: collision with root package name */
    public final String f15302d;

    /* renamed from: e  reason: collision with root package name */
    public final Long f15303e;

    public C1436mp(String str, String str2, String str3, String str4, Long l5) {
        this.f15299a = str;
        this.f15300b = str2;
        this.f15301c = str3;
        this.f15302d = str4;
        this.f15303e = l5;
    }

    public final /* bridge */ /* synthetic */ void k(Object obj) {
        J7.J("fbs_aeid", this.f15301c, ((C1384lh) obj).f15078b);
    }

    public final /* bridge */ /* synthetic */ void p(Object obj) {
        Bundle bundle = ((C1384lh) obj).f15077a;
        J7.J("gmp_app_id", this.f15299a, bundle);
        J7.J("fbs_aiid", this.f15300b, bundle);
        J7.J("fbs_aeid", this.f15301c, bundle);
        J7.J("apm_id_origin", this.f15302d, bundle);
        Long l5 = this.f15303e;
        if (l5 != null) {
            bundle.putLong("sai_timeout", l5.longValue());
        }
    }
}
