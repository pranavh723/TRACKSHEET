package com.google.android.gms.internal.ads;

import B2.B;
import B2.C;
import B2.C0062q0;
import L1.a;
import M1.C0127a;
import M1.r;
import N.H;
import O1.c;
import O1.e;
import O1.m;
import P1.F;
import P1.K;
import P1.s;
import Q1.g;
import Q1.j;
import android.content.Context;
import android.net.TrafficStats;
import android.net.Uri;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.ViewGroup;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.google.android.gms.ads.internal.overlay.AdOverlayInfoParcel;
import com.google.firebase.messaging.u;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Field;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* renamed from: com.google.android.gms.internal.ads.Ye  reason: case insensitive filesystem */
public final class C0865Ye extends WebViewClient implements C0127a, Ci {

    /* renamed from: Y  reason: collision with root package name */
    public static final /* synthetic */ int f12890Y = 0;

    /* renamed from: A  reason: collision with root package name */
    public C1545p9 f12891A;

    /* renamed from: B  reason: collision with root package name */
    public Ci f12892B;

    /* renamed from: C  reason: collision with root package name */
    public boolean f12893C;

    /* renamed from: D  reason: collision with root package name */
    public boolean f12894D;
    public int E = 0;

    /* renamed from: F  reason: collision with root package name */
    public String f12895F = "";

    /* renamed from: G  reason: collision with root package name */
    public String f12896G = "";

    /* renamed from: H  reason: collision with root package name */
    public boolean f12897H;
    public boolean I;

    /* renamed from: J  reason: collision with root package name */
    public boolean f12898J;

    /* renamed from: K  reason: collision with root package name */
    public boolean f12899K;

    /* renamed from: L  reason: collision with root package name */
    public c f12900L;

    /* renamed from: M  reason: collision with root package name */
    public C0694Ab f12901M;

    /* renamed from: N  reason: collision with root package name */
    public a f12902N;

    /* renamed from: O  reason: collision with root package name */
    public C1905xb f12903O;

    /* renamed from: P  reason: collision with root package name */
    public C0849Wc f12904P;

    /* renamed from: Q  reason: collision with root package name */
    public Yk f12905Q;

    /* renamed from: R  reason: collision with root package name */
    public boolean f12906R;

    /* renamed from: S  reason: collision with root package name */
    public boolean f12907S;

    /* renamed from: T  reason: collision with root package name */
    public int f12908T;
    public boolean U;

    /* renamed from: V  reason: collision with root package name */
    public final HashSet f12909V;

    /* renamed from: W  reason: collision with root package name */
    public final Em f12910W;

    /* renamed from: X  reason: collision with root package name */
    public C0774Le f12911X;

    /* renamed from: r  reason: collision with root package name */
    public final C0816Re f12912r;

    /* renamed from: s  reason: collision with root package name */
    public final C1937y6 f12913s;

    /* renamed from: t  reason: collision with root package name */
    public final HashMap f12914t = new HashMap();

    /* renamed from: u  reason: collision with root package name */
    public final Object f12915u = new Object();

    /* renamed from: v  reason: collision with root package name */
    public C0127a f12916v;

    /* renamed from: w  reason: collision with root package name */
    public m f12917w;

    /* renamed from: x  reason: collision with root package name */
    public C0899af f12918x;

    /* renamed from: y  reason: collision with root package name */
    public C0944bf f12919y;

    /* renamed from: z  reason: collision with root package name */
    public C1501o9 f12920z;

    public C0865Ye(C0816Re re, C1937y6 y6Var, boolean z3, C0694Ab ab, Em em) {
        this.f12913s = y6Var;
        this.f12912r = re;
        this.f12897H = z3;
        this.f12901M = ab;
        this.f12903O = null;
        this.f12909V = new HashSet(Arrays.asList(((String) r.f3035d.f3038c.a(H7.f10132v5)).split(",")));
        this.f12910W = em;
    }

    public static final boolean C(C0816Re re) {
        C1700sq sqVar = re.f11636r.f12211A;
        if (sqVar == null || !sqVar.b()) {
            return false;
        }
        return true;
    }

    public static final boolean E(boolean z3, C0816Re re) {
        if (!z3 || re.f11636r.P().b() || re.f11636r.G0().equals("interstitial_mb")) {
            return false;
        }
        return true;
    }

    public static WebResourceResponse p() {
        if (((Boolean) r.f3035d.f3038c.a(H7.O0)).booleanValue()) {
            return new WebResourceResponse("", "", new ByteArrayInputStream(new byte[0]));
        }
        return null;
    }

    public final void A() {
        Ci ci = this.f12892B;
        if (ci != null) {
            ci.A();
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:21:0x0040 A[SYNTHETIC, Splitter:B:21:0x0040] */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x0077  */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x007a  */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x0080  */
    /* JADX WARNING: Removed duplicated region for block: B:42:0x00aa  */
    /* JADX WARNING: Removed duplicated region for block: B:48:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void B(android.view.View r8, com.google.android.gms.internal.ads.C0849Wc r9, int r10) {
        /*
            r7 = this;
            com.google.android.gms.internal.ads.Uc r9 = (com.google.android.gms.internal.ads.C0835Uc) r9
            com.google.android.gms.internal.ads.Vc r0 = r9.f12180g
            boolean r0 = r0.f12409t
            if (r0 == 0) goto L_0x00b6
            boolean r1 = r9.j
            if (r1 != 0) goto L_0x00b6
            if (r10 <= 0) goto L_0x00b6
            if (r0 != 0) goto L_0x0012
            goto L_0x00a0
        L_0x0012:
            if (r1 != 0) goto L_0x00a0
            L1.m r0 = L1.m.f2706B
            P1.K r0 = r0.f2710c
            r0 = 1
            r1 = 0
            if (r8 != 0) goto L_0x001d
            goto L_0x0078
        L_0x001d:
            boolean r2 = r8.isDrawingCacheEnabled()     // Catch:{ RuntimeException -> 0x002f }
            r8.setDrawingCacheEnabled(r0)     // Catch:{ RuntimeException -> 0x002f }
            android.graphics.Bitmap r3 = r8.getDrawingCache()     // Catch:{ RuntimeException -> 0x002f }
            if (r3 == 0) goto L_0x0031
            android.graphics.Bitmap r3 = android.graphics.Bitmap.createBitmap(r3)     // Catch:{ RuntimeException -> 0x002f }
            goto L_0x0032
        L_0x002f:
            r2 = move-exception
            goto L_0x0038
        L_0x0031:
            r3 = r1
        L_0x0032:
            r8.setDrawingCacheEnabled(r2)     // Catch:{ RuntimeException -> 0x0036 }
            goto L_0x003e
        L_0x0036:
            r2 = move-exception
            goto L_0x0039
        L_0x0038:
            r3 = r1
        L_0x0039:
            java.lang.String r4 = "Fail to capture the web view"
            Q1.j.g(r4, r2)
        L_0x003e:
            if (r3 != 0) goto L_0x0077
            int r2 = r8.getWidth()     // Catch:{ RuntimeException -> 0x0069 }
            int r3 = r8.getHeight()     // Catch:{ RuntimeException -> 0x0069 }
            if (r2 == 0) goto L_0x006b
            if (r3 != 0) goto L_0x004d
            goto L_0x006b
        L_0x004d:
            int r4 = r8.getWidth()     // Catch:{ RuntimeException -> 0x0069 }
            int r5 = r8.getHeight()     // Catch:{ RuntimeException -> 0x0069 }
            android.graphics.Bitmap$Config r6 = android.graphics.Bitmap.Config.RGB_565     // Catch:{ RuntimeException -> 0x0069 }
            android.graphics.Bitmap r4 = android.graphics.Bitmap.createBitmap(r4, r5, r6)     // Catch:{ RuntimeException -> 0x0069 }
            android.graphics.Canvas r5 = new android.graphics.Canvas     // Catch:{ RuntimeException -> 0x0069 }
            r5.<init>(r4)     // Catch:{ RuntimeException -> 0x0069 }
            r6 = 0
            r8.layout(r6, r6, r2, r3)     // Catch:{ RuntimeException -> 0x0069 }
            r8.draw(r5)     // Catch:{ RuntimeException -> 0x0069 }
            r1 = r4
            goto L_0x0078
        L_0x0069:
            r2 = move-exception
            goto L_0x0071
        L_0x006b:
            java.lang.String r2 = "Width or height of view is zero"
            Q1.j.i(r2)     // Catch:{ RuntimeException -> 0x0069 }
            goto L_0x0078
        L_0x0071:
            java.lang.String r3 = "Fail to capture the webview"
            Q1.j.g(r3, r2)
            goto L_0x0078
        L_0x0077:
            r1 = r3
        L_0x0078:
            if (r1 != 0) goto L_0x0080
            java.lang.String r0 = "Failed to capture the webview bitmap."
            com.google.android.gms.internal.ads.I7.l(r0)
            goto L_0x00a0
        L_0x0080:
            r9.j = r0
            com.google.android.gms.internal.ads.pw r0 = new com.google.android.gms.internal.ads.pw
            r2 = 10
            r0.<init>(r2, r9, r1)
            android.os.Looper r1 = android.os.Looper.getMainLooper()
            java.lang.Thread r1 = r1.getThread()
            java.lang.Thread r2 = java.lang.Thread.currentThread()
            if (r1 == r2) goto L_0x009b
            r0.run()
            goto L_0x00a0
        L_0x009b:
            com.google.android.gms.internal.ads.Cd r1 = com.google.android.gms.internal.ads.C0724Ed.f9481a
            r1.execute(r0)
        L_0x00a0:
            com.google.android.gms.internal.ads.Vc r0 = r9.f12180g
            boolean r0 = r0.f12409t
            if (r0 == 0) goto L_0x00b6
            boolean r0 = r9.j
            if (r0 != 0) goto L_0x00b6
            P1.G r0 = P1.K.f4520l
            com.google.android.gms.internal.ads.ne r1 = new com.google.android.gms.internal.ads.ne
            r1.<init>((com.google.android.gms.internal.ads.C0865Ye) r7, (android.view.View) r8, (com.google.android.gms.internal.ads.C0849Wc) r9, (int) r10)
            r8 = 100
            r0.postDelayed(r1, r8)
        L_0x00b6:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C0865Ye.B(android.view.View, com.google.android.gms.internal.ads.Wc, int):void");
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r17v2, resolved type: com.google.android.gms.internal.ads.L3} */
    /* JADX WARNING: type inference failed for: r17v0, types: [java.io.InputStream] */
    /* JADX WARNING: type inference failed for: r17v1 */
    /* JADX WARNING: type inference failed for: r17v3 */
    /* JADX WARNING: Code restructure failed: missing block: B:53:0x013f, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:54:0x0143, code lost:
        r2 = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:55:0x0145, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:56:0x0146, code lost:
        r6 = r2;
        r2 = true;
        r14 = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:57:0x014b, code lost:
        r6 = r2;
        r15 = r12;
        r2 = true;
        r14 = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:63:0x0181, code lost:
        r0 = th;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:71:0x0198, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:72:0x019a, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:73:0x019b, code lost:
        r2 = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:74:0x019d, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:77:0x01a8, code lost:
        r6 = r0;
        r2 = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:78:0x01ac, code lost:
        r6 = r16;
        r14 = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:82:0x01c1, code lost:
        L1.m.f2706B.f2714g.h(r12, r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:88:0x0203, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:89:0x0204, code lost:
        r15 = r12;
        r2 = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:94:0x021e, code lost:
        L1.m.f2706B.f2714g.h(r15, r0);
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:102:0x0284 A[Catch:{ Exception -> 0x001f, NoClassDefFoundError -> 0x001c }] */
    /* JADX WARNING: Removed duplicated region for block: B:133:0x02dc A[Catch:{ Exception -> 0x001f, NoClassDefFoundError -> 0x001c }] */
    /* JADX WARNING: Removed duplicated region for block: B:135:0x02ec A[Catch:{ Exception -> 0x001f, NoClassDefFoundError -> 0x001c }] */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x00be A[SYNTHETIC, Splitter:B:30:0x00be] */
    /* JADX WARNING: Removed duplicated region for block: B:63:0x0181 A[ExcHandler: all (th java.lang.Throwable), Splitter:B:45:0x010c] */
    /* JADX WARNING: Removed duplicated region for block: B:71:0x0198 A[ExcHandler: all (r0v42 'th' java.lang.Throwable A[CUSTOM_DECLARE]), Splitter:B:39:0x0102] */
    /* JADX WARNING: Removed duplicated region for block: B:72:0x019a A[ExcHandler: InterruptedException (e java.lang.InterruptedException), Splitter:B:39:0x0102] */
    /* JADX WARNING: Removed duplicated region for block: B:82:0x01c1 A[Catch:{ all -> 0x01ca }] */
    /* JADX WARNING: Removed duplicated region for block: B:94:0x021e A[Catch:{ all -> 0x0226 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final android.webkit.WebResourceResponse H(java.lang.String r21, java.util.Map r22) {
        /*
            r20 = this;
            r1 = r20
            r6 = r21
            java.lang.String r2 = "AdWebViewClient.interceptRequest.gcache"
            java.lang.String r0 = "range"
            java.lang.String r7 = "ms"
            com.google.android.gms.internal.ads.Re r3 = r1.f12912r
            java.lang.String r8 = "Cache connection took "
            java.util.HashMap r4 = new java.util.HashMap     // Catch:{ Exception -> 0x001f, NoClassDefFoundError -> 0x001c }
            r4.<init>()     // Catch:{ Exception -> 0x001f, NoClassDefFoundError -> 0x001c }
            com.google.android.gms.internal.ads.Ue r5 = r3.f11636r     // Catch:{ Exception -> 0x001f, NoClassDefFoundError -> 0x001c }
            com.google.android.gms.internal.ads.sq r5 = r5.f12211A     // Catch:{ Exception -> 0x001f, NoClassDefFoundError -> 0x001c }
            if (r5 == 0) goto L_0x0022
            java.util.HashMap r4 = r5.f16637w0     // Catch:{ Exception -> 0x001f, NoClassDefFoundError -> 0x001c }
            goto L_0x0022
        L_0x001c:
            r0 = move-exception
            goto L_0x030a
        L_0x001f:
            r0 = move-exception
            goto L_0x030a
        L_0x0022:
            android.content.Context r5 = r3.getContext()     // Catch:{ Exception -> 0x001f, NoClassDefFoundError -> 0x001c }
            boolean r9 = r1.U     // Catch:{ Exception -> 0x001f, NoClassDefFoundError -> 0x001c }
            java.lang.String r4 = com.google.android.gms.internal.ads.J7.I(r6, r5, r9, r4)     // Catch:{ Exception -> 0x001f, NoClassDefFoundError -> 0x001c }
            boolean r5 = r4.equals(r6)     // Catch:{ Exception -> 0x001f, NoClassDefFoundError -> 0x001c }
            if (r5 != 0) goto L_0x0039
            r9 = r22
            android.webkit.WebResourceResponse r0 = r1.r(r4, r9)     // Catch:{ Exception -> 0x001f, NoClassDefFoundError -> 0x001c }
            return r0
        L_0x0039:
            r9 = r22
            android.net.Uri r4 = android.net.Uri.parse(r6)     // Catch:{ Exception -> 0x001f, NoClassDefFoundError -> 0x001c }
            com.google.android.gms.internal.ads.s6 r4 = com.google.android.gms.internal.ads.C1673s6.b(r4)     // Catch:{ Exception -> 0x001f, NoClassDefFoundError -> 0x001c }
            if (r4 == 0) goto L_0x02ef
            java.util.HashMap r11 = new java.util.HashMap     // Catch:{ Exception -> 0x001f, NoClassDefFoundError -> 0x001c }
            r11.<init>()     // Catch:{ Exception -> 0x001f, NoClassDefFoundError -> 0x001c }
            java.lang.String r5 = "Access-Control-Allow-Origin"
            java.lang.String r12 = "*"
            r11.put(r5, r12)     // Catch:{ Exception -> 0x001f, NoClassDefFoundError -> 0x001c }
            android.net.Uri r5 = android.net.Uri.parse(r6)     // Catch:{ Exception -> 0x001f, NoClassDefFoundError -> 0x001c }
            java.util.Set r12 = r5.getQueryParameterNames()     // Catch:{ Exception -> 0x001f, NoClassDefFoundError -> 0x001c }
            boolean r12 = r12.contains(r0)     // Catch:{ Exception -> 0x001f, NoClassDefFoundError -> 0x001c }
            r14 = 0
            r15 = r2
            r2 = 1
            if (r12 == 0) goto L_0x00a0
            com.google.android.gms.internal.ads.Ot r12 = new com.google.android.gms.internal.ads.Ot     // Catch:{ Exception -> 0x001f, NoClassDefFoundError -> 0x001c }
            r16 = 0
            r10 = 45
            r12.<init>(r10)     // Catch:{ Exception -> 0x001f, NoClassDefFoundError -> 0x001c }
            com.google.android.gms.internal.ads.iq r10 = com.google.android.gms.internal.ads.C1262iq.d(r12)     // Catch:{ Exception -> 0x001f, NoClassDefFoundError -> 0x001c }
            java.lang.String r0 = r5.getQueryParameter(r0)     // Catch:{ Exception -> 0x001f, NoClassDefFoundError -> 0x001c }
            java.util.List r0 = r10.g(r0)     // Catch:{ Exception -> 0x001f, NoClassDefFoundError -> 0x001c }
            int r5 = r0.size()     // Catch:{ Exception -> 0x001f, NoClassDefFoundError -> 0x001c }
            r10 = 2
            if (r5 != r10) goto L_0x009d
            java.lang.Object r5 = r0.get(r14)     // Catch:{ Exception -> 0x001f, NoClassDefFoundError -> 0x001c }
            java.lang.String r5 = (java.lang.String) r5     // Catch:{ Exception -> 0x001f, NoClassDefFoundError -> 0x001c }
            int r5 = java.lang.Integer.parseInt(r5)     // Catch:{ Exception -> 0x001f, NoClassDefFoundError -> 0x001c }
            java.lang.Object r0 = r0.get(r2)     // Catch:{ Exception -> 0x001f, NoClassDefFoundError -> 0x001c }
            java.lang.String r0 = (java.lang.String) r0     // Catch:{ Exception -> 0x001f, NoClassDefFoundError -> 0x001c }
            int r0 = java.lang.Integer.parseInt(r0)     // Catch:{ Exception -> 0x001f, NoClassDefFoundError -> 0x001c }
            int r0 = r0 + r2
            if (r5 <= 0) goto L_0x009a
            r12 = r15
            long r14 = (long) r5     // Catch:{ Exception -> 0x001f, NoClassDefFoundError -> 0x001c }
            r4.f16425y = r14     // Catch:{ Exception -> 0x001f, NoClassDefFoundError -> 0x001c }
            goto L_0x009b
        L_0x009a:
            r12 = r15
        L_0x009b:
            int r0 = r0 - r5
            goto L_0x00a4
        L_0x009d:
            r12 = r15
        L_0x009e:
            r0 = -1
            goto L_0x00a4
        L_0x00a0:
            r12 = r15
            r16 = 0
            goto L_0x009e
        L_0x00a4:
            com.google.android.gms.internal.ads.D7 r5 = com.google.android.gms.internal.ads.H7.f10071m4     // Catch:{ Exception -> 0x001f, NoClassDefFoundError -> 0x001c }
            M1.r r14 = M1.r.f3035d     // Catch:{ Exception -> 0x001f, NoClassDefFoundError -> 0x001c }
            com.google.android.gms.internal.ads.F7 r15 = r14.f3038c     // Catch:{ Exception -> 0x001f, NoClassDefFoundError -> 0x001c }
            java.lang.Object r5 = r15.a(r5)     // Catch:{ Exception -> 0x001f, NoClassDefFoundError -> 0x001c }
            java.lang.Boolean r5 = (java.lang.Boolean) r5     // Catch:{ Exception -> 0x001f, NoClassDefFoundError -> 0x001c }
            boolean r5 = r5.booleanValue()     // Catch:{ Exception -> 0x001f, NoClassDefFoundError -> 0x001c }
            java.lang.String r15 = "X-Afma-Gcache-CachedBytes"
            java.lang.String r2 = "X-Afma-Gcache-IsDownloaded"
            java.lang.String r10 = "X-Afma-Gcache-IsGcacheHit"
            java.lang.String r13 = "X-Afma-Gcache-HasAdditionalMetadataFromReadV2"
            if (r5 == 0) goto L_0x0284
            com.google.android.gms.internal.ads.Ue r5 = r3.f11636r     // Catch:{ Exception -> 0x001f, NoClassDefFoundError -> 0x001c }
            java.lang.String r5 = r5.v()     // Catch:{ Exception -> 0x001f, NoClassDefFoundError -> 0x001c }
            if (r5 != 0) goto L_0x00c8
            java.lang.String r5 = ""
        L_0x00c8:
            r4.f16426z = r5     // Catch:{ Exception -> 0x001f, NoClassDefFoundError -> 0x001c }
            com.google.android.gms.internal.ads.Ue r5 = r3.f11636r     // Catch:{ Exception -> 0x001f, NoClassDefFoundError -> 0x001c }
            int r5 = r5.c()     // Catch:{ Exception -> 0x001f, NoClassDefFoundError -> 0x001c }
            r4.f16417A = r5     // Catch:{ Exception -> 0x001f, NoClassDefFoundError -> 0x001c }
            boolean r5 = r4.f16424x     // Catch:{ Exception -> 0x001f, NoClassDefFoundError -> 0x001c }
            if (r5 == 0) goto L_0x00e1
            com.google.android.gms.internal.ads.D7 r5 = com.google.android.gms.internal.ads.H7.f10083o4     // Catch:{ Exception -> 0x001f, NoClassDefFoundError -> 0x001c }
            com.google.android.gms.internal.ads.F7 r14 = r14.f3038c     // Catch:{ Exception -> 0x001f, NoClassDefFoundError -> 0x001c }
            java.lang.Object r5 = r14.a(r5)     // Catch:{ Exception -> 0x001f, NoClassDefFoundError -> 0x001c }
            java.lang.Long r5 = (java.lang.Long) r5     // Catch:{ Exception -> 0x001f, NoClassDefFoundError -> 0x001c }
            goto L_0x00eb
        L_0x00e1:
            com.google.android.gms.internal.ads.D7 r5 = com.google.android.gms.internal.ads.H7.f10077n4     // Catch:{ Exception -> 0x001f, NoClassDefFoundError -> 0x001c }
            com.google.android.gms.internal.ads.F7 r14 = r14.f3038c     // Catch:{ Exception -> 0x001f, NoClassDefFoundError -> 0x001c }
            java.lang.Object r5 = r14.a(r5)     // Catch:{ Exception -> 0x001f, NoClassDefFoundError -> 0x001c }
            java.lang.Long r5 = (java.lang.Long) r5     // Catch:{ Exception -> 0x001f, NoClassDefFoundError -> 0x001c }
        L_0x00eb:
            long r5 = r5.longValue()     // Catch:{ Exception -> 0x001f, NoClassDefFoundError -> 0x001c }
            L1.m r14 = L1.m.f2706B     // Catch:{ Exception -> 0x001f, NoClassDefFoundError -> 0x001c }
            m2.a r1 = r14.j     // Catch:{ Exception -> 0x001f, NoClassDefFoundError -> 0x001c }
            r1.getClass()     // Catch:{ Exception -> 0x001f, NoClassDefFoundError -> 0x001c }
            long r18 = android.os.SystemClock.elapsedRealtime()     // Catch:{ Exception -> 0x001f, NoClassDefFoundError -> 0x001c }
            android.content.Context r1 = r3.getContext()     // Catch:{ Exception -> 0x001f, NoClassDefFoundError -> 0x001c }
            com.google.android.gms.internal.ads.u6 r1 = com.google.android.gms.internal.ads.C1712t1.o(r1, r4)     // Catch:{ Exception -> 0x001f, NoClassDefFoundError -> 0x001c }
            java.util.concurrent.TimeUnit r3 = java.util.concurrent.TimeUnit.MILLISECONDS     // Catch:{ ExecutionException -> 0x0207, TimeoutException -> 0x0203, InterruptedException -> 0x019a, all -> 0x0198 }
            com.google.android.gms.internal.ads.Bw r4 = r1.f9630r     // Catch:{ ExecutionException -> 0x01a6, TimeoutException -> 0x01a4, InterruptedException -> 0x019a, all -> 0x0198 }
            java.lang.Object r3 = r4.get(r5, r3)     // Catch:{ ExecutionException -> 0x01a6, TimeoutException -> 0x01a4, InterruptedException -> 0x019a, all -> 0x0198 }
            com.google.android.gms.internal.ads.w6 r3 = (com.google.android.gms.internal.ads.C1849w6) r3     // Catch:{ ExecutionException -> 0x01a2, TimeoutException -> 0x019d, InterruptedException -> 0x019a, all -> 0x0198 }
            boolean r4 = r3.f17331b     // Catch:{ ExecutionException -> 0x0189, TimeoutException -> 0x0186, InterruptedException -> 0x0183, all -> 0x0181 }
            java.lang.String r4 = java.lang.Boolean.toString(r4)     // Catch:{ ExecutionException -> 0x0189, TimeoutException -> 0x0186, InterruptedException -> 0x0183, all -> 0x0181 }
            r11.put(r13, r4)     // Catch:{ ExecutionException -> 0x0189, TimeoutException -> 0x0186, InterruptedException -> 0x0183, all -> 0x0181 }
            boolean r4 = r3.f17332c     // Catch:{ ExecutionException -> 0x0189, TimeoutException -> 0x0186, InterruptedException -> 0x0183, all -> 0x0181 }
            java.lang.String r4 = java.lang.Boolean.toString(r4)     // Catch:{ ExecutionException -> 0x0189, TimeoutException -> 0x0186, InterruptedException -> 0x0183, all -> 0x0181 }
            r11.put(r10, r4)     // Catch:{ ExecutionException -> 0x0189, TimeoutException -> 0x0186, InterruptedException -> 0x0183, all -> 0x0181 }
            boolean r4 = r3.f17334e     // Catch:{ ExecutionException -> 0x0189, TimeoutException -> 0x0186, InterruptedException -> 0x0183, all -> 0x0181 }
            java.lang.String r4 = java.lang.Boolean.toString(r4)     // Catch:{ ExecutionException -> 0x0189, TimeoutException -> 0x0186, InterruptedException -> 0x0183, all -> 0x0181 }
            r11.put(r2, r4)     // Catch:{ ExecutionException -> 0x0189, TimeoutException -> 0x0186, InterruptedException -> 0x0183, all -> 0x0181 }
            long r4 = r3.f17333d     // Catch:{ ExecutionException -> 0x0189, TimeoutException -> 0x0186, InterruptedException -> 0x0183, all -> 0x0181 }
            java.lang.String r2 = java.lang.Long.toString(r4)     // Catch:{ ExecutionException -> 0x0189, TimeoutException -> 0x0186, InterruptedException -> 0x0183, all -> 0x0181 }
            r11.put(r15, r2)     // Catch:{ ExecutionException -> 0x0189, TimeoutException -> 0x0186, InterruptedException -> 0x0183, all -> 0x0181 }
            com.google.android.gms.internal.ads.v6 r2 = r3.f17330a     // Catch:{ ExecutionException -> 0x0189, TimeoutException -> 0x0186, InterruptedException -> 0x0183, all -> 0x0181 }
            r3 = -1
            if (r0 == r3) goto L_0x0151
            long r3 = (long) r0
            int r0 = com.google.android.gms.internal.ads.C1881wv.f17441a     // Catch:{ ExecutionException -> 0x0141, TimeoutException -> 0x013f, InterruptedException -> 0x0145, all -> 0x0181 }
            com.google.android.gms.internal.ads.L3 r0 = new com.google.android.gms.internal.ads.L3     // Catch:{ ExecutionException -> 0x0141, TimeoutException -> 0x013f, InterruptedException -> 0x0145, all -> 0x0181 }
            r0.<init>((java.io.InputStream) r2, (long) r3)     // Catch:{ ExecutionException -> 0x0141, TimeoutException -> 0x013f, InterruptedException -> 0x0145, all -> 0x0181 }
            r6 = r0
            goto L_0x0152
        L_0x013f:
            r0 = move-exception
            goto L_0x014b
        L_0x0141:
            r0 = move-exception
            goto L_0x014b
        L_0x0143:
            r2 = 1
            goto L_0x018b
        L_0x0145:
            r0 = move-exception
            r6 = r2
            r2 = 1
            r14 = 1
            goto L_0x01af
        L_0x014b:
            r6 = r2
            r15 = r12
            r2 = 1
            r14 = 1
            goto L_0x020c
        L_0x0151:
            r6 = r2
        L_0x0152:
            m2.a r0 = r14.j     // Catch:{ Exception -> 0x001f, NoClassDefFoundError -> 0x001c }
            r0.getClass()     // Catch:{ Exception -> 0x001f, NoClassDefFoundError -> 0x001c }
            long r0 = android.os.SystemClock.elapsedRealtime()     // Catch:{ Exception -> 0x001f, NoClassDefFoundError -> 0x001c }
            long r3 = r0 - r18
            P1.G r10 = P1.K.f4520l     // Catch:{ Exception -> 0x001f, NoClassDefFoundError -> 0x001c }
            com.google.android.gms.internal.ads.ae r0 = new com.google.android.gms.internal.ads.ae     // Catch:{ Exception -> 0x001f, NoClassDefFoundError -> 0x001c }
            r5 = 2
            r2 = 1
            r1 = r20
            r0.<init>(r1, r2, r3, r5)     // Catch:{ Exception -> 0x001f, NoClassDefFoundError -> 0x001c }
            r10.post(r0)     // Catch:{ Exception -> 0x001f, NoClassDefFoundError -> 0x001c }
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x001f, NoClassDefFoundError -> 0x001c }
            r0.<init>(r8)     // Catch:{ Exception -> 0x001f, NoClassDefFoundError -> 0x001c }
            r0.append(r3)     // Catch:{ Exception -> 0x001f, NoClassDefFoundError -> 0x001c }
            r0.append(r7)     // Catch:{ Exception -> 0x001f, NoClassDefFoundError -> 0x001c }
            java.lang.String r0 = r0.toString()     // Catch:{ Exception -> 0x001f, NoClassDefFoundError -> 0x001c }
        L_0x017a:
            P1.F.m(r0)     // Catch:{ Exception -> 0x001f, NoClassDefFoundError -> 0x001c }
        L_0x017d:
            r17 = r6
            goto L_0x02da
        L_0x0181:
            r0 = move-exception
            goto L_0x0143
        L_0x0183:
            r0 = move-exception
            r2 = 1
            goto L_0x018e
        L_0x0186:
            r0 = move-exception
        L_0x0187:
            r2 = 1
            goto L_0x0192
        L_0x0189:
            r0 = move-exception
            goto L_0x0187
        L_0x018b:
            r6 = r0
            goto L_0x0257
        L_0x018e:
            r14 = r2
            r6 = r16
            goto L_0x01af
        L_0x0192:
            r14 = r2
            r15 = r12
            r6 = r16
            goto L_0x020c
        L_0x0198:
            r0 = move-exception
            goto L_0x01a8
        L_0x019a:
            r0 = move-exception
            r2 = 1
            goto L_0x01ac
        L_0x019d:
            r0 = move-exception
        L_0x019e:
            r2 = 1
            r15 = r12
            goto L_0x0209
        L_0x01a2:
            r0 = move-exception
            goto L_0x019e
        L_0x01a4:
            r0 = move-exception
            goto L_0x019e
        L_0x01a6:
            r0 = move-exception
            goto L_0x019e
        L_0x01a8:
            r6 = r0
            r2 = 0
            goto L_0x0257
        L_0x01ac:
            r6 = r16
            r14 = 0
        L_0x01af:
            com.google.android.gms.internal.ads.D7 r3 = com.google.android.gms.internal.ads.H7.f10104r4     // Catch:{ all -> 0x01ca }
            M1.r r4 = M1.r.f3035d     // Catch:{ all -> 0x01ca }
            com.google.android.gms.internal.ads.F7 r4 = r4.f3038c     // Catch:{ all -> 0x01ca }
            java.lang.Object r3 = r4.a(r3)     // Catch:{ all -> 0x01ca }
            java.lang.Boolean r3 = (java.lang.Boolean) r3     // Catch:{ all -> 0x01ca }
            boolean r3 = r3.booleanValue()     // Catch:{ all -> 0x01ca }
            if (r3 == 0) goto L_0x01cd
            L1.m r3 = L1.m.f2706B     // Catch:{ all -> 0x01ca }
            com.google.android.gms.internal.ads.xd r3 = r3.f2714g     // Catch:{ all -> 0x01ca }
            r15 = r12
            r3.h(r15, r0)     // Catch:{ all -> 0x01ca }
            goto L_0x01cd
        L_0x01ca:
            r0 = move-exception
        L_0x01cb:
            r2 = r14
            goto L_0x018b
        L_0x01cd:
            r1.cancel(r2)     // Catch:{ all -> 0x01ca }
            java.lang.Thread r0 = java.lang.Thread.currentThread()     // Catch:{ all -> 0x01ca }
            r0.interrupt()     // Catch:{ all -> 0x01ca }
            L1.m r0 = L1.m.f2706B     // Catch:{ Exception -> 0x001f, NoClassDefFoundError -> 0x001c }
            m2.a r0 = r0.j     // Catch:{ Exception -> 0x001f, NoClassDefFoundError -> 0x001c }
            r0.getClass()     // Catch:{ Exception -> 0x001f, NoClassDefFoundError -> 0x001c }
            long r0 = android.os.SystemClock.elapsedRealtime()     // Catch:{ Exception -> 0x001f, NoClassDefFoundError -> 0x001c }
            long r3 = r0 - r18
            P1.G r10 = P1.K.f4520l     // Catch:{ Exception -> 0x001f, NoClassDefFoundError -> 0x001c }
            com.google.android.gms.internal.ads.ae r0 = new com.google.android.gms.internal.ads.ae     // Catch:{ Exception -> 0x001f, NoClassDefFoundError -> 0x001c }
            r5 = 2
            r1 = r20
            r2 = r14
            r0.<init>(r1, r2, r3, r5)     // Catch:{ Exception -> 0x001f, NoClassDefFoundError -> 0x001c }
            r10.post(r0)     // Catch:{ Exception -> 0x001f, NoClassDefFoundError -> 0x001c }
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x001f, NoClassDefFoundError -> 0x001c }
            r0.<init>(r8)     // Catch:{ Exception -> 0x001f, NoClassDefFoundError -> 0x001c }
            r0.append(r3)     // Catch:{ Exception -> 0x001f, NoClassDefFoundError -> 0x001c }
            r0.append(r7)     // Catch:{ Exception -> 0x001f, NoClassDefFoundError -> 0x001c }
            java.lang.String r0 = r0.toString()     // Catch:{ Exception -> 0x001f, NoClassDefFoundError -> 0x001c }
            goto L_0x017a
        L_0x0203:
            r0 = move-exception
        L_0x0204:
            r15 = r12
            r2 = 1
            goto L_0x0209
        L_0x0207:
            r0 = move-exception
            goto L_0x0204
        L_0x0209:
            r6 = r16
            r14 = 0
        L_0x020c:
            com.google.android.gms.internal.ads.D7 r3 = com.google.android.gms.internal.ads.H7.f10104r4     // Catch:{ all -> 0x0226 }
            M1.r r4 = M1.r.f3035d     // Catch:{ all -> 0x0226 }
            com.google.android.gms.internal.ads.F7 r4 = r4.f3038c     // Catch:{ all -> 0x0226 }
            java.lang.Object r3 = r4.a(r3)     // Catch:{ all -> 0x0226 }
            java.lang.Boolean r3 = (java.lang.Boolean) r3     // Catch:{ all -> 0x0226 }
            boolean r3 = r3.booleanValue()     // Catch:{ all -> 0x0226 }
            if (r3 == 0) goto L_0x0228
            L1.m r3 = L1.m.f2706B     // Catch:{ all -> 0x0226 }
            com.google.android.gms.internal.ads.xd r3 = r3.f2714g     // Catch:{ all -> 0x0226 }
            r3.h(r15, r0)     // Catch:{ all -> 0x0226 }
            goto L_0x0228
        L_0x0226:
            r0 = move-exception
            goto L_0x01cb
        L_0x0228:
            r1.cancel(r2)     // Catch:{ all -> 0x0226 }
            L1.m r0 = L1.m.f2706B     // Catch:{ Exception -> 0x001f, NoClassDefFoundError -> 0x001c }
            m2.a r0 = r0.j     // Catch:{ Exception -> 0x001f, NoClassDefFoundError -> 0x001c }
            r0.getClass()     // Catch:{ Exception -> 0x001f, NoClassDefFoundError -> 0x001c }
            long r0 = android.os.SystemClock.elapsedRealtime()     // Catch:{ Exception -> 0x001f, NoClassDefFoundError -> 0x001c }
            long r3 = r0 - r18
            P1.G r10 = P1.K.f4520l     // Catch:{ Exception -> 0x001f, NoClassDefFoundError -> 0x001c }
            com.google.android.gms.internal.ads.ae r0 = new com.google.android.gms.internal.ads.ae     // Catch:{ Exception -> 0x001f, NoClassDefFoundError -> 0x001c }
            r5 = 2
            r1 = r20
            r2 = r14
            r0.<init>(r1, r2, r3, r5)     // Catch:{ Exception -> 0x001f, NoClassDefFoundError -> 0x001c }
            r10.post(r0)     // Catch:{ Exception -> 0x001f, NoClassDefFoundError -> 0x001c }
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x001f, NoClassDefFoundError -> 0x001c }
            r0.<init>(r8)     // Catch:{ Exception -> 0x001f, NoClassDefFoundError -> 0x001c }
            r0.append(r3)     // Catch:{ Exception -> 0x001f, NoClassDefFoundError -> 0x001c }
            r0.append(r7)     // Catch:{ Exception -> 0x001f, NoClassDefFoundError -> 0x001c }
            java.lang.String r0 = r0.toString()     // Catch:{ Exception -> 0x001f, NoClassDefFoundError -> 0x001c }
            goto L_0x017a
        L_0x0257:
            L1.m r0 = L1.m.f2706B     // Catch:{ Exception -> 0x001f, NoClassDefFoundError -> 0x001c }
            m2.a r0 = r0.j     // Catch:{ Exception -> 0x001f, NoClassDefFoundError -> 0x001c }
            r0.getClass()     // Catch:{ Exception -> 0x001f, NoClassDefFoundError -> 0x001c }
            long r0 = android.os.SystemClock.elapsedRealtime()     // Catch:{ Exception -> 0x001f, NoClassDefFoundError -> 0x001c }
            long r3 = r0 - r18
            P1.G r9 = P1.K.f4520l     // Catch:{ Exception -> 0x001f, NoClassDefFoundError -> 0x001c }
            com.google.android.gms.internal.ads.ae r0 = new com.google.android.gms.internal.ads.ae     // Catch:{ Exception -> 0x001f, NoClassDefFoundError -> 0x001c }
            r5 = 2
            r1 = r20
            r0.<init>(r1, r2, r3, r5)     // Catch:{ Exception -> 0x001f, NoClassDefFoundError -> 0x001c }
            r9.post(r0)     // Catch:{ Exception -> 0x001f, NoClassDefFoundError -> 0x001c }
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x001f, NoClassDefFoundError -> 0x001c }
            r0.<init>(r8)     // Catch:{ Exception -> 0x001f, NoClassDefFoundError -> 0x001c }
            r0.append(r3)     // Catch:{ Exception -> 0x001f, NoClassDefFoundError -> 0x001c }
            r0.append(r7)     // Catch:{ Exception -> 0x001f, NoClassDefFoundError -> 0x001c }
            java.lang.String r0 = r0.toString()     // Catch:{ Exception -> 0x001f, NoClassDefFoundError -> 0x001c }
            P1.F.m(r0)     // Catch:{ Exception -> 0x001f, NoClassDefFoundError -> 0x001c }
            throw r6     // Catch:{ Exception -> 0x001f, NoClassDefFoundError -> 0x001c }
        L_0x0284:
            L1.m r1 = L1.m.f2706B     // Catch:{ Exception -> 0x001f, NoClassDefFoundError -> 0x001c }
            com.google.android.gms.internal.ads.o6 r1 = r1.f2716i     // Catch:{ Exception -> 0x001f, NoClassDefFoundError -> 0x001c }
            com.google.android.gms.internal.ads.p6 r1 = r1.f(r4)     // Catch:{ Exception -> 0x001f, NoClassDefFoundError -> 0x001c }
            if (r1 == 0) goto L_0x02d8
            boolean r3 = r1.c()     // Catch:{ Exception -> 0x001f, NoClassDefFoundError -> 0x001c }
            if (r3 == 0) goto L_0x02d8
            monitor-enter(r1)     // Catch:{ Exception -> 0x001f, NoClassDefFoundError -> 0x001c }
            boolean r3 = r1.f15755s     // Catch:{ all -> 0x02d5 }
            monitor-exit(r1)     // Catch:{ Exception -> 0x001f, NoClassDefFoundError -> 0x001c }
            java.lang.String r3 = java.lang.Boolean.toString(r3)     // Catch:{ Exception -> 0x001f, NoClassDefFoundError -> 0x001c }
            r11.put(r13, r3)     // Catch:{ Exception -> 0x001f, NoClassDefFoundError -> 0x001c }
            boolean r3 = r1.g()     // Catch:{ Exception -> 0x001f, NoClassDefFoundError -> 0x001c }
            java.lang.String r3 = java.lang.Boolean.toString(r3)     // Catch:{ Exception -> 0x001f, NoClassDefFoundError -> 0x001c }
            r11.put(r10, r3)     // Catch:{ Exception -> 0x001f, NoClassDefFoundError -> 0x001c }
            boolean r3 = r1.f()     // Catch:{ Exception -> 0x001f, NoClassDefFoundError -> 0x001c }
            java.lang.String r3 = java.lang.Boolean.toString(r3)     // Catch:{ Exception -> 0x001f, NoClassDefFoundError -> 0x001c }
            r11.put(r2, r3)     // Catch:{ Exception -> 0x001f, NoClassDefFoundError -> 0x001c }
            monitor-enter(r1)     // Catch:{ Exception -> 0x001f, NoClassDefFoundError -> 0x001c }
            long r2 = r1.f15757u     // Catch:{ all -> 0x02d2 }
            monitor-exit(r1)     // Catch:{ Exception -> 0x001f, NoClassDefFoundError -> 0x001c }
            java.lang.String r2 = java.lang.Long.toString(r2)     // Catch:{ Exception -> 0x001f, NoClassDefFoundError -> 0x001c }
            r11.put(r15, r2)     // Catch:{ Exception -> 0x001f, NoClassDefFoundError -> 0x001c }
            android.os.ParcelFileDescriptor$AutoCloseInputStream r6 = r1.b()     // Catch:{ Exception -> 0x001f, NoClassDefFoundError -> 0x001c }
            r3 = -1
            if (r0 == r3) goto L_0x017d
            long r0 = (long) r0     // Catch:{ Exception -> 0x001f, NoClassDefFoundError -> 0x001c }
            int r2 = com.google.android.gms.internal.ads.C1881wv.f17441a     // Catch:{ Exception -> 0x001f, NoClassDefFoundError -> 0x001c }
            com.google.android.gms.internal.ads.L3 r2 = new com.google.android.gms.internal.ads.L3     // Catch:{ Exception -> 0x001f, NoClassDefFoundError -> 0x001c }
            r2.<init>((java.io.InputStream) r6, (long) r0)     // Catch:{ Exception -> 0x001f, NoClassDefFoundError -> 0x001c }
            r17 = r2
            goto L_0x02da
        L_0x02d2:
            r0 = move-exception
            monitor-exit(r1)     // Catch:{ all -> 0x02d2 }
            throw r0     // Catch:{ Exception -> 0x001f, NoClassDefFoundError -> 0x001c }
        L_0x02d5:
            r0 = move-exception
            monitor-exit(r1)     // Catch:{ all -> 0x02d5 }
            throw r0     // Catch:{ Exception -> 0x001f, NoClassDefFoundError -> 0x001c }
        L_0x02d8:
            r17 = r16
        L_0x02da:
            if (r17 == 0) goto L_0x02ec
            r16 = r11
            android.webkit.WebResourceResponse r11 = new android.webkit.WebResourceResponse     // Catch:{ Exception -> 0x001f, NoClassDefFoundError -> 0x001c }
            java.lang.String r12 = ""
            java.lang.String r13 = ""
            java.lang.String r15 = "OK"
            r14 = 200(0xc8, float:2.8E-43)
            r11.<init>(r12, r13, r14, r15, r16, r17)     // Catch:{ Exception -> 0x001f, NoClassDefFoundError -> 0x001c }
            return r11
        L_0x02ec:
            r1 = r16
            goto L_0x02f0
        L_0x02ef:
            r1 = 0
        L_0x02f0:
            boolean r0 = Q1.g.c()     // Catch:{ Exception -> 0x001f, NoClassDefFoundError -> 0x001c }
            if (r0 == 0) goto L_0x0309
            com.google.android.gms.internal.ads.J3 r0 = com.google.android.gms.internal.ads.C1150g8.f14264b     // Catch:{ Exception -> 0x001f, NoClassDefFoundError -> 0x001c }
            java.lang.Object r0 = r0.p()     // Catch:{ Exception -> 0x001f, NoClassDefFoundError -> 0x001c }
            java.lang.Boolean r0 = (java.lang.Boolean) r0     // Catch:{ Exception -> 0x001f, NoClassDefFoundError -> 0x001c }
            boolean r0 = r0.booleanValue()     // Catch:{ Exception -> 0x001f, NoClassDefFoundError -> 0x001c }
            if (r0 == 0) goto L_0x0309
            android.webkit.WebResourceResponse r0 = r20.r(r21, r22)     // Catch:{ Exception -> 0x001f, NoClassDefFoundError -> 0x001c }
            return r0
        L_0x0309:
            return r1
        L_0x030a:
            L1.m r1 = L1.m.f2706B
            com.google.android.gms.internal.ads.xd r1 = r1.f2714g
            java.lang.String r2 = "AdWebViewClient.interceptRequest"
            r1.h(r2, r0)
            android.webkit.WebResourceResponse r0 = p()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C0865Ye.H(java.lang.String, java.util.Map):android.webkit.WebResourceResponse");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0028, code lost:
        r0 = r1.f11636r;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void M() {
        /*
            r6 = this;
            com.google.android.gms.internal.ads.af r0 = r6.f12918x
            com.google.android.gms.internal.ads.Re r1 = r6.f12912r
            if (r0 == 0) goto L_0x0055
            boolean r0 = r6.f12906R
            if (r0 == 0) goto L_0x000e
            int r0 = r6.f12908T
            if (r0 <= 0) goto L_0x0016
        L_0x000e:
            boolean r0 = r6.f12907S
            if (r0 != 0) goto L_0x0016
            boolean r0 = r6.f12894D
            if (r0 == 0) goto L_0x0055
        L_0x0016:
            com.google.android.gms.internal.ads.D7 r0 = com.google.android.gms.internal.ads.H7.f9943S1
            M1.r r2 = M1.r.f3035d
            com.google.android.gms.internal.ads.F7 r2 = r2.f3038c
            java.lang.Object r0 = r2.a(r0)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L_0x003d
            com.google.android.gms.internal.ads.Ue r0 = r1.f11636r
            com.google.android.gms.internal.ads.Xi r2 = r0.f12236f0
            if (r2 == 0) goto L_0x003d
            java.lang.Object r2 = r2.f12734t
            com.google.android.gms.internal.ads.N7 r2 = (com.google.android.gms.internal.ads.N7) r2
            com.google.android.gms.internal.ads.L7 r0 = r0.f12234d0
            java.lang.String r3 = "awfllc"
            java.lang.String[] r3 = new java.lang.String[]{r3}
            com.google.android.gms.internal.ads.C7.p(r2, r0, r3)
        L_0x003d:
            com.google.android.gms.internal.ads.af r0 = r6.f12918x
            boolean r2 = r6.f12907S
            r3 = 0
            if (r2 != 0) goto L_0x0049
            boolean r2 = r6.f12894D
            if (r2 != 0) goto L_0x0049
            r3 = 1
        L_0x0049:
            int r2 = r6.E
            java.lang.String r4 = r6.f12895F
            java.lang.String r5 = r6.f12896G
            r0.m(r4, r2, r5, r3)
            r0 = 0
            r6.f12918x = r0
        L_0x0055:
            com.google.android.gms.internal.ads.Ue r0 = r1.f11636r
            com.google.android.gms.internal.ads.L7 r1 = r0.f12235e0
            if (r1 != 0) goto L_0x006f
            com.google.android.gms.internal.ads.Xi r1 = r0.f12236f0
            r1.getClass()
            com.google.android.gms.internal.ads.L7 r2 = com.google.android.gms.internal.ads.N7.d()
            r0.f12235e0 = r2
            java.lang.Object r0 = r1.f12733s
            java.util.HashMap r0 = (java.util.HashMap) r0
            java.lang.String r1 = "native:view_load"
            r0.put(r1, r2)
        L_0x006f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C0865Ye.M():void");
    }

    public final void O() {
        C0849Wc wc = this.f12904P;
        if (wc != null) {
            C0835Uc uc = (C0835Uc) wc;
            synchronized (uc.f12181h) {
                uc.f12175b.keySet();
                C1662rw t02 = C7.t0(Collections.EMPTY_MAP);
                M9 m9 = new M9(1, (Object) uc);
                C0710Cd cd = C0724Ed.f9487g;
                Wv E02 = C7.E0(t02, m9, cd);
                N2.c F02 = C7.F0(E02, 10, TimeUnit.SECONDS, C0724Ed.f9484d);
                E02.a(new C1575pw(0, E02, new X4(11, (Object) F02)), cd);
                C0835Uc.f12173l.add(F02);
            }
            this.f12904P = null;
        }
        C0774Le le = this.f12911X;
        if (le != null) {
            this.f12912r.removeOnAttachStateChangeListener(le);
        }
        synchronized (this.f12915u) {
            try {
                this.f12914t.clear();
                this.f12916v = null;
                this.f12917w = null;
                this.f12918x = null;
                this.f12919y = null;
                this.f12920z = null;
                this.f12891A = null;
                this.f12893C = false;
                this.f12897H = false;
                this.I = false;
                this.f12898J = false;
                this.f12900L = null;
                this.f12902N = null;
                this.f12901M = null;
                C1905xb xbVar = this.f12903O;
                if (xbVar != null) {
                    xbVar.y(true);
                    this.f12903O = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void R(Uri uri) {
        String str;
        F.m("Received GMSG: ".concat(String.valueOf(uri)));
        HashMap hashMap = this.f12914t;
        String path = uri.getPath();
        List list = (List) hashMap.get(path);
        if (path == null || list == null) {
            F.m("No GMSG handler found for GMSG: ".concat(String.valueOf(uri)));
            if (((Boolean) r.f3035d.f3038c.a(H7.u6)).booleanValue() && L1.m.f2706B.f2714g.c() != null) {
                if (path == null || path.length() < 2) {
                    str = "null";
                } else {
                    str = path.substring(1);
                }
                C0724Ed.f9481a.execute(new O4(17, (Object) str));
                return;
            }
            return;
        }
        String encodedQuery = uri.getEncodedQuery();
        D7 d7 = H7.f10125u5;
        r rVar = r.f3035d;
        if (((Boolean) rVar.f3038c.a(d7)).booleanValue() && this.f12909V.contains(path) && encodedQuery != null) {
            if (encodedQuery.length() >= ((Integer) rVar.f3038c.a(H7.f10139w5)).intValue()) {
                F.m("Parsing gmsg query params on BG thread: ".concat(path));
                K k5 = L1.m.f2706B.f2710c;
                k5.getClass();
                Gw gw = new Gw(new C0062q0(3, uri));
                k5.f4530k.execute(gw);
                u uVar = new u((Object) this, (Object) list, path, (Object) uri, 16);
                gw.a(new C1575pw(0, gw, uVar), C0724Ed.f9486f);
                return;
            }
        }
        Uri uri2 = uri;
        K k6 = L1.m.f2706B.f2710c;
        t(K.l(uri2), list, path);
    }

    public final void a(String str, C1852w9 w9Var) {
        synchronized (this.f12915u) {
            try {
                List list = (List) this.f12914t.get(str);
                if (list == null) {
                    list = new CopyOnWriteArrayList();
                    this.f12914t.put(str, list);
                }
                list.add(w9Var);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b(C0852Wf wf, C2004zm zmVar, Qr qr) {
        h("/click");
        if (zmVar == null || qr == null) {
            Ci ci = this.f12892B;
            C1676s9 s9Var = C1808v9.f17164a;
            a("/click", new C1720t9(0, ci, wf));
            return;
        }
        a("/click", new C1519ok(this.f12892B, wf, qr, zmVar));
    }

    public final void c0(int i6, int i7) {
        C0694Ab ab = this.f12901M;
        if (ab != null) {
            ab.y(i6, i7);
        }
        C1905xb xbVar = this.f12903O;
        if (xbVar != null) {
            synchronized (xbVar.f17575D) {
                xbVar.f17585x = i6;
                xbVar.f17586y = i7;
            }
        }
    }

    public final void e(C0852Wf wf, C2004zm zmVar, Yk yk) {
        h("/open");
        a("/open", new C9(this.f12902N, this.f12903O, zmVar, yk, wf));
    }

    public final void h(String str) {
        synchronized (this.f12915u) {
            try {
                List list = (List) this.f12914t.get(str);
                if (list != null) {
                    list.clear();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean j() {
        boolean z3;
        synchronized (this.f12915u) {
            z3 = this.I;
        }
        return z3;
    }

    public final void j0() {
        C0849Wc wc = this.f12904P;
        if (wc != null) {
            C0816Re re = this.f12912r;
            C0837Ue ue = re.f11636r;
            Field field = H.f3262a;
            if (ue.isAttachedToWindow()) {
                B(ue, wc, 10);
                return;
            }
            C0774Le le = this.f12911X;
            if (le != null) {
                re.removeOnAttachStateChangeListener(le);
            }
            C0774Le le2 = new C0774Le(this, wc);
            this.f12911X = le2;
            re.addOnAttachStateChangeListener(le2);
        }
    }

    public final void k(C0127a aVar, C1501o9 o9Var, m mVar, C1545p9 p9Var, c cVar, boolean z3, C1940y9 y9Var, a aVar2, X4 x42, C0849Wc wc, C2004zm zmVar, Qr qr, Yk yk, C1896x9 x9Var, Ci ci, C1457n9 n9Var, C1457n9 n9Var2, C1896x9 x9Var2, C0852Wf wf) {
        C1700sq sqVar;
        C1501o9 o9Var2 = o9Var;
        C1545p9 p9Var2 = p9Var;
        C1940y9 y9Var2 = y9Var;
        X4 x43 = x42;
        C0849Wc wc2 = wc;
        Qr qr2 = qr;
        C1896x9 x9Var3 = x9Var;
        Ci ci2 = ci;
        C1457n9 n9Var3 = n9Var;
        C1457n9 n9Var4 = n9Var2;
        C1896x9 x9Var4 = x9Var2;
        C0816Re re = this.f12912r;
        a aVar3 = aVar2 == null ? new a(re.getContext(), wc2) : aVar2;
        this.f12903O = new C1905xb(re, x43);
        this.f12904P = wc2;
        D7 d7 = H7.f9961V0;
        r rVar = r.f3035d;
        if (((Boolean) rVar.f3038c.a(d7)).booleanValue()) {
            a("/adMetadata", new C1457n9(0, o9Var2));
        }
        if (p9Var2 != null) {
            a("/appEvent", new C1457n9(1, p9Var2));
        }
        a("/backButton", C1808v9.j);
        a("/refresh", C1808v9.f17173k);
        a("/canOpenApp", C1808v9.f17165b);
        a("/canOpenURLs", C1808v9.f17164a);
        a("/canOpenIntents", C1808v9.f17166c);
        a("/close", C1808v9.f17167d);
        a("/customClose", C1808v9.f17168e);
        a("/instrument", C1808v9.f17176n);
        a("/delayPageLoaded", C1808v9.f17178p);
        a("/delayPageClosed", C1808v9.f17179q);
        a("/getLocationInfo", C1808v9.f17180r);
        a("/log", C1808v9.f17170g);
        a("/mraid", new C1984z9(aVar3, this.f12903O, x43));
        C0694Ab ab = this.f12901M;
        if (ab != null) {
            a("/mraidLoaded", ab);
        }
        C0852Wf wf2 = wf;
        C0816Re re2 = re;
        a aVar4 = aVar3;
        r rVar2 = rVar;
        C2004zm zmVar2 = zmVar;
        a("/open", new C9(aVar4, this.f12903O, zmVar2, yk, wf2));
        a("/precache", new C1676s9(26));
        a("/touch", C1808v9.f17172i);
        a("/video", C1808v9.f17174l);
        a("/videoMeta", C1808v9.f17175m);
        if (zmVar2 == null || qr2 == null) {
            a("/click", new C1720t9(0, ci2, wf2));
            a("/httpTrack", C1808v9.f17169f);
        } else {
            a("/click", new C1519ok(ci2, wf2, qr2, zmVar2));
            a("/httpTrack", new C1720t9(6, qr2, zmVar2));
        }
        boolean e4 = L1.m.f2706B.f2730x.e(re2.getContext());
        C0816Re re3 = re2;
        C0837Ue ue = re3.f11636r;
        if (e4) {
            HashMap hashMap = new HashMap();
            C1700sq sqVar2 = ue.f12211A;
            if (sqVar2 != null) {
                hashMap = sqVar2.f16637w0;
            }
            a("/logScionEvent", new C1720t9(1, re3.getContext(), hashMap));
        }
        if (y9Var2 != null) {
            a("/setInterstitialProperties", new C1457n9(2, y9Var2));
        }
        F7 f7 = rVar2.f3038c;
        if (x9Var3 != null && ((Boolean) f7.a(H7.G8)).booleanValue()) {
            a("/inspectorNetworkExtras", x9Var3);
        }
        if (((Boolean) f7.a(H7.Z8)).booleanValue() && n9Var3 != null) {
            a("/shareSheet", n9Var3);
        }
        if (((Boolean) f7.a(H7.e9)).booleanValue() && n9Var4 != null) {
            a("/inspectorOutOfContextTest", n9Var4);
        }
        if (((Boolean) f7.a(H7.i9)).booleanValue() && x9Var4 != null) {
            a("/inspectorStorage", x9Var4);
        }
        if (((Boolean) f7.a(H7.jb)).booleanValue()) {
            a("/bindPlayStoreOverlay", C1808v9.f17183u);
            a("/presentPlayStoreOverlay", C1808v9.f17184v);
            a("/expandPlayStoreOverlay", C1808v9.f17185w);
            a("/collapsePlayStoreOverlay", C1808v9.f17186x);
            a("/closePlayStoreOverlay", C1808v9.f17187y);
        }
        if (((Boolean) f7.a(H7.f10076n3)).booleanValue()) {
            a("/setPAIDPersonalizationEnabled", C1808v9.f17161A);
            a("/resetPAID", C1808v9.f17188z);
        }
        if (((Boolean) f7.a(H7.Db)).booleanValue() && (sqVar = ue.f12211A) != null && sqVar.f16627r0) {
            a("/writeToLocalStorage", C1808v9.f17162B);
            a("/clearLocalStorageKeys", C1808v9.f17163C);
        }
        this.f12916v = aVar;
        this.f12917w = mVar;
        this.f12920z = o9Var2;
        this.f12891A = p9Var;
        this.f12900L = cVar;
        this.f12902N = aVar4;
        this.f12892B = ci2;
        this.f12905Q = yk;
        this.f12893C = z3;
    }

    public final void m0(e eVar, boolean z3, boolean z6, String str) {
        boolean z7;
        boolean z8;
        C0127a aVar;
        m mVar;
        C0816Re re = this.f12912r;
        boolean r02 = re.f11636r.r0();
        boolean z9 = false;
        if (E(r02, re) || z6) {
            z7 = true;
        } else {
            z7 = false;
        }
        if (z7 || !z3) {
            z8 = r02;
            z9 = true;
        } else {
            z8 = r02;
        }
        Ci ci = null;
        if (z7) {
            aVar = null;
        } else {
            aVar = this.f12916v;
        }
        if (z8) {
            mVar = null;
        } else {
            mVar = this.f12917w;
        }
        c cVar = this.f12900L;
        Q1.a aVar2 = re.f11636r.f12252v;
        if (!z9) {
            ci = this.f12892B;
        }
        n0(new AdOverlayInfoParcel(eVar, aVar, mVar, cVar, aVar2, re, ci, str));
    }

    public final void n0(AdOverlayInfoParcel adOverlayInfoParcel) {
        e eVar;
        C1905xb xbVar = this.f12903O;
        boolean z3 = false;
        if (xbVar != null) {
            synchronized (xbVar.f17575D) {
                if (xbVar.f17580K != null) {
                    z3 = true;
                }
            }
        }
        B b6 = L1.m.f2706B.f2709b;
        B.j(this.f12912r.getContext(), adOverlayInfoParcel, !z3, this.f12905Q);
        C0849Wc wc = this.f12904P;
        if (wc != null) {
            String str = adOverlayInfoParcel.f8637C;
            if (str == null && (eVar = adOverlayInfoParcel.f8648r) != null) {
                str = eVar.f3604s;
            }
            ((C0835Uc) wc).b(str);
        }
    }

    public final void onAdClicked() {
        C0127a aVar = this.f12916v;
        if (aVar != null) {
            aVar.onAdClicked();
        }
    }

    public final void onLoadResource(WebView webView, String str) {
        F.m("Loading resource: ".concat(String.valueOf(str)));
        Uri parse = Uri.parse(str);
        if ("gmsg".equalsIgnoreCase(parse.getScheme()) && "mobileads.google.com".equalsIgnoreCase(parse.getHost())) {
            R(parse);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:11:0x001c, code lost:
        r1.f12906R = true;
        r2 = r1.f12919y;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0021, code lost:
        if (r2 == null) goto L_0x0029;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0023, code lost:
        r2.a();
        r1.f12919y = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0029, code lost:
        M();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0034, code lost:
        if (r1.f12912r.f11636r.Y() == null) goto L_?;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x0046, code lost:
        if (((java.lang.Boolean) M1.r.f3035d.f3038c.a(com.google.android.gms.internal.ads.H7.Eb)).booleanValue() == false) goto L_?;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0048, code lost:
        r2 = r1.f12912r.f11636r.Y().f3591M;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0052, code lost:
        if (r2 == null) goto L_?;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x0054, code lost:
        r2.setSubtitle(r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:?, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:?, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:?, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:?, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void onPageFinished(android.webkit.WebView r2, java.lang.String r3) {
        /*
            r1 = this;
            java.lang.Object r2 = r1.f12915u
            monitor-enter(r2)
            com.google.android.gms.internal.ads.Re r0 = r1.f12912r     // Catch:{ all -> 0x0019 }
            com.google.android.gms.internal.ads.Ue r0 = r0.f11636r     // Catch:{ all -> 0x0019 }
            boolean r0 = r0.Q()     // Catch:{ all -> 0x0019 }
            if (r0 == 0) goto L_0x001b
            java.lang.String r3 = "Blank page loaded, 1..."
            P1.F.m(r3)     // Catch:{ all -> 0x0019 }
            com.google.android.gms.internal.ads.Re r3 = r1.f12912r     // Catch:{ all -> 0x0019 }
            r3.t()     // Catch:{ all -> 0x0019 }
            monitor-exit(r2)     // Catch:{ all -> 0x0019 }
            return
        L_0x0019:
            r3 = move-exception
            goto L_0x0058
        L_0x001b:
            monitor-exit(r2)     // Catch:{ all -> 0x0019 }
            r2 = 1
            r1.f12906R = r2
            com.google.android.gms.internal.ads.bf r2 = r1.f12919y
            if (r2 == 0) goto L_0x0029
            r2.a()
            r2 = 0
            r1.f12919y = r2
        L_0x0029:
            r1.M()
            com.google.android.gms.internal.ads.Re r2 = r1.f12912r
            com.google.android.gms.internal.ads.Ue r2 = r2.f11636r
            O1.d r2 = r2.Y()
            if (r2 == 0) goto L_0x0057
            com.google.android.gms.internal.ads.D7 r2 = com.google.android.gms.internal.ads.H7.Eb
            M1.r r0 = M1.r.f3035d
            com.google.android.gms.internal.ads.F7 r0 = r0.f3038c
            java.lang.Object r2 = r0.a(r2)
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            if (r2 == 0) goto L_0x0057
            com.google.android.gms.internal.ads.Re r2 = r1.f12912r
            com.google.android.gms.internal.ads.Ue r2 = r2.f11636r
            O1.d r2 = r2.Y()
            android.widget.Toolbar r2 = r2.f3591M
            if (r2 == 0) goto L_0x0057
            r2.setSubtitle(r3)
        L_0x0057:
            return
        L_0x0058:
            monitor-exit(r2)     // Catch:{ all -> 0x0019 }
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C0865Ye.onPageFinished(android.webkit.WebView, java.lang.String):void");
    }

    public final void onReceivedError(WebView webView, int i6, String str, String str2) {
        this.f12894D = true;
        this.E = i6;
        this.f12895F = str;
        this.f12896G = str2;
    }

    public final boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        boolean t4 = renderProcessGoneDetail.didCrash();
        int b6 = renderProcessGoneDetail.rendererPriorityAtExit();
        C0816Re re = this.f12912r;
        if (re.f11638t.compareAndSet(false, true)) {
            if (((Boolean) r.f3035d.f3038c.a(H7.f9928Q0)).booleanValue()) {
                return false;
            }
            C0837Ue ue = re.f11636r;
            if (ue.getParent() instanceof ViewGroup) {
                ((ViewGroup) ue.getParent()).removeView(ue);
            }
            ue.destroy();
            C0823Se se = new C0823Se(b6, t4);
            C1937y6 y6Var = ue.f12247r0;
            y6Var.a(se);
            y6Var.b(10003);
        }
        return true;
    }

    public final WebResourceResponse r(String str, Map map) {
        HttpURLConnection httpURLConnection;
        WebResourceResponse webResourceResponse;
        String str2;
        C0816Re re = this.f12912r;
        URL url = new URL(str);
        try {
            TrafficStats.setThreadStatsTag(264);
            int i6 = 0;
            while (true) {
                i6++;
                if (i6 <= 20) {
                    URLConnection openConnection = url.openConnection();
                    openConnection.setConnectTimeout(10000);
                    openConnection.setReadTimeout(10000);
                    for (Map.Entry entry : map.entrySet()) {
                        openConnection.addRequestProperty((String) entry.getKey(), (String) entry.getValue());
                    }
                    if (openConnection instanceof HttpURLConnection) {
                        httpURLConnection = (HttpURLConnection) openConnection;
                        L1.m.f2706B.f2710c.z(re.getContext(), re.f11636r.f12252v.f5011r, httpURLConnection, 60000);
                        g gVar = new g();
                        webResourceResponse = null;
                        gVar.a(httpURLConnection, (byte[]) null);
                        int responseCode = httpURLConnection.getResponseCode();
                        gVar.b(httpURLConnection, responseCode);
                        if (responseCode < 300 || responseCode >= 400) {
                            String contentType = httpURLConnection.getContentType();
                        } else {
                            String headerField = httpURLConnection.getHeaderField("Location");
                            if (headerField != null) {
                                if (!headerField.startsWith("tel:")) {
                                    URL url2 = new URL(url, headerField);
                                    String protocol = url2.getProtocol();
                                    if (protocol != null) {
                                        if (!protocol.equals("http") && !protocol.equals("https")) {
                                            j.i("Unsupported scheme: " + protocol);
                                            webResourceResponse = p();
                                            break;
                                        }
                                        j.d("Redirecting to " + headerField);
                                        httpURLConnection.disconnect();
                                        url = url2;
                                    } else {
                                        j.i("Protocol is null");
                                        webResourceResponse = p();
                                        break;
                                    }
                                } else {
                                    break;
                                }
                            } else {
                                throw new IOException("Missing Location header in redirect");
                            }
                        }
                    } else {
                        throw new IOException("Invalid protocol.");
                    }
                } else {
                    TrafficStats.clearThreadStatsTag();
                    throw new IOException("Too many redirects (20)");
                }
            }
            String contentType2 = httpURLConnection.getContentType();
            String str3 = "";
            if (TextUtils.isEmpty(contentType2)) {
                str2 = str3;
            } else {
                str2 = contentType2.split(";")[0].trim();
            }
            String contentType3 = httpURLConnection.getContentType();
            if (!TextUtils.isEmpty(contentType3)) {
                String[] split = contentType3.split(";");
                if (split.length != 1) {
                    int i7 = 1;
                    while (true) {
                        if (i7 >= split.length) {
                            break;
                        }
                        if (split[i7].trim().startsWith("charset")) {
                            String[] split2 = split[i7].trim().split("=");
                            if (split2.length > 1) {
                                str3 = split2[1].trim();
                                break;
                            }
                        }
                        i7++;
                    }
                }
            }
            String str4 = str3;
            Map<String, List<String>> headerFields = httpURLConnection.getHeaderFields();
            HashMap hashMap = new HashMap(headerFields.size());
            for (Map.Entry next : headerFields.entrySet()) {
                if (!(next.getKey() == null || next.getValue() == null || ((List) next.getValue()).isEmpty())) {
                    hashMap.put((String) next.getKey(), (String) ((List) next.getValue()).get(0));
                }
            }
            C c2 = L1.m.f2706B.f2712e;
            int responseCode2 = httpURLConnection.getResponseCode();
            String responseMessage = httpURLConnection.getResponseMessage();
            InputStream inputStream = httpURLConnection.getInputStream();
            c2.getClass();
            webResourceResponse = new WebResourceResponse(str2, str4, responseCode2, responseMessage, hashMap, inputStream);
            TrafficStats.clearThreadStatsTag();
            return webResourceResponse;
        } catch (Throwable th) {
            Throwable th2 = th;
            TrafficStats.clearThreadStatsTag();
            throw th2;
        }
    }

    public final WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
        String str;
        if (!(webResourceRequest == null || webResourceRequest.getUrl() == null)) {
            String uri = webResourceRequest.getUrl().toString();
            Map<String, String> requestHeaders = webResourceRequest.getRequestHeaders();
            if (!(webView instanceof C0767Ke)) {
                j.i("Tried to intercept request from a WebView that wasn't an AdWebView.");
                return null;
            }
            C0767Ke ke = (C0767Ke) webView;
            C0849Wc wc = this.f12904P;
            if (wc != null) {
                ((C0835Uc) wc).a(uri, requestHeaders, 1);
            }
            if (!"mraid.js".equalsIgnoreCase(new File(uri).getName())) {
                if (requestHeaders == null) {
                    requestHeaders = Collections.EMPTY_MAP;
                }
                return H(uri, requestHeaders);
            }
            if (ke.I() != null) {
                C0865Ye I2 = ke.I();
                synchronized (I2.f12915u) {
                    I2.f12893C = false;
                    I2.f12897H = true;
                    C0724Ed.f9486f.execute(new O4(16, (Object) I2));
                }
            }
            if (ke.P().b()) {
                str = (String) r.f3035d.f3038c.a(H7.f9947T);
            } else if (ke.r0()) {
                str = (String) r.f3035d.f3038c.a(H7.f9941S);
            } else {
                str = (String) r.f3035d.f3038c.a(H7.f9934R);
            }
            L1.m mVar = L1.m.f2706B;
            K k5 = mVar.f2710c;
            Context context = ke.getContext();
            String str2 = ke.m().f5011r;
            try {
                HashMap hashMap = new HashMap();
                hashMap.put("User-Agent", mVar.f2710c.x(context, str2));
                hashMap.put("Cache-Control", "max-stale=3600");
                new P1.u(context);
                s a6 = P1.u.a(0, str, hashMap, (byte[]) null);
                String str3 = (String) a6.f9630r.get(60, TimeUnit.SECONDS);
                if (str3 != null) {
                    return new WebResourceResponse("application/javascript", "UTF-8", new ByteArrayInputStream(str3.getBytes("UTF-8")));
                }
            } catch (IOException | InterruptedException | ExecutionException | TimeoutException e4) {
                j.j("Could not fetch MRAID JS.", e4);
            }
        }
        return null;
    }

    public final boolean shouldOverrideKeyEvent(WebView webView, KeyEvent keyEvent) {
        int keyCode = keyEvent.getKeyCode();
        if (keyCode == 79 || keyCode == 222) {
            return true;
        }
        switch (keyCode) {
            case 85:
            case 86:
            case 87:
            case 88:
            case 89:
            case 90:
            case 91:
                return true;
            default:
                switch (keyCode) {
                    case 126:
                    case 127:
                    case 128:
                    case 129:
                    case 130:
                        return true;
                    default:
                        return false;
                }
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:45:0x00d1  */
    /* JADX WARNING: Removed duplicated region for block: B:46:0x00d5  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean shouldOverrideUrlLoading(android.webkit.WebView r14, java.lang.String r15) {
        /*
            r13 = this;
            java.lang.String r0 = java.lang.String.valueOf(r15)
            java.lang.String r1 = "AdWebView shouldOverrideUrlLoading: "
            java.lang.String r0 = r1.concat(r0)
            P1.F.m(r0)
            android.net.Uri r0 = android.net.Uri.parse(r15)
            java.lang.String r1 = r0.getScheme()
            java.lang.String r2 = "gmsg"
            boolean r1 = r2.equalsIgnoreCase(r1)
            r2 = 1
            if (r1 == 0) goto L_0x002e
            java.lang.String r1 = r0.getHost()
            java.lang.String r3 = "mobileads.google.com"
            boolean r1 = r3.equalsIgnoreCase(r1)
            if (r1 == 0) goto L_0x002e
            r13.R(r0)
            return r2
        L_0x002e:
            boolean r1 = r13.f12893C
            com.google.android.gms.internal.ads.Re r3 = r13.f12912r
            if (r1 == 0) goto L_0x006d
            com.google.android.gms.internal.ads.Ue r1 = r3.f11636r
            if (r14 != r1) goto L_0x006d
            java.lang.String r1 = r0.getScheme()
            java.lang.String r4 = "http"
            boolean r4 = r4.equalsIgnoreCase(r1)
            if (r4 != 0) goto L_0x004c
            java.lang.String r4 = "https"
            boolean r1 = r4.equalsIgnoreCase(r1)
            if (r1 == 0) goto L_0x006d
        L_0x004c:
            M1.a r0 = r13.f12916v
            r1 = 0
            if (r0 == 0) goto L_0x005f
            r0.onAdClicked()
            com.google.android.gms.internal.ads.Wc r0 = r13.f12904P
            if (r0 == 0) goto L_0x005d
            com.google.android.gms.internal.ads.Uc r0 = (com.google.android.gms.internal.ads.C0835Uc) r0
            r0.b(r15)
        L_0x005d:
            r13.f12916v = r1
        L_0x005f:
            com.google.android.gms.internal.ads.Ci r0 = r13.f12892B
            if (r0 == 0) goto L_0x0068
            r0.A()
            r13.f12892B = r1
        L_0x0068:
            boolean r14 = super.shouldOverrideUrlLoading(r14, r15)
            return r14
        L_0x006d:
            com.google.android.gms.internal.ads.Ue r14 = r3.f11636r
            com.google.android.gms.internal.ads.Ue r1 = r3.f11636r
            boolean r14 = r14.willNotDraw()
            if (r14 != 0) goto L_0x00ef
            com.google.android.gms.internal.ads.T4 r14 = r1.f12248s     // Catch:{ U4 -> 0x00b9 }
            com.google.android.gms.internal.ads.Eq r4 = r1.f12250t     // Catch:{ U4 -> 0x00b9 }
            com.google.android.gms.internal.ads.D7 r5 = com.google.android.gms.internal.ads.H7.Ib     // Catch:{ U4 -> 0x00b9 }
            M1.r r6 = M1.r.f3035d     // Catch:{ U4 -> 0x00b9 }
            com.google.android.gms.internal.ads.F7 r6 = r6.f3038c     // Catch:{ U4 -> 0x00b9 }
            java.lang.Object r5 = r6.a(r5)     // Catch:{ U4 -> 0x00b9 }
            java.lang.Boolean r5 = (java.lang.Boolean) r5     // Catch:{ U4 -> 0x00b9 }
            boolean r5 = r5.booleanValue()     // Catch:{ U4 -> 0x00b9 }
            if (r5 == 0) goto L_0x00a4
            if (r4 == 0) goto L_0x00a4
            if (r14 == 0) goto L_0x00c6
            boolean r14 = r14.c(r0)     // Catch:{ U4 -> 0x00b9 }
            if (r14 == 0) goto L_0x00c6
            android.content.Context r14 = r3.getContext()     // Catch:{ U4 -> 0x00b9 }
            android.app.Activity r5 = r3.d()     // Catch:{ U4 -> 0x00b9 }
            android.net.Uri r0 = r4.a(r0, r14, r3, r5)     // Catch:{ U4 -> 0x00b9 }
            goto L_0x00c6
        L_0x00a4:
            if (r14 == 0) goto L_0x00c6
            boolean r4 = r14.c(r0)     // Catch:{ U4 -> 0x00b9 }
            if (r4 == 0) goto L_0x00c6
            android.content.Context r4 = r3.getContext()     // Catch:{ U4 -> 0x00b9 }
            android.app.Activity r5 = r3.d()     // Catch:{ U4 -> 0x00b9 }
            android.net.Uri r0 = r14.a(r0, r4, r3, r5)     // Catch:{ U4 -> 0x00b9 }
            goto L_0x00c6
        L_0x00b9:
            java.lang.String r14 = java.lang.String.valueOf(r15)
            java.lang.String r3 = "Unable to append parameter to URL: "
            java.lang.String r14 = r3.concat(r14)
            Q1.j.i(r14)
        L_0x00c6:
            L1.a r14 = r13.f12902N
            if (r14 == 0) goto L_0x00d5
            boolean r3 = r14.b()
            if (r3 == 0) goto L_0x00d1
            goto L_0x00d5
        L_0x00d1:
            r14.a(r15)
            goto L_0x00ee
        L_0x00d5:
            O1.e r4 = new O1.e
            java.lang.String r6 = r0.toString()
            r9 = 0
            r10 = 0
            java.lang.String r5 = "android.intent.action.VIEW"
            r7 = 0
            r8 = 0
            r11 = 0
            r12 = 0
            r4.<init>(r5, r6, r7, r8, r9, r10, r11, r12)
            java.lang.String r14 = r1.v()
            r15 = 0
            r13.m0(r4, r2, r15, r14)
        L_0x00ee:
            return r2
        L_0x00ef:
            java.lang.String r14 = java.lang.String.valueOf(r15)
            java.lang.String r15 = "AdWebView unable to handle URL: "
            java.lang.String r14 = r15.concat(r14)
            Q1.j.i(r14)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C0865Ye.shouldOverrideUrlLoading(android.webkit.WebView, java.lang.String):boolean");
    }

    public final void t(Map map, List list, String str) {
        if (F.o()) {
            F.m("Received GMSG: ".concat(str));
            for (String str2 : map.keySet()) {
                F.m("  " + str2 + ": " + ((String) map.get(str2)));
            }
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((C1852w9) it.next()).b(this.f12912r, map);
        }
    }

    public final void u() {
        Ci ci = this.f12892B;
        if (ci != null) {
            ci.u();
        }
    }

    public final WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
        return H(str, Collections.EMPTY_MAP);
    }
}
