package com.google.android.gms.internal.ads;

import B2.C0044k0;
import F1.C0117b;
import K1.b;
import L1.d;
import L1.m;
import M1.C0173x0;
import M1.r;
import N4.a;
import P1.F;
import Q1.j;
import S1.c;
import W1.t;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.media.AudioAttributes;
import android.net.ConnectivityManager;
import android.os.Handler;
import android.os.RemoteException;
import android.view.View;
import f2.C2267b;
import i2.C2339c;
import io.flutter.Build;
import io.flutter.plugins.firebase.crashlytics.Constants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.regex.Matcher;
import org.json.JSONObject;

public final class X4 implements C2339c, b, C0745Hd, c, C1531ow, C1220hr, C1385li, C0944bf, C1215hm, C0769Kg, C0899af, d, C1435mo, Zp {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f12677r;

    /* renamed from: s  reason: collision with root package name */
    public Object f12678s;

    public /* synthetic */ X4(int i6) {
        this.f12677r = i6;
    }

    public static X4 g(Context context) {
        if (context == null) {
            return null;
        }
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        X4 x42 = new X4(0);
        if (connectivityManager != null) {
            try {
                connectivityManager.registerDefaultNetworkCallback(new a(3, x42));
                return x42;
            } catch (RuntimeException unused) {
                synchronized (X4.class) {
                    x42.f12678s = null;
                }
            }
        }
        return x42;
    }

    public void A(C0117b bVar) {
        switch (this.f12677r) {
            case 9:
                try {
                    ((C1160gb) this.f12678s).q(bVar.b());
                    return;
                } catch (RemoteException e4) {
                    j.g("", e4);
                    return;
                }
            default:
                try {
                    ((C1334kb) this.f12678s).q(bVar.b());
                    return;
                } catch (RemoteException e6) {
                    j.g("", e6);
                    return;
                }
        }
    }

    public N2.c E(C1423mc mcVar) {
        return ((C1433mm) ((C1329kD) ((Kq) this.f12678s).f10600u).e()).f4(mcVar.f15212y);
    }

    public void N(C2267b bVar) {
        synchronized (((C1498o6) this.f12678s).f15508t) {
            C1498o6 o6Var = (C1498o6) this.f12678s;
            o6Var.f15511w = null;
            if (((C1629r6) o6Var.f15509u) != null) {
                o6Var.f15509u = null;
            }
            o6Var.f15508t.notifyAll();
        }
    }

    public C0173x0 a() {
        try {
            return ((Lq) this.f12678s).f10740a.g();
        } catch (Throwable th) {
            throw new Exception(th);
        }
    }

    public Map b() {
        return (HashMap) this.f12678s;
    }

    /* JADX WARNING: type inference failed for: r4v1, types: [com.google.android.gms.internal.ads.bq, java.lang.Object] */
    public N2.c c(C0841Vb vb, Yp yp, C1472nh nhVar) {
        C1645rf b6 = yp.b((Xp) vb.f12406t);
        ? obj = new Object();
        switch (b6.f16252a) {
            case 0:
                b6.f16254c = obj;
                break;
            default:
                b6.f16254c = obj;
                break;
        }
        C1472nh nhVar2 = (C1472nh) b6.c();
        this.f12678s = nhVar2;
        C0846Vg e4 = nhVar2.e();
        Object obj2 = new Object();
        C1443mw r6 = C1443mw.r(e4.b());
        C0693Aa aa = new C0693Aa(12, obj2, e4);
        C1311jw jwVar = C1311jw.f14739r;
        return C7.C0(C7.E0(r6, aa, jwVar), new C1379lc(7, obj2), jwVar);
    }

    public /* bridge */ /* synthetic */ N2.c d(C0841Vb vb, Yp yp) {
        return c(vb, yp, (C1472nh) null);
    }

    public void e() {
        ((C1691sh) ((C1909xf) this.f12678s).f17617n.e()).onAdClicked();
    }

    public void f(C3 c32, C0044k0 k0Var, C1575pw pwVar) {
        synchronized (c32.f9085v) {
            c32.f9089z = true;
        }
        c32.d("post-response");
        ((C1758u3) this.f12678s).f16871s.post(new C1710t((Object) c32, (Object) k0Var, (Object) pwVar, 1));
    }

    public /* synthetic */ Object h() {
        return (C1472nh) this.f12678s;
    }

    public void j() {
        C1909xf xfVar = (C1909xf) this.f12678s;
        ((Ch) xfVar.j.e()).a();
        ((Di) xfVar.f17619p.e()).a();
    }

    public Object k(Object obj) {
        int i6;
        C1964yq yqVar = (C1964yq) obj;
        C0841Vb vb = ((C0846Vg) this.f12678s).f12440d;
        Iterator it = ((ArrayList) yqVar.f17901b.f13673u).iterator();
        while (it.hasNext()) {
            C1920xq xqVar = (C1920xq) it.next();
            String str = xqVar.f17653a;
            Map map = (Map) vb.f12405s;
            boolean containsKey = map.containsKey(str);
            String str2 = xqVar.f17653a;
            JSONObject jSONObject = xqVar.f17654b;
            if (containsKey && jSONObject != null) {
                C0803Pf pf = (C0803Pf) map.get(str2);
                switch (pf.f11395a) {
                    case 0:
                        if (jSONObject != null) {
                            if (((Boolean) r.f3035d.f3038c.a(H7.W8)).booleanValue()) {
                                Cl cl = (Cl) pf.f11396b;
                                synchronized (cl) {
                                    cl.f9207p = jSONObject;
                                }
                                break;
                            } else {
                                continue;
                            }
                        } else {
                            continue;
                        }
                    default:
                        long optLong = jSONObject.optLong(Constants.TIMESTAMP);
                        if (jSONObject.optBoolean("npa_reset")) {
                            i6 = -1;
                        } else {
                            i6 = jSONObject.optBoolean("npa");
                        }
                        ((C0870Zc) ((C0841Vb) pf.f11396b).f12406t).a(optLong, i6);
                        break;
                }
            } else {
                Map map2 = (Map) vb.f12406t;
                if (map2.containsKey(str2) && jSONObject != null) {
                    C0761Jf jf = (C0761Jf) map2.get(str2);
                    HashMap hashMap = new HashMap();
                    Iterator<String> keys = jSONObject.keys();
                    while (keys.hasNext()) {
                        String next = keys.next();
                        String optString = jSONObject.optString(next);
                        if (optString != null) {
                            hashMap.put(next, optString);
                        }
                    }
                    jf.a(hashMap);
                }
            }
        }
        return yqVar;
    }

    public void m(String str, int i6, String str2, boolean z3) {
        C0767Ke ke = (C0767Ke) this.f12678s;
        ke.O0();
        ke.I().j0();
    }

    public void p(Object obj) {
        switch (this.f12677r) {
            case 11:
                Void voidR = (Void) obj;
                C0835Uc.f12173l.remove((N2.c) this.f12678s);
                return;
            case 19:
                try {
                    C0767Ke ke = (C0767Ke) ((List) obj).get(0);
                    if (ke != null) {
                        Jj jj = (Jj) this.f12678s;
                        jj.getClass();
                        jj.f10437t.execute(new C0713Cg(ke, 3));
                        return;
                    }
                    return;
                } catch (ClassCastException | IndexOutOfBoundsException e4) {
                    if (((Boolean) r.f3035d.f3038c.a(H7.f10036g5)).booleanValue()) {
                        m.f2706B.f2714g.h("omid native display exp", e4);
                        return;
                    }
                    return;
                }
            case Build.API_LEVELS.API_22 /*22*/:
                C1964yq yqVar = (C1964yq) obj;
                if (((Boolean) r.f3035d.f3038c.a(H7.f9959U5)).booleanValue()) {
                    C1740tm tmVar = ((Sl) this.f12678s).f11884e;
                    int i6 = ((C1788uq) yqVar.f17901b.f13672t).f17081f;
                    synchronized (tmVar.f16781g) {
                        tmVar.f16776b = i6;
                    }
                    C1740tm tmVar2 = ((Sl) this.f12678s).f11884e;
                    long j = ((C1788uq) yqVar.f17901b.f13672t).f17082g;
                    synchronized (tmVar2.f16782h) {
                        tmVar2.f16777c = j;
                    }
                    return;
                }
                return;
            default:
                try {
                    ((C1220hr) this.f12678s).k((SQLiteDatabase) obj);
                    return;
                } catch (Exception e6) {
                    j.f("Error executing function on offline signal database: ".concat(String.valueOf(e6.getMessage())));
                    return;
                }
        }
    }

    public void t(Throwable th) {
        switch (this.f12677r) {
            case 11:
                C0835Uc.f12173l.remove((N2.c) this.f12678s);
                return;
            case 19:
                if (((Boolean) r.f3035d.f3038c.a(H7.f10036g5)).booleanValue()) {
                    m.f2706B.f2714g.h("omid native display exp", th);
                    return;
                }
                return;
            case Build.API_LEVELS.API_22 /*22*/:
                if (((Boolean) r.f3035d.f3038c.a(H7.f9959U5)).booleanValue()) {
                    Matcher matcher = Sl.f11879h.matcher(th.getMessage());
                    if (matcher.matches()) {
                        String group = matcher.group(1);
                        C1740tm tmVar = ((Sl) this.f12678s).f11884e;
                        int parseInt = Integer.parseInt(group);
                        synchronized (tmVar.f16781g) {
                            tmVar.f16776b = parseInt;
                        }
                        return;
                    }
                    return;
                }
                return;
            default:
                j.f("Failed to get offline signal database: ".concat(String.valueOf(th.getMessage())));
                return;
        }
    }

    public void u(C0776Lg lg) {
        synchronized (((Kq) this.f12678s)) {
            ((Kq) this.f12678s).f10600u = lg.f10699f;
            lg.a();
        }
    }

    public /* synthetic */ X4(int i6, Object obj) {
        this.f12677r = i6;
        this.f12678s = obj;
    }

    public X4(Handler handler) {
        this.f12677r = 2;
        this.f12678s = new C1758u3(handler, 0);
    }

    public /* synthetic */ X4(Fi fi, C0767Ke ke) {
        this.f12677r = 26;
        this.f12678s = ke;
    }

    /* renamed from: a  reason: collision with other method in class */
    public void m21a() {
        switch (this.f12677r) {
            case 20:
                ((C1761u6) this.f12678s).d();
                return;
            default:
                synchronized (((Kq) this.f12678s)) {
                }
                return;
        }
    }

    public /* synthetic */ X4() {
        this.f12677r = 12;
        AudioAttributes.Builder usage = new AudioAttributes.Builder().setContentType(0).setFlags(0).setUsage(1);
        int i6 = So.f11890a;
        if (i6 >= 29) {
            usage.setAllowedCapturePolicy(1);
        }
        if (i6 >= 32) {
            usage.setSpatializationBehavior(0);
        }
        this.f12678s = usage.build();
    }

    public X4(Context context, Executor executor) {
        this.f12677r = 3;
        Gw gw = new Gw(new V4(0, context));
        executor.execute(gw);
        this.f12678s = gw;
    }

    /* JADX WARNING: type inference failed for: r2v3, types: [android.os.IInterface] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public X4(com.google.android.gms.internal.ads.H8 r5) {
        /*
            r4 = this;
            r0 = 5
            r4.f12677r = r0
            java.lang.String r0 = ""
            r4.<init>()
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r4.f12678s = r1
            r5.f()     // Catch:{ RemoteException -> 0x0013 }
            goto L_0x0017
        L_0x0013:
            r1 = move-exception
            Q1.j.g(r0, r1)
        L_0x0017:
            java.util.ArrayList r5 = r5.g()     // Catch:{ RemoteException -> 0x0041 }
            java.util.Iterator r5 = r5.iterator()     // Catch:{ RemoteException -> 0x0041 }
        L_0x001f:
            boolean r1 = r5.hasNext()     // Catch:{ RemoteException -> 0x0041 }
            if (r1 == 0) goto L_0x005a
            java.lang.Object r1 = r5.next()     // Catch:{ RemoteException -> 0x0041 }
            boolean r2 = r1 instanceof android.os.IBinder     // Catch:{ RemoteException -> 0x0041 }
            r3 = 0
            if (r2 == 0) goto L_0x0048
            android.os.IBinder r1 = (android.os.IBinder) r1     // Catch:{ RemoteException -> 0x0041 }
            if (r1 != 0) goto L_0x0033
            goto L_0x0048
        L_0x0033:
            java.lang.String r2 = "com.google.android.gms.ads.internal.formats.client.INativeAdImage"
            android.os.IInterface r2 = r1.queryLocalInterface(r2)     // Catch:{ RemoteException -> 0x0041 }
            boolean r3 = r2 instanceof com.google.android.gms.internal.ads.L8     // Catch:{ RemoteException -> 0x0041 }
            if (r3 == 0) goto L_0x0043
            r3 = r2
            com.google.android.gms.internal.ads.L8 r3 = (com.google.android.gms.internal.ads.L8) r3     // Catch:{ RemoteException -> 0x0041 }
            goto L_0x0048
        L_0x0041:
            r5 = move-exception
            goto L_0x0057
        L_0x0043:
            com.google.android.gms.internal.ads.K8 r3 = new com.google.android.gms.internal.ads.K8     // Catch:{ RemoteException -> 0x0041 }
            r3.<init>(r1)     // Catch:{ RemoteException -> 0x0041 }
        L_0x0048:
            if (r3 == 0) goto L_0x001f
            java.lang.Object r1 = r4.f12678s     // Catch:{ RemoteException -> 0x0041 }
            java.util.ArrayList r1 = (java.util.ArrayList) r1     // Catch:{ RemoteException -> 0x0041 }
            com.google.android.gms.internal.ads.M8 r2 = new com.google.android.gms.internal.ads.M8     // Catch:{ RemoteException -> 0x0041 }
            r2.<init>(r3)     // Catch:{ RemoteException -> 0x0041 }
            r1.add(r2)     // Catch:{ RemoteException -> 0x0041 }
            goto L_0x001f
        L_0x0057:
            Q1.j.g(r0, r5)
        L_0x005a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.X4.<init>(com.google.android.gms.internal.ads.H8):void");
    }

    /* renamed from: k  reason: collision with other method in class */
    public void m22k(Object obj) {
        switch (this.f12677r) {
            case 7:
                C1684sa saVar = (C1684sa) obj;
                F.m("Releasing engine reference.");
                ((C1553pa) this.f12678s).f15788d.o();
                return;
            case 8:
                ((C0731Fd) this.f12678s).b((C1684sa) obj);
                return;
            case 16:
                ((Nh) obj).N0((C0776Lg) this.f12678s);
                return;
            default:
                ((Ii) obj).b((t) this.f12678s);
                return;
        }
    }

    public void l(View view) {
    }
}
