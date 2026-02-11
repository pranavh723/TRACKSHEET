package com.google.android.gms.ads.mediation.customevent;

import S1.d;
import T1.a;
import T1.c;
import android.content.Context;
import android.os.Bundle;

@Deprecated
public interface CustomEventInterstitial extends a {
    /* synthetic */ void onDestroy();

    /* synthetic */ void onPause();

    /* synthetic */ void onResume();

    void requestInterstitialAd(Context context, c cVar, String str, d dVar, Bundle bundle);

    void showInterstitial();
}
