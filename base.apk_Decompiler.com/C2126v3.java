package com.google.android.gms.internal.measurement;

import H2.h;

/* renamed from: com.google.android.gms.internal.measurement.v3  reason: case insensitive filesystem */
public final class C2126v3 implements C2121u3 {

    /* renamed from: a  reason: collision with root package name */
    public static final Q1 f18553a;

    /* renamed from: b  reason: collision with root package name */
    public static final Q1 f18554b;

    /* renamed from: c  reason: collision with root package name */
    public static final Q1 f18555c;

    static {
        h hVar = new h(P1.a(), true, true);
        hVar.e("measurement.service.audience.fix_skip_audience_with_failed_filters", true);
        f18553a = hVar.e("measurement.audience.refresh_event_count_filters_timestamp", false);
        f18554b = hVar.e("measurement.audience.use_bundle_end_timestamp_for_non_sequence_property_filters", false);
        f18555c = hVar.e("measurement.audience.use_bundle_timestamp_for_event_count_filters", false);
    }
}
