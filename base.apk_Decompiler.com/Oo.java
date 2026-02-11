package com.google.android.gms.internal.ads;

import android.os.Bundle;

public final class Oo implements C1612qp {

    /* renamed from: a  reason: collision with root package name */
    public final double f11253a;

    /* renamed from: b  reason: collision with root package name */
    public final boolean f11254b;

    public Oo(double d6, boolean z3) {
        this.f11253a = d6;
        this.f11254b = z3;
    }

    public final /* synthetic */ void k(Object obj) {
    }

    public final /* bridge */ /* synthetic */ void p(Object obj) {
        Bundle bundle = ((C1384lh) obj).f15077a;
        Bundle d6 = J7.d(bundle, "device");
        bundle.putBundle("device", d6);
        Bundle d7 = J7.d(d6, "battery");
        d6.putBundle("battery", d7);
        d7.putBoolean("is_charging", this.f11254b);
        d7.putDouble("battery_level", this.f11253a);
    }
}
