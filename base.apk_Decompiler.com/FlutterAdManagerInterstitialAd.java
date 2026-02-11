package io.flutter.plugins.googlemobileads;

import F1.p;
import G1.d;
import G1.e;
import G1.f;
import M1.K;
import M1.U0;
import Q1.j;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.internal.ads.C0939ba;
import com.google.android.gms.internal.ads.Q5;
import io.flutter.plugins.googlemobileads.FlutterAd;
import java.lang.ref.WeakReference;

class FlutterAdManagerInterstitialAd extends FlutterAd.FlutterOverlayAd {
    private static final String TAG = "FltGAMInterstitialAd";
    private d ad;
    private final String adUnitId;
    private final FlutterAdLoader flutterAdLoader;
    private final AdInstanceManager manager;
    private final FlutterAdManagerAdRequest request;

    public static final class DelegatingAdManagerInterstitialAdCallbacks extends e implements f {
        private final WeakReference<FlutterAdManagerInterstitialAd> delegate;

        public DelegatingAdManagerInterstitialAdCallbacks(FlutterAdManagerInterstitialAd flutterAdManagerInterstitialAd) {
            this.delegate = new WeakReference<>(flutterAdManagerInterstitialAd);
        }

        public void onAdFailedToLoad(p pVar) {
            if (this.delegate.get() != null) {
                this.delegate.get().onAdFailedToLoad(pVar);
            }
        }

        public void onAppEvent(String str, String str2) {
            if (this.delegate.get() != null) {
                this.delegate.get().onAppEvent(str, str2);
            }
        }

        public void onAdLoaded(d dVar) {
            if (this.delegate.get() != null) {
                this.delegate.get().onAdLoaded(dVar);
            }
        }
    }

    public FlutterAdManagerInterstitialAd(int i6, AdInstanceManager adInstanceManager, String str, FlutterAdManagerAdRequest flutterAdManagerAdRequest, FlutterAdLoader flutterAdLoader2) {
        super(i6);
        this.manager = adInstanceManager;
        this.adUnitId = str;
        this.request = flutterAdManagerAdRequest;
        this.flutterAdLoader = flutterAdLoader2;
    }

    public void dispose() {
        this.ad = null;
    }

    public void load() {
        FlutterAdLoader flutterAdLoader2 = this.flutterAdLoader;
        String str = this.adUnitId;
        flutterAdLoader2.loadAdManagerInterstitial(str, this.request.asAdManagerAdRequest(str), new DelegatingAdManagerInterstitialAdCallbacks(this));
    }

    public void onAdFailedToLoad(p pVar) {
        this.manager.onAdFailedToLoad(this.adId, new FlutterAd.FlutterLoadAdError(pVar));
    }

    public void onAdLoaded(d dVar) {
        this.ad = dVar;
        DelegatingAdManagerInterstitialAdCallbacks delegatingAdManagerInterstitialAdCallbacks = new DelegatingAdManagerInterstitialAdCallbacks(this);
        C0939ba baVar = (C0939ba) dVar;
        baVar.getClass();
        try {
            K k5 = baVar.f13448c;
            if (k5 != null) {
                k5.z1(new Q5(delegatingAdManagerInterstitialAdCallbacks));
            }
        } catch (RemoteException e4) {
            j.k("#007 Could not call remote method.", e4);
        }
        FlutterPaidEventListener flutterPaidEventListener = new FlutterPaidEventListener(this.manager, this);
        baVar.getClass();
        try {
            K k6 = baVar.f13448c;
            if (k6 != null) {
                k6.j3(new U0(flutterPaidEventListener));
            }
        } catch (RemoteException e6) {
            j.k("#007 Could not call remote method.", e6);
        }
        this.manager.onAdLoaded(this.adId, dVar.a());
    }

    public void onAppEvent(String str, String str2) {
        this.manager.onAppEvent(this.adId, str, str2);
    }

    public void setImmersiveMode(boolean z3) {
        d dVar = this.ad;
        if (dVar == null) {
            Log.e(TAG, "The interstitial wasn't loaded yet.");
        } else {
            dVar.d(z3);
        }
    }

    public void show() {
        if (this.ad == null) {
            Log.e(TAG, "The interstitial wasn't loaded yet.");
        } else if (this.manager.getActivity() == null) {
            Log.e(TAG, "Tried to show interstitial before activity was bound to the plugin.");
        } else {
            this.ad.c(new FlutterFullScreenContentCallback(this.manager, this.adId));
            this.ad.e(this.manager.getActivity());
        }
    }
}
