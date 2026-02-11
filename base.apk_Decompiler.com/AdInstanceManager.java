package io.flutter.plugins.googlemobileads;

import F1.C0117b;
import F1.w;
import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import io.flutter.plugin.common.MethodChannel;
import io.flutter.plugins.firebase.analytics.Constants;
import io.flutter.plugins.googlemobileads.FlutterAd;
import io.flutter.plugins.googlemobileads.FlutterRewardedAd;
import java.util.HashMap;
import java.util.Map;

class AdInstanceManager {
    private Activity activity;
    private final Map<Integer, FlutterAd> ads = new HashMap();
    /* access modifiers changed from: private */
    public final MethodChannel channel;

    public AdInstanceManager(MethodChannel methodChannel) {
        this.channel = methodChannel;
    }

    private void invokeOnAdEvent(final Map<Object, Object> map) {
        new Handler(Looper.getMainLooper()).post(new Runnable() {
            public void run() {
                AdInstanceManager.this.channel.invokeMethod("onAdEvent", map);
            }
        });
    }

    public FlutterAd adForId(int i6) {
        return this.ads.get(Integer.valueOf(i6));
    }

    public Integer adIdFor(FlutterAd flutterAd) {
        for (Integer next : this.ads.keySet()) {
            if (this.ads.get(next) == flutterAd) {
                return next;
            }
        }
        return null;
    }

    public void disposeAd(int i6) {
        if (this.ads.containsKey(Integer.valueOf(i6))) {
            FlutterAd flutterAd = this.ads.get(Integer.valueOf(i6));
            if (flutterAd != null) {
                flutterAd.dispose();
            }
            this.ads.remove(Integer.valueOf(i6));
        }
    }

    public void disposeAllAds() {
        for (Map.Entry next : this.ads.entrySet()) {
            if (next.getValue() != null) {
                ((FlutterAd) next.getValue()).dispose();
            }
        }
        this.ads.clear();
    }

    public Activity getActivity() {
        return this.activity;
    }

    public void onAdClicked(int i6) {
        HashMap hashMap = new HashMap();
        hashMap.put("adId", Integer.valueOf(i6));
        hashMap.put(Constants.EVENT_NAME, "onAdClicked");
        invokeOnAdEvent(hashMap);
    }

    public void onAdClosed(int i6) {
        HashMap hashMap = new HashMap();
        hashMap.put("adId", Integer.valueOf(i6));
        hashMap.put(Constants.EVENT_NAME, "onAdClosed");
        invokeOnAdEvent(hashMap);
    }

    public void onAdDismissedFullScreenContent(int i6) {
        HashMap hashMap = new HashMap();
        hashMap.put("adId", Integer.valueOf(i6));
        hashMap.put(Constants.EVENT_NAME, "onAdDismissedFullScreenContent");
        invokeOnAdEvent(hashMap);
    }

    public void onAdFailedToLoad(int i6, FlutterAd.FlutterLoadAdError flutterLoadAdError) {
        HashMap hashMap = new HashMap();
        hashMap.put("adId", Integer.valueOf(i6));
        hashMap.put(Constants.EVENT_NAME, "onAdFailedToLoad");
        hashMap.put("loadAdError", flutterLoadAdError);
        invokeOnAdEvent(hashMap);
    }

    public void onAdImpression(int i6) {
        HashMap hashMap = new HashMap();
        hashMap.put("adId", Integer.valueOf(i6));
        hashMap.put(Constants.EVENT_NAME, "onAdImpression");
        invokeOnAdEvent(hashMap);
    }

    public void onAdLoaded(int i6, w wVar) {
        FlutterAd.FlutterResponseInfo flutterResponseInfo;
        HashMap hashMap = new HashMap();
        hashMap.put("adId", Integer.valueOf(i6));
        hashMap.put(Constants.EVENT_NAME, "onAdLoaded");
        if (wVar == null) {
            flutterResponseInfo = null;
        } else {
            flutterResponseInfo = new FlutterAd.FlutterResponseInfo(wVar);
        }
        hashMap.put("responseInfo", flutterResponseInfo);
        invokeOnAdEvent(hashMap);
    }

    public void onAdMetadataChanged(int i6) {
        HashMap hashMap = new HashMap();
        hashMap.put("adId", Integer.valueOf(i6));
        hashMap.put(Constants.EVENT_NAME, "onAdMetadataChanged");
        invokeOnAdEvent(hashMap);
    }

    public void onAdOpened(int i6) {
        HashMap hashMap = new HashMap();
        hashMap.put("adId", Integer.valueOf(i6));
        hashMap.put(Constants.EVENT_NAME, "onAdOpened");
        invokeOnAdEvent(hashMap);
    }

    public void onAdShowedFullScreenContent(int i6) {
        HashMap hashMap = new HashMap();
        hashMap.put("adId", Integer.valueOf(i6));
        hashMap.put(Constants.EVENT_NAME, "onAdShowedFullScreenContent");
        invokeOnAdEvent(hashMap);
    }

    public void onAppEvent(int i6, String str, String str2) {
        HashMap hashMap = new HashMap();
        hashMap.put("adId", Integer.valueOf(i6));
        hashMap.put(Constants.EVENT_NAME, "onAppEvent");
        hashMap.put(Constants.NAME, str);
        hashMap.put("data", str2);
        invokeOnAdEvent(hashMap);
    }

    public void onFailedToShowFullScreenContent(int i6, C0117b bVar) {
        HashMap hashMap = new HashMap();
        hashMap.put("adId", Integer.valueOf(i6));
        hashMap.put(Constants.EVENT_NAME, "onFailedToShowFullScreenContent");
        hashMap.put("error", new FlutterAd.FlutterAdError(bVar));
        invokeOnAdEvent(hashMap);
    }

    public void onFluidAdHeightChanged(int i6, int i7) {
        HashMap hashMap = new HashMap();
        hashMap.put("adId", Integer.valueOf(i6));
        hashMap.put(Constants.EVENT_NAME, "onFluidAdHeightChanged");
        hashMap.put("height", Integer.valueOf(i7));
        invokeOnAdEvent(hashMap);
    }

    public void onPaidEvent(FlutterAd flutterAd, FlutterAdValue flutterAdValue) {
        HashMap hashMap = new HashMap();
        hashMap.put("adId", adIdFor(flutterAd));
        hashMap.put(Constants.EVENT_NAME, "onPaidEvent");
        hashMap.put("valueMicros", Long.valueOf(flutterAdValue.valueMicros));
        hashMap.put("precision", Integer.valueOf(flutterAdValue.precisionType));
        hashMap.put("currencyCode", flutterAdValue.currencyCode);
        invokeOnAdEvent(hashMap);
    }

    public void onRewardedAdUserEarnedReward(int i6, FlutterRewardedAd.FlutterRewardItem flutterRewardItem) {
        HashMap hashMap = new HashMap();
        hashMap.put("adId", Integer.valueOf(i6));
        hashMap.put(Constants.EVENT_NAME, "onRewardedAdUserEarnedReward");
        hashMap.put("rewardItem", flutterRewardItem);
        invokeOnAdEvent(hashMap);
    }

    public void onRewardedInterstitialAdUserEarnedReward(int i6, FlutterRewardedAd.FlutterRewardItem flutterRewardItem) {
        HashMap hashMap = new HashMap();
        hashMap.put("adId", Integer.valueOf(i6));
        hashMap.put(Constants.EVENT_NAME, "onRewardedInterstitialAdUserEarnedReward");
        hashMap.put("rewardItem", flutterRewardItem);
        invokeOnAdEvent(hashMap);
    }

    public void setActivity(Activity activity2) {
        this.activity = activity2;
    }

    public boolean showAdWithId(int i6) {
        FlutterAd.FlutterOverlayAd flutterOverlayAd = (FlutterAd.FlutterOverlayAd) adForId(i6);
        if (flutterOverlayAd == null) {
            return false;
        }
        flutterOverlayAd.show();
        return true;
    }

    public void trackAd(FlutterAd flutterAd, int i6) {
        if (this.ads.get(Integer.valueOf(i6)) == null) {
            this.ads.put(Integer.valueOf(i6), flutterAd);
            return;
        }
        throw new IllegalArgumentException(String.format("Ad for following adId already exists: %d", new Object[]{Integer.valueOf(i6)}));
    }
}
