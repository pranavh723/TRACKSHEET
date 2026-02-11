package com.google.android.gms.internal.measurement;

import H2.h;

public final class c4 implements b4 {

    /* renamed from: a  reason: collision with root package name */
    public static final Q1 f18339a;

    static {
        h hVar = new h(P1.a(), true, true);
        f18339a = hVar.e("measurement.client.sessions.enable_fix_background_engagement", false);
        hVar.e("measurement.client.sessions.enable_pause_engagement_in_background", true);
        hVar.d("measurement.id.client.sessions.enable_fix_background_engagement", 0);
    }
}
