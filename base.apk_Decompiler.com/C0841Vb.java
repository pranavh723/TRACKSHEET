package com.google.android.gms.internal.ads;

import B2.B;
import C3.f;
import F1.u;
import L1.m;
import M1.B0;
import M1.C0135e;
import M1.C0153n;
import M1.C0159q;
import M1.C0171w0;
import M1.N;
import M1.X0;
import M1.b1;
import M1.d1;
import M1.e1;
import M1.r;
import N2.c;
import P1.C0347p;
import P1.F;
import Q1.j;
import Y1.a;
import android.content.Context;
import android.location.Location;
import android.os.Bundle;
import android.os.Handler;
import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.RemoteException;
import android.text.TextUtils;
import android.view.View;
import com.google.android.gms.ads.internal.overlay.AdOverlayInfoParcel;
import com.google.android.gms.internal.measurement.L1;
import f2.C2267b;
import i2.C2339c;
import io.flutter.Build;
import io.flutter.plugins.firebase.crashlytics.Constants;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONException;
import org.json.JSONObject;
import p2.C2574b;

/* renamed from: com.google.android.gms.internal.ads.Vb  reason: case insensitive filesystem */
public class C0841Vb implements C, C2339c, C0738Gd, C1531ow, Fu, C0899af, Ri, C1263ir {

    /* renamed from: u  reason: collision with root package name */
    public static C1468nd f12403u;

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f12404r;

    /* renamed from: s  reason: collision with root package name */
    public Object f12405s;

    /* renamed from: t  reason: collision with root package name */
    public Object f12406t;

    public /* synthetic */ C0841Vb() {
        this.f12404r = 3;
    }

    public static C1468nd d(Context context) {
        C1468nd ndVar;
        synchronized (C0841Vb.class) {
            try {
                if (f12403u == null) {
                    C0153n nVar = C0159q.f3029f.f3031b;
                    C0742Ha ha = new C0742Ha();
                    nVar.getClass();
                    f12403u = (C1468nd) new C0135e(context, ha).d(context, false);
                }
                ndVar = f12403u;
            } catch (Throwable th) {
                throw th;
            }
        }
        return ndVar;
    }

    public void C(boolean z3, Context context, Ah ah) {
        C1302jn jnVar = (C1302jn) this.f12405s;
        C0731Fd fd = (C0731Fd) this.f12406t;
        try {
            B b6 = m.f2706B.f2709b;
            B.j(context, (AdOverlayInfoParcel) fd.f9630r.get(), true, (Yk) jnVar.f14718f);
        } catch (Exception unused) {
        }
    }

    public void N(C2267b bVar) {
        synchronized (((L1) this.f12406t).f18174t) {
            ((C1761u6) this.f12405s).c(new RuntimeException("Connection failed."));
        }
    }

    public Xu a() {
        AtomicInteger atomicInteger = C0697Ae.f8767L;
        Xu a6 = ((Fu) this.f12405s).a();
        byte[] bArr = (byte[]) this.f12406t;
        return new C1908xe(new Jt(bArr), bArr.length, a6);
    }

    public B c(E e4, long j) {
        int d6;
        E e6 = e4;
        long j5 = e6.f9409u;
        int min = (int) Math.min(20000, e6.f9408t - j5);
        C1128fn fnVar = (C1128fn) this.f12406t;
        fnVar.g(min);
        e6.B(fnVar.f14189a, 0, min, false);
        int i6 = -1;
        int i7 = -1;
        long j6 = -9223372036854775807L;
        while (fnVar.o() >= 4) {
            if (C1580q0.d(fnVar.f14190b, fnVar.f14189a) != 442) {
                fnVar.k(1);
            } else {
                fnVar.k(4);
                long a6 = Y2.a(fnVar);
                if (a6 != -9223372036854775807L) {
                    long b6 = ((C1567po) this.f12405s).b(a6);
                    if (b6 <= j) {
                        long j7 = b6;
                        if (j7 + 100000 > j) {
                            return new B(0, -9223372036854775807L, j5 + ((long) fnVar.f14190b));
                        }
                        j6 = j7;
                        i7 = fnVar.f14190b;
                    } else if (j6 == -9223372036854775807L) {
                        return new B(-1, b6, j5);
                    } else {
                        return new B(0, -9223372036854775807L, j5 + ((long) i7));
                    }
                }
                int i8 = fnVar.f14191c;
                if (fnVar.o() >= 10) {
                    fnVar.k(9);
                    int v6 = fnVar.v() & 7;
                    if (fnVar.o() >= v6) {
                        fnVar.k(v6);
                        if (fnVar.o() >= 4) {
                            if (C1580q0.d(fnVar.f14190b, fnVar.f14189a) == 443) {
                                fnVar.k(4);
                                int z3 = fnVar.z();
                                if (fnVar.o() < z3) {
                                    fnVar.j(i8);
                                } else {
                                    fnVar.k(z3);
                                }
                            }
                            while (true) {
                                if (fnVar.o() < 4 || (d6 = C1580q0.d(fnVar.f14190b, fnVar.f14189a)) == 442 || d6 == 441 || (d6 >>> 8) != 1) {
                                    break;
                                }
                                fnVar.k(4);
                                if (fnVar.o() < 2) {
                                    fnVar.j(i8);
                                    break;
                                }
                                fnVar.j(Math.min(fnVar.f14191c, fnVar.f14190b + fnVar.z()));
                            }
                        } else {
                            fnVar.j(i8);
                        }
                    } else {
                        fnVar.j(i8);
                    }
                } else {
                    fnVar.j(i8);
                }
                i6 = fnVar.f14190b;
            }
        }
        if (j6 != -9223372036854775807L) {
            return new B(-2, j6, j5 + ((long) i6));
        }
        return B.f8927d;
    }

    public void e() {
        byte[] bArr = So.f11892c;
        int length = bArr.length;
        ((C1128fn) this.f12406t).h(0, bArr);
    }

    public void f(long j, C1128fn fnVar) {
        if (fnVar.o() >= 9) {
            int q6 = fnVar.q();
            int q7 = fnVar.q();
            int v6 = fnVar.v();
            if (q6 == 434 && q7 == 1195456820 && v6 == 3) {
                C1766uB.l(j, fnVar, (C0965c0[]) this.f12406t);
            }
        }
    }

    public void g(C1220hr hrVar) {
        V4 v42 = new V4(5, (C1652rm) this.f12405s);
        C1838vw vwVar = (C1838vw) this.f12406t;
        c b6 = ((C0710Cd) vwVar).b(v42);
        b6.a(new C1575pw(0, b6, new X4(24, (Object) hrVar)), vwVar);
    }

    public void j(a aVar) {
        C1468nd ndVar;
        C2574b bVar;
        b1 a6;
        a aVar2 = aVar;
        long currentTimeMillis = System.currentTimeMillis();
        Context context = (Context) this.f12405s;
        C1468nd d6 = d(context);
        if (d6 == null) {
            aVar2.a("Internal Error, query info generator is null.");
            return;
        }
        C2574b bVar2 = new C2574b(context);
        B0 b02 = (B0) this.f12406t;
        if (b02 == null) {
            bVar = bVar2;
            ndVar = d6;
            a6 = new b1(8, -1, new Bundle(), -1, new ArrayList(), false, -1, false, (String) null, (X0) null, (Location) null, (String) null, new Bundle(), new Bundle(), new ArrayList(), (String) null, (String) null, false, (N) null, -1, (String) null, new ArrayList(), 60000, (String) null, 0, currentTimeMillis);
        } else {
            ndVar = d6;
            bVar = bVar2;
            b02.f2869m = currentTimeMillis;
            a6 = d1.a(context, b02);
        }
        try {
            ndVar.H0(bVar, new C1687sd((String) null, "BANNER", (e1) null, a6, 0, (String) null), new C0834Ub(aVar2));
        } catch (RemoteException unused) {
            aVar2.a("Internal Error.");
        }
    }

    public void k(K k5, u uVar) {
        int i6 = 0;
        while (true) {
            C0965c0[] c0VarArr = (C0965c0[]) this.f12406t;
            if (i6 < c0VarArr.length) {
                uVar.h();
                uVar.i();
                C0965c0 r6 = k5.r(uVar.f1950c, 3);
                WG wg = (WG) ((List) this.f12405s).get(i6);
                String str = wg.f12553m;
                boolean z3 = true;
                if (!"application/cea-608".equals(str) && !"application/cea-708".equals(str)) {
                    z3 = false;
                }
                C7.c0("Invalid closed caption MIME type provided: ".concat(String.valueOf(str)), z3);
                C1947yG yGVar = new C1947yG();
                uVar.i();
                yGVar.f17731a = (String) uVar.f1952e;
                yGVar.a("video/mp2t");
                yGVar.d(str);
                yGVar.f17735e = wg.f12546e;
                yGVar.f17734d = wg.f12545d;
                yGVar.f17729G = wg.f12539H;
                yGVar.f17744o = wg.f12556p;
                r6.f(new WG(yGVar));
                c0VarArr[i6] = r6;
                i6++;
            } else {
                return;
            }
        }
    }

    public void l(String str, String str2) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            ((ConcurrentHashMap) this.f12405s).put(str, str2);
        }
    }

    public void m(String str, int i6, String str2, boolean z3) {
        HashMap hashMap = new HashMap();
        hashMap.put("messageType", "htmlLoaded");
        hashMap.put("id", (String) ((Map) this.f12406t).get("id"));
        ((Ej) this.f12405s).f9502b.b(hashMap);
    }

    public void n(C1700sq sqVar) {
        l("aai", sqVar.f16636w);
        l("request_id", sqVar.n0);
        l("ad_format", C1700sq.a(sqVar.f16597b));
    }

    public Set o(C1210hh hhVar) {
        return Collections.singleton(new C2000zi(hhVar, C0724Ed.f9487g));
    }

    public void p(Object obj) {
        switch (this.f12404r) {
            case 11:
                ((C0745Hd) this.f12405s).k(obj);
                return;
            case 15:
                List<c> list = ((C0804Pg) obj).f11397a;
                C0153n nVar = (C0153n) this.f12405s;
                O4.N n6 = (O4.N) this.f12406t;
                C1838vw vwVar = (C1838vw) n6.f3799s;
                if (list == null || list.isEmpty()) {
                    vwVar.execute(new C0811Qg(nVar, 0));
                    return;
                }
                c cVar = C1662rw.f16339s;
                for (c rg : list) {
                    cVar = C7.E0(C7.j0(cVar, Throwable.class, new M9(3, (Object) nVar), vwVar), new C0818Rg(n6, nVar, rg, 0), vwVar);
                }
                cVar.a(new C1575pw(0, cVar, new Xi(n6, nVar, 16, false)), vwVar);
                return;
            case 17:
                ((C1386lj) this.f12406t).m((View) this.f12405s, (Mm) obj);
                return;
            case 20:
                ((C0767Ke) obj).T0((String) this.f12405s, (C1852w9) this.f12406t);
                return;
            case Build.API_LEVELS.API_22 /*22*/:
                ((C1871wl) obj).E = true;
                ((Jl) this.f12406t).f10443u.b((String) this.f12405s);
                return;
            case Build.API_LEVELS.API_23 /*23*/:
                ParcelFileDescriptor parcelFileDescriptor = (ParcelFileDescriptor) obj;
                try {
                    D7 d7 = H7.f10026f2;
                    r rVar = r.f3035d;
                    boolean booleanValue = ((Boolean) rVar.f3038c.a(d7)).booleanValue();
                    C1291jc jcVar = (C1291jc) this.f12406t;
                    if (booleanValue) {
                        boolean booleanValue2 = ((Boolean) rVar.f3038c.a(H7.f10033g2)).booleanValue();
                        C1423mc mcVar = (C1423mc) this.f12405s;
                        if (booleanValue2) {
                            Bundle bundle = mcVar.f15204D;
                            if (bundle != null) {
                                m.f2706B.j.getClass();
                                bundle.putLong("binder-call-start", System.currentTimeMillis());
                            }
                        }
                        jcVar.C2(parcelFileDescriptor, mcVar);
                        return;
                    }
                    jcVar.n0(parcelFileDescriptor);
                    return;
                } catch (RemoteException e4) {
                    F.n("Service can't call client", e4);
                    return;
                }
            case Build.API_LEVELS.API_26 /*26*/:
                Dn dn = (Dn) obj;
                synchronized (((f) this.f12406t)) {
                    ((C1829vn) ((f) this.f12406t).f1687h).c(dn, (C1700sq) this.f12405s);
                    C1700sq a6 = ((C1829vn) ((f) this.f12406t).f1687h).a();
                    if (a6 != null) {
                        ((f) this.f12406t).e(a6);
                    }
                }
                return;
            default:
                ((C1438mr) ((C1498o6) this.f12406t).f15511w).f15309c.l1(new C1528ot(26, (Object) (C1306jr) this.f12405s));
                return;
        }
    }

    public Set q(C1210hh hhVar) {
        return Collections.singleton(new C2000zi(hhVar, C0724Ed.f9487g));
    }

    public void r(String str) {
        try {
            JSONObject put = new JSONObject().put(Constants.MESSAGE, str).put("action", (String) this.f12406t);
            C0767Ke ke = (C0767Ke) this.f12405s;
            if (ke != null) {
                ke.j("onError", put);
            }
        } catch (JSONException e4) {
            j.g("Error occurred while dispatching error event.", e4);
        }
    }

    public void s() {
        ((Yk) this.f12406t).f12930b.execute(new Xk(this, 0));
    }

    public void t(Throwable th) {
        String str;
        switch (this.f12404r) {
            case 11:
                ((C0738Gd) this.f12406t).a();
                return;
            case 15:
                ((C0153n) this.f12405s).t(th);
                C0724Ed.f9486f.execute(new O4(22, (Object) (O4.N) this.f12406t));
                return;
            case 17:
                if (((Boolean) r.f3035d.f3038c.a(H7.f10036g5)).booleanValue()) {
                    m.f2706B.f2714g.g("omid native display exp", th);
                    return;
                }
                return;
            case 20:
            case Build.API_LEVELS.API_22 /*22*/:
                return;
            case Build.API_LEVELS.API_23 /*23*/:
                try {
                    C1291jc jcVar = (C1291jc) this.f12406t;
                    C0171w0 c2 = I7.c(th);
                    if (C7.w(th.getMessage())) {
                        str = c2.f3041s;
                    } else {
                        str = th.getMessage();
                    }
                    jcVar.F2(new C0347p(str, c2.f3040r));
                    return;
                } catch (RemoteException e4) {
                    F.n("Service can't call client", e4);
                    return;
                }
            case Build.API_LEVELS.API_26 /*26*/:
                synchronized (((f) this.f12406t)) {
                    try {
                        ((C1829vn) ((f) this.f12406t).f1687h).b((C1700sq) this.f12405s);
                        C1700sq a6 = ((C1829vn) ((f) this.f12406t).f1687h).a();
                        if (((C1700sq) this.f12405s).f16635v0) {
                            while (a6 != null) {
                                ((f) this.f12406t).e(a6);
                                a6 = ((C1829vn) ((f) this.f12406t).f1687h).a();
                            }
                        } else if (a6 != null) {
                            ((f) this.f12406t).e(a6);
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                return;
            default:
                ((C1438mr) ((C1498o6) this.f12406t).f15511w).f15309c.l1(new C0956br(1, (C1306jr) this.f12405s, th));
                return;
        }
    }

    public void u(int i6, int i7, int i8, int i9, float f6, int i10) {
        try {
            ((C0767Ke) this.f12405s).j("onScreenInfoChanged", new JSONObject().put("width", i6).put("height", i7).put("maxSizeWidth", i8).put("maxSizeHeight", i9).put("density", (double) f6).put("rotation", i10));
        } catch (JSONException e4) {
            j.g("Error occurred while obtaining screen information.", e4);
        }
    }

    public void v(int i6, int i7, int i8, int i9) {
        try {
            ((C0767Ke) this.f12405s).j("onSizeChanged", new JSONObject().put("x", i6).put("y", i7).put("width", i8).put("height", i9));
        } catch (JSONException e4) {
            j.g("Error occurred while dispatching size change.", e4);
        }
    }

    public void w(String str) {
        try {
            ((C0767Ke) this.f12405s).j("onStateChanged", new JSONObject().put("state", str));
        } catch (JSONException e4) {
            j.g("Error occurred while dispatching state change.", e4);
        }
    }

    public void x(C1207he heVar) {
        Handler handler = (Handler) this.f12405s;
        if (handler != null) {
            handler.post(new C1575pw(1, this, heVar));
        }
    }

    public /* synthetic */ C0841Vb(int i6, Object obj, Object obj2) {
        this.f12404r = i6;
        this.f12405s = obj;
        this.f12406t = obj2;
    }

    public /* synthetic */ C0841Vb(Object obj, Object obj2, int i6, boolean z3) {
        this.f12404r = i6;
        this.f12405s = obj2;
        this.f12406t = obj;
    }

    /* renamed from: a  reason: collision with other method in class */
    public void m20a() {
        switch (this.f12404r) {
            case 8:
                F.m("callJs > getEngine: Promise rejected");
                ((C0731Fd) this.f12405s).c(new Exception("Unable to obtain a JavascriptEngine."));
                ((C1553pa) this.f12406t).l();
                return;
            default:
                P7 p7 = (P7) ((Pn) this.f12405s).f11413d;
                Parcel R6 = p7.R();
                F5.e(R6, (O7) this.f12406t);
                p7.U2(R6, 1);
                return;
        }
    }

    public C0841Vb(Handler handler, MD md) {
        this.f12404r = 1;
        if (md != null) {
            handler.getClass();
        } else {
            handler = null;
        }
        this.f12405s = handler;
        this.f12406t = md;
    }

    public C0841Vb(Yk yk) {
        this.f12404r = 21;
        this.f12406t = yk;
        this.f12405s = new ConcurrentHashMap();
    }

    public /* synthetic */ C0841Vb(C1567po poVar) {
        this.f12404r = 4;
        this.f12405s = poVar;
        this.f12406t = new C1128fn();
    }

    public C0841Vb(List list) {
        this.f12404r = 5;
        this.f12405s = list;
        this.f12406t = new C0965c0[list.size()];
    }

    private final void h(Throwable th) {
    }

    private final void i(Throwable th) {
    }
}
