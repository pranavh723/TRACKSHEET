package com.google.android.gms.ads.mediation.customevent;

import B2.B;
import B2.C;
import B2.D;
import F1.C0117b;
import Q1.j;
import S1.d;
import S1.h;
import S1.l;
import S1.n;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import com.google.android.gms.ads.mediation.MediationBannerAdapter;
import com.google.android.gms.ads.mediation.MediationInterstitialAdapter;
import com.google.android.gms.ads.mediation.MediationNativeAdapter;
import com.google.android.gms.internal.ads.Kq;

public final class CustomEventAdapter implements MediationBannerAdapter, MediationInterstitialAdapter, MediationNativeAdapter {

    /* renamed from: d  reason: collision with root package name */
    public static final C0117b f8657d = new C0117b(0, "Could not instantiate custom event adapter", "com.google.android.gms.ads", (C0117b) null);

    /* renamed from: a  reason: collision with root package name */
    public CustomEventBanner f8658a;

    /* renamed from: b  reason: collision with root package name */
    public CustomEventInterstitial f8659b;

    /* renamed from: c  reason: collision with root package name */
    public CustomEventNative f8660c;

    public static Object a(Class cls, String str) {
        if (str != null) {
            try {
                return cls.cast(Class.forName(str).getDeclaredConstructor(new Class[0]).newInstance(new Object[0]));
            } catch (Throwable th) {
                String message = th.getMessage();
                j.i("Could not instantiate custom event adapter: " + str + ". " + message);
                return null;
            }
        } else {
            throw null;
        }
    }

    public View getBannerView() {
        return null;
    }

    public void onDestroy() {
        CustomEventBanner customEventBanner = this.f8658a;
        if (customEventBanner != null) {
            customEventBanner.onDestroy();
        }
        CustomEventInterstitial customEventInterstitial = this.f8659b;
        if (customEventInterstitial != null) {
            customEventInterstitial.onDestroy();
        }
        CustomEventNative customEventNative = this.f8660c;
        if (customEventNative != null) {
            customEventNative.onDestroy();
        }
    }

    public void onPause() {
        CustomEventBanner customEventBanner = this.f8658a;
        if (customEventBanner != null) {
            customEventBanner.onPause();
        }
        CustomEventInterstitial customEventInterstitial = this.f8659b;
        if (customEventInterstitial != null) {
            customEventInterstitial.onPause();
        }
        CustomEventNative customEventNative = this.f8660c;
        if (customEventNative != null) {
            customEventNative.onPause();
        }
    }

    public void onResume() {
        CustomEventBanner customEventBanner = this.f8658a;
        if (customEventBanner != null) {
            customEventBanner.onResume();
        }
        CustomEventInterstitial customEventInterstitial = this.f8659b;
        if (customEventInterstitial != null) {
            customEventInterstitial.onResume();
        }
        CustomEventNative customEventNative = this.f8660c;
        if (customEventNative != null) {
            customEventNative.onResume();
        }
    }

    public void requestBannerAd(Context context, h hVar, Bundle bundle, F1.j jVar, d dVar, Bundle bundle2) {
        Bundle bundle3;
        CustomEventBanner customEventBanner = (CustomEventBanner) a(CustomEventBanner.class, bundle.getString("class_name"));
        this.f8658a = customEventBanner;
        if (customEventBanner == null) {
            ((Kq) hVar).g(f8657d);
            return;
        }
        if (bundle2 == null) {
            bundle3 = null;
        } else {
            bundle3 = bundle2.getBundle(bundle.getString("class_name"));
        }
        Bundle bundle4 = bundle3;
        CustomEventBanner customEventBanner2 = this.f8658a;
        customEventBanner2.getClass();
        customEventBanner2.requestBannerAd(context, new C(18), bundle.getString("parameter"), jVar, dVar, bundle4);
    }

    public void requestInterstitialAd(Context context, S1.j jVar, Bundle bundle, d dVar, Bundle bundle2) {
        Bundle bundle3;
        CustomEventInterstitial customEventInterstitial = (CustomEventInterstitial) a(CustomEventInterstitial.class, bundle.getString("class_name"));
        this.f8659b = customEventInterstitial;
        if (customEventInterstitial == null) {
            ((Kq) jVar).i(f8657d);
            return;
        }
        if (bundle2 == null) {
            bundle3 = null;
        } else {
            bundle3 = bundle2.getBundle(bundle.getString("class_name"));
        }
        Bundle bundle4 = bundle3;
        CustomEventInterstitial customEventInterstitial2 = this.f8659b;
        customEventInterstitial2.getClass();
        customEventInterstitial2.requestInterstitialAd(context, new D(18), bundle.getString("parameter"), dVar, bundle4);
    }

    public void requestNativeAd(Context context, l lVar, Bundle bundle, n nVar, Bundle bundle2) {
        Bundle bundle3;
        CustomEventNative customEventNative = (CustomEventNative) a(CustomEventNative.class, bundle.getString("class_name"));
        this.f8660c = customEventNative;
        if (customEventNative == null) {
            ((Kq) lVar).j(f8657d);
            return;
        }
        if (bundle2 == null) {
            bundle3 = null;
        } else {
            bundle3 = bundle2.getBundle(bundle.getString("class_name"));
        }
        Bundle bundle4 = bundle3;
        CustomEventNative customEventNative2 = this.f8660c;
        customEventNative2.getClass();
        customEventNative2.requestNativeAd(context, new B(19), bundle.getString("parameter"), nVar, bundle4);
    }

    public void showInterstitial() {
        CustomEventInterstitial customEventInterstitial = this.f8659b;
        if (customEventInterstitial != null) {
            customEventInterstitial.showInterstitial();
        }
    }
}
