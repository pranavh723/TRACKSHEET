package com.google.android.gms.internal.ads;

import F1.t;
import G2.a;
import G2.i;
import L1.m;
import M1.C0153n;
import M1.C0159q;
import M1.C0173x0;
import M1.r;
import P1.F;
import Q1.j;
import Z1.b;
import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.view.View;
import android.webkit.WebView;
import io.flutter.Build;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.Executor;
import org.json.JSONObject;

public final /* synthetic */ class Fi implements C1385li, C1531ow, t, C1220hr, C1772ua, C1816va, C0769Kg, Ri, a, C0959bu, C0914au {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f9654r;

    public Fi(int i6) {
        this.f9654r = 23;
    }

    public static Mm f(int i6, int i7, WebView webView, String str, String str2, String str3) {
        Object obj = null;
        if (!((Boolean) r.f3035d.f3038c.a(H7.f9983Y4)).booleanValue() || !C1766uB.f16902x.f19456s) {
            return null;
        }
        try {
            obj = new Gm(i7, i6, webView, str, str2, str3).c();
        } catch (RuntimeException e4) {
            m.f2706B.f2714g.g("omid exception", e4);
        }
        return (Mm) obj;
    }

    public static C0153n h(Q1.a aVar, WebView webView) {
        try {
            int i6 = aVar.f5012s;
            return new C0153n(C1605qi.a("Google", i6 + "." + aVar.f5013t), webView);
        } catch (RuntimeException e4) {
            m.f2706B.f2714g.g("omid exception", e4);
            return null;
        }
    }

    public static String j() {
        if (!((Boolean) r.f3035d.f3038c.a(H7.f9983Y4)).booleanValue()) {
            return null;
        }
        return "a.1.5.2-google_20241009";
    }

    public static final Set l(C1170gl glVar, Executor executor) {
        if (((Boolean) C1368l8.f14984a.p()).booleanValue()) {
            return Collections.singleton(new C2000zi(glVar, executor));
        }
        return Collections.EMPTY_SET;
    }

    public static void m(C1133fs fsVar, View view) {
        u(new Fm(fsVar, view, 1));
    }

    public static void n(C1133fs fsVar) {
        if (((Boolean) r.f3035d.f3038c.a(H7.f9983Y4)).booleanValue() && C1766uB.f16902x.f19456s) {
            u(new Hm(fsVar, 0));
        }
    }

    public static boolean o(Context context) {
        Object obj;
        if (!((Boolean) r.f3035d.f3038c.a(H7.f9983Y4)).booleanValue()) {
            j.i("Omid flag is disabled");
            return false;
        }
        try {
            obj = new C1702ss(context).a();
        } catch (RuntimeException e4) {
            m.f2706B.f2714g.g("omid exception", e4);
            obj = null;
        }
        Boolean bool = (Boolean) obj;
        if (bool == null || !bool.booleanValue()) {
            return false;
        }
        return true;
    }

    /* JADX WARNING: Removed duplicated region for block: B:17:0x0037  */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x0043  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static com.google.android.gms.internal.ads.C1177gs q(java.lang.String r4) {
        /*
            int r0 = r4.hashCode()
            r1 = -382745961(0xffffffffe92fc297, float:-1.3280059E25)
            r2 = 2
            r3 = 1
            if (r0 == r1) goto L_0x002a
            r1 = 112202875(0x6b0147b, float:6.6233935E-35)
            if (r0 == r1) goto L_0x0020
            r1 = 714893483(0x2a9c68ab, float:2.7783795E-13)
            if (r0 == r1) goto L_0x0016
            goto L_0x0034
        L_0x0016:
            java.lang.String r0 = "nativeDisplay"
            boolean r4 = r4.equals(r0)
            if (r4 == 0) goto L_0x0034
            r4 = r3
            goto L_0x0035
        L_0x0020:
            java.lang.String r0 = "video"
            boolean r4 = r4.equals(r0)
            if (r4 == 0) goto L_0x0034
            r4 = r2
            goto L_0x0035
        L_0x002a:
            java.lang.String r0 = "htmlDisplay"
            boolean r4 = r4.equals(r0)
            if (r4 == 0) goto L_0x0034
            r4 = 0
            goto L_0x0035
        L_0x0034:
            r4 = -1
        L_0x0035:
            if (r4 == 0) goto L_0x0043
            if (r4 == r3) goto L_0x0040
            if (r4 == r2) goto L_0x003d
            r4 = 0
            return r4
        L_0x003d:
            com.google.android.gms.internal.ads.gs r4 = com.google.android.gms.internal.ads.C1177gs.VIDEO
            return r4
        L_0x0040:
            com.google.android.gms.internal.ads.gs r4 = com.google.android.gms.internal.ads.C1177gs.NATIVE_DISPLAY
            return r4
        L_0x0043:
            com.google.android.gms.internal.ads.gs r4 = com.google.android.gms.internal.ads.C1177gs.HTML_DISPLAY
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.Fi.q(java.lang.String):com.google.android.gms.internal.ads.gs");
    }

    /* JADX WARNING: Removed duplicated region for block: B:17:0x0037  */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x0044  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static com.google.android.gms.internal.ads.C1264is r(java.lang.String r4) {
        /*
            int r0 = r4.hashCode()
            r1 = -1104128070(0xffffffffbe3057ba, float:-0.17220965)
            r2 = 1
            r3 = 2
            if (r0 == r1) goto L_0x002a
            r1 = 1318088141(0x4e906dcd, float:1.2115575E9)
            if (r0 == r1) goto L_0x0020
            r1 = 1988248512(0x768243c0, float:1.3210405E33)
            if (r0 == r1) goto L_0x0016
            goto L_0x0034
        L_0x0016:
            java.lang.String r0 = "onePixel"
            boolean r4 = r4.equals(r0)
            if (r4 == 0) goto L_0x0034
            r4 = r3
            goto L_0x0035
        L_0x0020:
            java.lang.String r0 = "definedByJavascript"
            boolean r4 = r4.equals(r0)
            if (r4 == 0) goto L_0x0034
            r4 = r2
            goto L_0x0035
        L_0x002a:
            java.lang.String r0 = "beginToRender"
            boolean r4 = r4.equals(r0)
            if (r4 == 0) goto L_0x0034
            r4 = 0
            goto L_0x0035
        L_0x0034:
            r4 = -1
        L_0x0035:
            if (r4 == 0) goto L_0x0044
            if (r4 == r2) goto L_0x0041
            if (r4 == r3) goto L_0x003e
            com.google.android.gms.internal.ads.is r4 = com.google.android.gms.internal.ads.C1264is.UNSPECIFIED
            return r4
        L_0x003e:
            com.google.android.gms.internal.ads.is r4 = com.google.android.gms.internal.ads.C1264is.ONE_PIXEL
            return r4
        L_0x0041:
            com.google.android.gms.internal.ads.is r4 = com.google.android.gms.internal.ads.C1264is.DEFINED_BY_JAVASCRIPT
            return r4
        L_0x0044:
            com.google.android.gms.internal.ads.is r4 = com.google.android.gms.internal.ads.C1264is.BEGIN_TO_RENDER
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.Fi.r(java.lang.String):com.google.android.gms.internal.ads.is");
    }

    public static C1307js s(String str) {
        if ("native".equals(str)) {
            return C1307js.NATIVE;
        }
        if ("javascript".equals(str)) {
            return C1307js.JAVASCRIPT;
        }
        return C1307js.NONE;
    }

    public static final void u(Runnable runnable) {
        try {
            runnable.run();
        } catch (RuntimeException e4) {
            m.f2706B.f2714g.g("omid exception", e4);
        }
    }

    public C0173x0 a() {
        return null;
    }

    public Iterator b(C1262iq iqVar, CharSequence charSequence) {
        return new Zt(charSequence);
    }

    public Object d(JSONObject jSONObject) {
        return new C1467nc(jSONObject);
    }

    public Object i(i iVar) {
        return Boolean.valueOf(iVar.m());
    }

    /* JADX WARNING: Removed duplicated region for block: B:23:0x0043 A[SYNTHETIC, Splitter:B:23:0x0043] */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x0062 A[SYNTHETIC, Splitter:B:34:0x0062] */
    /* JADX WARNING: Removed duplicated region for block: B:45:0x0081 A[SYNTHETIC, Splitter:B:45:0x0081] */
    /* JADX WARNING: Removed duplicated region for block: B:52:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:55:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:58:? A[RETURN, SYNTHETIC] */
    /* renamed from: k  reason: collision with other method in class */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void m12k(java.lang.Object r2) {
        /*
            r1 = this;
            int r0 = r1.f9654r
            switch(r0) {
                case 0: goto L_0x008c;
                case 1: goto L_0x006d;
                case 2: goto L_0x004e;
                case 3: goto L_0x002f;
                case 4: goto L_0x0029;
                case 16: goto L_0x0023;
                case 17: goto L_0x001d;
                case 18: goto L_0x0017;
                case 19: goto L_0x0011;
                case 21: goto L_0x000b;
                default: goto L_0x0005;
            }
        L_0x0005:
            com.google.android.gms.internal.ads.Ic r2 = (com.google.android.gms.internal.ads.C0751Ic) r2
            r2.b()
            return
        L_0x000b:
            Z1.a r2 = (Z1.a) r2
            r2.onAdMetadataChanged()
            return
        L_0x0011:
            O1.m r2 = (O1.m) r2
            r2.q1()
            return
        L_0x0017:
            com.google.android.gms.internal.ads.Qh r2 = (com.google.android.gms.internal.ads.Qh) r2
            r2.f()
            return
        L_0x001d:
            O1.m r2 = (O1.m) r2
            r2.j2()
            return
        L_0x0023:
            M1.x r2 = (M1.C0172x) r2
            r2.f()
            return
        L_0x0029:
            com.google.android.gms.internal.ads.tk r2 = (com.google.android.gms.internal.ads.C1738tk) r2
            r2.getClass()
            return
        L_0x002f:
            com.google.android.gms.internal.ads.tk r2 = (com.google.android.gms.internal.ads.C1738tk) r2
            com.google.android.gms.internal.ads.pj r2 = r2.f16769a
            M1.x0 r2 = r2.i()
            if (r2 != 0) goto L_0x003a
            goto L_0x003f
        L_0x003a:
            M1.y0 r2 = r2.d()     // Catch:{ RemoteException -> 0x003f }
            goto L_0x0040
        L_0x003f:
            r2 = 0
        L_0x0040:
            if (r2 != 0) goto L_0x0043
            goto L_0x004d
        L_0x0043:
            r2.d()     // Catch:{ RemoteException -> 0x0047 }
            goto L_0x004d
        L_0x0047:
            r2 = move-exception
            java.lang.String r0 = "Unable to call onVideoEnd()"
            Q1.j.j(r0, r2)
        L_0x004d:
            return
        L_0x004e:
            com.google.android.gms.internal.ads.tk r2 = (com.google.android.gms.internal.ads.C1738tk) r2
            com.google.android.gms.internal.ads.pj r2 = r2.f16769a
            M1.x0 r2 = r2.i()
            if (r2 != 0) goto L_0x0059
            goto L_0x005e
        L_0x0059:
            M1.y0 r2 = r2.d()     // Catch:{ RemoteException -> 0x005e }
            goto L_0x005f
        L_0x005e:
            r2 = 0
        L_0x005f:
            if (r2 != 0) goto L_0x0062
            goto L_0x006c
        L_0x0062:
            r2.b()     // Catch:{ RemoteException -> 0x0066 }
            goto L_0x006c
        L_0x0066:
            r2 = move-exception
            java.lang.String r0 = "Unable to call onVideoEnd()"
            Q1.j.j(r0, r2)
        L_0x006c:
            return
        L_0x006d:
            com.google.android.gms.internal.ads.tk r2 = (com.google.android.gms.internal.ads.C1738tk) r2
            com.google.android.gms.internal.ads.pj r2 = r2.f16769a
            M1.x0 r2 = r2.i()
            if (r2 != 0) goto L_0x0078
            goto L_0x007d
        L_0x0078:
            M1.y0 r2 = r2.d()     // Catch:{ RemoteException -> 0x007d }
            goto L_0x007e
        L_0x007d:
            r2 = 0
        L_0x007e:
            if (r2 != 0) goto L_0x0081
            goto L_0x008b
        L_0x0081:
            r2.f()     // Catch:{ RemoteException -> 0x0085 }
            goto L_0x008b
        L_0x0085:
            r2 = move-exception
            java.lang.String r0 = "Unable to call onVideoEnd()"
            Q1.j.j(r0, r2)
        L_0x008b:
            return
        L_0x008c:
            com.google.android.gms.internal.ads.F9 r2 = (com.google.android.gms.internal.ads.F9) r2
            r2.r()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.Fi.m12k(java.lang.Object):void");
    }

    public void onUserEarnedReward(b bVar) {
        int i6 = this.f9654r;
    }

    public JSONObject p(Object obj) {
        C1389lm lmVar = (C1389lm) obj;
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObject3 = new JSONObject();
        if (((Boolean) r.f3035d.f3038c.a(H7.Z8)).booleanValue()) {
            jSONObject2.put("ad_request_url", lmVar.f15107c.f15381f);
            jSONObject2.put("ad_request_post_body", lmVar.f15107c.f15378c);
        }
        jSONObject2.put("base_url", lmVar.f15107c.f15377b);
        jSONObject2.put("signals", lmVar.f15106b);
        C1521om omVar = lmVar.f15105a;
        jSONObject3.put("body", omVar.f15710c);
        jSONObject3.put("headers", C0159q.f3029f.f3030a.j(omVar.f15709b));
        jSONObject3.put("response_code", omVar.f15708a);
        jSONObject3.put("latency", omVar.f15711d);
        jSONObject.put("request", jSONObject2);
        jSONObject.put("response", jSONObject3);
        jSONObject.put("flags", lmVar.f15107c.f15383h);
        return jSONObject;
    }

    public void t(Throwable th) {
        switch (this.f9654r) {
            case 5:
                return;
            default:
                F.m("Notification of cache hit failed.");
                return;
        }
    }

    public /* synthetic */ Fi(int i6, byte b6) {
        this.f9654r = i6;
    }

    /* renamed from: a  reason: collision with other method in class */
    public Object m11a() {
        switch (this.f9654r) {
            case Build.API_LEVELS.API_25 /*25*/:
                return -1;
            case Build.API_LEVELS.API_26 /*26*/:
                return -1;
            case Build.API_LEVELS.API_27 /*27*/:
                HandlerThread handlerThread = new HandlerThread("OverlayDisplayService", 10);
                handlerThread.start();
                return new Handler(handlerThread.getLooper());
            default:
                throw new IllegalStateException();
        }
    }

    public Object k(Object obj) {
        JSONObject jSONObject = (JSONObject) obj;
        F.m("Ad request signals:");
        F.m(jSONObject.toString(2));
        return jSONObject;
    }

    private final void c(b bVar) {
    }

    private final void e(b bVar) {
    }

    private final void g(Throwable th) {
    }

    public void C(boolean z3, Context context, Ah ah) {
    }
}
