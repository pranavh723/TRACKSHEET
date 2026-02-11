package com.google.android.gms.internal.measurement;

import H2.h;

/* renamed from: com.google.android.gms.internal.measurement.j3  reason: case insensitive filesystem */
public final class C2067j3 implements C2062i3 {

    /* renamed from: a  reason: collision with root package name */
    public static final Q1 f18462a;

    /* renamed from: b  reason: collision with root package name */
    public static final Q1 f18463b;

    static {
        h hVar = new h(P1.a(), true, true);
        hVar.e("measurement.set_default_event_parameters_with_backfill.client.dev", false);
        hVar.e("measurement.set_default_event_parameters_with_backfill.service", true);
        hVar.d("measurement.id.set_default_event_parameters.fix_service_request_ordering", 0);
        f18462a = hVar.e("measurement.set_default_event_parameters.fix_app_update_logging", true);
        f18463b = hVar.e("measurement.set_default_event_parameters.fix_service_request_ordering", false);
        hVar.e("measurement.set_default_event_parameters.fix_subsequent_launches", true);
    }
}
