package io.flutter.plugins.googlemobileads;

import F1.p;
import F1.t;
import F1.w;
import M1.C0165t0;
import M1.T0;
import M1.U0;
import Q1.j;
import Z1.f;
import a2.a;
import a2.b;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.internal.ads.C0709Cc;
import com.google.android.gms.internal.ads.C0730Fc;
import com.google.android.gms.internal.ads.C0807Qc;
import com.google.android.gms.internal.ads.C0828Tc;
import com.google.android.gms.internal.ads.C1747tt;
import io.flutter.plugins.googlemobileads.FlutterAd;
import io.flutter.plugins.googlemobileads.FlutterRewardedAd;
import java.lang.ref.WeakReference;

class FlutterRewardedInterstitialAd extends FlutterAd.FlutterOverlayAd {
    private static final String TAG = "FlutterRIAd";
    private final FlutterAdManagerAdRequest adManagerRequest;
    private final String adUnitId;
    private final FlutterAdLoader flutterAdLoader;
    private final AdInstanceManager manager;
    private final FlutterAdRequest request;
    a rewardedInterstitialAd;

    public static final class DelegatingRewardedCallback extends b implements Z1.a, t {
        private final WeakReference<FlutterRewardedInterstitialAd> delegate;

        public DelegatingRewardedCallback(FlutterRewardedInterstitialAd flutterRewardedInterstitialAd) {
            this.delegate = new WeakReference<>(flutterRewardedInterstitialAd);
        }

        public void onAdFailedToLoad(p pVar) {
            if (this.delegate.get() != null) {
                this.delegate.get().onAdFailedToLoad(pVar);
            }
        }

        public void onAdMetadataChanged() {
            if (this.delegate.get() != null) {
                this.delegate.get().onAdMetadataChanged();
            }
        }

        public void onUserEarnedReward(Z1.b bVar) {
            if (this.delegate.get() != null) {
                this.delegate.get().onUserEarnedReward(bVar);
            }
        }

        public void onAdLoaded(a aVar) {
            if (this.delegate.get() != null) {
                this.delegate.get().onAdLoaded(aVar);
            }
        }
    }

    public FlutterRewardedInterstitialAd(int i6, AdInstanceManager adInstanceManager, String str, FlutterAdRequest flutterAdRequest, FlutterAdLoader flutterAdLoader2) {
        super(i6);
        this.manager = adInstanceManager;
        this.adUnitId = str;
        this.request = flutterAdRequest;
        this.adManagerRequest = null;
        this.flutterAdLoader = flutterAdLoader2;
    }

    public void dispose() {
        this.rewardedInterstitialAd = null;
    }

    public void load() {
        DelegatingRewardedCallback delegatingRewardedCallback = new DelegatingRewardedCallback(this);
        FlutterAdRequest flutterAdRequest = this.request;
        if (flutterAdRequest != null) {
            FlutterAdLoader flutterAdLoader2 = this.flutterAdLoader;
            String str = this.adUnitId;
            flutterAdLoader2.loadRewardedInterstitial(str, flutterAdRequest.asAdRequest(str), delegatingRewardedCallback);
            return;
        }
        FlutterAdManagerAdRequest flutterAdManagerAdRequest = this.adManagerRequest;
        if (flutterAdManagerAdRequest != null) {
            FlutterAdLoader flutterAdLoader3 = this.flutterAdLoader;
            String str2 = this.adUnitId;
            flutterAdLoader3.loadAdManagerRewardedInterstitial(str2, flutterAdManagerAdRequest.asAdManagerAdRequest(str2), delegatingRewardedCallback);
            return;
        }
        Log.e(TAG, "A null or invalid ad request was provided.");
    }

    public void onAdFailedToLoad(p pVar) {
        this.manager.onAdFailedToLoad(this.adId, new FlutterAd.FlutterLoadAdError(pVar));
    }

    public void onAdLoaded(a aVar) {
        this.rewardedInterstitialAd = aVar;
        FlutterPaidEventListener flutterPaidEventListener = new FlutterPaidEventListener(this.manager, this);
        C0828Tc tc = (C0828Tc) aVar;
        tc.getClass();
        try {
            C0730Fc fc = tc.f11967a;
            if (fc != null) {
                fc.a1(new U0(flutterPaidEventListener));
            }
        } catch (RemoteException e4) {
            j.k("#007 Could not call remote method.", e4);
        }
        AdInstanceManager adInstanceManager = this.manager;
        int i6 = this.adId;
        tc.getClass();
        C0165t0 t0Var = null;
        try {
            C0730Fc fc2 = tc.f11967a;
            if (fc2 != null) {
                t0Var = fc2.j();
            }
        } catch (RemoteException e6) {
            j.k("#007 Could not call remote method.", e6);
        }
        adInstanceManager.onAdLoaded(i6, new w(t0Var));
    }

    public void onAdMetadataChanged() {
        this.manager.onAdMetadataChanged(this.adId);
    }

    public void onUserEarnedReward(Z1.b bVar) {
        AdInstanceManager adInstanceManager = this.manager;
        int i6 = this.adId;
        C1747tt ttVar = (C1747tt) bVar;
        C0709Cc cc = (C0709Cc) ttVar.f16815s;
        int i7 = 0;
        if (cc != null) {
            try {
                i7 = cc.b();
            } catch (RemoteException e4) {
                j.j("Could not forward getAmount to RewardItem", e4);
            }
        }
        Integer valueOf = Integer.valueOf(i7);
        String str = null;
        C0709Cc cc2 = (C0709Cc) ttVar.f16815s;
        if (cc2 != null) {
            try {
                str = cc2.c();
            } catch (RemoteException e6) {
                j.j("Could not forward getType to RewardItem", e6);
            }
        }
        adInstanceManager.onRewardedAdUserEarnedReward(i6, new FlutterRewardedAd.FlutterRewardItem(valueOf, str));
    }

    public void setImmersiveMode(boolean z3) {
        a aVar = this.rewardedInterstitialAd;
        if (aVar == null) {
            Log.e(TAG, "Error setting immersive mode in rewarded interstitial ad - the rewarded interstitial ad wasn't loaded yet.");
            return;
        }
        try {
            C0730Fc fc = ((C0828Tc) aVar).f11967a;
            if (fc != null) {
                fc.G0(z3);
            }
        } catch (RemoteException e4) {
            j.k("#007 Could not call remote method.", e4);
        }
    }

    public void setServerSideVerificationOptions(FlutterServerSideVerificationOptions flutterServerSideVerificationOptions) {
        a aVar = this.rewardedInterstitialAd;
        if (aVar != null) {
            f asServerSideVerificationOptions = flutterServerSideVerificationOptions.asServerSideVerificationOptions();
            try {
                C0730Fc fc = ((C0828Tc) aVar).f11967a;
                if (fc != null) {
                    fc.D1(new C0807Qc(asServerSideVerificationOptions.f7117a, asServerSideVerificationOptions.f7118b));
                }
            } catch (RemoteException e4) {
                j.k("#007 Could not call remote method.", e4);
            }
        } else {
            Log.e(TAG, "RewardedInterstitialAd is null in setServerSideVerificationOptions");
        }
    }

    public void show() {
        if (this.rewardedInterstitialAd == null) {
            Log.e(TAG, "Error showing rewarded interstitial - the rewarded interstitial ad wasn't loaded yet.");
        } else if (this.manager.getActivity() == null) {
            Log.e(TAG, "Tried to show rewarded interstitial ad before activity was bound to the plugin.");
        } else {
            ((C0828Tc) this.rewardedInterstitialAd).f11969c.f11832r = new FlutterFullScreenContentCallback(this.manager, this.adId);
            a aVar = this.rewardedInterstitialAd;
            DelegatingRewardedCallback delegatingRewardedCallback = new DelegatingRewardedCallback(this);
            C0828Tc tc = (C0828Tc) aVar;
            tc.getClass();
            try {
                C0730Fc fc = tc.f11967a;
                if (fc != null) {
                    fc.R0(new T0(delegatingRewardedCallback));
                }
            } catch (RemoteException e4) {
                j.k("#007 Could not call remote method.", e4);
            }
            this.rewardedInterstitialAd.b(this.manager.getActivity(), new DelegatingRewardedCallback(this));
        }
    }

    public FlutterRewardedInterstitialAd(int i6, AdInstanceManager adInstanceManager, String str, FlutterAdManagerAdRequest flutterAdManagerAdRequest, FlutterAdLoader flutterAdLoader2) {
        super(i6);
        this.manager = adInstanceManager;
        this.adUnitId = str;
        this.adManagerRequest = flutterAdManagerAdRequest;
        this.request = null;
        this.flutterAdLoader = flutterAdLoader2;
    }
}
