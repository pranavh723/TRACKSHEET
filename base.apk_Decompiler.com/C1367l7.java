package com.google.android.gms.internal.ads;

/* renamed from: com.google.android.gms.internal.ads.l7  reason: case insensitive filesystem */
public enum C1367l7 implements AB {
    AD_FORMAT_TYPE_UNSPECIFIED(0),
    BANNER(1),
    INTERSTITIAL(2),
    NATIVE_EXPRESS(3),
    NATIVE_CONTENT(4),
    NATIVE_APP_INSTALL(5),
    NATIVE_CUSTOM_TEMPLATE(6),
    DFP_BANNER(7),
    DFP_INTERSTITIAL(8),
    REWARD_BASED_VIDEO_AD(9),
    BANNER_SEARCH_ADS(10);
    

    /* renamed from: r  reason: collision with root package name */
    public final int f14983r;

    /* access modifiers changed from: public */
    C1367l7(int i6) {
        this.f14983r = i6;
    }

    public final String toString() {
        return Integer.toString(this.f14983r);
    }
}
