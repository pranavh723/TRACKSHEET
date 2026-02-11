package com.google.android.gms.internal.ads;

import android.telephony.TelephonyCallback;
import android.telephony.TelephonyDisplayInfo;

public final class Pl extends TelephonyCallback implements TelephonyCallback.DisplayInfoListener {

    /* renamed from: a  reason: collision with root package name */
    public final Jm f11407a;

    public Pl(Jm jm) {
        this.f11407a = jm;
    }

    public final void onDisplayInfoChanged(TelephonyDisplayInfo telephonyDisplayInfo) {
        boolean z3;
        int b6 = telephonyDisplayInfo.getOverrideNetworkType();
        int i6 = 5;
        if (b6 == 3 || b6 == 4 || b6 == 5) {
            z3 = true;
        } else {
            z3 = false;
        }
        Jm jm = this.f11407a;
        if (true == z3) {
            i6 = 10;
        }
        jm.c(i6);
    }
}
