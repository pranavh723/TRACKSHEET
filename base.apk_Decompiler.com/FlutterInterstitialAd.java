package io.flutter.plugins.googlemobileads;

import F1.p;
import M1.K;
import M1.U0;
import Q1.j;
import R1.a;
import R1.b;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.internal.ads.C0939ba;
import io.flutter.plugins.googlemobileads.FlutterAd;
import java.lang.ref.WeakReference;

class FlutterInterstitialAd extends FlutterAd.FlutterOverlayAd {
    private static final String TAG = "FlutterInterstitialAd";
    private a ad;
    private final String adUnitId;
    private final FlutterAdLoader flutterAdLoader;
    private final AdInstanceManager manager;
    private final FlutterAdRequest request;

    public static final class DelegatingInterstitialAdLoadCallback extends b {
        private final WeakReference<FlutterInterstitialAd> delegate;

        public DelegatingInterstitialAdLoadCallback(FlutterInterstitialAd flutterInterstitialAd) {
            this.delegate = new WeakReference<>(flutterInterstitialAd);
        }

        public void onAdFailedToLoad(p pVar) {
            if (this.delegate.get() != null) {
                this.delegate.get().onAdFailedToLoad(pVar);
            }
        }

        public void onAdLoaded(a aVar) {
            if (this.delegate.get() != null) {
                this.delegate.get().onAdLoaded(aVar);
            }
        }
    }

    public FlutterInterstitialAd(int i6, AdInstanceManager adInstanceManager, String str, FlutterAdRequest flutterAdRequest, FlutterAdLoader flutterAdLoader2) {
        super(i6);
        this.manager = adInstanceManager;
        this.adUnitId = str;
        this.request = flutterAdRequest;
        this.flutterAdLoader = flutterAdLoader2;
    }

    public void dispose() {
        this.ad = null;
    }

    public void load() {
        String str;
        FlutterAdRequest flutterAdRequest;
        if (this.manager != null && (str = this.adUnitId) != null && (flutterAdRequest = this.request) != null) {
            this.flutterAdLoader.loadInterstitial(str, flutterAdRequest.asAdRequest(str), new DelegatingInterstitialAdLoadCallback(this));
        }
    }

    public void onAdFailedToLoad(p pVar) {
        this.manager.onAdFailedToLoad(this.adId, new FlutterAd.FlutterLoadAdError(pVar));
    }

    public void onAdLoaded(a aVar) {
        this.ad = aVar;
        FlutterPaidEventListener flutterPaidEventListener = new FlutterPaidEventListener(this.manager, this);
        C0939ba baVar = (C0939ba) aVar;
        baVar.getClass();
        try {
            K k5 = baVar.f13448c;
            if (k5 != null) {
                k5.j3(new U0(flutterPaidEventListener));
            }
        } catch (RemoteException e4) {
            j.k("#007 Could not call remote method.", e4);
        }
        this.manager.onAdLoaded(this.adId, aVar.a());
    }

    public void setImmersiveMode(boolean z3) {
        a aVar = this.ad;
        if (aVar == null) {
            Log.e(TAG, "Error setting immersive mode in interstitial ad - the interstitial ad wasn't loaded yet.");
        } else {
            aVar.d(z3);
        }
    }

    public void show() {
        if (this.ad == null) {
            Log.e(TAG, "Error showing interstitial - the interstitial ad wasn't loaded yet.");
        } else if (this.manager.getActivity() == null) {
            Log.e(TAG, "Tried to show interstitial before activity was bound to the plugin.");
        } else {
            this.ad.c(new FlutterFullScreenContentCallback(this.manager, this.adId));
            this.ad.e(this.manager.getActivity());
        }
    }
}
