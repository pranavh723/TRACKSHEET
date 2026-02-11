package com.google.android.gms.internal.ads;

import A.j;
import B2.A0;
import C3.f;
import L1.m;
import M0.e;
import M1.C0127a;
import M1.C0153n;
import M1.C0159q;
import M1.r;
import N0.l;
import O1.c;
import O1.d;
import P1.C0332a;
import P1.E;
import P1.F;
import P1.K;
import Q1.a;
import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.graphics.Canvas;
import android.media.AudioManager;
import android.net.Uri;
import android.os.Looper;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import android.webkit.DownloadListener;
import android.webkit.ValueCallback;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.google.android.gms.ads.internal.overlay.AdOverlayInfoParcel;
import f2.i;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;
import org.json.JSONObject;
import q2.C2600e;

/* renamed from: com.google.android.gms.internal.ads.Ue  reason: case insensitive filesystem */
public final class C0837Ue extends WebView implements DownloadListener, ViewTreeObserver.OnGlobalLayoutListener, C0767Ke {

    /* renamed from: t0  reason: collision with root package name */
    public static final /* synthetic */ int f12210t0 = 0;

    /* renamed from: A  reason: collision with root package name */
    public C1700sq f12211A;

    /* renamed from: B  reason: collision with root package name */
    public C1788uq f12212B;

    /* renamed from: C  reason: collision with root package name */
    public boolean f12213C = false;

    /* renamed from: D  reason: collision with root package name */
    public boolean f12214D = false;
    public C0865Ye E;

    /* renamed from: F  reason: collision with root package name */
    public d f12215F;

    /* renamed from: G  reason: collision with root package name */
    public Mm f12216G;

    /* renamed from: H  reason: collision with root package name */
    public Lm f12217H;
    public C0920b I;

    /* renamed from: J  reason: collision with root package name */
    public final String f12218J;

    /* renamed from: K  reason: collision with root package name */
    public boolean f12219K;

    /* renamed from: L  reason: collision with root package name */
    public boolean f12220L;

    /* renamed from: M  reason: collision with root package name */
    public boolean f12221M;

    /* renamed from: N  reason: collision with root package name */
    public boolean f12222N;

    /* renamed from: O  reason: collision with root package name */
    public Boolean f12223O;

    /* renamed from: P  reason: collision with root package name */
    public boolean f12224P = true;

    /* renamed from: Q  reason: collision with root package name */
    public final String f12225Q = "";

    /* renamed from: R  reason: collision with root package name */
    public C0851We f12226R;

    /* renamed from: S  reason: collision with root package name */
    public boolean f12227S;

    /* renamed from: T  reason: collision with root package name */
    public boolean f12228T;
    public C8 U;

    /* renamed from: V  reason: collision with root package name */
    public C1038dk f12229V;

    /* renamed from: W  reason: collision with root package name */
    public C0927b6 f12230W;

    /* renamed from: a0  reason: collision with root package name */
    public int f12231a0;

    /* renamed from: b0  reason: collision with root package name */
    public int f12232b0;

    /* renamed from: c0  reason: collision with root package name */
    public L7 f12233c0;

    /* renamed from: d0  reason: collision with root package name */
    public final L7 f12234d0;

    /* renamed from: e0  reason: collision with root package name */
    public L7 f12235e0;

    /* renamed from: f0  reason: collision with root package name */
    public final Xi f12236f0;

    /* renamed from: g0  reason: collision with root package name */
    public int f12237g0;

    /* renamed from: h0  reason: collision with root package name */
    public d f12238h0;

    /* renamed from: i0  reason: collision with root package name */
    public boolean f12239i0;

    /* renamed from: j0  reason: collision with root package name */
    public final E f12240j0;
    public int k0 = -1;

    /* renamed from: l0  reason: collision with root package name */
    public int f12241l0 = -1;

    /* renamed from: m0  reason: collision with root package name */
    public int f12242m0 = -1;
    public int n0 = -1;

    /* renamed from: o0  reason: collision with root package name */
    public int f12243o0 = -1;

    /* renamed from: p0  reason: collision with root package name */
    public HashMap f12244p0;

    /* renamed from: q0  reason: collision with root package name */
    public final WindowManager f12245q0;

    /* renamed from: r  reason: collision with root package name */
    public final C0988cf f12246r;

    /* renamed from: r0  reason: collision with root package name */
    public final C1937y6 f12247r0;

    /* renamed from: s  reason: collision with root package name */
    public final T4 f12248s;

    /* renamed from: s0  reason: collision with root package name */
    public boolean f12249s0;

    /* renamed from: t  reason: collision with root package name */
    public final Eq f12250t;

    /* renamed from: u  reason: collision with root package name */
    public final W7 f12251u;

    /* renamed from: v  reason: collision with root package name */
    public final a f12252v;

    /* renamed from: w  reason: collision with root package name */
    public C1747tt f12253w;

    /* renamed from: x  reason: collision with root package name */
    public final j f12254x;

    /* renamed from: y  reason: collision with root package name */
    public final DisplayMetrics f12255y;

    /* renamed from: z  reason: collision with root package name */
    public final float f12256z;

    /* JADX WARNING: type inference failed for: r5v23, types: [java.lang.Object, J2.d] */
    public C0837Ue(C0988cf cfVar, C0920b bVar, String str, boolean z3, T4 t4, W7 w7, a aVar, C1747tt ttVar, j jVar, C1937y6 y6Var, C1700sq sqVar, C1788uq uqVar, Eq eq) {
        super(cfVar);
        C1788uq uqVar2;
        String str2;
        f c2;
        this.f12246r = cfVar;
        this.I = bVar;
        this.f12218J = str;
        this.f12221M = z3;
        this.f12248s = t4;
        this.f12250t = eq;
        this.f12251u = w7;
        this.f12252v = aVar;
        this.f12253w = ttVar;
        this.f12254x = jVar;
        WindowManager windowManager = (WindowManager) getContext().getSystemService("window");
        this.f12245q0 = windowManager;
        K k5 = m.f2706B.f2710c;
        DisplayMetrics displayMetrics = new DisplayMetrics();
        windowManager.getDefaultDisplay().getMetrics(displayMetrics);
        this.f12255y = displayMetrics;
        this.f12256z = displayMetrics.density;
        this.f12247r0 = y6Var;
        this.f12211A = sqVar;
        this.f12212B = uqVar;
        this.f12240j0 = new E(cfVar.f13691a, this, this);
        this.f12249s0 = false;
        setBackgroundColor(0);
        if (((Boolean) r.f3035d.f3038c.a(H7.nb)).booleanValue()) {
            setSoundEffectsEnabled(false);
        }
        WebSettings settings = getSettings();
        settings.setAllowFileAccess(false);
        try {
            settings.setJavaScriptEnabled(true);
        } catch (NullPointerException e4) {
            Q1.j.g("Unable to enable Javascript.", e4);
        }
        settings.setSavePassword(false);
        settings.setSupportMultipleWindows(true);
        settings.setJavaScriptCanOpenWindowsAutomatically(true);
        D7 d7 = H7.mb;
        r rVar = r.f3035d;
        if (((Boolean) rVar.f3038c.a(d7)).booleanValue()) {
            settings.setMixedContentMode(1);
        } else {
            settings.setMixedContentMode(2);
        }
        if (((Boolean) rVar.f3038c.a(H7.Oc)).booleanValue()) {
            settings.setGeolocationEnabled(false);
        }
        m mVar = m.f2706B;
        settings.setUserAgentString(mVar.f2710c.x(cfVar, aVar.f5011r));
        Context context = getContext();
        C2600e.n(context, new A0(context, 5, settings));
        settings.setAllowFileAccessFromFileURLs(false);
        settings.setAllowUniversalAccessFromFileURLs(false);
        settings.setMediaPlaybackRequiresUserGesture(false);
        setDownloadListener(this);
        j0();
        addJavascriptInterface(new C0858Xe(this, new X4(14, (Object) this)), "googleAdsJsInterface");
        removeJavascriptInterface("accessibility");
        removeJavascriptInterface("accessibilityTraversal");
        Xi xi = this.f12236f0;
        if (!(xi == null || (c2 = mVar.f2714g.c()) == null)) {
            ((ArrayBlockingQueue) c2.f1681b).offer((N7) xi.f12734t);
        }
        N7 n7 = new N7(this.f12218J);
        Xi xi2 = new Xi(n7);
        this.f12236f0 = xi2;
        synchronized (n7.f11103c) {
            try {
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
        if (!(!((Boolean) rVar.f3038c.a(H7.f9943S1)).booleanValue() || (uqVar2 = this.f12212B) == null || (str2 = uqVar2.f17077b) == null)) {
            n7.b("gqi", str2);
        }
        L7 d6 = N7.d();
        this.f12234d0 = d6;
        ((HashMap) xi2.f12733s).put("native:view_create", d6);
        this.f12235e0 = null;
        this.f12233c0 = null;
        if (J2.d.f2504s == null) {
            J2.d.f2504s = new Object();
        }
        J2.d dVar = J2.d.f2504s;
        dVar.getClass();
        F.m("Updating user agent.");
        String defaultUserAgent = WebSettings.getDefaultUserAgent(cfVar);
        if (!defaultUserAgent.equals(dVar.f2505r)) {
            if (i.a(cfVar) == null) {
                cfVar.getSharedPreferences("admob_user_agent", 0).edit().putString("user_agent", WebSettings.getDefaultUserAgent(cfVar)).apply();
            }
            dVar.f2505r = defaultUserAgent;
        }
        F.m("User agent is updated.");
        mVar.f2714g.j.incrementAndGet();
    }

    public final void A() {
        C0865Ye ye = this.E;
        if (ye != null) {
            ye.A();
        }
    }

    public final void A0(int i6) {
        L7 l7 = this.f12234d0;
        Xi xi = this.f12236f0;
        if (i6 == 0) {
            C7.p((N7) xi.f12734t, l7, "aebb2");
        }
        C7.p((N7) xi.f12734t, l7, "aeh2");
        xi.getClass();
        ((N7) xi.f12734t).b("close_type", String.valueOf(i6));
        HashMap hashMap = new HashMap(2);
        hashMap.put("closetype", String.valueOf(i6));
        hashMap.put("version", this.f12252v.f5011r);
        a("onhide", hashMap);
    }

    public final synchronized void B() {
        C1747tt ttVar = this.f12253w;
        if (ttVar != null) {
            ttVar.B();
        }
    }

    public final synchronized boolean B0() {
        return this.f12231a0 > 0;
    }

    public final void C0() {
        this.f12249s0 = true;
    }

    public final synchronized void D(boolean z3) {
        this.f12224P = z3;
    }

    public final C1700sq D0() {
        return this.f12211A;
    }

    public final synchronized void E0() {
        try {
            HashMap hashMap = this.f12244p0;
            if (hashMap != null) {
                for (C1513oe h6 : hashMap.values()) {
                    h6.h();
                }
            }
            this.f12244p0 = null;
        } catch (Throwable th) {
            while (true) {
                throw th;
            }
        }
    }

    public final synchronized void F() {
        C1038dk dkVar = this.f12229V;
        if (dkVar != null) {
            K.f4520l.post(new O4(28, (Object) dkVar));
        }
    }

    public final boolean F0() {
        return false;
    }

    public final synchronized d G() {
        return this.f12238h0;
    }

    public final synchronized String G0() {
        return this.f12218J;
    }

    public final synchronized void H0(int i6) {
        this.f12237g0 = i6;
    }

    public final /* synthetic */ C0865Ye I() {
        return this.E;
    }

    public final void I0(String str, Sn sn) {
        C0865Ye ye = this.E;
        if (ye != null) {
            synchronized (ye.f12915u) {
                try {
                    List<C1852w9> list = (List) ye.f12914t.get(str);
                    if (list != null) {
                        ArrayList arrayList = new ArrayList();
                        for (C1852w9 w9Var : list) {
                            if ((w9Var instanceof C1159ga) && ((C1159ga) w9Var).f14278r.equals((C1852w9) sn.f11889s)) {
                                arrayList.add(w9Var);
                            }
                        }
                        list.removeAll(arrayList);
                    }
                } finally {
                }
            }
        }
    }

    public final void J(int i6, boolean z3, boolean z6) {
        C0127a aVar;
        Ci ci;
        Ci ci2;
        Em em;
        int i7;
        boolean z7;
        C0127a aVar2;
        C0865Ye ye = this.E;
        C0816Re re = ye.f12912r;
        boolean E6 = C0865Ye.E(re.f11636r.r0(), re);
        boolean z8 = true;
        if (!E6 && z6) {
            z8 = false;
        }
        if (E6) {
            aVar = null;
            ci = null;
        } else {
            aVar = ye.f12916v;
            ci = null;
        }
        O1.m mVar = ye.f12917w;
        Em em2 = ci;
        c cVar = ye.f12900L;
        a aVar3 = re.f11636r.f12252v;
        if (z8) {
            ci2 = em2;
        } else {
            ci2 = ye.f12892B;
        }
        if (C0865Ye.C(re)) {
            em = ye.f12910W;
            i7 = i6;
            z7 = z3;
            aVar2 = aVar;
        } else {
            em = em2;
            i7 = i6;
            aVar2 = aVar;
            z7 = z3;
        }
        ye.n0(new AdOverlayInfoParcel(aVar2, mVar, cVar, re, z7, i7, aVar3, ci2, em));
    }

    /* JADX WARNING: Code restructure failed: missing block: B:27:0x0030, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized void J0(boolean r4) {
        /*
            r3 = this;
            monitor-enter(r3)
            int r0 = r3.f12231a0     // Catch:{ all -> 0x002d }
            r1 = 1
            if (r1 == r4) goto L_0x0008
            r4 = -1
            goto L_0x0009
        L_0x0008:
            r4 = r1
        L_0x0009:
            int r0 = r0 + r4
            r3.f12231a0 = r0     // Catch:{ all -> 0x002d }
            if (r0 > 0) goto L_0x002f
            O1.d r4 = r3.f12215F     // Catch:{ all -> 0x002d }
            if (r4 == 0) goto L_0x002f
            java.lang.Object r0 = r4.E     // Catch:{ all -> 0x002d }
            monitor-enter(r0)     // Catch:{ all -> 0x002d }
            r4.f3587H = r1     // Catch:{ all -> 0x0026 }
            B2.e0 r1 = r4.f3586G     // Catch:{ all -> 0x0026 }
            if (r1 == 0) goto L_0x0028
            P1.G r2 = P1.K.f4520l     // Catch:{ all -> 0x0026 }
            r2.removeCallbacks(r1)     // Catch:{ all -> 0x0026 }
            B2.e0 r4 = r4.f3586G     // Catch:{ all -> 0x0026 }
            r2.post(r4)     // Catch:{ all -> 0x0026 }
            goto L_0x0028
        L_0x0026:
            r4 = move-exception
            goto L_0x002b
        L_0x0028:
            monitor-exit(r0)     // Catch:{ all -> 0x0026 }
            monitor-exit(r3)
            return
        L_0x002b:
            monitor-exit(r0)     // Catch:{ all -> 0x0026 }
            throw r4     // Catch:{ all -> 0x002d }
        L_0x002d:
            r4 = move-exception
            goto L_0x0031
        L_0x002f:
            monitor-exit(r3)
            return
        L_0x0031:
            monitor-exit(r3)     // Catch:{ all -> 0x002d }
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C0837Ue.J0(boolean):void");
    }

    public final synchronized void K(int i6) {
        d dVar = this.f12215F;
        if (dVar != null) {
            dVar.c4(i6);
        }
    }

    public final synchronized void K0(Lm lm) {
        this.f12217H = lm;
    }

    public final View L() {
        return this;
    }

    public final synchronized String L0() {
        return this.f12225Q;
    }

    public final void M0(String str, String str2) {
        C0865Ye ye = this.E;
        ye.getClass();
        C0816Re re = ye.f12912r;
        ye.n0(new AdOverlayInfoParcel(re, re.f11636r.f12252v, str, str2, ye.f12910W));
    }

    public final synchronized void N(C0851We we) {
        if (this.f12226R != null) {
            Q1.j.f("Attempt to create multiple AdWebViewVideoControllers.");
        } else {
            this.f12226R = we;
        }
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(3:21|22|23) */
    /* JADX WARNING: Code restructure failed: missing block: B:22:?, code lost:
        R(java.lang.Boolean.FALSE);
     */
    /* JADX WARNING: Missing exception handler attribute for start block: B:21:0x0024 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void O(java.lang.String r4) {
        /*
            r3 = this;
            monitor-enter(r3)
            java.lang.Boolean r0 = r3.f12223O     // Catch:{ all -> 0x0071 }
            monitor-exit(r3)
            r1 = 0
            if (r0 != 0) goto L_0x0030
            monitor-enter(r3)
            L1.m r0 = L1.m.f2706B     // Catch:{ all -> 0x0022 }
            com.google.android.gms.internal.ads.xd r0 = r0.f2714g     // Catch:{ all -> 0x0022 }
            java.lang.Object r2 = r0.f17588a     // Catch:{ all -> 0x0022 }
            monitor-enter(r2)     // Catch:{ all -> 0x0022 }
            java.lang.Boolean r0 = r0.f17596i     // Catch:{ all -> 0x002b }
            monitor-exit(r2)     // Catch:{ all -> 0x002b }
            r3.f12223O = r0     // Catch:{ all -> 0x0022 }
            if (r0 != 0) goto L_0x0020
            java.lang.String r0 = "(function(){})()"
            r3.evaluateJavascript(r0, r1)     // Catch:{ IllegalStateException -> 0x0024 }
            java.lang.Boolean r0 = java.lang.Boolean.TRUE     // Catch:{ IllegalStateException -> 0x0024 }
            r3.R(r0)     // Catch:{ IllegalStateException -> 0x0024 }
        L_0x0020:
            monitor-exit(r3)
            goto L_0x0030
        L_0x0022:
            r4 = move-exception
            goto L_0x002e
        L_0x0024:
            java.lang.Boolean r0 = java.lang.Boolean.FALSE     // Catch:{ all -> 0x0022 }
            r3.R(r0)     // Catch:{ all -> 0x0022 }
            monitor-exit(r3)
            goto L_0x0030
        L_0x002b:
            r4 = move-exception
            monitor-exit(r2)     // Catch:{ all -> 0x002b }
            throw r4     // Catch:{ all -> 0x0022 }
        L_0x002e:
            monitor-exit(r3)     // Catch:{ all -> 0x0022 }
            throw r4
        L_0x0030:
            monitor-enter(r3)
            java.lang.Boolean r0 = r3.f12223O     // Catch:{ all -> 0x006e }
            monitor-exit(r3)
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L_0x0051
            monitor-enter(r3)
            boolean r0 = r3.Q()     // Catch:{ all -> 0x0046 }
            if (r0 != 0) goto L_0x0048
            r3.evaluateJavascript(r4, r1)     // Catch:{ all -> 0x0046 }
            monitor-exit(r3)
            goto L_0x006b
        L_0x0046:
            r4 = move-exception
            goto L_0x004f
        L_0x0048:
            java.lang.String r4 = "#004 The webview is destroyed. Ignoring action."
            Q1.j.i(r4)     // Catch:{ all -> 0x0046 }
            monitor-exit(r3)
            goto L_0x006b
        L_0x004f:
            monitor-exit(r3)     // Catch:{ all -> 0x0046 }
            throw r4
        L_0x0051:
            java.lang.String r0 = "javascript:"
            java.lang.String r4 = r0.concat(r4)
            monitor-enter(r3)
            boolean r0 = r3.Q()     // Catch:{ all -> 0x0063 }
            if (r0 != 0) goto L_0x0065
            r3.loadUrl(r4)     // Catch:{ all -> 0x0063 }
            monitor-exit(r3)
            goto L_0x006b
        L_0x0063:
            r4 = move-exception
            goto L_0x006c
        L_0x0065:
            java.lang.String r4 = "#004 The webview is destroyed. Ignoring action."
            Q1.j.i(r4)     // Catch:{ all -> 0x0063 }
            monitor-exit(r3)
        L_0x006b:
            return
        L_0x006c:
            monitor-exit(r3)     // Catch:{ all -> 0x0063 }
            throw r4
        L_0x006e:
            r4 = move-exception
            monitor-exit(r3)     // Catch:{ all -> 0x006e }
            throw r4
        L_0x0071:
            r4 = move-exception
            monitor-exit(r3)     // Catch:{ all -> 0x0071 }
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C0837Ue.O(java.lang.String):void");
    }

    public final void O0() {
        boolean z3;
        float f6;
        HashMap hashMap = new HashMap(3);
        m mVar = m.f2706B;
        C0332a aVar = mVar.f2715h;
        synchronized (aVar) {
            z3 = aVar.f4532a;
        }
        hashMap.put("app_muted", String.valueOf(z3));
        hashMap.put("app_volume", String.valueOf(mVar.f2715h.a()));
        AudioManager audioManager = (AudioManager) getContext().getSystemService("audio");
        if (audioManager != null) {
            int streamMaxVolume = audioManager.getStreamMaxVolume(3);
            int streamVolume = audioManager.getStreamVolume(3);
            if (streamMaxVolume != 0) {
                f6 = ((float) streamVolume) / ((float) streamMaxVolume);
                hashMap.put("device_volume", String.valueOf(f6));
                a("volume", hashMap);
            }
        }
        f6 = 0.0f;
        hashMap.put("device_volume", String.valueOf(f6));
        a("volume", hashMap);
    }

    public final synchronized C0920b P() {
        return this.I;
    }

    public final void P0() {
        d Y5 = Y();
        if (Y5 != null) {
            Y5.f3583C.f3615s = true;
        }
    }

    public final synchronized boolean Q() {
        return this.f12220L;
    }

    public final ArrayList Q0() {
        return new ArrayList();
    }

    public final void R(Boolean bool) {
        synchronized (this) {
            this.f12223O = bool;
        }
        C1907xd xdVar = m.f2706B.f2714g;
        synchronized (xdVar.f17588a) {
            xdVar.f17596i = bool;
        }
    }

    public final synchronized void R0(boolean z3) {
        boolean z6;
        d dVar = this.f12215F;
        if (dVar != null) {
            C0865Ye ye = this.E;
            synchronized (ye.f12915u) {
                z6 = ye.f12897H;
            }
            dVar.i4(z6, z3);
            return;
        }
        this.f12219K = z3;
    }

    public final synchronized C8 S() {
        return this.U;
    }

    public final synchronized void S0(C0920b bVar) {
        this.I = bVar;
        requestLayout();
    }

    public final void T(boolean z3, int i6, String str, boolean z6, boolean z7) {
        C0127a aVar;
        C0781Me me;
        Ci ci;
        C0865Ye ye = this.E;
        C0816Re re = ye.f12912r;
        boolean r02 = re.f11636r.r0();
        boolean E6 = C0865Ye.E(r02, re);
        boolean z8 = true;
        if (!E6 && z6) {
            z8 = false;
        }
        boolean z9 = r02;
        if (E6) {
            aVar = null;
        } else {
            aVar = ye.f12916v;
        }
        if (z9) {
            me = null;
        } else {
            me = new C0781Me(re, ye.f12917w);
        }
        C1501o9 o9Var = ye.f12920z;
        Em em = null;
        C1545p9 p9Var = ye.f12891A;
        boolean z10 = z8;
        C0781Me me2 = me;
        C1501o9 o9Var2 = o9Var;
        c cVar = ye.f12900L;
        a aVar2 = re.f11636r.f12252v;
        if (z10) {
            ci = null;
        } else {
            ci = ye.f12892B;
        }
        if (C0865Ye.C(re)) {
            em = ye.f12910W;
        }
        ye.n0(new AdOverlayInfoParcel(aVar, me2, o9Var2, p9Var, cVar, re, z3, i6, str, aVar2, ci, em, z7));
    }

    public final void T0(String str, C1852w9 w9Var) {
        C0865Ye ye = this.E;
        if (ye != null) {
            synchronized (ye.f12915u) {
                try {
                    List list = (List) ye.f12914t.get(str);
                    if (list != null) {
                        list.remove(w9Var);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public final N2.c U() {
        W7 w7 = this.f12251u;
        if (w7 == null) {
            return C1662rw.f16339s;
        }
        return (C1443mw) C7.F0(C1443mw.r(C1662rw.f16339s), ((Long) C1238i8.f14523c.p()).longValue(), TimeUnit.MILLISECONDS, w7.f12513c);
    }

    public final synchronized void U0(String str, String str2) {
        Throwable th;
        String str3;
        try {
            if (!Q()) {
                String str4 = (String) r.f3035d.f3038c.a(H7.U);
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("version", str4);
                jSONObject.put("sdk", "Google Mobile Ads");
                jSONObject.put("sdkVersion", "12.4.51-000");
                try {
                    str3 = "<script>Object.defineProperty(window,'MRAID_ENV',{get:function(){return " + jSONObject.toString() + "}});</script>";
                } catch (Throwable th2) {
                    th = th2;
                    throw th;
                }
                try {
                    super.loadDataWithBaseURL(str, C0872Ze.b(str2, str3), "text/html", "UTF-8", (String) null);
                } catch (Throwable th3) {
                    th = th3;
                    th = th;
                    throw th;
                }
            } else {
                Q1.j.i("#004 The webview is destroyed. Ignoring action.");
            }
        } catch (JSONException e4) {
            Q1.j.j("Unable to build MRAID_ENV", e4);
            str3 = null;
        } catch (Throwable th4) {
            th = th4;
            th = th;
            throw th;
        }
    }

    public final void V(boolean z3) {
        this.E.U = z3;
    }

    public final synchronized boolean V0() {
        return this.f12224P;
    }

    public final Eq W() {
        return this.f12250t;
    }

    public final synchronized Lm X() {
        return this.f12217H;
    }

    public final synchronized d Y() {
        return this.f12215F;
    }

    public final synchronized void Z(d dVar) {
        this.f12238h0 = dVar;
    }

    public final void a(String str, Map map) {
        try {
            j(str, C0159q.f3029f.f3030a.j(map));
        } catch (JSONException unused) {
            Q1.j.i("Could not convert parameters to JSON.");
        }
    }

    public final void a0() {
        if (this.f12233c0 == null) {
            Xi xi = this.f12236f0;
            C7.p((N7) xi.f12734t, this.f12234d0, "aes2");
            L7 d6 = N7.d();
            this.f12233c0 = d6;
            ((HashMap) xi.f12733s).put("native:view_show", d6);
        }
        HashMap hashMap = new HashMap(1);
        hashMap.put("version", this.f12252v.f5011r);
        a("onshow", hashMap);
    }

    public final synchronized Mm b0() {
        return this.f12216G;
    }

    public final synchronized int c() {
        return this.f12237g0;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:26:0x008d, code lost:
        if (r10.f12243o0 != r9) goto L_0x0091;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:35:0x00ad, code lost:
        if (r10.f12243o0 != r9) goto L_0x00af;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean c0() {
        /*
            r10 = this;
            com.google.android.gms.internal.ads.Ye r0 = r10.E
            java.lang.Object r1 = r0.f12915u
            monitor-enter(r1)
            boolean r0 = r0.f12897H     // Catch:{ all -> 0x00c9 }
            monitor-exit(r1)     // Catch:{ all -> 0x00c9 }
            r1 = 0
            if (r0 != 0) goto L_0x0013
            com.google.android.gms.internal.ads.Ye r0 = r10.E
            boolean r0 = r0.j()
            if (r0 == 0) goto L_0x0090
        L_0x0013:
            M1.q r0 = M1.C0159q.f3029f
            Q1.e r0 = r0.f3030a
            android.util.DisplayMetrics r0 = r10.f12255y
            int r2 = r0.widthPixels
            float r2 = (float) r2
            float r3 = r0.density
            float r2 = r2 / r3
            int r4 = java.lang.Math.round(r2)
            int r2 = r0.heightPixels
            float r2 = (float) r2
            float r3 = r0.density
            float r2 = r2 / r3
            int r5 = java.lang.Math.round(r2)
            com.google.android.gms.internal.ads.cf r2 = r10.f12246r
            android.app.Activity r2 = r2.f13691a
            r3 = 1
            if (r2 == 0) goto L_0x0059
            android.view.Window r6 = r2.getWindow()
            if (r6 != 0) goto L_0x003b
            goto L_0x0059
        L_0x003b:
            L1.m r6 = L1.m.f2706B
            P1.K r6 = r6.f2710c
            int[] r2 = P1.K.m(r2)
            r6 = r2[r1]
            float r6 = (float) r6
            float r7 = r0.density
            float r6 = r6 / r7
            int r6 = java.lang.Math.round(r6)
            r2 = r2[r3]
            float r2 = (float) r2
            float r7 = r0.density
            float r2 = r2 / r7
            int r2 = java.lang.Math.round(r2)
            r7 = r2
            goto L_0x005b
        L_0x0059:
            r6 = r4
            r7 = r5
        L_0x005b:
            L1.m r2 = L1.m.f2706B
            P1.K r2 = r2.f2710c
            android.view.WindowManager r2 = r10.f12245q0
            android.view.Display r2 = r2.getDefaultDisplay()
            int r9 = r2.getRotation()
            int r2 = r10.f12241l0
            if (r2 != r4) goto L_0x0091
            int r2 = r10.k0
            if (r2 != r5) goto L_0x0091
            int r2 = r10.f12242m0
            if (r2 != r6) goto L_0x0091
            int r2 = r10.n0
            if (r2 != r7) goto L_0x0091
            com.google.android.gms.internal.ads.D7 r2 = com.google.android.gms.internal.ads.H7.f9974X
            M1.r r8 = M1.r.f3035d
            com.google.android.gms.internal.ads.F7 r8 = r8.f3038c
            java.lang.Object r2 = r8.a(r2)
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            if (r2 == 0) goto L_0x0090
            int r2 = r10.f12243o0
            if (r2 == r9) goto L_0x0090
            goto L_0x0091
        L_0x0090:
            return r1
        L_0x0091:
            int r2 = r10.f12241l0
            if (r2 != r4) goto L_0x00af
            int r2 = r10.k0
            if (r2 != r5) goto L_0x00af
            com.google.android.gms.internal.ads.D7 r2 = com.google.android.gms.internal.ads.H7.f9974X
            M1.r r8 = M1.r.f3035d
            com.google.android.gms.internal.ads.F7 r8 = r8.f3038c
            java.lang.Object r2 = r8.a(r2)
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            if (r2 == 0) goto L_0x00b0
            int r2 = r10.f12243o0
            if (r2 == r9) goto L_0x00b0
        L_0x00af:
            r1 = r3
        L_0x00b0:
            r10.f12241l0 = r4
            r10.k0 = r5
            r10.f12242m0 = r6
            r10.n0 = r7
            r10.f12243o0 = r9
            com.google.android.gms.internal.ads.Vb r3 = new com.google.android.gms.internal.ads.Vb
            java.lang.String r2 = ""
            r8 = 9
            r3.<init>(r8, r10, r2)
            float r8 = r0.density
            r3.u(r4, r5, r6, r7, r8, r9)
            return r1
        L_0x00c9:
            r0 = move-exception
            monitor-exit(r1)     // Catch:{ all -> 0x00c9 }
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C0837Ue.c0():boolean");
    }

    public final Activity d() {
        return this.f12246r.f13691a;
    }

    public final T4 d0() {
        return this.f12248s;
    }

    /* JADX WARNING: Removed duplicated region for block: B:21:0x003f A[Catch:{ all -> 0x0055 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized void destroy() {
        /*
            r5 = this;
            monitor-enter(r5)
            com.google.android.gms.internal.ads.Xi r0 = r5.f12236f0     // Catch:{ all -> 0x0055 }
            if (r0 != 0) goto L_0x0006
            goto L_0x001b
        L_0x0006:
            L1.m r1 = L1.m.f2706B     // Catch:{ all -> 0x0055 }
            com.google.android.gms.internal.ads.xd r1 = r1.f2714g     // Catch:{ all -> 0x0055 }
            C3.f r1 = r1.c()     // Catch:{ all -> 0x0055 }
            if (r1 == 0) goto L_0x001b
            java.lang.Object r1 = r1.f1681b     // Catch:{ all -> 0x0055 }
            java.util.concurrent.ArrayBlockingQueue r1 = (java.util.concurrent.ArrayBlockingQueue) r1     // Catch:{ all -> 0x0055 }
            java.lang.Object r0 = r0.f12734t     // Catch:{ all -> 0x0055 }
            com.google.android.gms.internal.ads.N7 r0 = (com.google.android.gms.internal.ads.N7) r0     // Catch:{ all -> 0x0055 }
            r1.offer(r0)     // Catch:{ all -> 0x0055 }
        L_0x001b:
            P1.E r0 = r5.f12240j0     // Catch:{ all -> 0x0055 }
            r1 = 0
            r0.f4485e = r1     // Catch:{ all -> 0x0055 }
            android.app.Activity r2 = r0.f4482b     // Catch:{ all -> 0x0055 }
            r3 = 0
            if (r2 != 0) goto L_0x0026
            goto L_0x0046
        L_0x0026:
            boolean r4 = r0.f4483c     // Catch:{ all -> 0x0055 }
            if (r4 == 0) goto L_0x0046
            android.view.Window r2 = r2.getWindow()     // Catch:{ all -> 0x0055 }
            if (r2 != 0) goto L_0x0031
            goto L_0x003c
        L_0x0031:
            android.view.View r2 = r2.getDecorView()     // Catch:{ all -> 0x0055 }
            if (r2 == 0) goto L_0x003c
            android.view.ViewTreeObserver r2 = r2.getViewTreeObserver()     // Catch:{ all -> 0x0055 }
            goto L_0x003d
        L_0x003c:
            r2 = r3
        L_0x003d:
            if (r2 == 0) goto L_0x0044
            com.google.android.gms.internal.ads.Ue r4 = r0.f4486f     // Catch:{ all -> 0x0055 }
            r2.removeOnGlobalLayoutListener(r4)     // Catch:{ all -> 0x0055 }
        L_0x0044:
            r0.f4483c = r1     // Catch:{ all -> 0x0055 }
        L_0x0046:
            O1.d r0 = r5.f12215F     // Catch:{ all -> 0x0055 }
            if (r0 == 0) goto L_0x0057
            r0.r()     // Catch:{ all -> 0x0055 }
            O1.d r0 = r5.f12215F     // Catch:{ all -> 0x0055 }
            r0.m()     // Catch:{ all -> 0x0055 }
            r5.f12215F = r3     // Catch:{ all -> 0x0055 }
            goto L_0x0057
        L_0x0055:
            r0 = move-exception
            goto L_0x00be
        L_0x0057:
            r5.f12216G = r3     // Catch:{ all -> 0x0055 }
            r5.f12217H = r3     // Catch:{ all -> 0x0055 }
            com.google.android.gms.internal.ads.Ye r0 = r5.E     // Catch:{ all -> 0x0055 }
            r0.O()     // Catch:{ all -> 0x0055 }
            r5.f12230W = r3     // Catch:{ all -> 0x0055 }
            r5.f12253w = r3     // Catch:{ all -> 0x0055 }
            r5.setOnClickListener(r3)     // Catch:{ all -> 0x0055 }
            r5.setOnTouchListener(r3)     // Catch:{ all -> 0x0055 }
            boolean r0 = r5.f12220L     // Catch:{ all -> 0x0055 }
            if (r0 == 0) goto L_0x0070
            monitor-exit(r5)
            return
        L_0x0070:
            L1.m r0 = L1.m.f2706B     // Catch:{ all -> 0x0055 }
            com.google.android.gms.internal.ads.je r0 = r0.f2732z     // Catch:{ all -> 0x0055 }
            r0.b(r5)     // Catch:{ all -> 0x0055 }
            r5.E0()     // Catch:{ all -> 0x0055 }
            r0 = 1
            r5.f12220L = r0     // Catch:{ all -> 0x0055 }
            com.google.android.gms.internal.ads.D7 r0 = com.google.android.gms.internal.ads.H7.xa     // Catch:{ all -> 0x0055 }
            M1.r r1 = M1.r.f3035d     // Catch:{ all -> 0x0055 }
            com.google.android.gms.internal.ads.F7 r1 = r1.f3038c     // Catch:{ all -> 0x0055 }
            java.lang.Object r0 = r1.a(r0)     // Catch:{ all -> 0x0055 }
            java.lang.Boolean r0 = (java.lang.Boolean) r0     // Catch:{ all -> 0x0055 }
            boolean r0 = r0.booleanValue()     // Catch:{ all -> 0x0055 }
            if (r0 == 0) goto L_0x00b4
            com.google.android.gms.internal.ads.cf r0 = r5.f12246r     // Catch:{ all -> 0x0055 }
            android.app.Activity r0 = r0.f13691a     // Catch:{ all -> 0x0055 }
            if (r0 == 0) goto L_0x00a5
            boolean r0 = r0.isDestroyed()     // Catch:{ all -> 0x0055 }
            if (r0 == 0) goto L_0x00a5
            java.lang.String r0 = "Destroying the WebView immediately..."
            P1.F.m(r0)     // Catch:{ all -> 0x0055 }
            r5.t()     // Catch:{ all -> 0x0055 }
            monitor-exit(r5)
            return
        L_0x00a5:
            java.lang.String r0 = "Initiating WebView self destruct sequence in 3..."
            P1.F.m(r0)     // Catch:{ all -> 0x0055 }
            java.lang.String r0 = "Loading blank page in WebView, 2..."
            P1.F.m(r0)     // Catch:{ all -> 0x0055 }
            r5.u0()     // Catch:{ all -> 0x0055 }
            monitor-exit(r5)
            return
        L_0x00b4:
            java.lang.String r0 = "Destroying the WebView immediately..."
            P1.F.m(r0)     // Catch:{ all -> 0x0055 }
            r5.t()     // Catch:{ all -> 0x0055 }
            monitor-exit(r5)
            return
        L_0x00be:
            monitor-exit(r5)     // Catch:{ all -> 0x0055 }
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C0837Ue.destroy():void");
    }

    public final void e(String str) {
        O(str);
    }

    public final void e0() {
        setBackgroundColor(0);
    }

    public final synchronized void evaluateJavascript(String str, ValueCallback valueCallback) {
        if (Q()) {
            Q1.j.k("#004 The webview is destroyed. Ignoring action.", (Exception) null);
            if (valueCallback != null) {
                valueCallback.onReceiveValue((Object) null);
                return;
            }
            return;
        }
        if (!((Boolean) r.f3035d.f3038c.a(H7.ya)).booleanValue() || Looper.getMainLooper().getThread() == Thread.currentThread()) {
            super.evaluateJavascript(str, valueCallback);
        } else {
            C0724Ed.f9486f.a(new C1710t((Object) this, (Object) str, (Object) valueCallback, 4));
        }
    }

    public final int f() {
        return getMeasuredHeight();
    }

    public final void f0(long j, boolean z3) {
        String str;
        HashMap hashMap = new HashMap(2);
        if (true != z3) {
            str = "0";
        } else {
            str = "1";
        }
        hashMap.put("success", str);
        hashMap.put("duration", Long.toString(j));
        a("onCacheAccessComplete", hashMap);
    }

    public final void finalize() {
        try {
            synchronized (this) {
                if (!this.f12220L) {
                    this.E.O();
                    m.f2706B.f2732z.b(this);
                    E0();
                    n0();
                }
            }
            super.finalize();
        } catch (Throwable th) {
            super.finalize();
            throw th;
        }
    }

    public final int g() {
        return getMeasuredWidth();
    }

    public final Context g0() {
        return this.f12246r.f13693c;
    }

    public final void h(String str, String str2) {
        O(str + "(" + str2 + ");");
    }

    public final void h0(Context context) {
        C0988cf cfVar = this.f12246r;
        cfVar.setBaseContext(context);
        this.f12240j0.f4482b = cfVar.f13691a;
    }

    public final j i() {
        return this.f12254x;
    }

    public final C1788uq i0() {
        return this.f12212B;
    }

    public final void j(String str, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        String jSONObject2 = jSONObject.toString();
        StringBuilder sb = new StringBuilder("(window.AFMA_ReceiveMessage || function() {})('");
        sb.append(str);
        sb.append("',");
        sb.append(jSONObject2);
        sb.append(");");
        Q1.j.d("Dispatching AFMA event: ".concat(sb.toString()));
        O(sb.toString());
    }

    /*  JADX ERROR: IndexOutOfBoundsException in pass: RegionMakerVisitor
        java.lang.IndexOutOfBoundsException: Index: 0, Size: 0
        	at java.util.ArrayList.rangeCheck(ArrayList.java:659)
        	at java.util.ArrayList.get(ArrayList.java:435)
        	at jadx.core.dex.nodes.InsnNode.getArg(InsnNode.java:101)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:611)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.processMonitorEnter(RegionMaker.java:561)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:133)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
        	at jadx.core.dex.visitors.regions.RegionMaker.processIf(RegionMaker.java:698)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:123)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
        	at jadx.core.dex.visitors.regions.RegionMaker.processIf(RegionMaker.java:693)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:123)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
        	at jadx.core.dex.visitors.regions.RegionMaker.processMonitorEnter(RegionMaker.java:598)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:133)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:49)
        */
    public final synchronized void j0() {
        /*
            r3 = this;
            monitor-enter(r3)
            com.google.android.gms.internal.ads.sq r0 = r3.f12211A     // Catch:{ all -> 0x0023 }
            r1 = 0
            if (r0 == 0) goto L_0x0025
            boolean r0 = r0.f16618m0     // Catch:{ all -> 0x0023 }
            if (r0 != 0) goto L_0x000b
            goto L_0x0025
        L_0x000b:
            java.lang.String r0 = "Disabling hardware acceleration on an overlay."
            Q1.j.d(r0)     // Catch:{ all -> 0x0023 }
            monitor-enter(r3)     // Catch:{ all -> 0x0023 }
            boolean r0 = r3.f12222N     // Catch:{ all -> 0x001a }
            r2 = 1
            if (r0 != 0) goto L_0x001c
            r3.setLayerType(r2, r1)     // Catch:{ all -> 0x001a }
            goto L_0x001c
        L_0x001a:
            r0 = move-exception
            goto L_0x0021
        L_0x001c:
            r3.f12222N = r2     // Catch:{ all -> 0x001a }
            monitor-exit(r3)     // Catch:{ all -> 0x0023 }
            monitor-exit(r3)
            return
        L_0x0021:
            monitor-exit(r3)     // Catch:{ all -> 0x001a }
            throw r0     // Catch:{ all -> 0x0023 }
        L_0x0023:
            r0 = move-exception
            goto L_0x0061
        L_0x0025:
            boolean r0 = r3.f12221M     // Catch:{ all -> 0x0023 }
            r2 = 0
            if (r0 != 0) goto L_0x004a
            com.google.android.gms.internal.ads.b r0 = r3.I     // Catch:{ all -> 0x0023 }
            boolean r0 = r0.b()     // Catch:{ all -> 0x0023 }
            if (r0 == 0) goto L_0x0033
            goto L_0x004a
        L_0x0033:
            java.lang.String r0 = "Enabling hardware acceleration on an AdView."
            Q1.j.d(r0)     // Catch:{ all -> 0x0023 }
            monitor-enter(r3)     // Catch:{ all -> 0x0023 }
            boolean r0 = r3.f12222N     // Catch:{ all -> 0x0041 }
            if (r0 == 0) goto L_0x0043
            r3.setLayerType(r2, r1)     // Catch:{ all -> 0x0041 }
            goto L_0x0043
        L_0x0041:
            r0 = move-exception
            goto L_0x0048
        L_0x0043:
            r3.f12222N = r2     // Catch:{ all -> 0x0041 }
            monitor-exit(r3)     // Catch:{ all -> 0x0023 }
            monitor-exit(r3)
            return
        L_0x0048:
            monitor-exit(r3)     // Catch:{ all -> 0x0041 }
            throw r0     // Catch:{ all -> 0x0023 }
        L_0x004a:
            java.lang.String r0 = "Enabling hardware acceleration on an overlay."
            Q1.j.d(r0)     // Catch:{ all -> 0x0023 }
            monitor-enter(r3)     // Catch:{ all -> 0x0023 }
            boolean r0 = r3.f12222N     // Catch:{ all -> 0x0058 }
            if (r0 == 0) goto L_0x005a
            r3.setLayerType(r2, r1)     // Catch:{ all -> 0x0058 }
            goto L_0x005a
        L_0x0058:
            r0 = move-exception
            goto L_0x005f
        L_0x005a:
            r3.f12222N = r2     // Catch:{ all -> 0x0058 }
            monitor-exit(r3)     // Catch:{ all -> 0x0023 }
            monitor-exit(r3)
            return
        L_0x005f:
            monitor-exit(r3)     // Catch:{ all -> 0x0058 }
            throw r0     // Catch:{ all -> 0x0023 }
        L_0x0061:
            monitor-exit(r3)     // Catch:{ all -> 0x0023 }
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C0837Ue.j0():void");
    }

    public final void k(String str, JSONObject jSONObject) {
        h(str, jSONObject.toString());
    }

    public final synchronized boolean k0() {
        return this.f12219K;
    }

    public final Xi l() {
        return this.f12236f0;
    }

    public final void l0(String str, C1852w9 w9Var) {
        C0865Ye ye = this.E;
        if (ye != null) {
            ye.a(str, w9Var);
        }
    }

    public final synchronized void loadData(String str, String str2, String str3) {
        if (!Q()) {
            super.loadData(str, str2, str3);
        } else {
            Q1.j.i("#004 The webview is destroyed. Ignoring action.");
        }
    }

    public final synchronized void loadDataWithBaseURL(String str, String str2, String str3, String str4, String str5) {
        try {
            if (!Q()) {
                super.loadDataWithBaseURL(str, str2, str3, str4, str5);
                return;
            }
            try {
                Q1.j.i("#004 The webview is destroyed. Ignoring action.");
            } catch (Throwable th) {
                th = th;
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            throw th;
        }
    }

    public final synchronized void loadUrl(String str) {
        if (!Q()) {
            try {
                K.f4520l.post(new C1575pw(15, this, str));
            } catch (Throwable th) {
                m.f2706B.f2714g.h("AdWebViewImpl.loadUrl", th);
                Q1.j.j("Could not call loadUrl. ", th);
            }
        } else {
            Q1.j.i("#004 The webview is destroyed. Ignoring action.");
        }
    }

    public final a m() {
        return this.f12252v;
    }

    public final void m0(K5 k5) {
        boolean z3;
        synchronized (this) {
            z3 = k5.j;
            this.f12227S = z3;
        }
        o0(z3);
    }

    public final C0153n n() {
        return null;
    }

    public final synchronized void n0() {
        if (!this.f12239i0) {
            this.f12239i0 = true;
            m.f2706B.f2714g.j.decrementAndGet();
        }
    }

    public final synchronized C0851We o() {
        return this.f12226R;
    }

    public final void o0(boolean z3) {
        String str;
        HashMap hashMap = new HashMap();
        if (true != z3) {
            str = "0";
        } else {
            str = "1";
        }
        hashMap.put("isVisible", str);
        a("onAdVisibilityChanged", hashMap);
    }

    public final void onAdClicked() {
        C0865Ye ye = this.E;
        if (ye != null) {
            ye.onAdClicked();
        }
    }

    public final synchronized void onAttachedToWindow() {
        try {
            super.onAttachedToWindow();
            boolean z3 = true;
            if (!Q()) {
                E e4 = this.f12240j0;
                e4.f4484d = true;
                if (e4.f4485e) {
                    e4.a();
                }
            }
            if (this.f12249s0) {
                onResume();
                this.f12249s0 = false;
            }
            boolean z6 = this.f12227S;
            C0865Ye ye = this.E;
            if (ye == null || !ye.j()) {
                z3 = z6;
            } else {
                if (!this.f12228T) {
                    synchronized (this.E.f12915u) {
                    }
                    synchronized (this.E.f12915u) {
                    }
                    this.f12228T = true;
                }
                c0();
            }
            o0(z3);
        } catch (Throwable th) {
            while (true) {
                throw th;
            }
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:17:0x002a A[Catch:{ all -> 0x0032 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void onDetachedFromWindow() {
        /*
            r4 = this;
            monitor-enter(r4)
            boolean r0 = r4.Q()     // Catch:{ all -> 0x0032 }
            r1 = 0
            if (r0 != 0) goto L_0x0034
            P1.E r0 = r4.f12240j0     // Catch:{ all -> 0x0032 }
            r0.f4484d = r1     // Catch:{ all -> 0x0032 }
            android.app.Activity r2 = r0.f4482b     // Catch:{ all -> 0x0032 }
            if (r2 != 0) goto L_0x0011
            goto L_0x0034
        L_0x0011:
            boolean r3 = r0.f4483c     // Catch:{ all -> 0x0032 }
            if (r3 == 0) goto L_0x0034
            android.view.Window r2 = r2.getWindow()     // Catch:{ all -> 0x0032 }
            if (r2 != 0) goto L_0x001c
            goto L_0x0027
        L_0x001c:
            android.view.View r2 = r2.getDecorView()     // Catch:{ all -> 0x0032 }
            if (r2 == 0) goto L_0x0027
            android.view.ViewTreeObserver r2 = r2.getViewTreeObserver()     // Catch:{ all -> 0x0032 }
            goto L_0x0028
        L_0x0027:
            r2 = 0
        L_0x0028:
            if (r2 == 0) goto L_0x002f
            com.google.android.gms.internal.ads.Ue r3 = r0.f4486f     // Catch:{ all -> 0x0032 }
            r2.removeOnGlobalLayoutListener(r3)     // Catch:{ all -> 0x0032 }
        L_0x002f:
            r0.f4483c = r1     // Catch:{ all -> 0x0032 }
            goto L_0x0034
        L_0x0032:
            r0 = move-exception
            goto L_0x006f
        L_0x0034:
            super.onDetachedFromWindow()     // Catch:{ all -> 0x0032 }
            boolean r0 = r4.f12228T     // Catch:{ all -> 0x0032 }
            if (r0 == 0) goto L_0x006a
            com.google.android.gms.internal.ads.Ye r0 = r4.E     // Catch:{ all -> 0x0032 }
            if (r0 == 0) goto L_0x006a
            boolean r0 = r0.j()     // Catch:{ all -> 0x0032 }
            if (r0 == 0) goto L_0x006a
            android.view.ViewTreeObserver r0 = r4.getViewTreeObserver()     // Catch:{ all -> 0x0032 }
            if (r0 == 0) goto L_0x006a
            android.view.ViewTreeObserver r0 = r4.getViewTreeObserver()     // Catch:{ all -> 0x0032 }
            boolean r0 = r0.isAlive()     // Catch:{ all -> 0x0032 }
            if (r0 == 0) goto L_0x006a
            com.google.android.gms.internal.ads.Ye r0 = r4.E     // Catch:{ all -> 0x0032 }
            java.lang.Object r0 = r0.f12915u     // Catch:{ all -> 0x0032 }
            monitor-enter(r0)     // Catch:{ all -> 0x0032 }
            monitor-exit(r0)     // Catch:{ all -> 0x0067 }
            com.google.android.gms.internal.ads.Ye r0 = r4.E     // Catch:{ all -> 0x0032 }
            java.lang.Object r0 = r0.f12915u     // Catch:{ all -> 0x0032 }
            monitor-enter(r0)     // Catch:{ all -> 0x0032 }
            monitor-exit(r0)     // Catch:{ all -> 0x0064 }
            r4.f12228T = r1     // Catch:{ all -> 0x0032 }
            goto L_0x006a
        L_0x0064:
            r1 = move-exception
            monitor-exit(r0)     // Catch:{ all -> 0x0064 }
            throw r1     // Catch:{ all -> 0x0032 }
        L_0x0067:
            r1 = move-exception
            monitor-exit(r0)     // Catch:{ all -> 0x0067 }
            throw r1     // Catch:{ all -> 0x0032 }
        L_0x006a:
            monitor-exit(r4)     // Catch:{ all -> 0x0032 }
            r4.o0(r1)
            return
        L_0x006f:
            monitor-exit(r4)     // Catch:{ all -> 0x0032 }
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C0837Ue.onDetachedFromWindow():void");
    }

    public final void onDownloadStart(String str, String str2, String str3, String str4, long j) {
        try {
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setDataAndType(Uri.parse(str), str4);
            if (((Boolean) r.f3035d.f3038c.a(H7.Ma)).booleanValue() && getContext() != null) {
                intent.setPackage(getContext().getPackageName());
            }
            K k5 = m.f2706B.f2710c;
            K.p(getContext(), intent);
        } catch (ActivityNotFoundException e4) {
            Q1.j.d("Couldn't find an Activity to view url/mimetype: " + str + " / " + str4);
            m.f2706B.f2714g.h("AdWebViewImpl.onDownloadStart: ".concat(String.valueOf(str)), e4);
        }
    }

    public final void onDraw(Canvas canvas) {
        if (!Q()) {
            super.onDraw(canvas);
        }
    }

    public final boolean onGenericMotionEvent(MotionEvent motionEvent) {
        float axisValue = motionEvent.getAxisValue(9);
        float axisValue2 = motionEvent.getAxisValue(10);
        if (motionEvent.getActionMasked() == 8) {
            if (axisValue > 0.0f && !canScrollVertically(-1)) {
                return false;
            }
            if (axisValue < 0.0f && !canScrollVertically(1)) {
                return false;
            }
            if (axisValue2 > 0.0f && !canScrollHorizontally(-1)) {
                return false;
            }
            if (axisValue2 < 0.0f && !canScrollHorizontally(1)) {
                return false;
            }
        }
        return super.onGenericMotionEvent(motionEvent);
    }

    public final void onGlobalLayout() {
        boolean c02 = c0();
        d Y5 = Y();
        if (Y5 != null && c02 && Y5.f3584D) {
            Y5.f3584D = false;
            Y5.f3596u.a0();
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:104:0x014b  */
    /* JADX WARNING: Removed duplicated region for block: B:114:0x01a8 A[SYNTHETIC, Splitter:B:114:0x01a8] */
    /* JADX WARNING: Removed duplicated region for block: B:91:0x0116  */
    /* JADX WARNING: Removed duplicated region for block: B:92:0x0118  */
    /* JADX WARNING: Removed duplicated region for block: B:95:0x012b  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized void onMeasure(int r11, int r12) {
        /*
            r10 = this;
            java.lang.String r0 = "Not enough space to show ad. Needs "
            monitor-enter(r10)
            boolean r1 = r10.Q()     // Catch:{ all -> 0x000f }
            r2 = 0
            if (r1 == 0) goto L_0x0012
            r10.setMeasuredDimension(r2, r2)     // Catch:{ all -> 0x000f }
            monitor-exit(r10)
            return
        L_0x000f:
            r11 = move-exception
            goto L_0x01ce
        L_0x0012:
            boolean r1 = r10.isInEditMode()     // Catch:{ all -> 0x000f }
            if (r1 != 0) goto L_0x01c9
            boolean r1 = r10.f12221M     // Catch:{ all -> 0x000f }
            if (r1 != 0) goto L_0x01c9
            com.google.android.gms.internal.ads.b r1 = r10.I     // Catch:{ all -> 0x000f }
            int r3 = r1.f13333a     // Catch:{ all -> 0x000f }
            if (r3 != 0) goto L_0x0024
            goto L_0x01c9
        L_0x0024:
            r4 = 5
            if (r3 != r4) goto L_0x002c
            super.onMeasure(r11, r12)     // Catch:{ all -> 0x000f }
            monitor-exit(r10)
            return
        L_0x002c:
            r4 = 4
            if (r3 != r4) goto L_0x0092
            com.google.android.gms.internal.ads.D7 r0 = com.google.android.gms.internal.ads.H7.f9938R3     // Catch:{ all -> 0x000f }
            M1.r r1 = M1.r.f3035d     // Catch:{ all -> 0x000f }
            com.google.android.gms.internal.ads.F7 r1 = r1.f3038c     // Catch:{ all -> 0x000f }
            java.lang.Object r0 = r1.a(r0)     // Catch:{ all -> 0x000f }
            java.lang.Boolean r0 = (java.lang.Boolean) r0     // Catch:{ all -> 0x000f }
            boolean r0 = r0.booleanValue()     // Catch:{ all -> 0x000f }
            if (r0 == 0) goto L_0x0046
            super.onMeasure(r11, r12)     // Catch:{ all -> 0x000f }
            monitor-exit(r10)
            return
        L_0x0046:
            com.google.android.gms.internal.ads.We r0 = r10.o()     // Catch:{ all -> 0x000f }
            r1 = 0
            if (r0 == 0) goto L_0x0052
            float r0 = r0.b()     // Catch:{ all -> 0x000f }
            goto L_0x0053
        L_0x0052:
            r0 = r1
        L_0x0053:
            int r1 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r1 != 0) goto L_0x005c
            super.onMeasure(r11, r12)     // Catch:{ all -> 0x000f }
            monitor-exit(r10)
            return
        L_0x005c:
            int r11 = android.view.View.MeasureSpec.getSize(r11)     // Catch:{ all -> 0x000f }
            int r12 = android.view.View.MeasureSpec.getSize(r12)     // Catch:{ all -> 0x000f }
            float r1 = (float) r12     // Catch:{ all -> 0x000f }
            float r1 = r1 * r0
            float r3 = (float) r11     // Catch:{ all -> 0x000f }
            float r3 = r3 / r0
            int r3 = (int) r3     // Catch:{ all -> 0x000f }
            if (r12 != 0) goto L_0x0074
            if (r3 == 0) goto L_0x0073
            float r12 = (float) r3     // Catch:{ all -> 0x000f }
            float r12 = r12 * r0
            int r12 = (int) r12     // Catch:{ all -> 0x000f }
            r2 = r11
            r11 = r3
            goto L_0x0085
        L_0x0073:
            r12 = r2
        L_0x0074:
            int r1 = (int) r1     // Catch:{ all -> 0x000f }
            if (r11 != 0) goto L_0x0083
            if (r1 == 0) goto L_0x0080
            float r11 = (float) r1     // Catch:{ all -> 0x000f }
            float r11 = r11 / r0
            int r3 = (int) r11     // Catch:{ all -> 0x000f }
            r11 = r12
            r12 = r1
            r2 = r12
            goto L_0x0085
        L_0x0080:
            r11 = r12
            r12 = r1
            goto L_0x0085
        L_0x0083:
            r2 = r11
            goto L_0x0080
        L_0x0085:
            int r12 = java.lang.Math.min(r12, r2)     // Catch:{ all -> 0x000f }
            int r11 = java.lang.Math.min(r3, r11)     // Catch:{ all -> 0x000f }
            r10.setMeasuredDimension(r12, r11)     // Catch:{ all -> 0x000f }
            monitor-exit(r10)
            return
        L_0x0092:
            r5 = 2
            if (r3 != r5) goto L_0x00d6
            com.google.android.gms.internal.ads.D7 r0 = com.google.android.gms.internal.ads.H7.f9971W3     // Catch:{ all -> 0x000f }
            M1.r r1 = M1.r.f3035d     // Catch:{ all -> 0x000f }
            com.google.android.gms.internal.ads.F7 r1 = r1.f3038c     // Catch:{ all -> 0x000f }
            java.lang.Object r0 = r1.a(r0)     // Catch:{ all -> 0x000f }
            java.lang.Boolean r0 = (java.lang.Boolean) r0     // Catch:{ all -> 0x000f }
            boolean r0 = r0.booleanValue()     // Catch:{ all -> 0x000f }
            if (r0 == 0) goto L_0x00ac
            super.onMeasure(r11, r12)     // Catch:{ all -> 0x000f }
            monitor-exit(r10)
            return
        L_0x00ac:
            com.google.android.gms.internal.ads.n9 r0 = new com.google.android.gms.internal.ads.n9     // Catch:{ all -> 0x000f }
            r1 = 7
            r0.<init>(r1, r10)     // Catch:{ all -> 0x000f }
            java.lang.String r1 = "/contentHeight"
            r10.l0(r1, r0)     // Catch:{ all -> 0x000f }
            java.lang.String r0 = "(function() {  var height = -1;  if (document.body) {    height = document.body.offsetHeight;  } else if (document.documentElement) {    height = document.documentElement.offsetHeight;  }  var url = 'gmsg://mobileads.google.com/contentHeight?';  url += 'height=' + height;  try {    window.googleAdsJsInterface.notify(url);  } catch (e) {    var frame = document.getElementById('afma-notify-fluid');    if (!frame) {      frame = document.createElement('IFRAME');      frame.id = 'afma-notify-fluid';      frame.style.display = 'none';      var body = document.body || document.documentElement;      body.appendChild(frame);    }    frame.src = url;  }})();"
            r10.O(r0)     // Catch:{ all -> 0x000f }
            android.util.DisplayMetrics r0 = r10.f12255y     // Catch:{ all -> 0x000f }
            float r0 = r0.density     // Catch:{ all -> 0x000f }
            int r11 = android.view.View.MeasureSpec.getSize(r11)     // Catch:{ all -> 0x000f }
            int r1 = r10.f12232b0     // Catch:{ all -> 0x000f }
            r2 = -1
            if (r1 == r2) goto L_0x00cd
            float r12 = (float) r1     // Catch:{ all -> 0x000f }
            float r12 = r12 * r0
            int r12 = (int) r12     // Catch:{ all -> 0x000f }
            goto L_0x00d1
        L_0x00cd:
            int r12 = android.view.View.MeasureSpec.getSize(r12)     // Catch:{ all -> 0x000f }
        L_0x00d1:
            r10.setMeasuredDimension(r11, r12)     // Catch:{ all -> 0x000f }
            monitor-exit(r10)
            return
        L_0x00d6:
            boolean r1 = r1.b()     // Catch:{ all -> 0x000f }
            if (r1 == 0) goto L_0x00e7
            android.util.DisplayMetrics r11 = r10.f12255y     // Catch:{ all -> 0x000f }
            int r12 = r11.widthPixels     // Catch:{ all -> 0x000f }
            int r11 = r11.heightPixels     // Catch:{ all -> 0x000f }
            r10.setMeasuredDimension(r12, r11)     // Catch:{ all -> 0x000f }
            monitor-exit(r10)
            return
        L_0x00e7:
            int r1 = android.view.View.MeasureSpec.getMode(r11)     // Catch:{ all -> 0x000f }
            int r11 = android.view.View.MeasureSpec.getSize(r11)     // Catch:{ all -> 0x000f }
            int r3 = android.view.View.MeasureSpec.getMode(r12)     // Catch:{ all -> 0x000f }
            int r12 = android.view.View.MeasureSpec.getSize(r12)     // Catch:{ all -> 0x000f }
            r5 = 2147483647(0x7fffffff, float:NaN)
            r6 = 1073741824(0x40000000, float:2.0)
            r7 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r1 == r7) goto L_0x0105
            if (r1 != r6) goto L_0x0103
            goto L_0x0105
        L_0x0103:
            r1 = r5
            goto L_0x0106
        L_0x0105:
            r1 = r11
        L_0x0106:
            if (r3 == r7) goto L_0x010a
            if (r3 != r6) goto L_0x010b
        L_0x010a:
            r5 = r12
        L_0x010b:
            com.google.android.gms.internal.ads.b r3 = r10.I     // Catch:{ all -> 0x000f }
            int r6 = r3.f13335c     // Catch:{ all -> 0x000f }
            r7 = 1
            if (r6 > r1) goto L_0x0116
            int r3 = r3.f13334b     // Catch:{ all -> 0x000f }
            if (r3 <= r5) goto L_0x0118
        L_0x0116:
            r3 = r7
            goto L_0x0119
        L_0x0118:
            r3 = r2
        L_0x0119:
            com.google.android.gms.internal.ads.D7 r6 = com.google.android.gms.internal.ads.H7.l5     // Catch:{ all -> 0x000f }
            M1.r r8 = M1.r.f3035d     // Catch:{ all -> 0x000f }
            com.google.android.gms.internal.ads.F7 r8 = r8.f3038c     // Catch:{ all -> 0x000f }
            java.lang.Object r6 = r8.a(r6)     // Catch:{ all -> 0x000f }
            java.lang.Boolean r6 = (java.lang.Boolean) r6     // Catch:{ all -> 0x000f }
            boolean r6 = r6.booleanValue()     // Catch:{ all -> 0x000f }
            if (r6 == 0) goto L_0x0147
            com.google.android.gms.internal.ads.b r6 = r10.I     // Catch:{ all -> 0x000f }
            int r8 = r6.f13335c     // Catch:{ all -> 0x000f }
            float r8 = (float) r8     // Catch:{ all -> 0x000f }
            float r9 = r10.f12256z     // Catch:{ all -> 0x000f }
            float r1 = (float) r1     // Catch:{ all -> 0x000f }
            float r8 = r8 / r9
            float r1 = r1 / r9
            int r1 = (r8 > r1 ? 1 : (r8 == r1 ? 0 : -1))
            if (r1 > 0) goto L_0x0145
            int r1 = r6.f13334b     // Catch:{ all -> 0x000f }
            float r1 = (float) r1     // Catch:{ all -> 0x000f }
            float r1 = r1 / r9
            float r5 = (float) r5     // Catch:{ all -> 0x000f }
            float r5 = r5 / r9
            int r1 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            if (r1 > 0) goto L_0x0145
            r1 = r7
            goto L_0x0146
        L_0x0145:
            r1 = r2
        L_0x0146:
            r3 = r3 & r1
        L_0x0147:
            r1 = 8
            if (r3 == 0) goto L_0x01a8
            com.google.android.gms.internal.ads.b r3 = r10.I     // Catch:{ all -> 0x000f }
            int r5 = r3.f13335c     // Catch:{ all -> 0x000f }
            float r5 = (float) r5     // Catch:{ all -> 0x000f }
            float r6 = r10.f12256z     // Catch:{ all -> 0x000f }
            int r3 = r3.f13334b     // Catch:{ all -> 0x000f }
            float r3 = (float) r3     // Catch:{ all -> 0x000f }
            float r11 = (float) r11     // Catch:{ all -> 0x000f }
            float r12 = (float) r12     // Catch:{ all -> 0x000f }
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch:{ all -> 0x000f }
            r8.<init>(r0)     // Catch:{ all -> 0x000f }
            float r5 = r5 / r6
            int r0 = (int) r5     // Catch:{ all -> 0x000f }
            r8.append(r0)     // Catch:{ all -> 0x000f }
            java.lang.String r0 = "x"
            r8.append(r0)     // Catch:{ all -> 0x000f }
            float r3 = r3 / r6
            int r0 = (int) r3     // Catch:{ all -> 0x000f }
            r8.append(r0)     // Catch:{ all -> 0x000f }
            java.lang.String r0 = " dp, but only has "
            r8.append(r0)     // Catch:{ all -> 0x000f }
            float r11 = r11 / r6
            int r11 = (int) r11     // Catch:{ all -> 0x000f }
            r8.append(r11)     // Catch:{ all -> 0x000f }
            java.lang.String r11 = "x"
            r8.append(r11)     // Catch:{ all -> 0x000f }
            float r12 = r12 / r6
            int r11 = (int) r12     // Catch:{ all -> 0x000f }
            r8.append(r11)     // Catch:{ all -> 0x000f }
            java.lang.String r11 = " dp."
            r8.append(r11)     // Catch:{ all -> 0x000f }
            java.lang.String r11 = r8.toString()     // Catch:{ all -> 0x000f }
            Q1.j.i(r11)     // Catch:{ all -> 0x000f }
            int r11 = r10.getVisibility()     // Catch:{ all -> 0x000f }
            if (r11 == r1) goto L_0x0194
            r10.setVisibility(r4)     // Catch:{ all -> 0x000f }
        L_0x0194:
            r10.setMeasuredDimension(r2, r2)     // Catch:{ all -> 0x000f }
            boolean r11 = r10.f12213C     // Catch:{ all -> 0x000f }
            if (r11 != 0) goto L_0x01a6
            com.google.android.gms.internal.ads.y6 r11 = r10.f12247r0     // Catch:{ all -> 0x000f }
            r12 = 10001(0x2711, float:1.4014E-41)
            r11.b(r12)     // Catch:{ all -> 0x000f }
            r10.f12213C = r7     // Catch:{ all -> 0x000f }
            monitor-exit(r10)
            return
        L_0x01a6:
            monitor-exit(r10)
            return
        L_0x01a8:
            int r11 = r10.getVisibility()     // Catch:{ all -> 0x000f }
            if (r11 == r1) goto L_0x01b1
            r10.setVisibility(r2)     // Catch:{ all -> 0x000f }
        L_0x01b1:
            boolean r11 = r10.f12214D     // Catch:{ all -> 0x000f }
            if (r11 != 0) goto L_0x01be
            com.google.android.gms.internal.ads.y6 r11 = r10.f12247r0     // Catch:{ all -> 0x000f }
            r12 = 10002(0x2712, float:1.4016E-41)
            r11.b(r12)     // Catch:{ all -> 0x000f }
            r10.f12214D = r7     // Catch:{ all -> 0x000f }
        L_0x01be:
            com.google.android.gms.internal.ads.b r11 = r10.I     // Catch:{ all -> 0x000f }
            int r12 = r11.f13335c     // Catch:{ all -> 0x000f }
            int r11 = r11.f13334b     // Catch:{ all -> 0x000f }
            r10.setMeasuredDimension(r12, r11)     // Catch:{ all -> 0x000f }
            monitor-exit(r10)
            return
        L_0x01c9:
            super.onMeasure(r11, r12)     // Catch:{ all -> 0x000f }
            monitor-exit(r10)
            return
        L_0x01ce:
            monitor-exit(r10)     // Catch:{ all -> 0x000f }
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C0837Ue.onMeasure(int, int):void");
    }

    public final void onPause() {
        if (!Q()) {
            try {
                super.onPause();
                if (((Boolean) r.f3035d.f3038c.a(H7.lc)).booleanValue() && e.a("MUTE_AUDIO")) {
                    Q1.j.d("Muting webview");
                    boolean z3 = M0.d.f2844a;
                    if (l.f3361e.b()) {
                        M0.d.b(this).f3366a.setAudioMuted(true);
                        return;
                    }
                    throw l.a();
                }
            } catch (Exception e4) {
                Q1.j.g("Could not pause webview.", e4);
                if (((Boolean) r.f3035d.f3038c.a(H7.oc)).booleanValue()) {
                    m.f2706B.f2714g.h("AdWebViewImpl.onPause", e4);
                }
            }
        }
    }

    public final void onResume() {
        if (!Q()) {
            try {
                super.onResume();
                if (((Boolean) r.f3035d.f3038c.a(H7.lc)).booleanValue() && e.a("MUTE_AUDIO")) {
                    Q1.j.d("Unmuting webview");
                    boolean z3 = M0.d.f2844a;
                    if (l.f3361e.b()) {
                        M0.d.b(this).f3366a.setAudioMuted(false);
                        return;
                    }
                    throw l.a();
                }
            } catch (Exception e4) {
                Q1.j.g("Could not resume webview.", e4);
                if (((Boolean) r.f3035d.f3038c.a(H7.oc)).booleanValue()) {
                    m.f2706B.f2714g.h("AdWebViewImpl.onResume", e4);
                }
            }
        }
    }

    /*  JADX ERROR: IndexOutOfBoundsException in pass: RegionMakerVisitor
        java.lang.IndexOutOfBoundsException: Index: 0, Size: 0
        	at java.util.ArrayList.rangeCheck(ArrayList.java:659)
        	at java.util.ArrayList.get(ArrayList.java:435)
        	at jadx.core.dex.nodes.InsnNode.getArg(InsnNode.java:101)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:611)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.processMonitorEnter(RegionMaker.java:561)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:133)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
        	at jadx.core.dex.visitors.regions.RegionMaker.processIf(RegionMaker.java:693)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:123)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
        	at jadx.core.dex.visitors.regions.RegionMaker.processIf(RegionMaker.java:693)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:123)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:49)
        */
    /* JADX WARNING: Removed duplicated region for block: B:54:0x0095 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:55:0x0096  */
    public final boolean onTouchEvent(android.view.MotionEvent r8) {
        /*
            r7 = this;
            com.google.android.gms.internal.ads.D7 r0 = com.google.android.gms.internal.ads.H7.z3
            M1.r r1 = M1.r.f3035d
            com.google.android.gms.internal.ads.F7 r1 = r1.f3038c
            java.lang.Object r0 = r1.a(r0)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L_0x0020
            com.google.android.gms.internal.ads.Ye r0 = r7.E
            java.lang.Object r3 = r0.f12915u
            monitor-enter(r3)
            boolean r0 = r0.f12898J     // Catch:{ all -> 0x0022 }
            monitor-exit(r3)     // Catch:{ all -> 0x0022 }
            if (r0 == 0) goto L_0x0020
            r0 = r1
            goto L_0x0025
        L_0x0020:
            r0 = r2
            goto L_0x0025
        L_0x0022:
            r8 = move-exception
            monitor-exit(r3)     // Catch:{ all -> 0x0022 }
            throw r8
        L_0x0025:
            com.google.android.gms.internal.ads.Ye r3 = r7.E
            boolean r3 = r3.j()
            if (r3 == 0) goto L_0x003b
            com.google.android.gms.internal.ads.Ye r3 = r7.E
            java.lang.Object r4 = r3.f12915u
            monitor-enter(r4)
            boolean r3 = r3.f12899K     // Catch:{ all -> 0x0038 }
            monitor-exit(r4)     // Catch:{ all -> 0x0038 }
            if (r3 == 0) goto L_0x003d
            goto L_0x003b
        L_0x0038:
            r8 = move-exception
            monitor-exit(r4)     // Catch:{ all -> 0x0038 }
            throw r8
        L_0x003b:
            if (r0 == 0) goto L_0x004c
        L_0x003d:
            monitor-enter(r7)
            com.google.android.gms.internal.ads.C8 r0 = r7.U     // Catch:{ all -> 0x0046 }
            if (r0 == 0) goto L_0x0048
            r0.g(r8)     // Catch:{ all -> 0x0046 }
            goto L_0x0048
        L_0x0046:
            r8 = move-exception
            goto L_0x004a
        L_0x0048:
            monitor-exit(r7)     // Catch:{ all -> 0x0046 }
            goto L_0x008f
        L_0x004a:
            monitor-exit(r7)     // Catch:{ all -> 0x0046 }
            throw r8
        L_0x004c:
            com.google.android.gms.internal.ads.T4 r0 = r7.f12248s
            if (r0 == 0) goto L_0x0055
            com.google.android.gms.internal.ads.R4 r0 = r0.f11951b
            r0.a(r8)
        L_0x0055:
            com.google.android.gms.internal.ads.W7 r0 = r7.f12251u
            if (r0 == 0) goto L_0x008f
            int r3 = r8.getAction()
            if (r3 != r1) goto L_0x0075
            long r3 = r8.getEventTime()
            android.view.MotionEvent r1 = r0.f12511a
            long r5 = r1.getEventTime()
            int r1 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r1 > 0) goto L_0x006e
            goto L_0x0075
        L_0x006e:
            android.view.MotionEvent r1 = android.view.MotionEvent.obtain(r8)
            r0.f12511a = r1
            goto L_0x008f
        L_0x0075:
            int r1 = r8.getAction()
            if (r1 != 0) goto L_0x008f
            long r3 = r8.getEventTime()
            android.view.MotionEvent r1 = r0.f12512b
            long r5 = r1.getEventTime()
            int r1 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r1 <= 0) goto L_0x008f
            android.view.MotionEvent r1 = android.view.MotionEvent.obtain(r8)
            r0.f12512b = r1
        L_0x008f:
            boolean r0 = r7.Q()
            if (r0 == 0) goto L_0x0096
            return r2
        L_0x0096:
            boolean r8 = super.onTouchEvent(r8)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C0837Ue.onTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:24:0x0049, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized void p0(boolean r3) {
        /*
            r2 = this;
            monitor-enter(r2)
            boolean r0 = r2.f12221M     // Catch:{ all -> 0x0025 }
            r2.f12221M = r3     // Catch:{ all -> 0x0025 }
            r2.j0()     // Catch:{ all -> 0x0025 }
            if (r3 == r0) goto L_0x0048
            com.google.android.gms.internal.ads.D7 r0 = com.google.android.gms.internal.ads.H7.f9960V     // Catch:{ all -> 0x0025 }
            M1.r r1 = M1.r.f3035d     // Catch:{ all -> 0x0025 }
            com.google.android.gms.internal.ads.F7 r1 = r1.f3038c     // Catch:{ all -> 0x0025 }
            java.lang.Object r0 = r1.a(r0)     // Catch:{ all -> 0x0025 }
            java.lang.Boolean r0 = (java.lang.Boolean) r0     // Catch:{ all -> 0x0025 }
            boolean r0 = r0.booleanValue()     // Catch:{ all -> 0x0025 }
            if (r0 == 0) goto L_0x0027
            com.google.android.gms.internal.ads.b r0 = r2.I     // Catch:{ all -> 0x0025 }
            boolean r0 = r0.b()     // Catch:{ all -> 0x0025 }
            if (r0 != 0) goto L_0x0048
            goto L_0x0027
        L_0x0025:
            r3 = move-exception
            goto L_0x004a
        L_0x0027:
            r0 = 1
            if (r0 == r3) goto L_0x002d
            java.lang.String r3 = "default"
            goto L_0x002f
        L_0x002d:
            java.lang.String r3 = "expanded"
        L_0x002f:
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch:{ JSONException -> 0x0040 }
            r0.<init>()     // Catch:{ JSONException -> 0x0040 }
            java.lang.String r1 = "state"
            org.json.JSONObject r3 = r0.put(r1, r3)     // Catch:{ JSONException -> 0x0040 }
            java.lang.String r0 = "onStateChanged"
            r2.j(r0, r3)     // Catch:{ JSONException -> 0x0040 }
            goto L_0x0046
        L_0x0040:
            r3 = move-exception
            java.lang.String r0 = "Error occurred while dispatching state change."
            Q1.j.g(r0, r3)     // Catch:{ all -> 0x0025 }
        L_0x0046:
            monitor-exit(r2)
            return
        L_0x0048:
            monitor-exit(r2)
            return
        L_0x004a:
            monitor-exit(r2)     // Catch:{ all -> 0x0025 }
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C0837Ue.p0(boolean):void");
    }

    public final WebView q() {
        return this;
    }

    /* JADX WARNING: CFG modification limit reached, blocks count: 111 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized void q0(com.google.android.gms.internal.ads.C1038dk r1) {
        /*
            r0 = this;
            monitor-enter(r0)
            r0.f12229V = r1     // Catch:{ all -> 0x0007 }
            monitor-exit(r0)
            return
        L_0x0005:
            monitor-exit(r0)     // Catch:{ all -> 0x0007 }
            throw r1
        L_0x0007:
            r1 = move-exception
            goto L_0x0005
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C0837Ue.q0(com.google.android.gms.internal.ads.dk):void");
    }

    public final synchronized void r() {
        C1747tt ttVar = this.f12253w;
        if (ttVar != null) {
            ttVar.r();
        }
    }

    public final synchronized boolean r0() {
        return this.f12221M;
    }

    public final void s(C1700sq sqVar, C1788uq uqVar) {
        this.f12211A = sqVar;
        this.f12212B = uqVar;
    }

    public final void s0() {
        F.m("Cannot add text view to inner AdWebView");
    }

    public final void setWebViewClient(WebViewClient webViewClient) {
        super.setWebViewClient(webViewClient);
        if (webViewClient instanceof C0865Ye) {
            this.E = (C0865Ye) webViewClient;
        }
    }

    public final void stopLoading() {
        if (!Q()) {
            try {
                super.stopLoading();
            } catch (Exception e4) {
                Q1.j.g("Could not stop loading webview.", e4);
            }
        }
    }

    public final synchronized void t() {
        F.m("Destroying WebView!");
        n0();
        K.f4520l.post(new C0809Qe(this, 2));
    }

    public final void t0(O1.e eVar, boolean z3, boolean z6, String str) {
        this.E.m0(eVar, z3, z6, str);
    }

    public final void u() {
        C0865Ye ye = this.E;
        if (ye != null) {
            ye.u();
        }
    }

    public final synchronized void u0() {
        try {
            K.f4520l.post(new C0809Qe(this, 1));
        } catch (Throwable th) {
            m.f2706B.f2714g.h("AdWebViewImpl.loadUrlUnsafe", th);
            Q1.j.j("Could not call loadUrl in destroy(). ", th);
        }
    }

    public final synchronized String v() {
        C1788uq uqVar = this.f12212B;
        if (uqVar == null) {
            return null;
        }
        return uqVar.f17077b;
    }

    public final synchronized void v0(Mm mm) {
        this.f12216G = mm;
    }

    public final void w(int i6) {
    }

    public final synchronized void w0(String str, C1513oe oeVar) {
        try {
            if (this.f12244p0 == null) {
                this.f12244p0 = new HashMap();
            }
            this.f12244p0.put(str, oeVar);
        } catch (Throwable th) {
            while (true) {
                throw th;
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:13:0x001e, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized void x(boolean r3) {
        /*
            r2 = this;
            monitor-enter(r2)
            r0 = 0
            if (r3 == 0) goto L_0x000a
            r2.setBackgroundColor(r0)     // Catch:{ all -> 0x0008 }
            goto L_0x000a
        L_0x0008:
            r3 = move-exception
            goto L_0x0021
        L_0x000a:
            O1.d r1 = r2.f12215F     // Catch:{ all -> 0x0008 }
            if (r1 == 0) goto L_0x001f
            if (r3 == 0) goto L_0x0016
            O1.h r3 = r1.f3583C     // Catch:{ all -> 0x0008 }
            r3.setBackgroundColor(r0)     // Catch:{ all -> 0x0008 }
            goto L_0x001d
        L_0x0016:
            O1.h r3 = r1.f3583C     // Catch:{ all -> 0x0008 }
            r0 = -16777216(0xffffffffff000000, float:-1.7014118E38)
            r3.setBackgroundColor(r0)     // Catch:{ all -> 0x0008 }
        L_0x001d:
            monitor-exit(r2)
            return
        L_0x001f:
            monitor-exit(r2)
            return
        L_0x0021:
            monitor-exit(r2)     // Catch:{ all -> 0x0008 }
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C0837Ue.x(boolean):void");
    }

    public final void x0(boolean z3, int i6, String str, String str2, boolean z6) {
        C0127a aVar;
        C0781Me me;
        Ci ci;
        C0865Ye ye = this.E;
        C0816Re re = ye.f12912r;
        boolean r02 = re.f11636r.r0();
        boolean E6 = C0865Ye.E(r02, re);
        boolean z7 = true;
        if (!E6 && z6) {
            z7 = false;
        }
        boolean z8 = r02;
        if (E6) {
            aVar = null;
        } else {
            aVar = ye.f12916v;
        }
        if (z8) {
            me = null;
        } else {
            me = new C0781Me(re, ye.f12917w);
        }
        C1501o9 o9Var = ye.f12920z;
        Em em = null;
        C1545p9 p9Var = ye.f12891A;
        boolean z9 = z7;
        C0781Me me2 = me;
        C1501o9 o9Var2 = o9Var;
        c cVar = ye.f12900L;
        a aVar2 = re.f11636r.f12252v;
        if (z9) {
            ci = null;
        } else {
            ci = ye.f12892B;
        }
        if (C0865Ye.C(re)) {
            em = ye.f12910W;
        }
        ye.n0(new AdOverlayInfoParcel(aVar, me2, o9Var2, p9Var, cVar, re, z3, i6, str, str2, aVar2, ci, em));
    }

    public final synchronized C0927b6 y() {
        return this.f12230W;
    }

    public final synchronized void y0(d dVar) {
        this.f12215F = dVar;
    }

    public final synchronized void z(C8 c8) {
        this.U = c8;
    }

    public final synchronized void z0(C0927b6 b6Var) {
        this.f12230W = b6Var;
    }
}
