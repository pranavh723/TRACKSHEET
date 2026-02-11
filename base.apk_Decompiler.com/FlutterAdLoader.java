package io.flutter.plugins.googlemobileads;

import B2.H0;
import F1.f;
import F1.i;
import G1.b;
import G1.e;
import H1.a;
import M1.r;
import Q1.c;
import Q1.j;
import V1.d;
import android.content.Context;
import com.google.android.gms.internal.ads.C0793Oc;
import com.google.android.gms.internal.ads.C0828Tc;
import com.google.android.gms.internal.ads.C0939ba;
import com.google.android.gms.internal.ads.C1194h8;
import com.google.android.gms.internal.ads.H7;
import i2.y;

public class FlutterAdLoader {
    private final Context context;

    public FlutterAdLoader(Context context2) {
        this.context = context2;
    }

    public void loadAdManagerAppOpen(String str, b bVar, a aVar) {
        H1.b.a(this.context, str, bVar, aVar);
    }

    public void loadAdManagerInterstitial(String str, b bVar, e eVar) {
        Context context2 = this.context;
        y.i("Context cannot be null.", context2);
        y.i("AdUnitId cannot be null.", str);
        y.i("AdManagerAdRequest cannot be null.", bVar);
        y.i("LoadCallback cannot be null.", eVar);
        y.d("#008 Must be called on the main UI thread.");
        H7.a(context2);
        if (((Boolean) C1194h8.f14390i.p()).booleanValue()) {
            if (((Boolean) r.f3035d.f3038c.a(H7.Sa)).booleanValue()) {
                c.f5020b.execute(new H0(context2, str, bVar, eVar, 9));
                return;
            }
        }
        new C0939ba(context2, str).f(bVar.f1929a, eVar);
    }

    public void loadAdManagerNativeAd(String str, V1.b bVar, d dVar, F1.e eVar, b bVar2) {
        f fVar = new f(this.context, str);
        fVar.b(bVar);
        fVar.d(dVar);
        fVar.c(eVar);
        fVar.a().a(bVar2.f1929a);
    }

    public void loadAdManagerRewarded(String str, b bVar, Z1.d dVar) {
        Context context2 = this.context;
        y.i("Context cannot be null.", context2);
        y.i("AdUnitId cannot be null.", str);
        y.i("AdManagerAdRequest cannot be null.", bVar);
        y.i("LoadCallback cannot be null.", dVar);
        y.d("#008 Must be called on the main UI thread.");
        H7.a(context2);
        if (((Boolean) C1194h8.f14391k.p()).booleanValue()) {
            if (((Boolean) r.f3035d.f3038c.a(H7.Sa)).booleanValue()) {
                j.d("Loading on background thread");
                c.f5020b.execute(new H0(context2, str, bVar, dVar, 18));
                return;
            }
        }
        j.d("Loading on UI thread");
        new C0793Oc(context2, str).c(bVar.f1929a, dVar);
    }

    public void loadAdManagerRewardedInterstitial(String str, b bVar, a2.b bVar2) {
        Context context2 = this.context;
        y.i("Context cannot be null.", context2);
        y.i("AdUnitId cannot be null.", str);
        y.i("AdManagerAdRequest cannot be null.", bVar);
        y.i("LoadCallback cannot be null.", bVar2);
        y.d("#008 Must be called on the main UI thread.");
        H7.a(context2);
        if (((Boolean) C1194h8.f14391k.p()).booleanValue()) {
            if (((Boolean) r.f3035d.f3038c.a(H7.Sa)).booleanValue()) {
                c.f5020b.execute(new H0(context2, str, bVar, bVar2, 20));
                return;
            }
        }
        new C0828Tc(context2, str).c(bVar.f1929a, bVar2);
    }

    public void loadAppOpen(String str, i iVar, a aVar) {
        H1.b.a(this.context, str, iVar, aVar);
    }

    public void loadInterstitial(String str, i iVar, R1.b bVar) {
        R1.a.b(this.context, str, iVar, bVar);
    }

    public void loadNativeAd(String str, V1.b bVar, d dVar, F1.e eVar, i iVar) {
        f fVar = new f(this.context, str);
        fVar.b(bVar);
        fVar.d(dVar);
        fVar.c(eVar);
        fVar.a().a(iVar.f1929a);
    }

    public void loadRewarded(String str, i iVar, Z1.d dVar) {
        Z1.c.a(this.context, str, iVar, dVar);
    }

    public void loadRewardedInterstitial(String str, i iVar, a2.b bVar) {
        a2.a.a(this.context, str, iVar, bVar);
    }
}
