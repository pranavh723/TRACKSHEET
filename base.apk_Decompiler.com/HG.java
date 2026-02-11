package com.google.android.gms.internal.ads;

import android.media.Spatializer;
import android.media.Spatializer$OnSpatializerStateChangedListener;

public final class HG implements Spatializer$OnSpatializerStateChangedListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ MG f10177a;

    public HG(MG mg) {
        this.f10177a = mg;
    }

    public final void onSpatializerAvailableChanged(Spatializer spatializer, boolean z3) {
        this.f10177a.e();
    }

    public final void onSpatializerEnabledChanged(Spatializer spatializer, boolean z3) {
        this.f10177a.e();
    }
}
