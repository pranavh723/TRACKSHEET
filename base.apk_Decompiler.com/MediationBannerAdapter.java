package com.google.android.gms.ads.mediation;

import F1.j;
import S1.d;
import S1.e;
import S1.h;
import android.content.Context;
import android.os.Bundle;
import android.view.View;

@Deprecated
public interface MediationBannerAdapter extends e {
    View getBannerView();

    /* synthetic */ void onDestroy();

    /* synthetic */ void onPause();

    /* synthetic */ void onResume();

    void requestBannerAd(Context context, h hVar, Bundle bundle, j jVar, d dVar, Bundle bundle2);
}
