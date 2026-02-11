package com.google.android.gms.internal.ads;

import Q1.j;
import android.app.Activity;
import android.content.Context;
import android.os.RemoteException;
import android.webkit.WebView;
import java.lang.reflect.Method;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicReference;

public final class Vi implements C1779uh, C1736ti {

    /* renamed from: r  reason: collision with root package name */
    public final C1031dd f12450r;

    /* renamed from: s  reason: collision with root package name */
    public final Context f12451s;

    /* renamed from: t  reason: collision with root package name */
    public final C1118fd f12452t;

    /* renamed from: u  reason: collision with root package name */
    public final WebView f12453u;

    /* renamed from: v  reason: collision with root package name */
    public String f12454v;

    /* renamed from: w  reason: collision with root package name */
    public final A6 f12455w;

    public Vi(C1031dd ddVar, Context context, C1118fd fdVar, WebView webView, A6 a6) {
        this.f12450r = ddVar;
        this.f12451s = context;
        this.f12452t = fdVar;
        this.f12453u = webView;
        this.f12455w = a6;
    }

    public final void B(C1642rc rcVar, String str, String str2) {
        Context context = this.f12451s;
        C1118fd fdVar = this.f12452t;
        if (fdVar.e(context)) {
            try {
                fdVar.d(context, fdVar.a(context), this.f12450r.f13880t, rcVar.f16239r, rcVar.f16240s);
            } catch (RemoteException e4) {
                j.j("Remote Exception to get reward item.", e4);
            }
        }
    }

    public final void a() {
        this.f12450r.a(false);
    }

    public final void b() {
    }

    public final void c() {
    }

    public final void k() {
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v2, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v7, resolved type: java.lang.String} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void l() {
        /*
            r10 = this;
            com.google.android.gms.internal.ads.A6 r0 = com.google.android.gms.internal.ads.A6.APP_OPEN
            com.google.android.gms.internal.ads.A6 r1 = r10.f12455w
            if (r1 != r0) goto L_0x0007
            return
        L_0x0007:
            java.lang.String r0 = "getCurrentScreenName"
            com.google.android.gms.internal.ads.fd r2 = r10.f12452t
            android.content.Context r3 = r10.f12451s
            boolean r4 = r2.e(r3)
            java.lang.String r5 = ""
            if (r4 != 0) goto L_0x0016
            goto L_0x004f
        L_0x0016:
            java.util.concurrent.atomic.AtomicReference r4 = r2.f14158f
            java.lang.String r6 = "com.google.android.gms.measurement.AppMeasurement"
            r7 = 1
            boolean r6 = r2.m(r3, r6, r4, r7)
            if (r6 == 0) goto L_0x004f
            r6 = 0
            java.lang.reflect.Method r7 = r2.i(r3, r0)     // Catch:{ Exception -> 0x004c }
            java.lang.Object r8 = r4.get()     // Catch:{ Exception -> 0x004c }
            java.lang.Object[] r9 = new java.lang.Object[r6]     // Catch:{ Exception -> 0x004c }
            java.lang.Object r7 = r7.invoke(r8, r9)     // Catch:{ Exception -> 0x004c }
            java.lang.String r7 = (java.lang.String) r7     // Catch:{ Exception -> 0x004c }
            if (r7 != 0) goto L_0x0047
            java.lang.String r7 = "getCurrentScreenClass"
            java.lang.reflect.Method r3 = r2.i(r3, r7)     // Catch:{ Exception -> 0x004c }
            java.lang.Object r4 = r4.get()     // Catch:{ Exception -> 0x004c }
            java.lang.Object[] r7 = new java.lang.Object[r6]     // Catch:{ Exception -> 0x004c }
            java.lang.Object r3 = r3.invoke(r4, r7)     // Catch:{ Exception -> 0x004c }
            r7 = r3
            java.lang.String r7 = (java.lang.String) r7     // Catch:{ Exception -> 0x004c }
        L_0x0047:
            if (r7 != 0) goto L_0x004a
            goto L_0x004f
        L_0x004a:
            r5 = r7
            goto L_0x004f
        L_0x004c:
            r2.l(r0, r6)
        L_0x004f:
            r10.f12454v = r5
            java.lang.String r0 = java.lang.String.valueOf(r5)
            com.google.android.gms.internal.ads.A6 r2 = com.google.android.gms.internal.ads.A6.REWARD_BASED_VIDEO_AD
            if (r1 != r2) goto L_0x005c
            java.lang.String r1 = "/Rewarded"
            goto L_0x005e
        L_0x005c:
            java.lang.String r1 = "/Interstitial"
        L_0x005e:
            java.lang.String r0 = r0.concat(r1)
            r10.f12454v = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.Vi.l():void");
    }

    public final void p() {
        WebView webView = this.f12453u;
        if (!(webView == null || this.f12454v == null)) {
            Context context = webView.getContext();
            String str = this.f12454v;
            Class<String> cls = String.class;
            C1118fd fdVar = this.f12452t;
            if (fdVar.e(context) && (context instanceof Activity)) {
                AtomicReference atomicReference = fdVar.f14159g;
                if (fdVar.m(context, "com.google.firebase.analytics.FirebaseAnalytics", atomicReference, false)) {
                    ConcurrentHashMap concurrentHashMap = fdVar.f14160h;
                    Method method = (Method) concurrentHashMap.get("setCurrentScreen");
                    if (method == null) {
                        try {
                            method = context.getClassLoader().loadClass("com.google.firebase.analytics.FirebaseAnalytics").getDeclaredMethod("setCurrentScreen", new Class[]{Activity.class, cls, cls});
                            concurrentHashMap.put("setCurrentScreen", method);
                        } catch (Exception unused) {
                            fdVar.l("setCurrentScreen", false);
                            method = null;
                        }
                    }
                    try {
                        method.invoke(atomicReference.get(), new Object[]{(Activity) context, str, context.getPackageName()});
                    } catch (Exception unused2) {
                        fdVar.l("setCurrentScreen", false);
                    }
                }
            }
        }
        this.f12450r.a(true);
    }

    public final void r() {
    }
}
