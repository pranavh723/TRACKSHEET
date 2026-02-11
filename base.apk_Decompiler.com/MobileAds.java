package com.google.android.gms.ads;

import M1.I0;
import Q1.j;
import android.os.RemoteException;
import i2.y;

public class MobileAds {
    private static void setPlugin(String str) {
        boolean z3;
        I0 e4 = I0.e();
        synchronized (e4.f2897e) {
            if (e4.f2898f != null) {
                z3 = true;
            } else {
                z3 = false;
            }
            y.j("MobileAds.initialize() must be called prior to setting the plugin.", z3);
            try {
                e4.f2898f.y0(str);
            } catch (RemoteException e6) {
                j.g("Unable to set plugin.", e6);
            }
        }
    }
}
