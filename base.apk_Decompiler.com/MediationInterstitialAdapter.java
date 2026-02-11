package com.google.android.gms.ads.mediation;

import S1.d;
import S1.e;
import S1.j;
import android.content.Context;
import android.os.Bundle;

@Deprecated
public interface MediationInterstitialAdapter extends e {
    /* synthetic */ void onDestroy();

    /* synthetic */ void onPause();

    /* synthetic */ void onResume();

    void requestInterstitialAd(Context context, j jVar, Bundle bundle, d dVar, Bundle bundle2);

    void showInterstitial();
}
