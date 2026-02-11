package com.google.android.gms.internal.ads;

import B2.C0041j0;
import F1.C0117b;
import L1.m;
import M1.r;
import P1.F;
import P1.K;
import P1.x;
import Q1.j;
import S1.c;
import android.content.Context;
import android.os.Binder;
import android.os.Parcel;
import android.os.RemoteException;
import android.view.View;
import io.flutter.Build;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONObject;
import y0.C2940c;

/* renamed from: com.google.android.gms.internal.ads.ot  reason: case insensitive filesystem */
public final class C1528ot implements A, C1531ow, C0944bf, C0745Hd, c, C1385li, C1215hm, C1435mo, Yp, Zp {

    /* renamed from: t  reason: collision with root package name */
    public static C1528ot f15721t;

    /* renamed from: u  reason: collision with root package name */
    public static final C1578pz f15722u = new C1578pz(18);

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f15723r;

    /* renamed from: s  reason: collision with root package name */
    public Object f15724s;

    public /* synthetic */ C1528ot(int i6, Object obj) {
        this.f15723r = i6;
        this.f15724s = obj;
    }

    public static final C1528ot c(Context context) {
        C1528ot otVar;
        synchronized (C1528ot.class) {
            try {
                if (f15721t == null) {
                    f15721t = new C1528ot(context);
                }
                otVar = f15721t;
            } catch (Throwable th) {
                throw th;
            }
        }
        return otVar;
    }

    public void A(C0117b bVar) {
        try {
            ((C1248ib) this.f15724s).q(bVar.b());
        } catch (RemoteException e4) {
            j.g("", e4);
        }
    }

    public N2.c E(C1423mc mcVar) {
        return ((C1433mm) ((C1329kD) ((Kq) this.f15724s).f10600u).e()).c4(mcVar, Binder.getCallingUid());
    }

    public void a() {
        switch (this.f15723r) {
            case 7:
                m.f2706B.j.getClass();
                long currentTimeMillis = System.currentTimeMillis();
                C0041j0 j0Var = (C0041j0) this.f15724s;
                long j = j0Var.f1170r;
                Long valueOf = Long.valueOf(currentTimeMillis - j);
                ArrayList arrayList = (ArrayList) j0Var.f1172t;
                arrayList.add(valueOf);
                String valueOf2 = String.valueOf(arrayList.get(0));
                F.m("LoadNewJavascriptEngine(onEngLoaded) latency is " + valueOf2 + " ms.");
                K.f4520l.postDelayed(new C1333ka((L5.m) j0Var.f1171s, (C1640ra) j0Var.f1173u, (C1203ha) j0Var.f1174v, arrayList, j, 0), (long) ((Integer) r.f3035d.f3038c.a(H7.f9997b)).intValue());
                return;
            default:
                synchronized (((C1173go) this.f15724s)) {
                    ((C1173go) this.f15724s).f14310z = null;
                }
                return;
        }
    }

    public C1645rf b(Xp xp) {
        return ((Mp) this.f15724s).b(xp);
    }

    public /* bridge */ /* synthetic */ N2.c d(C0841Vb vb, Yp yp) {
        return o(vb, yp, (C1472nh) null);
    }

    public AtomicReference e(String str) {
        synchronized (this) {
            try {
                if (!((HashMap) this.f15724s).containsKey(str)) {
                    ((HashMap) this.f15724s).put(str, new AtomicReference());
                }
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
        return (AtomicReference) ((HashMap) this.f15724s).get(str);
    }

    public JSONObject f(View view) {
        if (view == null) {
            return C1966ys.a(0, 0, 0, 0);
        }
        int width = view.getWidth();
        int height = view.getHeight();
        int[] iArr = (int[]) this.f15724s;
        view.getLocationOnScreen(iArr);
        return C1966ys.a(iArr[0], iArr[1], width, height);
    }

    public long g(long j) {
        N n6 = (N) this.f15724s;
        n6.getClass();
        int i6 = So.f11890a;
        return Math.max(0, Math.min((j * ((long) n6.f10901e)) / 1000000, n6.j - 1));
    }

    /* JADX WARNING: CFG modification limit reached, blocks count: 111 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.Object h() {
        /*
            r1 = this;
            monitor-enter(r1)
            java.lang.Object r0 = r1.f15724s     // Catch:{ all -> 0x0009 }
            com.google.android.gms.internal.ads.nh r0 = (com.google.android.gms.internal.ads.C1472nh) r0     // Catch:{ all -> 0x0009 }
            monitor-exit(r1)
            return r0
        L_0x0007:
            monitor-exit(r1)     // Catch:{ all -> 0x0009 }
            throw r0
        L_0x0009:
            r0 = move-exception
            goto L_0x0007
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C1528ot.h():java.lang.Object");
    }

    public void i(long j, C1128fn fnVar) {
        switch (this.f15723r) {
            case 3:
                C1766uB.d(j, fnVar, ((C1668s1) this.f15724s).f16374H);
                return;
            default:
                C1766uB.d(j, fnVar, (C0965c0[]) ((Kq) this.f15724s).f10599t);
                return;
        }
    }

    public void k(Object obj) {
        switch (this.f15723r) {
            case 8:
                C1203ha haVar = (C1203ha) obj;
                F.m("Getting a new session for JS Engine.");
                haVar.getClass();
                ((C0731Fd) ((C1553pa) this.f15724s).f5088a).b(new C1728ta(haVar));
                return;
            case 13:
                ((C1955yh) obj).c0((Qi) this.f15724s);
                return;
            case 14:
                ((Yh) obj).E((C1964yq) this.f15724s);
                return;
            case 15:
                ((C1211hi) obj).M((C1017d7) this.f15724s);
                return;
            case 16:
                ((L5) obj).m0((K5) this.f15724s);
                return;
            default:
                C1306jr jrVar = (C1306jr) this.f15724s;
                ((C1482nr) obj).h((C1350kr) jrVar.f14727r, jrVar.f14728s);
                return;
        }
    }

    public synchronized N2.c o(C0841Vb vb, Yp yp, C1472nh nhVar) {
        C0846Vg e4;
        if (nhVar != null) {
            try {
                this.f15724s = nhVar;
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        } else {
            this.f15724s = (C1472nh) yp.b((Xp) vb.f12406t).c();
        }
        e4 = ((C1472nh) this.f15724s).e();
        return e4.a(e4.b());
    }

    public void p(Object obj) {
        C2940c cVar;
        C0731Fd fd;
        switch (this.f15723r) {
            case 6:
                String str = (String) obj;
                C0767Ke ke = (C0767Ke) this.f15724s;
                if (ke.D0() != null) {
                    cVar = ke.D0().f16639x0;
                } else {
                    cVar = null;
                }
                new x(ke.getContext(), ke.m().f5011r, str, cVar).q();
                return;
            case 11:
                C0989cg cgVar = (C0989cg) this.f15724s;
                Gq gq = cgVar.f13706y;
                C1700sq sqVar = cgVar.f13704w;
                List list = sqVar.f16599c;
                ArrayList c2 = cgVar.f13705x.c(cgVar.f13703v, sqVar, false, "", (String) obj, list);
                int i6 = 1;
                if (true == m.f2706B.f2714g.a(cgVar.f13699r)) {
                    i6 = 2;
                }
                gq.b(i6, c2);
                return;
            case 12:
                Void voidR = (Void) obj;
                ((C0846Vg) this.f15724s).f12442f.k(true);
                return;
            case 17:
                C0767Ke ke2 = (C0767Ke) obj;
                C1386lj ljVar = (C1386lj) this.f15724s;
                C1562pj pjVar = ljVar.f15085k;
                synchronized (pjVar) {
                    try {
                        pjVar.f15940k = ke2;
                    } catch (Throwable th) {
                        while (true) {
                            throw th;
                            break;
                        }
                    }
                }
                C1562pj pjVar2 = ljVar.f15085k;
                synchronized (pjVar2) {
                    fd = pjVar2.f15943n;
                }
                Mm r6 = ljVar.r("Google", true);
                if (r6 != null && fd != null) {
                    fd.b(r6);
                    return;
                } else if (fd != null) {
                    fd.cancel(false);
                    return;
                } else {
                    return;
                }
            case 18:
                ((C0767Ke) obj).a("sendMessageToNativeJs", (Map) this.f15724s);
                return;
            case 20:
                ((C0995cm) this.f15724s).f13721c.E((C1964yq) obj);
                return;
            default:
                ((C1570pr) this.f15724s).d();
                return;
        }
    }

    public void q(boolean z3) {
        synchronized (C1528ot.class) {
            try {
                ((Xr) this.f15724s).g("paidv2_publisher_option", Boolean.valueOf(z3));
                if (!z3) {
                    ((Xr) this.f15724s).h("paidv2_creation_time");
                    ((Xr) this.f15724s).h("paidv2_id");
                    ((Xr) this.f15724s).h("vendor_scoped_gpid_v2_id");
                    ((Xr) this.f15724s).h("vendor_scoped_gpid_v2_creation_time");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void r(long j) {
        C1498o6 o6Var = new C1498o6("creation");
        o6Var.f15506r = Long.valueOf(j);
        o6Var.f15508t = "nativeObjectNotCreated";
        s(o6Var);
    }

    public void s(C1498o6 o6Var) {
        String b6 = C1498o6.b(o6Var);
        j.h("Dispatching AFMA event on publisher webview: ".concat(b6));
        G9 g9 = (G9) this.f15724s;
        Parcel R6 = g9.R();
        R6.writeString(b6);
        g9.U2(R6, 1);
    }

    public void t(Throwable th) {
        switch (this.f15723r) {
            case 6:
                m.f2706B.f2714g.h("DefaultGmsgHandlers.attributionReportingManager", th);
                return;
            case 11:
                return;
            case 12:
                ((C0846Vg) this.f15724s).f12442f.k(false);
                return;
            case 17:
                if (((Boolean) r.f3035d.f3038c.a(H7.f10036g5)).booleanValue()) {
                    m.f2706B.f2714g.g("omid native display exp", th);
                    return;
                }
                return;
            default:
                return;
        }
    }

    public void u(C0776Lg lg) {
        C1690sg sgVar = (C1690sg) lg;
        synchronized (((C1173go) this.f15724s)) {
            C1690sg sgVar2 = ((C1173go) this.f15724s).f14310z;
            if (sgVar2 != null) {
                Fh fh = sgVar2.f10696c;
                fh.getClass();
                fh.l1(new C1895x8((Context) null));
            }
            ((C1173go) this.f15724s).f14310z = sgVar;
            sgVar.a();
        }
    }

    public /* synthetic */ C1528ot(int i6, boolean z3) {
        this.f15723r = i6;
    }

    public C1528ot(int i6) {
        this.f15723r = i6;
        switch (i6) {
            case 5:
                this.f15724s = new HashMap();
                return;
            case 10:
                this.f15724s = new WeakHashMap();
                return;
            case Build.API_LEVELS.API_28 /*28*/:
                this.f15724s = new int[2];
                return;
            default:
                YB yb = YB.f12805c;
                C1262iq iqVar = new C1262iq(7, new QB[]{C1712t1.f16680C, f15722u});
                Charset charset = GB.f9722a;
                this.f15724s = iqVar;
                return;
        }
    }

    public C1528ot(Context context) {
        this.f15723r = 0;
        if (Xr.f12762t == null) {
            Xr.f12762t = new Xr(context, 2);
        }
        this.f15724s = Xr.f12762t;
    }

    private final void j(Throwable th) {
    }

    private final void l(Throwable th) {
    }

    private final void m(Throwable th) {
    }

    private final void n(Throwable th) {
    }
}
