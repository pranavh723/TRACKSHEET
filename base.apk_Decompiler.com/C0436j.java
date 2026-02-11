package W1;

import L1.m;
import M1.b1;
import M1.e1;
import M1.r;
import N2.b;
import N2.c;
import Q1.a;
import Q1.j;
import Q3.A;
import android.content.Context;
import android.graphics.Point;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.TextUtils;
import android.webkit.WebView;
import com.google.android.gms.internal.ads.C0705Bf;
import com.google.android.gms.internal.ads.C0710Cd;
import com.google.android.gms.internal.ads.C0724Ed;
import com.google.android.gms.internal.ads.C0813Rb;
import com.google.android.gms.internal.ads.C0827Tb;
import com.google.android.gms.internal.ads.C0848Wb;
import com.google.android.gms.internal.ads.C0950bl;
import com.google.android.gms.internal.ads.C1062e8;
import com.google.android.gms.internal.ads.C1137fw;
import com.google.android.gms.internal.ads.C1424md;
import com.google.android.gms.internal.ads.C1443mw;
import com.google.android.gms.internal.ads.C1500o8;
import com.google.android.gms.internal.ads.C1558pf;
import com.google.android.gms.internal.ads.C1563pk;
import com.google.android.gms.internal.ads.C1575pw;
import com.google.android.gms.internal.ads.C1687sd;
import com.google.android.gms.internal.ads.C1745tr;
import com.google.android.gms.internal.ads.C1789ur;
import com.google.android.gms.internal.ads.C7;
import com.google.android.gms.internal.ads.D7;
import com.google.android.gms.internal.ads.Eq;
import com.google.android.gms.internal.ads.F7;
import com.google.android.gms.internal.ads.H7;
import com.google.android.gms.internal.ads.Mq;
import com.google.android.gms.internal.ads.Mu;
import com.google.android.gms.internal.ads.Qr;
import com.google.android.gms.internal.ads.T4;
import com.google.android.gms.internal.ads.V7;
import com.google.android.gms.internal.ads.Wv;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import p2.C2573a;
import p2.C2574b;

/* renamed from: W1.j  reason: case insensitive filesystem */
public final class C0436j extends C1424md {

    /* renamed from: Y  reason: collision with root package name */
    public static final ArrayList f6297Y = new ArrayList(Arrays.asList(new String[]{"/aclk", "/pcs/click", "/dbm/clk"}));

    /* renamed from: Z  reason: collision with root package name */
    public static final ArrayList f6298Z = new ArrayList(Arrays.asList(new String[]{".doubleclick.net", ".googleadservices.com"}));

    /* renamed from: a0  reason: collision with root package name */
    public static final ArrayList f6299a0 = new ArrayList(Arrays.asList(new String[]{"/pagead/adview", "/pcs/view", "/pagead/conversion", "/dbm/ad"}));

    /* renamed from: b0  reason: collision with root package name */
    public static final ArrayList f6300b0 = new ArrayList(Arrays.asList(new String[]{".doubleclick.net", ".googleadservices.com", ".googlesyndication.com"}));

    /* renamed from: A  reason: collision with root package name */
    public Point f6301A = new Point();

    /* renamed from: B  reason: collision with root package name */
    public Point f6302B = new Point();

    /* renamed from: C  reason: collision with root package name */
    public final C0950bl f6303C;

    /* renamed from: D  reason: collision with root package name */
    public final Qr f6304D;
    public final boolean E;

    /* renamed from: F  reason: collision with root package name */
    public final boolean f6305F;

    /* renamed from: G  reason: collision with root package name */
    public final boolean f6306G;

    /* renamed from: H  reason: collision with root package name */
    public final boolean f6307H;
    public final String I;

    /* renamed from: J  reason: collision with root package name */
    public final String f6308J;

    /* renamed from: K  reason: collision with root package name */
    public final AtomicInteger f6309K = new AtomicInteger(0);

    /* renamed from: L  reason: collision with root package name */
    public final a f6310L;

    /* renamed from: M  reason: collision with root package name */
    public String f6311M;

    /* renamed from: N  reason: collision with root package name */
    public final String f6312N;

    /* renamed from: O  reason: collision with root package name */
    public final ArrayList f6313O;

    /* renamed from: P  reason: collision with root package name */
    public final ArrayList f6314P;

    /* renamed from: Q  reason: collision with root package name */
    public final ArrayList f6315Q;

    /* renamed from: R  reason: collision with root package name */
    public final ArrayList f6316R;

    /* renamed from: S  reason: collision with root package name */
    public final AtomicBoolean f6317S = new AtomicBoolean(false);

    /* renamed from: T  reason: collision with root package name */
    public final AtomicBoolean f6318T = new AtomicBoolean(false);
    public final AtomicInteger U = new AtomicInteger(0);

    /* renamed from: V  reason: collision with root package name */
    public final V7 f6319V;

    /* renamed from: W  reason: collision with root package name */
    public final D f6320W;

    /* renamed from: X  reason: collision with root package name */
    public final z f6321X;

    /* renamed from: s  reason: collision with root package name */
    public final C1558pf f6322s;

    /* renamed from: t  reason: collision with root package name */
    public Context f6323t;

    /* renamed from: u  reason: collision with root package name */
    public final T4 f6324u;

    /* renamed from: v  reason: collision with root package name */
    public final Eq f6325v;

    /* renamed from: w  reason: collision with root package name */
    public final Mq f6326w;

    /* renamed from: x  reason: collision with root package name */
    public final C0710Cd f6327x;

    /* renamed from: y  reason: collision with root package name */
    public final ScheduledExecutorService f6328y;

    /* renamed from: z  reason: collision with root package name */
    public C0848Wb f6329z;

    public C0436j(C1558pf pfVar, Context context, T4 t4, Mq mq, C0710Cd cd, ScheduledExecutorService scheduledExecutorService, C0950bl blVar, Qr qr, a aVar, V7 v7, Eq eq, D d6, z zVar) {
        super("com.google.android.gms.ads.internal.signals.ISignalGenerator");
        ArrayList arrayList;
        this.f6322s = pfVar;
        this.f6323t = context;
        this.f6324u = t4;
        this.f6325v = eq;
        this.f6326w = mq;
        this.f6327x = cd;
        this.f6328y = scheduledExecutorService;
        this.f6303C = blVar;
        this.f6304D = qr;
        this.f6310L = aVar;
        this.f6319V = v7;
        D7 d7 = H7.V6;
        r rVar = r.f3035d;
        this.E = ((Boolean) rVar.f3038c.a(d7)).booleanValue();
        D7 d72 = H7.U6;
        F7 f7 = rVar.f3038c;
        this.f6305F = ((Boolean) f7.a(d72)).booleanValue();
        this.f6306G = ((Boolean) f7.a(H7.X6)).booleanValue();
        this.f6307H = ((Boolean) f7.a(H7.Z6)).booleanValue();
        this.I = (String) f7.a(H7.Y6);
        this.f6308J = (String) f7.a(H7.a7);
        this.f6312N = (String) f7.a(H7.b7);
        this.f6320W = d6;
        this.f6321X = zVar;
        if (((Boolean) f7.a(H7.c7)).booleanValue()) {
            this.f6313O = j4((String) f7.a(H7.d7));
            this.f6314P = j4((String) f7.a(H7.e7));
            this.f6315Q = j4((String) f7.a(H7.f7));
            arrayList = j4((String) f7.a(H7.g7));
        } else {
            this.f6313O = f6297Y;
            this.f6314P = f6298Z;
            this.f6315Q = f6299a0;
            arrayList = f6300b0;
        }
        this.f6316R = arrayList;
    }

    public static boolean i4(Uri uri, ArrayList arrayList, ArrayList arrayList2) {
        String host = uri.getHost();
        String path = uri.getPath();
        if (host == null || path == null) {
            return false;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            if (path.contains((String) it.next())) {
                Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    if (host.endsWith((String) it2.next())) {
                        return true;
                    }
                }
                continue;
            }
        }
        return false;
    }

    public static final ArrayList j4(String str) {
        String[] split = TextUtils.split(str, ",");
        ArrayList arrayList = new ArrayList();
        for (String str2 : split) {
            if (!C7.w(str2)) {
                arrayList.add(str2);
            }
        }
        return arrayList;
    }

    public static final Uri k4(Uri uri, String str, String str2) {
        String uri2 = uri.toString();
        int indexOf = uri2.indexOf("&adurl=");
        if (indexOf == -1) {
            indexOf = uri2.indexOf("?adurl=");
        }
        if (indexOf == -1) {
            return uri.buildUpon().appendQueryParameter(str, str2).build();
        }
        int i6 = indexOf + 1;
        return Uri.parse(uri2.substring(0, i6) + str + "=" + str2 + "&" + uri2.substring(i6));
    }

    public static C1745tr l4(c cVar, C1687sd sdVar) {
        String str;
        if (!C1789ur.a() || !((Boolean) C1062e8.f13996e.p()).booleanValue()) {
            return null;
        }
        try {
            C1745tr trVar = (C1745tr) ((C0705Bf) C7.G0(cVar)).f8984a.e();
            trVar.d(new ArrayList(Collections.singletonList(sdVar.f16446s)));
            b1 b1Var = sdVar.f16448u;
            if (b1Var == null) {
                str = "";
            } else {
                str = b1Var.f2936G;
            }
            trVar.b(str);
            trVar.f(b1Var.f2934D);
            return trVar;
        } catch (ExecutionException e4) {
            m.f2706B.f2714g.h("SignalGeneratorImpl.getConfiguredCriticalUserJourney", e4);
            return null;
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v21, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v7, resolved type: N2.c} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v3, resolved type: com.google.android.gms.internal.ads.Wv} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v4, resolved type: com.google.android.gms.internal.ads.qw} */
    /* JADX WARNING: type inference failed for: r4v8, types: [com.google.android.gms.internal.ads.ew, java.lang.Object] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void H0(p2.C2573a r12, com.google.android.gms.internal.ads.C1687sd r13, com.google.android.gms.internal.ads.C1336kd r14) {
        /*
            r11 = this;
            android.os.Bundle r8 = new android.os.Bundle
            r8.<init>()
            com.google.android.gms.internal.ads.D7 r1 = com.google.android.gms.internal.ads.H7.f10026f2
            M1.r r2 = M1.r.f3035d
            com.google.android.gms.internal.ads.F7 r4 = r2.f3038c
            java.lang.Object r1 = r4.a(r1)
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            if (r1 == 0) goto L_0x0029
            M1.b1 r1 = r13.f16448u
            long r4 = r1.f2945Q
            java.lang.String r1 = "api-call"
            r8.putLong(r1, r4)
            L1.m r1 = L1.m.f2706B
            m2.a r1 = r1.j
            java.lang.String r4 = "dynamite-enter"
            A.d.p(r1, r8, r4)
        L_0x0029:
            java.lang.Object r1 = p2.C2574b.j2(r12)
            android.content.Context r1 = (android.content.Context) r1
            r11.f6323t = r1
            r4 = 22
            com.google.android.gms.internal.ads.pr r10 = com.google.android.gms.internal.ads.J7.e(r1, r4)
            r10.d()
            com.google.android.gms.internal.ads.D7 r1 = com.google.android.gms.internal.ads.H7.l7
            com.google.android.gms.internal.ads.F7 r2 = r2.f3038c
            java.lang.Object r1 = r2.a(r1)
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            r4 = 0
            if (r1 == 0) goto L_0x0057
            M1.b1 r1 = r13.f16448u
            android.os.Bundle r1 = r1.f2948t
            java.lang.String r5 = "optimize_for_app_start"
            boolean r1 = r1.getBoolean(r5, r4)
            if (r1 != 0) goto L_0x0059
        L_0x0057:
            r6 = r4
            goto L_0x0070
        L_0x0059:
            M1.b1 r1 = r13.f16448u
            java.lang.String r1 = com.google.android.gms.internal.measurement.E1.U(r1)
            java.lang.String r5 = "requester_type_8"
            boolean r1 = java.util.Objects.equals(r1, r5)
            if (r1 != 0) goto L_0x0068
            goto L_0x0057
        L_0x0068:
            int r1 = r13.f16449v
            r4 = 2
            if (r1 != r4) goto L_0x006e
            goto L_0x0057
        L_0x006e:
            r4 = 1
            goto L_0x0057
        L_0x0070:
            java.lang.String r1 = r13.f16446s
            java.lang.String r4 = "UNKNOWN"
            boolean r1 = r4.equals(r1)
            if (r1 == 0) goto L_0x00c0
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            com.google.android.gms.internal.ads.D7 r4 = com.google.android.gms.internal.ads.H7.k7
            java.lang.Object r5 = r2.a(r4)
            java.lang.String r5 = (java.lang.String) r5
            boolean r5 = r5.isEmpty()
            if (r5 != 0) goto L_0x009d
            java.lang.Object r1 = r2.a(r4)
            java.lang.String r1 = (java.lang.String) r1
            java.lang.String r4 = ","
            java.lang.String[] r1 = r1.split(r4)
            java.util.List r1 = java.util.Arrays.asList(r1)
        L_0x009d:
            M1.b1 r4 = r13.f16448u
            java.lang.String r4 = com.google.android.gms.internal.measurement.E1.U(r4)
            boolean r1 = r1.contains(r4)
            if (r1 == 0) goto L_0x00c0
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "Unknown format is no longer supported."
            r1.<init>(r2)
            com.google.android.gms.internal.ads.qw r1 = com.google.android.gms.internal.ads.C7.o0(r1)
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            r4.<init>(r2)
            com.google.android.gms.internal.ads.qw r2 = com.google.android.gms.internal.ads.C7.o0(r4)
            r8 = r2
            r2 = r1
            goto L_0x0109
        L_0x00c0:
            com.google.android.gms.internal.ads.D7 r1 = com.google.android.gms.internal.ads.H7.Na
            java.lang.Object r1 = r2.a(r1)
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            if (r1 == 0) goto L_0x00e4
            com.google.android.gms.internal.ads.Cd r1 = com.google.android.gms.internal.ads.C0724Ed.f9481a
            K.d r2 = new K.d
            r2.<init>(r11, r13, r6, r8)
            N2.c r2 = r1.b(r2)
            W1.g r4 = new W1.g
            r4.<init>()
            com.google.android.gms.internal.ads.Wv r1 = com.google.android.gms.internal.ads.C7.E0(r2, r4, r1)
            r8 = r1
            goto L_0x0109
        L_0x00e4:
            android.content.Context r1 = r11.f6323t
            java.lang.String r2 = r13.f16446s
            M1.e1 r4 = r13.f16447t
            r5 = r2
            java.lang.String r2 = r13.f16445r
            r7 = r5
            M1.b1 r5 = r13.f16448u
            r9 = r7
            java.lang.String r7 = r13.f16450w
            r0 = r11
            r3 = r9
            r9 = r13
            com.google.android.gms.internal.ads.Bf r1 = r0.c4(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            com.google.android.gms.internal.ads.rw r0 = com.google.android.gms.internal.ads.C7.t0(r1)
            com.google.android.gms.internal.ads.mD r1 = r1.f8985b
            java.lang.Object r1 = r1.e()
            r2 = r1
            N2.c r2 = (N2.c) r2
            r8 = r2
            r2 = r0
        L_0x0109:
            M1.n r0 = new M1.n
            r6 = 4
            r7 = 0
            r1 = r11
            r3 = r13
            r4 = r14
            r5 = r10
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            r1 = r0
            com.google.android.gms.internal.ads.pf r2 = r11.f6322s
            java.util.concurrent.Executor r2 = r2.a()
            com.google.android.gms.internal.ads.pw r3 = new com.google.android.gms.internal.ads.pw
            r4 = 0
            r3.<init>(r4, r8, r1)
            r8.a(r3, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: W1.C0436j.H0(p2.a, com.google.android.gms.internal.ads.sd, com.google.android.gms.internal.ads.kd):void");
    }

    public final void c0(C2573a aVar) {
        D7 d7 = H7.m9;
        r rVar = r.f3035d;
        if (((Boolean) rVar.f3038c.a(d7)).booleanValue()) {
            D7 d72 = H7.j7;
            F7 f7 = rVar.f3038c;
            if (!((Boolean) f7.a(d72)).booleanValue()) {
                f4();
            }
            WebView webView = (WebView) C2574b.j2(aVar);
            if (webView == null) {
                j.f("The webView cannot be null.");
                return;
            }
            C0710Cd cd = C0724Ed.f9486f;
            z zVar = this.f6321X;
            C c2 = new C(webView, zVar, cd);
            webView.addJavascriptInterface(new C0427a(webView, this.f6324u, this.f6303C, this.f6304D, this.f6325v, this.f6320W, this.f6321X, c2), "gmaSdk");
            if (((Boolean) f7.a(H7.w9)).booleanValue()) {
                m.f2706B.f2714g.f17597k.incrementAndGet();
            }
            if (((Boolean) C1500o8.f15513b.p()).booleanValue()) {
                zVar.b();
                if (((Boolean) C1500o8.f15514c.p()).booleanValue()) {
                    C0724Ed.f9484d.scheduleWithFixedDelay(new B(c2, 1), 0, (long) ((Integer) f7.a(H7.x9)).intValue(), TimeUnit.MILLISECONDS);
                }
            }
            if (((Boolean) f7.a(d72)).booleanValue()) {
                f4();
            }
        }
    }

    /* JADX WARNING: type inference failed for: r2v1, types: [W1.m, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r1v3, types: [W1.m, java.lang.Object] */
    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.google.android.gms.internal.ads.C0705Bf c4(android.content.Context r41, java.lang.String r42, java.lang.String r43, M1.e1 r44, M1.b1 r45, int r46, java.lang.String r47, android.os.Bundle r48, com.google.android.gms.internal.ads.C1687sd r49) {
        /*
            r40 = this;
            r0 = r41
            r1 = r43
            com.google.android.gms.internal.ads.Bq r2 = new com.google.android.gms.internal.ads.Bq
            r2.<init>()
            java.lang.String r3 = "REWARDED"
            boolean r4 = r3.equals(r1)
            C3.c r5 = r2.f9027o
            java.lang.String r6 = "REWARDED_INTERSTITIAL"
            r7 = 3
            r8 = 2
            if (r4 == 0) goto L_0x001c
            r5.f1671s = r8
        L_0x0019:
            r4 = r40
            goto L_0x0025
        L_0x001c:
            boolean r4 = r6.equals(r1)
            if (r4 == 0) goto L_0x0019
            r5.f1671s = r7
            goto L_0x0019
        L_0x0025:
            com.google.android.gms.internal.ads.pf r5 = r4.f6322s
            com.google.android.gms.internal.ads.pf r5 = r5.f15873b
            com.google.android.gms.internal.ads.oh r9 = new com.google.android.gms.internal.ads.oh
            r9.<init>()
            r9.f15689a = r0
            if (r42 != 0) goto L_0x0035
            java.lang.String r10 = "adUnitId"
            goto L_0x0037
        L_0x0035:
            r10 = r42
        L_0x0037:
            r2.f9016c = r10
            if (r45 != 0) goto L_0x0088
            android.os.Bundle r15 = new android.os.Bundle
            r15.<init>()
            java.util.ArrayList r17 = new java.util.ArrayList
            r17.<init>()
            android.os.Bundle r25 = new android.os.Bundle
            r25.<init>()
            android.os.Bundle r26 = new android.os.Bundle
            r26.<init>()
            java.util.ArrayList r27 = new java.util.ArrayList
            r27.<init>()
            java.util.ArrayList r34 = new java.util.ArrayList
            r34.<init>()
            M1.b1 r11 = new M1.b1
            r36 = 0
            r38 = 0
            r12 = 8
            r13 = -1
            r16 = -1
            r18 = 0
            r19 = -1
            r20 = 0
            r21 = 0
            r22 = 0
            r23 = 0
            r24 = 0
            r28 = 0
            r29 = 0
            r30 = 0
            r31 = 0
            r33 = 0
            r35 = 60000(0xea60, float:8.4078E-41)
            r37 = 0
            r32 = r19
            r11.<init>(r12, r13, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36, r37, r38)
            goto L_0x008a
        L_0x0088:
            r11 = r45
        L_0x008a:
            r2.f9014a = r11
            r10 = 1
            if (r44 != 0) goto L_0x010c
            int r11 = r1.hashCode()
            r12 = 4
            switch(r11) {
                case -1999289321: goto L_0x00bc;
                case -428325382: goto L_0x00b2;
                case 543046670: goto L_0x00aa;
                case 1854800829: goto L_0x00a2;
                case 1951953708: goto L_0x0098;
                default: goto L_0x0097;
            }
        L_0x0097:
            goto L_0x00c6
        L_0x0098:
            java.lang.String r3 = "BANNER"
            boolean r3 = r1.equals(r3)
            if (r3 == 0) goto L_0x00c6
            r3 = 0
            goto L_0x00c7
        L_0x00a2:
            boolean r3 = r1.equals(r6)
            if (r3 == 0) goto L_0x00c6
            r3 = r8
            goto L_0x00c7
        L_0x00aa:
            boolean r3 = r1.equals(r3)
            if (r3 == 0) goto L_0x00c6
            r3 = r10
            goto L_0x00c7
        L_0x00b2:
            java.lang.String r3 = "APP_OPEN_AD"
            boolean r3 = r1.equals(r3)
            if (r3 == 0) goto L_0x00c6
            r3 = r12
            goto L_0x00c7
        L_0x00bc:
            java.lang.String r3 = "NATIVE"
            boolean r3 = r1.equals(r3)
            if (r3 == 0) goto L_0x00c6
            r3 = r7
            goto L_0x00c7
        L_0x00c6:
            r3 = -1
        L_0x00c7:
            if (r3 == 0) goto L_0x0103
            if (r3 == r10) goto L_0x00e1
            if (r3 == r8) goto L_0x00e1
            if (r3 == r7) goto L_0x00dc
            if (r3 == r12) goto L_0x00d7
            M1.e1 r0 = new M1.e1
            r0.<init>()
            goto L_0x010e
        L_0x00d7:
            M1.e1 r0 = M1.e1.b()
            goto L_0x010e
        L_0x00dc:
            M1.e1 r0 = M1.e1.c()
            goto L_0x010e
        L_0x00e1:
            M1.e1 r11 = new M1.e1
            r23 = 0
            r24 = 0
            java.lang.String r12 = "reward_mb"
            r13 = 0
            r14 = 0
            r15 = 1
            r16 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            r21 = 0
            r22 = 0
            r25 = 0
            r26 = 0
            r11.<init>(r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26)
            r0 = r11
            goto L_0x010e
        L_0x0103:
            M1.e1 r3 = new M1.e1
            F1.j r6 = F1.j.f1930i
            r3.<init>((android.content.Context) r0, (F1.j) r6)
            r0 = r3
            goto L_0x010e
        L_0x010c:
            r0 = r44
        L_0x010e:
            r2.f9015b = r0
            r2.f9031s = r10
            r0 = r48
            r2.f9032t = r0
            com.google.android.gms.internal.ads.Dq r0 = r2.a()
            r9.f15690b = r0
            r0 = r46
            r9.f15695g = r0
            com.google.android.gms.internal.ads.oh r0 = new com.google.android.gms.internal.ads.oh
            r0.<init>(r9)
            W1.m r2 = new W1.m
            r2.<init>()
            r2.f6344a = r1
            r1 = r47
            r2.f6345b = r1
            r1 = r49
            r2.f6346c = r1
            W1.m r1 = new W1.m
            r1.<init>()
            java.lang.String r3 = r2.f6344a
            r1.f6344a = r3
            java.lang.String r3 = r2.f6345b
            r1.f6345b = r3
            com.google.android.gms.internal.ads.sd r2 = r2.f6346c
            r1.f6346c = r2
            java.util.HashSet r2 = new java.util.HashSet
            r2.<init>()
            java.util.HashSet r2 = new java.util.HashSet
            r2.<init>()
            java.util.HashSet r2 = new java.util.HashSet
            r2.<init>()
            java.util.HashSet r2 = new java.util.HashSet
            r2.<init>()
            java.util.HashSet r2 = new java.util.HashSet
            r2.<init>()
            java.util.HashSet r2 = new java.util.HashSet
            r2.<init>()
            java.util.HashSet r2 = new java.util.HashSet
            r2.<init>()
            java.util.HashSet r2 = new java.util.HashSet
            r2.<init>()
            java.util.HashSet r2 = new java.util.HashSet
            r2.<init>()
            java.util.HashSet r2 = new java.util.HashSet
            r2.<init>()
            java.util.HashSet r2 = new java.util.HashSet
            r2.<init>()
            java.util.HashSet r2 = new java.util.HashSet
            r2.<init>()
            java.util.HashSet r2 = new java.util.HashSet
            r2.<init>()
            java.util.HashSet r2 = new java.util.HashSet
            r2.<init>()
            com.google.android.gms.internal.ads.Bf r2 = new com.google.android.gms.internal.ads.Bf
            r2.<init>(r5, r1, r0)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: W1.C0436j.c4(android.content.Context, java.lang.String, java.lang.String, M1.e1, M1.b1, int, java.lang.String, android.os.Bundle, com.google.android.gms.internal.ads.sd):com.google.android.gms.internal.ads.Bf");
    }

    public final C1443mw d4(String str) {
        C1563pk[] pkVarArr = new C1563pk[1];
        c a6 = this.f6326w.a();
        C0429c cVar = new C0429c(this, pkVarArr, str);
        C0710Cd cd = this.f6327x;
        Wv E02 = C7.E0(a6, cVar, cd);
        E02.a(new b(5, this, pkVarArr), cd);
        return C7.a0(C7.C0((C1443mw) C7.F0(C1443mw.r(E02), (long) ((Integer) r.f3035d.f3038c.a(H7.t7)).intValue(), TimeUnit.MILLISECONDS, this.f6328y), new C0434h(0), cd), Exception.class, new C0434h(1), cd);
    }

    public final void e4() {
        C0436j jVar;
        c cVar;
        if (((Boolean) C1500o8.f15515d.p()).booleanValue()) {
            D d6 = this.f6320W;
            synchronized (d6) {
                d6.c(true);
                d6.c(false);
            }
            return;
        }
        if (((Boolean) r.f3035d.f3038c.a(H7.Na)).booleanValue()) {
            cVar = C7.z0(new i4.c(29, (Object) this), C0724Ed.f9481a);
            jVar = this;
        } else {
            jVar = this;
            cVar = (c) jVar.c4(this.f6323t, (String) null, "BANNER", (e1) null, (b1) null, 0, (String) null, new Bundle(), (C1687sd) null).f8985b.e();
        }
        A a6 = new A(8, (Object) this);
        cVar.a(new C1575pw(0, cVar, a6), jVar.f6322s.a());
    }

    public final void f4() {
        D7 d7 = H7.n9;
        r rVar = r.f3035d;
        if (((Boolean) rVar.f3038c.a(d7)).booleanValue()) {
            D7 d72 = H7.q9;
            F7 f7 = rVar.f3038c;
            if (((Boolean) f7.a(d72)).booleanValue()) {
                return;
            }
            if (!((Boolean) f7.a(H7.u9)).booleanValue() || !this.f6317S.getAndSet(true)) {
                e4();
            }
        }
    }

    public final void g4(ArrayList arrayList, C2573a aVar, C0827Tb tb, boolean z3) {
        ArrayList arrayList2;
        ArrayList arrayList3;
        c cVar;
        Map map;
        if (!((Boolean) r.f3035d.f3038c.a(H7.s7)).booleanValue()) {
            j.i("The updating URL feature is not enabled.");
            try {
                C0813Rb rb = (C0813Rb) tb;
                Parcel R6 = rb.R();
                R6.writeString("The updating URL feature is not enabled.");
                rb.U2(R6, 2);
            } catch (RemoteException e4) {
                j.g("", e4);
            }
        } else {
            Iterator it = arrayList.iterator();
            int i6 = 0;
            while (true) {
                boolean hasNext = it.hasNext();
                arrayList2 = this.f6314P;
                arrayList3 = this.f6313O;
                if (!hasNext) {
                    break;
                } else if (i4((Uri) it.next(), arrayList3, arrayList2)) {
                    i6++;
                }
            }
            if (i6 > 1) {
                j.i("Multiple google urls found: ".concat(String.valueOf(arrayList)));
            }
            ArrayList arrayList4 = new ArrayList();
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                Uri uri = (Uri) it2.next();
                if (!i4(uri, arrayList3, arrayList2)) {
                    j.i("Not a Google URL: ".concat(String.valueOf(uri)));
                    cVar = C7.t0(uri);
                } else {
                    C0430d dVar = new C0430d(this, uri, aVar, 0);
                    C0710Cd cd = this.f6327x;
                    c b6 = cd.b(dVar);
                    C0848Wb wb = this.f6329z;
                    if (wb == null || (map = wb.f12571s) == null || map.isEmpty()) {
                        j.h("Asset view map is empty.");
                        cVar = b6;
                    } else {
                        cVar = C7.E0(b6, new C0431e(0, this), cd);
                    }
                }
                arrayList4.add(cVar);
            }
            C1137fw fwVar = new C1137fw(Mu.p(arrayList4), true);
            C0435i iVar = new C0435i(this, tb, z3, 1);
            fwVar.a(new C1575pw(0, fwVar, iVar), this.f6322s.a());
        }
    }

    public final void h4(ArrayList arrayList, C2573a aVar, C0827Tb tb, boolean z3) {
        Map map;
        if (!((Boolean) r.f3035d.f3038c.a(H7.s7)).booleanValue()) {
            try {
                C0813Rb rb = (C0813Rb) tb;
                Parcel R6 = rb.R();
                R6.writeString("The updating URL feature is not enabled.");
                rb.U2(R6, 2);
            } catch (RemoteException e4) {
                j.g("", e4);
            }
        } else {
            C0430d dVar = new C0430d(this, arrayList, aVar, 1);
            C0710Cd cd = this.f6327x;
            c b6 = cd.b(dVar);
            C0848Wb wb = this.f6329z;
            if (wb == null || (map = wb.f12571s) == null || map.isEmpty()) {
                j.h("Asset view map is empty.");
            } else {
                b6 = C7.E0(b6, new C0431e(1, this), cd);
            }
            C0435i iVar = new C0435i(this, tb, z3, 0);
            b6.a(new C1575pw(0, b6, iVar), this.f6322s.a());
        }
    }
}
