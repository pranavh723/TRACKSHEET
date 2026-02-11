package io.flutter.plugins.googlemobileads;

import F1.e;
import F1.p;
import io.flutter.plugins.googlemobileads.FlutterAd;

class FlutterAdListener extends e {
    protected final int adId;
    protected final AdInstanceManager manager;

    public FlutterAdListener(int i6, AdInstanceManager adInstanceManager) {
        this.adId = i6;
        this.manager = adInstanceManager;
    }

    public void onAdClicked() {
        this.manager.onAdClicked(this.adId);
    }

    public void onAdClosed() {
        this.manager.onAdClosed(this.adId);
    }

    public void onAdFailedToLoad(p pVar) {
        this.manager.onAdFailedToLoad(this.adId, new FlutterAd.FlutterLoadAdError(pVar));
    }

    public void onAdImpression() {
        this.manager.onAdImpression(this.adId);
    }

    public void onAdOpened() {
        this.manager.onAdOpened(this.adId);
    }
}
