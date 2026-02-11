package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.text.TextUtils;

/* renamed from: com.google.android.gms.internal.ads.wp  reason: case insensitive filesystem */
public final class C1875wp implements C1612qp {

    /* renamed from: a  reason: collision with root package name */
    public final String f17428a;

    /* renamed from: b  reason: collision with root package name */
    public final int f17429b;

    /* renamed from: c  reason: collision with root package name */
    public final int f17430c;

    /* renamed from: d  reason: collision with root package name */
    public final int f17431d;

    /* renamed from: e  reason: collision with root package name */
    public final boolean f17432e;

    /* renamed from: f  reason: collision with root package name */
    public final int f17433f;

    public C1875wp(String str, int i6, int i7, int i8, boolean z3, int i9) {
        this.f17428a = str;
        this.f17429b = i6;
        this.f17430c = i7;
        this.f17431d = i8;
        this.f17432e = z3;
        this.f17433f = i9;
    }

    public final /* synthetic */ void k(Object obj) {
    }

    public final /* bridge */ /* synthetic */ void p(Object obj) {
        Bundle bundle = ((C1384lh) obj).f15077a;
        String str = this.f17428a;
        boolean z3 = true;
        J7.Y(bundle, "carrier", str, !TextUtils.isEmpty(str));
        int i6 = this.f17429b;
        if (i6 == -2) {
            z3 = false;
        }
        J7.V(bundle, "cnt", i6, z3);
        bundle.putInt("gnt", this.f17430c);
        bundle.putInt("pt", this.f17431d);
        Bundle d6 = J7.d(bundle, "device");
        bundle.putBundle("device", d6);
        Bundle d7 = J7.d(d6, "network");
        d6.putBundle("network", d7);
        d7.putInt("active_network_state", this.f17433f);
        d7.putBoolean("active_network_metered", this.f17432e);
    }
}
