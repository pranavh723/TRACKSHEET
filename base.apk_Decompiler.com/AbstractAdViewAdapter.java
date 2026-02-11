package com.google.ads.mediation;

import F1.A;
import F1.C0116a;
import F1.f;
import F1.g;
import F1.i;
import F1.l;
import F1.y;
import F1.z;
import M1.A0;
import M1.C0159q;
import M1.C0173x0;
import M1.D0;
import M1.G;
import M1.K;
import M1.Y0;
import M1.r;
import Q1.c;
import Q1.e;
import Q1.j;
import R1.a;
import S1.d;
import S1.h;
import S1.n;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.RemoteException;
import android.view.View;
import com.google.ads.mediation.admob.AdMobAdapter;
import com.google.android.gms.ads.mediation.MediationBannerAdapter;
import com.google.android.gms.ads.mediation.MediationInterstitialAdapter;
import com.google.android.gms.ads.mediation.MediationNativeAdapter;
import com.google.android.gms.internal.ads.C0868Za;
import com.google.android.gms.internal.ads.C1194h8;
import com.google.android.gms.internal.ads.C1325k9;
import com.google.android.gms.internal.ads.C1369l9;
import com.google.android.gms.internal.ads.C1413m9;
import com.google.android.gms.internal.ads.D8;
import com.google.android.gms.internal.ads.H7;
import com.google.android.gms.internal.ads.Kq;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;

public abstract class AbstractAdViewAdapter implements MediationBannerAdapter, MediationInterstitialAdapter, MediationNativeAdapter {
    public static final String AD_UNIT_ID_PARAMETER = "pubid";
    private g adLoader;
    protected l mAdView;
    protected a mInterstitialAd;

    public i buildAdRequest(Context context, d dVar, Bundle bundle, Bundle bundle2) {
        C0116a aVar = new C0116a();
        Set<String> c2 = dVar.c();
        A0 a02 = aVar.f1912a;
        if (c2 != null) {
            for (String add : c2) {
                ((HashSet) a02.f2849d).add(add);
            }
        }
        if (dVar.b()) {
            e eVar = C0159q.f3029f.f3030a;
            ((HashSet) a02.f2850e).add(e.p(context));
        }
        if (dVar.d() != -1) {
            int i6 = 1;
            if (dVar.d() != 1) {
                i6 = 0;
            }
            a02.f2846a = i6;
        }
        a02.f2848c = dVar.a();
        aVar.a(buildExtrasBundle(bundle, bundle2), AdMobAdapter.class);
        return new i(aVar);
    }

    public abstract Bundle buildExtrasBundle(Bundle bundle, Bundle bundle2);

    public String getAdUnitId(Bundle bundle) {
        return bundle.getString(AD_UNIT_ID_PARAMETER);
    }

    public View getBannerView() {
        return this.mAdView;
    }

    public a getInterstitialAd() {
        return this.mInterstitialAd;
    }

    public C0173x0 getVideoController() {
        C0173x0 x0Var;
        l lVar = this.mAdView;
        if (lVar == null) {
            return null;
        }
        y yVar = lVar.f1946r.f2875c;
        synchronized (yVar.f1965a) {
            x0Var = yVar.f1966b;
        }
        return x0Var;
    }

    public f newAdLoader(Context context, String str) {
        return new f(context, str);
    }

    public void onDestroy() {
        l lVar = this.mAdView;
        if (lVar != null) {
            lVar.a();
            this.mAdView = null;
        }
        if (this.mInterstitialAd != null) {
            this.mInterstitialAd = null;
        }
        if (this.adLoader != null) {
            this.adLoader = null;
        }
    }

    public void onImmersiveModeUpdated(boolean z3) {
        a aVar = this.mInterstitialAd;
        if (aVar != null) {
            aVar.d(z3);
        }
    }

    public void onPause() {
        l lVar = this.mAdView;
        if (lVar != null) {
            H7.a(lVar.getContext());
            if (((Boolean) C1194h8.f14388g.p()).booleanValue()) {
                if (((Boolean) r.f3035d.f3038c.a(H7.Qa)).booleanValue()) {
                    c.f5020b.execute(new A(lVar, 2));
                    return;
                }
            }
            D0 d02 = lVar.f1946r;
            d02.getClass();
            try {
                K k5 = d02.f2881i;
                if (k5 != null) {
                    k5.Q();
                }
            } catch (RemoteException e4) {
                j.k("#007 Could not call remote method.", e4);
            }
        }
    }

    public void onResume() {
        l lVar = this.mAdView;
        if (lVar != null) {
            H7.a(lVar.getContext());
            if (((Boolean) C1194h8.f14389h.p()).booleanValue()) {
                if (((Boolean) r.f3035d.f3038c.a(H7.Oa)).booleanValue()) {
                    c.f5020b.execute(new A(lVar, 0));
                    return;
                }
            }
            D0 d02 = lVar.f1946r;
            d02.getClass();
            try {
                K k5 = d02.f2881i;
                if (k5 != null) {
                    k5.D();
                }
            } catch (RemoteException e4) {
                j.k("#007 Could not call remote method.", e4);
            }
        }
    }

    public void requestBannerAd(Context context, h hVar, Bundle bundle, F1.j jVar, d dVar, Bundle bundle2) {
        l lVar = new l(context);
        this.mAdView = lVar;
        lVar.setAdSize(new F1.j(jVar.f1933a, jVar.f1934b));
        this.mAdView.setAdUnitId(getAdUnitId(bundle));
        this.mAdView.setAdListener(new b(this, hVar));
        this.mAdView.b(buildAdRequest(context, dVar, bundle2, bundle));
    }

    public void requestInterstitialAd(Context context, S1.j jVar, Bundle bundle, d dVar, Bundle bundle2) {
        a.b(context, getAdUnitId(bundle), buildAdRequest(context, dVar, bundle2, bundle), new c(this, jVar));
    }

    public void requestNativeAd(Context context, S1.l lVar, Bundle bundle, n nVar, Bundle bundle2) {
        I1.c cVar;
        V1.d dVar;
        e eVar;
        e eVar2 = new e(this, lVar);
        f newAdLoader = newAdLoader(context, bundle.getString(AD_UNIT_ID_PARAMETER));
        newAdLoader.c(eVar2);
        G g6 = newAdLoader.f1926b;
        C0868Za za = (C0868Za) nVar;
        za.getClass();
        I1.c cVar2 = new I1.c();
        int i6 = 3;
        D8 d8 = za.f13066d;
        if (d8 == null) {
            cVar = new I1.c(cVar2);
        } else {
            int i7 = d8.f9303r;
            if (i7 != 2) {
                if (i7 != 3) {
                    if (i7 == 4) {
                        cVar2.f2361g = d8.f9309x;
                        cVar2.f2357c = d8.f9310y;
                    }
                    cVar2.f2355a = d8.f9304s;
                    cVar2.f2356b = d8.f9305t;
                    cVar2.f2358d = d8.f9306u;
                    cVar = new I1.c(cVar2);
                }
                Y0 y02 = d8.f9308w;
                if (y02 != null) {
                    cVar2.f2360f = new z(y02);
                }
            }
            cVar2.f2359e = d8.f9307v;
            cVar2.f2355a = d8.f9304s;
            cVar2.f2356b = d8.f9305t;
            cVar2.f2358d = d8.f9306u;
            cVar = new I1.c(cVar2);
        }
        try {
            g6.a3(new D8(cVar));
        } catch (RemoteException e4) {
            j.j("Failed to specify native ad options", e4);
        }
        V1.c cVar3 = new V1.c();
        D8 d82 = za.f13066d;
        if (d82 == null) {
            dVar = new V1.d(cVar3);
        } else {
            int i8 = d82.f9303r;
            if (i8 != 2) {
                if (i8 != 3) {
                    if (i8 == 4) {
                        cVar3.f6100f = d82.f9309x;
                        cVar3.f6096b = d82.f9310y;
                        cVar3.f6101g = d82.f9301A;
                        cVar3.f6102h = d82.f9311z;
                        int i9 = d82.f9302B;
                        if (i9 != 0) {
                            if (i9 != 2) {
                                if (i9 == 1) {
                                    i6 = 2;
                                }
                            }
                            cVar3.f6103i = i6;
                        }
                        i6 = 1;
                        cVar3.f6103i = i6;
                    }
                    cVar3.f6095a = d82.f9304s;
                    cVar3.f6097c = d82.f9306u;
                    dVar = new V1.d(cVar3);
                }
                Y0 y03 = d82.f9308w;
                if (y03 != null) {
                    cVar3.f6098d = new z(y03);
                }
            }
            cVar3.f6099e = d82.f9307v;
            cVar3.f6095a = d82.f9304s;
            cVar3.f6097c = d82.f9306u;
            dVar = new V1.d(cVar3);
        }
        newAdLoader.d(dVar);
        ArrayList arrayList = za.f13067e;
        if (arrayList.contains("6")) {
            try {
                g6.C0(new C1413m9(0, eVar2));
            } catch (RemoteException e6) {
                j.j("Failed to add google native ad listener", e6);
            }
        }
        if (arrayList.contains("3")) {
            HashMap hashMap = za.f13069g;
            for (String str : hashMap.keySet()) {
                C1325k9 k9Var = null;
                if (true != ((Boolean) hashMap.get(str)).booleanValue()) {
                    eVar = null;
                } else {
                    eVar = eVar2;
                }
                Kq kq = new Kq(8, (Object) eVar2, (Object) eVar);
                try {
                    C1369l9 l9Var = new C1369l9(kq);
                    if (eVar != null) {
                        k9Var = new C1325k9(kq);
                    }
                    g6.o3(str, l9Var, k9Var);
                } catch (RemoteException e7) {
                    j.j("Failed to add custom template ad listener", e7);
                }
            }
        }
        g a6 = newAdLoader.a();
        this.adLoader = a6;
        a6.a(buildAdRequest(context, nVar, bundle2, bundle).f1929a);
    }

    public void showInterstitial() {
        a aVar = this.mInterstitialAd;
        if (aVar != null) {
            aVar.e((Activity) null);
        }
    }
}
