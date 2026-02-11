package com.google.android.gms.internal.ads;

import android.os.Bundle;

/* renamed from: com.google.android.gms.internal.ads.fp  reason: case insensitive filesystem */
public final class C1130fp implements C1612qp {

    /* renamed from: a  reason: collision with root package name */
    public final String f14193a;

    /* renamed from: b  reason: collision with root package name */
    public final Integer f14194b;

    /* renamed from: c  reason: collision with root package name */
    public final String f14195c;

    /* renamed from: d  reason: collision with root package name */
    public final String f14196d;

    /* renamed from: e  reason: collision with root package name */
    public final String f14197e;

    /* renamed from: f  reason: collision with root package name */
    public final String f14198f;

    public C1130fp(String str, Integer num, String str2, String str3, String str4, String str5) {
        this.f14193a = str;
        this.f14194b = num;
        this.f14195c = str2;
        this.f14196d = str3;
        this.f14197e = str4;
        this.f14198f = str5;
    }

    public final /* bridge */ /* synthetic */ void k(Object obj) {
        Bundle bundle = ((C1384lh) obj).f15078b;
        J7.J("pn", this.f14193a, bundle);
        J7.J("dl", this.f14196d, bundle);
    }

    public final /* bridge */ /* synthetic */ void p(Object obj) {
        Bundle bundle = ((C1384lh) obj).f15077a;
        J7.J("pn", this.f14193a, bundle);
        Integer num = this.f14194b;
        if (num != null) {
            bundle.putInt("vc", num.intValue());
        }
        J7.J("vnm", this.f14195c, bundle);
        J7.J("dl", this.f14196d, bundle);
        J7.J("ins_pn", this.f14197e, bundle);
        J7.J("ini_pn", this.f14198f, bundle);
    }
}
