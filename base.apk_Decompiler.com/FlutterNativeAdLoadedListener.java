package io.flutter.plugins.googlemobileads;

import V1.b;
import com.google.android.gms.ads.nativead.NativeAd;
import java.lang.ref.WeakReference;

class FlutterNativeAdLoadedListener implements b {
    private final WeakReference<FlutterNativeAd> nativeAdWeakReference;

    public FlutterNativeAdLoadedListener(FlutterNativeAd flutterNativeAd) {
        this.nativeAdWeakReference = new WeakReference<>(flutterNativeAd);
    }

    public void onNativeAdLoaded(NativeAd nativeAd) {
        if (this.nativeAdWeakReference.get() != null) {
            this.nativeAdWeakReference.get().onNativeAdLoaded(nativeAd);
        }
    }
}
