package com.google.android.gms.internal.ads;

public enum A6 implements AB {
    AD_INITIATER_UNSPECIFIED(0),
    BANNER(1),
    DFP_BANNER(2),
    INTERSTITIAL(3),
    DFP_INTERSTITIAL(4),
    NATIVE_EXPRESS(5),
    AD_LOADER(6),
    REWARD_BASED_VIDEO_AD(7),
    BANNER_SEARCH_ADS(8),
    GOOGLE_MOBILE_ADS_SDK_ADAPTER(9),
    APP_OPEN(10),
    REWARDED_INTERSTITIAL(11);
    

    /* renamed from: r  reason: collision with root package name */
    public final int f8729r;

    /* access modifiers changed from: public */
    A6(int i6) {
        this.f8729r = i6;
    }

    public final String toString() {
        return Integer.toString(this.f8729r);
    }
}
