package io.flutter.plugins.googlemobileads;

import F1.p;
import F1.t;
import F1.w;
import M1.C0165t0;
import M1.T0;
import M1.U0;
import Q1.j;
import Z1.a;
import Z1.b;
import Z1.c;
import Z1.d;
import Z1.f;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.internal.ads.C0709Cc;
import com.google.android.gms.internal.ads.C0730Fc;
import com.google.android.gms.internal.ads.C0793Oc;
import com.google.android.gms.internal.ads.C0807Qc;
import com.google.android.gms.internal.ads.C1747tt;
import io.flutter.plugins.googlemobileads.FlutterAd;
import java.lang.ref.WeakReference;

class FlutterRewardedAd extends FlutterAd.FlutterOverlayAd {
    private static final String TAG = "FlutterRewardedAd";
    private final FlutterAdManagerAdRequest adManagerRequest;
    private final String adUnitId;
    private final FlutterAdLoader flutterAdLoader;
    private final AdInstanceManager manager;
    private final FlutterAdRequest request;
    c rewardedAd;

    public static final class DelegatingRewardedCallback extends d implements a, t {
        private final WeakReference<FlutterRewardedAd> delegate;

        public DelegatingRewardedCallback(FlutterRewardedAd flutterRewardedAd) {
            this.delegate = new WeakReference<>(flutterRewardedAd);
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

        public void onUserEarnedReward(b bVar) {
            if (this.delegate.get() != null) {
                this.delegate.get().onUserEarnedReward(bVar);
            }
        }

        public void onAdLoaded(c cVar) {
            if (this.delegate.get() != null) {
                this.delegate.get().onAdLoaded(cVar);
            }
        }
    }

    public static class FlutterRewardItem {
        final Integer amount;
        final String type;

        public FlutterRewardItem(Integer num, String str) {
            this.amount = num;
            this.type = str;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof FlutterRewardItem)) {
                return false;
            }
            FlutterRewardItem flutterRewardItem = (FlutterRewardItem) obj;
            if (!this.amount.equals(flutterRewardItem.amount)) {
                return false;
            }
            return this.type.equals(flutterRewardItem.type);
        }

        public int hashCode() {
            return this.type.hashCode() + (this.amount.hashCode() * 31);
        }
    }

    public FlutterRewardedAd(int i6, AdInstanceManager adInstanceManager, String str, FlutterAdRequest flutterAdRequest, FlutterAdLoader flutterAdLoader2) {
        super(i6);
        this.manager = adInstanceManager;
        this.adUnitId = str;
        this.request = flutterAdRequest;
        this.adManagerRequest = null;
        this.flutterAdLoader = flutterAdLoader2;
    }

    public void dispose() {
        this.rewardedAd = null;
    }

    public void load() {
        DelegatingRewardedCallback delegatingRewardedCallback = new DelegatingRewardedCallback(this);
        FlutterAdRequest flutterAdRequest = this.request;
        if (flutterAdRequest != null) {
            FlutterAdLoader flutterAdLoader2 = this.flutterAdLoader;
            String str = this.adUnitId;
            flutterAdLoader2.loadRewarded(str, flutterAdRequest.asAdRequest(str), delegatingRewardedCallback);
            return;
        }
        FlutterAdManagerAdRequest flutterAdManagerAdRequest = this.adManagerRequest;
        if (flutterAdManagerAdRequest != null) {
            FlutterAdLoader flutterAdLoader3 = this.flutterAdLoader;
            String str2 = this.adUnitId;
            flutterAdLoader3.loadAdManagerRewarded(str2, flutterAdManagerAdRequest.asAdManagerAdRequest(str2), delegatingRewardedCallback);
            return;
        }
        Log.e(TAG, "A null or invalid ad request was provided.");
    }

    public void onAdFailedToLoad(p pVar) {
        this.manager.onAdFailedToLoad(this.adId, new FlutterAd.FlutterLoadAdError(pVar));
    }

    public void onAdLoaded(c cVar) {
        this.rewardedAd = cVar;
        FlutterPaidEventListener flutterPaidEventListener = new FlutterPaidEventListener(this.manager, this);
        C0793Oc oc = (C0793Oc) cVar;
        oc.getClass();
        try {
            C0730Fc fc = oc.f11210a;
            if (fc != null) {
                fc.a1(new U0(flutterPaidEventListener));
            }
        } catch (RemoteException e4) {
            j.k("#007 Could not call remote method.", e4);
        }
        AdInstanceManager adInstanceManager = this.manager;
        int i6 = this.adId;
        oc.getClass();
        C0165t0 t0Var = null;
        try {
            C0730Fc fc2 = oc.f11210a;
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

    public void onUserEarnedReward(b bVar) {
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
        adInstanceManager.onRewardedAdUserEarnedReward(i6, new FlutterRewardItem(valueOf, str));
    }

    public void setImmersiveMode(boolean z3) {
        c cVar = this.rewardedAd;
        if (cVar == null) {
            Log.e(TAG, "Error setting immersive mode in rewarded ad - the rewarded ad wasn't loaded yet.");
            return;
        }
        try {
            C0730Fc fc = ((C0793Oc) cVar).f11210a;
            if (fc != null) {
                fc.G0(z3);
            }
        } catch (RemoteException e4) {
            j.k("#007 Could not call remote method.", e4);
        }
    }

    public void setServerSideVerificationOptions(FlutterServerSideVerificationOptions flutterServerSideVerificationOptions) {
        c cVar = this.rewardedAd;
        if (cVar != null) {
            f asServerSideVerificationOptions = flutterServerSideVerificationOptions.asServerSideVerificationOptions();
            C0793Oc oc = (C0793Oc) cVar;
            if (asServerSideVerificationOptions != null) {
                try {
                    C0730Fc fc = oc.f11210a;
                    if (fc != null) {
                        fc.D1(new C0807Qc(asServerSideVerificationOptions.f7117a, asServerSideVerificationOptions.f7118b));
                    }
                } catch (RemoteException e4) {
                    j.k("#007 Could not call remote method.", e4);
                }
            }
        } else {
            Log.e(TAG, "RewardedAd is null in setServerSideVerificationOptions");
        }
    }

    public void show() {
        if (this.rewardedAd == null) {
            Log.e(TAG, "Error showing rewarded - the rewarded ad wasn't loaded yet.");
        } else if (this.manager.getActivity() == null) {
            Log.e(TAG, "Tried to show rewarded ad before activity was bound to the plugin.");
        } else {
            ((C0793Oc) this.rewardedAd).f11212c.f11832r = new FlutterFullScreenContentCallback(this.manager, this.adId);
            c cVar = this.rewardedAd;
            DelegatingRewardedCallback delegatingRewardedCallback = new DelegatingRewardedCallback(this);
            C0793Oc oc = (C0793Oc) cVar;
            oc.getClass();
            try {
                C0730Fc fc = oc.f11210a;
                if (fc != null) {
                    fc.R0(new T0(delegatingRewardedCallback));
                }
            } catch (RemoteException e4) {
                j.k("#007 Could not call remote method.", e4);
            }
            this.rewardedAd.b(this.manager.getActivity(), new DelegatingRewardedCallback(this));
        }
    }

    public FlutterRewardedAd(int i6, AdInstanceManager adInstanceManager, String str, FlutterAdManagerAdRequest flutterAdManagerAdRequest, FlutterAdLoader flutterAdLoader2) {
        super(i6);
        this.manager = adInstanceManager;
        this.adUnitId = str;
        this.adManagerRequest = flutterAdManagerAdRequest;
        this.request = null;
        this.flutterAdLoader = flutterAdLoader2;
    }
}
