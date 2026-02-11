package io.flutter.plugins.googlemobileads;

import V1.c;
import V1.d;

class FlutterNativeAdOptions {
    final Integer adChoicesPlacement;
    final Integer mediaAspectRatio;
    final Boolean requestCustomMuteThisAd;
    final Boolean shouldRequestMultipleImages;
    final Boolean shouldReturnUrlsForImageAssets;
    final FlutterVideoOptions videoOptions;

    public FlutterNativeAdOptions(Integer num, Integer num2, FlutterVideoOptions flutterVideoOptions, Boolean bool, Boolean bool2, Boolean bool3) {
        this.adChoicesPlacement = num;
        this.mediaAspectRatio = num2;
        this.videoOptions = flutterVideoOptions;
        this.requestCustomMuteThisAd = bool;
        this.shouldRequestMultipleImages = bool2;
        this.shouldReturnUrlsForImageAssets = bool3;
    }

    public d asNativeAdOptions() {
        c cVar = new c();
        Integer num = this.adChoicesPlacement;
        if (num != null) {
            cVar.f6099e = num.intValue();
        }
        Integer num2 = this.mediaAspectRatio;
        if (num2 != null) {
            cVar.f6096b = num2.intValue();
        }
        FlutterVideoOptions flutterVideoOptions = this.videoOptions;
        if (flutterVideoOptions != null) {
            cVar.f6098d = flutterVideoOptions.asVideoOptions();
        }
        Boolean bool = this.requestCustomMuteThisAd;
        if (bool != null) {
            cVar.f6100f = bool.booleanValue();
        }
        Boolean bool2 = this.shouldRequestMultipleImages;
        if (bool2 != null) {
            cVar.f6097c = bool2.booleanValue();
        }
        Boolean bool3 = this.shouldReturnUrlsForImageAssets;
        if (bool3 != null) {
            cVar.f6095a = bool3.booleanValue();
        }
        return new d(cVar);
    }
}
