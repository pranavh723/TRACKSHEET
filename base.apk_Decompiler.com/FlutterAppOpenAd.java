package io.flutter.plugins.googlemobileads;

import F1.p;
import F1.w;
import H1.a;
import H1.b;
import M1.C0165t0;
import M1.U0;
import Q1.j;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.internal.ads.C1016d6;
import io.flutter.plugins.googlemobileads.FlutterAd;
import io.flutter.util.Preconditions;
import java.lang.ref.WeakReference;

class FlutterAppOpenAd extends FlutterAd.FlutterOverlayAd {
    private static final String TAG = "FlutterAppOpenAd";
    private b ad;
    private final FlutterAdManagerAdRequest adManagerAdRequest;
    private final String adUnitId;
    private final FlutterAdLoader flutterAdLoader;
    private final AdInstanceManager manager;
    private final FlutterAdRequest request;

    public static final class DelegatingAppOpenAdLoadCallback extends a {
        private final WeakReference<FlutterAppOpenAd> delegate;

        public DelegatingAppOpenAdLoadCallback(FlutterAppOpenAd flutterAppOpenAd) {
            this.delegate = new WeakReference<>(flutterAppOpenAd);
        }

        public void onAdFailedToLoad(p pVar) {
            if (this.delegate.get() != null) {
                this.delegate.get().onAdFailedToLoad(pVar);
            }
        }

        public void onAdLoaded(b bVar) {
            if (this.delegate.get() != null) {
                this.delegate.get().onAdLoaded(bVar);
            }
        }
    }

    public FlutterAppOpenAd(int i6, AdInstanceManager adInstanceManager, String str, FlutterAdRequest flutterAdRequest, FlutterAdManagerAdRequest flutterAdManagerAdRequest, FlutterAdLoader flutterAdLoader2) {
        super(i6);
        boolean z3;
        if (flutterAdRequest == null && flutterAdManagerAdRequest == null) {
            z3 = false;
        } else {
            z3 = true;
        }
        Preconditions.checkState(z3, "One of request and adManagerAdRequest must be non-null.");
        this.manager = adInstanceManager;
        this.adUnitId = str;
        this.request = flutterAdRequest;
        this.adManagerAdRequest = flutterAdManagerAdRequest;
        this.flutterAdLoader = flutterAdLoader2;
    }

    /* access modifiers changed from: private */
    public void onAdFailedToLoad(p pVar) {
        this.manager.onAdFailedToLoad(this.adId, new FlutterAd.FlutterLoadAdError(pVar));
    }

    /* access modifiers changed from: private */
    public void onAdLoaded(b bVar) {
        C0165t0 t0Var;
        this.ad = bVar;
        FlutterPaidEventListener flutterPaidEventListener = new FlutterPaidEventListener(this.manager, this);
        C1016d6 d6Var = (C1016d6) bVar;
        d6Var.getClass();
        try {
            d6Var.f13836a.J2(new U0(flutterPaidEventListener));
        } catch (RemoteException e4) {
            j.k("#007 Could not call remote method.", e4);
        }
        AdInstanceManager adInstanceManager = this.manager;
        int i6 = this.adId;
        d6Var.getClass();
        try {
            t0Var = d6Var.f13836a.c();
        } catch (RemoteException e6) {
            j.k("#007 Could not call remote method.", e6);
            t0Var = null;
        }
        adInstanceManager.onAdLoaded(i6, new w(t0Var));
    }

    public void dispose() {
        this.ad = null;
    }

    public void load() {
        FlutterAdRequest flutterAdRequest = this.request;
        if (flutterAdRequest != null) {
            FlutterAdLoader flutterAdLoader2 = this.flutterAdLoader;
            String str = this.adUnitId;
            flutterAdLoader2.loadAppOpen(str, flutterAdRequest.asAdRequest(str), new DelegatingAppOpenAdLoadCallback(this));
            return;
        }
        FlutterAdManagerAdRequest flutterAdManagerAdRequest = this.adManagerAdRequest;
        if (flutterAdManagerAdRequest != null) {
            FlutterAdLoader flutterAdLoader3 = this.flutterAdLoader;
            String str2 = this.adUnitId;
            flutterAdLoader3.loadAdManagerAppOpen(str2, flutterAdManagerAdRequest.asAdManagerAdRequest(str2), new DelegatingAppOpenAdLoadCallback(this));
        }
    }

    public void setImmersiveMode(boolean z3) {
        b bVar = this.ad;
        if (bVar == null) {
            Log.w(TAG, "Tried to set immersive mode on app open ad before it was loaded");
            return;
        }
        try {
            ((C1016d6) bVar).f13836a.f0(z3);
        } catch (RemoteException e4) {
            j.k("#007 Could not call remote method.", e4);
        }
    }

    public void show() {
        if (this.ad == null) {
            Log.w(TAG, "Tried to show app open ad before it was loaded");
        } else if (this.manager.getActivity() == null) {
            Log.e(TAG, "Tried to show app open ad before activity was bound to the plugin.");
        } else {
            ((C1016d6) this.ad).f13837b.f13991r = new FlutterFullScreenContentCallback(this.manager, this.adId);
            this.ad.b(this.manager.getActivity());
        }
    }
}
