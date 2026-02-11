package com.google.android.gms.internal.measurement;

import H2.h;

public final class N3 implements M3 {

    /* renamed from: a  reason: collision with root package name */
    public static final Q1 f18191a;

    /* renamed from: b  reason: collision with root package name */
    public static final Q1 f18192b;

    /* renamed from: c  reason: collision with root package name */
    public static final Q1 f18193c;

    /* renamed from: d  reason: collision with root package name */
    public static final Q1 f18194d;

    /* renamed from: e  reason: collision with root package name */
    public static final Q1 f18195e;

    /* renamed from: f  reason: collision with root package name */
    public static final Q1 f18196f;

    static {
        h hVar = new h(P1.a(), true, true);
        f18191a = hVar.e("measurement.test.boolean_flag", false);
        f18192b = hVar.d("measurement.test.cached_long_flag", -1);
        Double valueOf = Double.valueOf(-3.0d);
        Object obj = Q1.f18208g;
        f18193c = new Q1(hVar, "measurement.test.double_flag", valueOf, 2);
        f18194d = hVar.d("measurement.test.int_flag", -2);
        f18195e = hVar.d("measurement.test.long_flag", -1);
        f18196f = hVar.f("measurement.test.string_flag", "---");
    }
}
