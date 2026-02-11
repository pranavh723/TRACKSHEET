package com.google.android.gms.ads.mediation;

import S1.e;
import S1.l;
import S1.n;
import android.content.Context;
import android.os.Bundle;

@Deprecated
public interface MediationNativeAdapter extends e {
    /* synthetic */ void onDestroy();

    /* synthetic */ void onPause();

    /* synthetic */ void onResume();

    void requestNativeAd(Context context, l lVar, Bundle bundle, n nVar, Bundle bundle2);
}
