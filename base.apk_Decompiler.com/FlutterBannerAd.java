package io.flutter.plugins.googlemobileads;

import F1.l;
import io.flutter.plugin.platform.PlatformView;
import io.flutter.util.Preconditions;

class FlutterBannerAd extends FlutterAd implements FlutterAdLoadedListener {
    private final String adUnitId;
    private l adView;
    private final BannerAdCreator bannerAdCreator;
    private final AdInstanceManager manager;
    private final FlutterAdRequest request;
    private final FlutterAdSize size;

    public FlutterBannerAd(int i6, AdInstanceManager adInstanceManager, String str, FlutterAdRequest flutterAdRequest, FlutterAdSize flutterAdSize, BannerAdCreator bannerAdCreator2) {
        super(i6);
        Preconditions.checkNotNull(adInstanceManager);
        Preconditions.checkNotNull(str);
        Preconditions.checkNotNull(flutterAdRequest);
        Preconditions.checkNotNull(flutterAdSize);
        this.manager = adInstanceManager;
        this.adUnitId = str;
        this.request = flutterAdRequest;
        this.size = flutterAdSize;
        this.bannerAdCreator = bannerAdCreator2;
    }

    public void dispose() {
        l lVar = this.adView;
        if (lVar != null) {
            lVar.a();
            this.adView = null;
        }
    }

    public FlutterAdSize getAdSize() {
        l lVar = this.adView;
        if (lVar == null || lVar.getAdSize() == null) {
            return null;
        }
        return new FlutterAdSize(this.adView.getAdSize());
    }

    public PlatformView getPlatformView() {
        l lVar = this.adView;
        if (lVar == null) {
            return null;
        }
        return new FlutterPlatformView(lVar);
    }

    public void load() {
        l createAdView = this.bannerAdCreator.createAdView();
        this.adView = createAdView;
        createAdView.setAdUnitId(this.adUnitId);
        this.adView.setAdSize(this.size.getAdSize());
        this.adView.setOnPaidEventListener(new FlutterPaidEventListener(this.manager, this));
        this.adView.setAdListener(new FlutterBannerAdListener(this.adId, this.manager, this));
        this.adView.b(this.request.asAdRequest(this.adUnitId));
    }

    public void onAdLoaded() {
        l lVar = this.adView;
        if (lVar != null) {
            this.manager.onAdLoaded(this.adId, lVar.getResponseInfo());
        }
    }
}
