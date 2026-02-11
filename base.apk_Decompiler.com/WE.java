package com.google.android.gms.internal.ads;

import android.media.AudioRouting;

public final /* synthetic */ class WE implements AudioRouting.OnRoutingChangedListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ C1663rx f12526a;

    public /* synthetic */ WE(C1663rx rxVar) {
        this.f12526a = rxVar;
    }

    public final void onRoutingChanged(AudioRouting audioRouting) {
        C1663rx rxVar = this.f12526a;
        if (((WE) rxVar.f16343s) != null && audioRouting.getRoutedDevice() != null) {
            ((C0862Yb) rxVar.f16342r).h(audioRouting.getRoutedDevice());
        }
    }
}
