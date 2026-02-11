package io.flutter.plugins.googlemobileads;

import B2.C0058p;
import F1.j;
import G1.b;
import G1.c;
import G1.f;
import M1.r;
import android.view.ViewGroup;
import com.google.android.gms.internal.ads.C1194h8;
import com.google.android.gms.internal.ads.H7;
import i2.y;
import io.flutter.plugin.platform.PlatformView;
import io.flutter.util.Preconditions;
import java.util.List;

class FlutterAdManagerBannerAd extends FlutterAd implements FlutterAdLoadedListener {
    private final String adUnitId;
    protected c adView;
    private final BannerAdCreator bannerAdCreator;
    protected final AdInstanceManager manager;
    private final FlutterAdManagerAdRequest request;
    private final List<FlutterAdSize> sizes;

    public FlutterAdManagerBannerAd(int i6, AdInstanceManager adInstanceManager, String str, List<FlutterAdSize> list, FlutterAdManagerAdRequest flutterAdManagerAdRequest, BannerAdCreator bannerAdCreator2) {
        super(i6);
        Preconditions.checkNotNull(adInstanceManager);
        Preconditions.checkNotNull(str);
        Preconditions.checkNotNull(list);
        Preconditions.checkNotNull(flutterAdManagerAdRequest);
        this.manager = adInstanceManager;
        this.adUnitId = str;
        this.sizes = list;
        this.request = flutterAdManagerAdRequest;
        this.bannerAdCreator = bannerAdCreator2;
    }

    public void dispose() {
        c cVar = this.adView;
        if (cVar != null) {
            cVar.a();
            this.adView = null;
        }
    }

    public FlutterAdSize getAdSize() {
        c cVar = this.adView;
        if (cVar == null || cVar.getAdSize() == null) {
            return null;
        }
        return new FlutterAdSize(this.adView.getAdSize());
    }

    public PlatformView getPlatformView() {
        c cVar = this.adView;
        if (cVar == null) {
            return null;
        }
        return new FlutterPlatformView(cVar);
    }

    public void load() {
        c createAdManagerAdView = this.bannerAdCreator.createAdManagerAdView();
        this.adView = createAdManagerAdView;
        if (this instanceof FluidAdManagerBannerAd) {
            createAdManagerAdView.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        }
        this.adView.setAdUnitId(this.adUnitId);
        this.adView.setAppEventListener(new f() {
            public void onAppEvent(String str, String str2) {
                FlutterAdManagerBannerAd flutterAdManagerBannerAd = FlutterAdManagerBannerAd.this;
                flutterAdManagerBannerAd.manager.onAppEvent(flutterAdManagerBannerAd.adId, str, str2);
            }
        });
        j[] jVarArr = new j[this.sizes.size()];
        for (int i6 = 0; i6 < this.sizes.size(); i6++) {
            jVarArr[i6] = this.sizes.get(i6).getAdSize();
        }
        this.adView.setAdSizes(jVarArr);
        this.adView.setAdListener(new FlutterBannerAdListener(this.adId, this.manager, this));
        c cVar = this.adView;
        b asAdManagerAdRequest = this.request.asAdManagerAdRequest(this.adUnitId);
        cVar.getClass();
        y.d("#008 Must be called on the main UI thread.");
        H7.a(cVar.getContext());
        if (((Boolean) C1194h8.f14387f.p()).booleanValue()) {
            if (((Boolean) r.f3035d.f3038c.a(H7.Sa)).booleanValue()) {
                Q1.c.f5020b.execute(new C0058p(18, (Object) cVar, (Object) asAdManagerAdRequest));
                return;
            }
        }
        cVar.f1946r.b(asAdManagerAdRequest.f1929a);
    }

    public void onAdLoaded() {
        c cVar = this.adView;
        if (cVar != null) {
            this.manager.onAdLoaded(this.adId, cVar.getResponseInfo());
        }
    }
}
