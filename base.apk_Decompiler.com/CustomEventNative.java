package com.google.android.gms.ads.mediation.customevent;

import S1.n;
import T1.a;
import T1.d;
import android.content.Context;
import android.os.Bundle;

@Deprecated
public interface CustomEventNative extends a {
    /* synthetic */ void onDestroy();

    /* synthetic */ void onPause();

    /* synthetic */ void onResume();

    void requestNativeAd(Context context, d dVar, String str, n nVar, Bundle bundle);
}
