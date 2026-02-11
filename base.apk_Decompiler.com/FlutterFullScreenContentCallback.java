package io.flutter.plugins.googlemobileads;

import F1.C0117b;
import F1.o;

class FlutterFullScreenContentCallback extends o {
    protected final int adId;
    protected final AdInstanceManager manager;

    public FlutterFullScreenContentCallback(AdInstanceManager adInstanceManager, int i6) {
        this.manager = adInstanceManager;
        this.adId = i6;
    }

    public void onAdClicked() {
        this.manager.onAdClicked(this.adId);
    }

    public void onAdDismissedFullScreenContent() {
        this.manager.onAdDismissedFullScreenContent(this.adId);
    }

    public void onAdFailedToShowFullScreenContent(C0117b bVar) {
        this.manager.onFailedToShowFullScreenContent(this.adId, bVar);
    }

    public void onAdImpression() {
        this.manager.onAdImpression(this.adId);
    }

    public void onAdShowedFullScreenContent() {
        this.manager.onAdShowedFullScreenContent(this.adId);
    }
}
