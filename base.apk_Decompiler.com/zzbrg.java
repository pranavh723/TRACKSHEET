package com.google.android.gms.internal.ads;

import S1.d;
import S1.j;
import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.os.RemoteException;
import android.text.TextUtils;
import com.google.android.gms.ads.mediation.MediationInterstitialAdapter;
import i2.y;

public final class zzbrg implements MediationInterstitialAdapter {

    /* renamed from: a  reason: collision with root package name */
    public Activity f18096a;

    /* renamed from: b  reason: collision with root package name */
    public j f18097b;

    /* renamed from: c  reason: collision with root package name */
    public Uri f18098c;

    public final void onDestroy() {
        Q1.j.d("Destroying AdMobCustomTabsAdapter adapter.");
    }

    public final void onPause() {
        Q1.j.d("Pausing AdMobCustomTabsAdapter adapter.");
    }

    public final void onResume() {
        Q1.j.d("Resuming AdMobCustomTabsAdapter adapter.");
    }

    public final void requestInterstitialAd(Context context, j jVar, Bundle bundle, d dVar, Bundle bundle2) {
        this.f18097b = jVar;
        if (jVar == null) {
            Q1.j.i("Listener not set for mediation. Returning.");
        } else if (!(context instanceof Activity)) {
            Q1.j.i("AdMobCustomTabs can only work with Activity context. Bailing out.");
            ((Kq) this.f18097b).e();
        } else if (!S7.a(context)) {
            Q1.j.i("Default browser does not support custom tabs. Bailing out.");
            ((Kq) this.f18097b).e();
        } else {
            String string = bundle.getString("tab_url");
            if (TextUtils.isEmpty(string)) {
                Q1.j.i("The tab_url retrieved from mediation metadata is empty. Bailing out.");
                ((Kq) this.f18097b).e();
                return;
            }
            this.f18096a = (Activity) context;
            this.f18098c = Uri.parse(string);
            Kq kq = (Kq) this.f18097b;
            kq.getClass();
            y.d("#008 Must be called on the main UI thread.");
            Q1.j.d("Adapter called onAdLoaded.");
            try {
                ((C0791Oa) kq.f10598s).a();
            } catch (RemoteException e4) {
                Q1.j.k("#007 Could not call remote method.", e4);
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:24:0x0095, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void showInterstitial() {
        /*
            r12 = this;
            B2.k0 r0 = new B2.k0
            r0.<init>()
            V4.i r0 = r0.f()
            java.lang.Object r1 = r0.f6147s
            android.content.Intent r1 = (android.content.Intent) r1
            android.net.Uri r2 = r12.f18098c
            r1.setData(r2)
            O1.e r4 = new O1.e
            java.lang.Object r0 = r0.f6147s
            android.content.Intent r0 = (android.content.Intent) r0
            r1 = 0
            r4.<init>(r0, r1)
            com.google.android.gms.ads.internal.overlay.AdOverlayInfoParcel r3 = new com.google.android.gms.ads.internal.overlay.AdOverlayInfoParcel
            com.google.android.gms.internal.ads.tb r6 = new com.google.android.gms.internal.ads.tb
            r6.<init>(r12)
            Q1.a r8 = new Q1.a
            r0 = 0
            r8.<init>(r0, r0, r0, r0)
            java.lang.String r11 = ""
            r7 = 0
            r9 = 0
            r5 = 0
            r10 = 0
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11)
            P1.G r0 = P1.K.f4520l
            com.google.android.gms.internal.ads.pw r1 = new com.google.android.gms.internal.ads.pw
            r2 = 8
            r4 = 0
            r1.<init>(r12, r3, r2, r4)
            r0.post(r1)
            L1.m r0 = L1.m.f2706B
            com.google.android.gms.internal.ads.xd r1 = r0.f2714g
            com.google.android.gms.internal.ads.wd r1 = r1.f17598l
            r1.getClass()
            m2.a r2 = r0.j
            r2.getClass()
            long r2 = java.lang.System.currentTimeMillis()
            java.lang.Object r4 = r1.f17361a
            monitor-enter(r4)
            int r5 = r1.f17363c     // Catch:{ all -> 0x0074 }
            r6 = 3
            if (r5 != r6) goto L_0x0076
            long r7 = r1.f17362b     // Catch:{ all -> 0x0074 }
            com.google.android.gms.internal.ads.D7 r5 = com.google.android.gms.internal.ads.H7.f9879I5     // Catch:{ all -> 0x0074 }
            M1.r r9 = M1.r.f3035d     // Catch:{ all -> 0x0074 }
            com.google.android.gms.internal.ads.F7 r9 = r9.f3038c     // Catch:{ all -> 0x0074 }
            java.lang.Object r5 = r9.a(r5)     // Catch:{ all -> 0x0074 }
            java.lang.Long r5 = (java.lang.Long) r5     // Catch:{ all -> 0x0074 }
            long r9 = r5.longValue()     // Catch:{ all -> 0x0074 }
            long r7 = r7 + r9
            int r2 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
            if (r2 > 0) goto L_0x0076
            r2 = 1
            r1.f17363c = r2     // Catch:{ all -> 0x0074 }
            goto L_0x0076
        L_0x0074:
            r0 = move-exception
            goto L_0x0098
        L_0x0076:
            monitor-exit(r4)     // Catch:{ all -> 0x0074 }
            m2.a r0 = r0.j
            r0.getClass()
            long r2 = java.lang.System.currentTimeMillis()
            java.lang.Object r5 = r1.f17361a
            monitor-enter(r5)
            int r0 = r1.f17363c     // Catch:{ all -> 0x008a }
            r4 = 2
            if (r0 == r4) goto L_0x008c
            monitor-exit(r5)     // Catch:{ all -> 0x008a }
            return
        L_0x008a:
            r0 = move-exception
            goto L_0x0096
        L_0x008c:
            r1.f17363c = r6     // Catch:{ all -> 0x008a }
            int r0 = r1.f17363c     // Catch:{ all -> 0x008a }
            if (r0 != r6) goto L_0x0094
            r1.f17362b = r2     // Catch:{ all -> 0x008a }
        L_0x0094:
            monitor-exit(r5)     // Catch:{ all -> 0x008a }
            return
        L_0x0096:
            monitor-exit(r5)     // Catch:{ all -> 0x008a }
            throw r0
        L_0x0098:
            monitor-exit(r4)     // Catch:{ all -> 0x0074 }
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzbrg.showInterstitial():void");
    }
}
