package com.google.android.gms.internal.measurement;

import H2.h;

/* renamed from: com.google.android.gms.internal.measurement.s3  reason: case insensitive filesystem */
public final class C2111s3 implements C2106r3 {

    /* renamed from: a  reason: collision with root package name */
    public static final Q1 f18526a;

    /* renamed from: b  reason: collision with root package name */
    public static final Q1 f18527b;

    static {
        h hVar = new h(P1.a(), true, true);
        hVar.e("measurement.collection.event_safelist", true);
        f18526a = hVar.e("measurement.service.store_null_safelist", true);
        f18527b = hVar.e("measurement.service.store_safelist", true);
    }
}
