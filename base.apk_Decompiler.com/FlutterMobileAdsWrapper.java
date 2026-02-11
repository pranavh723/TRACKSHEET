package io.flutter.plugins.googlemobileads;

import F1.C0117b;
import F1.r;
import F1.v;
import F1.x;
import K1.c;
import M1.G0;
import M1.I0;
import Q1.j;
import android.content.Context;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import android.webkit.WebView;
import com.google.android.gms.internal.ads.C0841Vb;
import com.google.android.gms.internal.ads.C1468nd;
import i2.y;
import io.flutter.embedding.engine.FlutterEngine;
import io.flutter.plugins.webviewflutter.WebViewFlutterAndroidExternalApi;
import p2.C2574b;

public class FlutterMobileAdsWrapper {
    private static final String TAG = "FlutterMobileAdsWrapper";

    public void disableMediationInitialization(Context context) {
        I0 e4 = I0.e();
        synchronized (e4.f2897e) {
            e4.c(context);
            try {
                e4.f2898f.d();
            } catch (RemoteException unused) {
                j.f("Unable to disable mediation adapter initialization.");
            }
        }
    }

    public v getRequestConfiguration() {
        return I0.e().f2900h;
    }

    public String getVersionString() {
        x xVar;
        I0.e();
        String[] split = TextUtils.split("24.1.0", "\\.");
        if (split.length != 3) {
            xVar = new x(0, 0, 0);
        } else {
            try {
                xVar = new x(Integer.parseInt(split[0]), Integer.parseInt(split[1]), Integer.parseInt(split[2]));
            } catch (NumberFormatException unused) {
                xVar = new x(0, 0, 0);
            }
        }
        return xVar.toString();
    }

    public void initialize(final Context context, final c cVar) {
        new Thread(new Runnable() {
            /* JADX WARNING: Code restructure failed: missing block: B:10:0x001b, code lost:
                return;
             */
            /* JADX WARNING: Code restructure failed: missing block: B:16:0x002a, code lost:
                return;
             */
            /* JADX WARNING: Code restructure failed: missing block: B:21:0x0036, code lost:
                if (r0 == null) goto L_0x00e4;
             */
            /* JADX WARNING: Code restructure failed: missing block: B:22:0x0038, code lost:
                r1 = r2.f2897e;
             */
            /* JADX WARNING: Code restructure failed: missing block: B:23:0x003a, code lost:
                monitor-enter(r1);
             */
            /* JADX WARNING: Code restructure failed: missing block: B:25:?, code lost:
                r2.c(r0);
                r2.f2898f.T1(new M1.H0(0, r2));
                r2.f2898f.v0(new com.google.android.gms.internal.ads.C0742Ha());
                r3 = r2.f2900h;
             */
            /* JADX WARNING: Code restructure failed: missing block: B:26:0x0058, code lost:
                if (r3.f1954a != -1) goto L_0x005e;
             */
            /* JADX WARNING: Code restructure failed: missing block: B:28:0x005c, code lost:
                if (r3.f1955b == -1) goto L_0x0078;
             */
            /* JADX WARNING: Code restructure failed: missing block: B:30:?, code lost:
                r2.f2898f.D2(new M1.W0(r3));
             */
            /* JADX WARNING: Code restructure failed: missing block: B:31:0x0069, code lost:
                r3 = move-exception;
             */
            /* JADX WARNING: Code restructure failed: missing block: B:34:?, code lost:
                Q1.j.g("Unable to set request configuration parcel.", r3);
             */
            /* JADX WARNING: Code restructure failed: missing block: B:36:0x0072, code lost:
                r3 = move-exception;
             */
            /* JADX WARNING: Code restructure failed: missing block: B:39:?, code lost:
                Q1.j.j("MobileAdsSettingManager initialization failed", r3);
             */
            /* JADX WARNING: Code restructure failed: missing block: B:56:0x00eb, code lost:
                throw new java.lang.IllegalArgumentException("Context cannot be null.");
             */
            /* Code decompiled incorrectly, please refer to instructions dump. */
            public void run() {
                /*
                    r6 = this;
                    android.content.Context r0 = r3
                    K1.c r1 = r4
                    M1.I0 r2 = M1.I0.e()
                    java.lang.Object r3 = r2.f2893a
                    monitor-enter(r3)
                    boolean r4 = r2.f2895c     // Catch:{ all -> 0x0017 }
                    if (r4 == 0) goto L_0x001c
                    if (r1 == 0) goto L_0x001a
                    java.util.ArrayList r0 = r2.f2894b     // Catch:{ all -> 0x0017 }
                    r0.add(r1)     // Catch:{ all -> 0x0017 }
                    goto L_0x001a
                L_0x0017:
                    r0 = move-exception
                    goto L_0x00ec
                L_0x001a:
                    monitor-exit(r3)     // Catch:{ all -> 0x0017 }
                    return
                L_0x001c:
                    boolean r4 = r2.f2896d     // Catch:{ all -> 0x0017 }
                    if (r4 == 0) goto L_0x002b
                    if (r1 == 0) goto L_0x0029
                    K1.b r0 = r2.d()     // Catch:{ all -> 0x0017 }
                    r1.onInitializationComplete(r0)     // Catch:{ all -> 0x0017 }
                L_0x0029:
                    monitor-exit(r3)     // Catch:{ all -> 0x0017 }
                    return
                L_0x002b:
                    r4 = 1
                    r2.f2895c = r4     // Catch:{ all -> 0x0017 }
                    if (r1 == 0) goto L_0x0035
                    java.util.ArrayList r4 = r2.f2894b     // Catch:{ all -> 0x0017 }
                    r4.add(r1)     // Catch:{ all -> 0x0017 }
                L_0x0035:
                    monitor-exit(r3)     // Catch:{ all -> 0x0017 }
                    if (r0 == 0) goto L_0x00e4
                    java.lang.Object r1 = r2.f2897e
                    monitor-enter(r1)
                    r2.c(r0)     // Catch:{ RemoteException -> 0x0072 }
                    M1.c0 r3 = r2.f2898f     // Catch:{ RemoteException -> 0x0072 }
                    M1.H0 r4 = new M1.H0     // Catch:{ RemoteException -> 0x0072 }
                    r5 = 0
                    r4.<init>(r5, r2)     // Catch:{ RemoteException -> 0x0072 }
                    r3.T1(r4)     // Catch:{ RemoteException -> 0x0072 }
                    M1.c0 r3 = r2.f2898f     // Catch:{ RemoteException -> 0x0072 }
                    com.google.android.gms.internal.ads.Ha r4 = new com.google.android.gms.internal.ads.Ha     // Catch:{ RemoteException -> 0x0072 }
                    r4.<init>()     // Catch:{ RemoteException -> 0x0072 }
                    r3.v0(r4)     // Catch:{ RemoteException -> 0x0072 }
                    F1.v r3 = r2.f2900h     // Catch:{ RemoteException -> 0x0072 }
                    int r4 = r3.f1954a     // Catch:{ RemoteException -> 0x0072 }
                    r5 = -1
                    if (r4 != r5) goto L_0x005e
                    int r4 = r3.f1955b     // Catch:{ RemoteException -> 0x0072 }
                    if (r4 == r5) goto L_0x0078
                L_0x005e:
                    M1.c0 r4 = r2.f2898f     // Catch:{ RemoteException -> 0x0069 }
                    M1.W0 r5 = new M1.W0     // Catch:{ RemoteException -> 0x0069 }
                    r5.<init>(r3)     // Catch:{ RemoteException -> 0x0069 }
                    r4.D2(r5)     // Catch:{ RemoteException -> 0x0069 }
                    goto L_0x0078
                L_0x0069:
                    r3 = move-exception
                    java.lang.String r4 = "Unable to set request configuration parcel."
                    Q1.j.g(r4, r3)     // Catch:{ RemoteException -> 0x0072 }
                    goto L_0x0078
                L_0x0070:
                    r0 = move-exception
                    goto L_0x00e2
                L_0x0072:
                    r3 = move-exception
                    java.lang.String r4 = "MobileAdsSettingManager initialization failed"
                    Q1.j.j(r4, r3)     // Catch:{ all -> 0x0070 }
                L_0x0078:
                    com.google.android.gms.internal.ads.H7.a(r0)     // Catch:{ all -> 0x0070 }
                    com.google.android.gms.internal.ads.J3 r3 = com.google.android.gms.internal.ads.C1194h8.f14382a     // Catch:{ all -> 0x0070 }
                    java.lang.Object r3 = r3.p()     // Catch:{ all -> 0x0070 }
                    java.lang.Boolean r3 = (java.lang.Boolean) r3     // Catch:{ all -> 0x0070 }
                    boolean r3 = r3.booleanValue()     // Catch:{ all -> 0x0070 }
                    if (r3 == 0) goto L_0x00ac
                    com.google.android.gms.internal.ads.D7 r3 = com.google.android.gms.internal.ads.H7.Ra     // Catch:{ all -> 0x0070 }
                    M1.r r4 = M1.r.f3035d     // Catch:{ all -> 0x0070 }
                    com.google.android.gms.internal.ads.F7 r4 = r4.f3038c     // Catch:{ all -> 0x0070 }
                    java.lang.Object r3 = r4.a(r3)     // Catch:{ all -> 0x0070 }
                    java.lang.Boolean r3 = (java.lang.Boolean) r3     // Catch:{ all -> 0x0070 }
                    boolean r3 = r3.booleanValue()     // Catch:{ all -> 0x0070 }
                    if (r3 == 0) goto L_0x00ac
                    java.lang.String r3 = "Initializing on bg thread"
                    Q1.j.d(r3)     // Catch:{ all -> 0x0070 }
                    java.util.concurrent.ThreadPoolExecutor r3 = Q1.c.f5019a     // Catch:{ all -> 0x0070 }
                    M1.E0 r4 = new M1.E0     // Catch:{ all -> 0x0070 }
                    r5 = 0
                    r4.<init>(r2, r0, r5)     // Catch:{ all -> 0x0070 }
                    r3.execute(r4)     // Catch:{ all -> 0x0070 }
                    goto L_0x00e0
                L_0x00ac:
                    com.google.android.gms.internal.ads.J3 r3 = com.google.android.gms.internal.ads.C1194h8.f14383b     // Catch:{ all -> 0x0070 }
                    java.lang.Object r3 = r3.p()     // Catch:{ all -> 0x0070 }
                    java.lang.Boolean r3 = (java.lang.Boolean) r3     // Catch:{ all -> 0x0070 }
                    boolean r3 = r3.booleanValue()     // Catch:{ all -> 0x0070 }
                    if (r3 == 0) goto L_0x00d8
                    com.google.android.gms.internal.ads.D7 r3 = com.google.android.gms.internal.ads.H7.Ra     // Catch:{ all -> 0x0070 }
                    M1.r r4 = M1.r.f3035d     // Catch:{ all -> 0x0070 }
                    com.google.android.gms.internal.ads.F7 r4 = r4.f3038c     // Catch:{ all -> 0x0070 }
                    java.lang.Object r3 = r4.a(r3)     // Catch:{ all -> 0x0070 }
                    java.lang.Boolean r3 = (java.lang.Boolean) r3     // Catch:{ all -> 0x0070 }
                    boolean r3 = r3.booleanValue()     // Catch:{ all -> 0x0070 }
                    if (r3 == 0) goto L_0x00d8
                    java.util.concurrent.ExecutorService r3 = Q1.c.f5020b     // Catch:{ all -> 0x0070 }
                    M1.E0 r4 = new M1.E0     // Catch:{ all -> 0x0070 }
                    r5 = 1
                    r4.<init>(r2, r0, r5)     // Catch:{ all -> 0x0070 }
                    r3.execute(r4)     // Catch:{ all -> 0x0070 }
                    goto L_0x00e0
                L_0x00d8:
                    java.lang.String r3 = "Initializing on calling thread"
                    Q1.j.d(r3)     // Catch:{ all -> 0x0070 }
                    r2.b(r0)     // Catch:{ all -> 0x0070 }
                L_0x00e0:
                    monitor-exit(r1)     // Catch:{ all -> 0x0070 }
                    return
                L_0x00e2:
                    monitor-exit(r1)     // Catch:{ all -> 0x0070 }
                    throw r0
                L_0x00e4:
                    java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
                    java.lang.String r1 = "Context cannot be null."
                    r0.<init>(r1)
                    throw r0
                L_0x00ec:
                    monitor-exit(r3)     // Catch:{ all -> 0x0017 }
                    throw r0
                */
                throw new UnsupportedOperationException("Method not decompiled: io.flutter.plugins.googlemobileads.FlutterMobileAdsWrapper.AnonymousClass1.run():void");
            }
        }).start();
    }

    /* JADX WARNING: type inference failed for: r6v3, types: [F1.d, F1.b] */
    public void openAdInspector(Context context, r rVar) {
        I0 e4 = I0.e();
        synchronized (e4.f2897e) {
            e4.c(context);
            e4.f2899g = rVar;
            try {
                e4.f2898f.M1(new G0(0));
            } catch (RemoteException unused) {
                j.f("Unable to open the ad inspector.");
                if (rVar != null) {
                    rVar.onAdInspectorClosed(new C0117b(0, "Ad inspector had an internal error.", "com.google.android.gms.ads", (C0117b) null));
                }
            }
        }
    }

    public void openDebugMenu(Context context, String str) {
        boolean z3;
        I0 e4 = I0.e();
        synchronized (e4.f2897e) {
            if (e4.f2898f != null) {
                z3 = true;
            } else {
                z3 = false;
            }
            y.j("MobileAds.initialize() must be called prior to opening debug menu.", z3);
            try {
                e4.f2898f.t1(str, new C2574b(context));
            } catch (RemoteException e6) {
                j.g("Unable to open debug menu.", e6);
            }
        }
    }

    public void registerWebView(int i6, FlutterEngine flutterEngine) {
        WebView webView = WebViewFlutterAndroidExternalApi.getWebView(flutterEngine, (long) i6);
        if (webView == null) {
            Log.w(TAG, "MobileAds.registerWebView unable to find webView with id: " + i6);
            return;
        }
        I0.e();
        y.d("#008 Must be called on the main UI thread.");
        C1468nd d6 = C0841Vb.d(webView.getContext());
        if (d6 == null) {
            j.f("Internal error, query info generator is null.");
            return;
        }
        try {
            d6.c0(new C2574b(webView));
        } catch (RemoteException e4) {
            j.g("", e4);
        }
    }

    public void setAppMuted(boolean z3) {
        boolean z6;
        I0 e4 = I0.e();
        synchronized (e4.f2897e) {
            if (e4.f2898f != null) {
                z6 = true;
            } else {
                z6 = false;
            }
            y.j("MobileAds.initialize() must be called prior to setting app muted state.", z6);
            try {
                e4.f2898f.Y3(z3);
            } catch (RemoteException e6) {
                j.g("Unable to set app mute state.", e6);
            }
        }
    }

    public void setAppVolume(double d6) {
        boolean z3;
        float f6 = (float) d6;
        I0 e4 = I0.e();
        e4.getClass();
        boolean z6 = true;
        if (f6 < 0.0f || f6 > 1.0f) {
            z3 = false;
        } else {
            z3 = true;
        }
        y.a("The app volume must be a value between 0 and 1 inclusive.", z3);
        synchronized (e4.f2897e) {
            if (e4.f2898f == null) {
                z6 = false;
            }
            y.j("MobileAds.initialize() must be called prior to setting the app volume.", z6);
            try {
                e4.f2898f.x0(f6);
            } catch (RemoteException e6) {
                j.g("Unable to set app volume.", e6);
            }
        }
    }
}
