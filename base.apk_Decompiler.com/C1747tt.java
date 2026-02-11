package com.google.android.gms.internal.ads;

import B2.C0044k0;
import F1.C0117b;
import L1.g;
import L5.m;
import M1.C0171w0;
import M1.C0173x0;
import M1.r;
import P1.F;
import Q1.j;
import S1.c;
import Z1.b;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.os.DeadObjectException;
import android.os.RemoteException;
import android.os.SystemClock;
import i2.C2338b;
import io.flutter.Build;
import java.nio.ByteBuffer;
import java.security.MessageDigest;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.atomic.AtomicInteger;
import p2.C2574b;

/* renamed from: com.google.android.gms.internal.ads.tt  reason: case insensitive filesystem */
public final class C1747tt implements C1407m3, Qs, C2338b, C0745Hd, C0738Gd, c, b, C1531ow, C1385li, g, C1215hm, C0769Kg, Ri, C1435mo {

    /* renamed from: t  reason: collision with root package name */
    public static C1747tt f16813t;

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f16814r;

    /* renamed from: s  reason: collision with root package name */
    public final Object f16815s;

    public /* synthetic */ C1747tt(int i6, Object obj) {
        this.f16814r = i6;
        this.f16815s = obj;
    }

    public static final C1747tt j(Context context) {
        C1747tt ttVar;
        synchronized (C1747tt.class) {
            try {
                if (f16813t == null) {
                    f16813t = new C1747tt(context);
                }
                ttVar = f16813t;
            } catch (Throwable th) {
                throw th;
            }
        }
        return ttVar;
    }

    public void A(C0117b bVar) {
        switch (this.f16814r) {
            case 8:
                try {
                    ((C1072eb) this.f16815s).q(bVar.b());
                    return;
                } catch (RemoteException e4) {
                    j.g("", e4);
                    return;
                }
            default:
                try {
                    ((C0984cb) this.f16815s).q(bVar.b());
                    return;
                } catch (RemoteException e6) {
                    j.g("", e6);
                    return;
                }
        }
    }

    public void B() {
        ScheduledFuture scheduledFuture;
        ScheduledFuture scheduledFuture2;
        Wh wh = ((Dk) this.f16815s).f9352g;
        synchronized (wh) {
            try {
                if (wh.f12621z) {
                    if (wh.f12619x > 0 && (scheduledFuture2 = wh.f12613A) != null && scheduledFuture2.isCancelled()) {
                        wh.o1(wh.f12619x);
                    }
                    if (wh.f12620y > 0 && (scheduledFuture = wh.f12614B) != null && scheduledFuture.isCancelled()) {
                        wh.p1(wh.f12620y);
                    }
                    wh.f12621z = false;
                }
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
    }

    public void C(boolean z3, Context context, Ah ah) {
        Object obj = ((Rm) this.f16815s).f11661b;
        try {
            ((Lq) obj).b(z3);
            ((Lq) obj).f10740a.k2(new C2574b(context));
        } catch (Fq e4) {
            throw new Exception(e4.getCause());
        } catch (Throwable th) {
            throw new Exception(th);
        }
    }

    public N2.c E(C1423mc mcVar) {
        C0906am amVar = (C0906am) ((Kq) this.f16815s).f10599t;
        String str = mcVar.f15212y;
        synchronized (amVar.f12933s) {
            try {
                int i6 = amVar.f13298y;
                if (i6 != 1 && i6 != 3) {
                    C1619qw o02 = C7.o0(new Ll(2));
                    return o02;
                } else if (amVar.f12934t) {
                    C0731Fd fd = amVar.f12932r;
                    return fd;
                } else {
                    amVar.f13298y = 3;
                    amVar.f12934t = true;
                    amVar.f13297x = str;
                    amVar.f12937w.n();
                    C0731Fd fd2 = amVar.f12932r;
                    fd2.f9630r.a(new Zl(amVar, 1), C0724Ed.f9487g);
                    C0731Fd fd3 = amVar.f12932r;
                    return fd3;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void M() {
        synchronized (C1747tt.class) {
            ((Xr) this.f16815s).h("vendor_scoped_gpid_v2_id");
            ((Xr) this.f16815s).h("vendor_scoped_gpid_v2_creation_time");
        }
    }

    public void O(int i6) {
        synchronized (((C1498o6) this.f16815s).f15508t) {
            C1498o6 o6Var = (C1498o6) this.f16815s;
            o6Var.f15511w = null;
            o6Var.f15508t.notifyAll();
        }
    }

    public void R() {
        synchronized (((C1498o6) this.f16815s).f15508t) {
            try {
                C1498o6 o6Var = (C1498o6) this.f16815s;
                C1629r6 r6Var = (C1629r6) o6Var.f15509u;
                if (r6Var != null) {
                    o6Var.f15511w = (C1717t6) r6Var.t();
                }
            } catch (DeadObjectException e4) {
                j.g("Unable to obtain a cache service instance.", e4);
                C1498o6.r((C1498o6) this.f16815s);
            }
            ((C1498o6) this.f16815s).f15508t.notifyAll();
        }
    }

    /* renamed from: a  reason: collision with other method in class */
    public C0173x0 m35a() {
        return ((C0767Ke) this.f16815s).o();
    }

    public void b(long j, int i6) {
        ((C0044k0) this.f16815s).n(System.currentTimeMillis() - j, i6);
    }

    public void e(int i6, String str, long j) {
        ((C0044k0) this.f16815s).o(i6, System.currentTimeMillis() - j, (Exception) null, (String) null, str);
    }

    public void h(MessageDigest[] messageDigestArr, long j, int i6) {
        ByteBuffer slice;
        synchronized (((ByteBuffer) this.f16815s)) {
            int i7 = (int) j;
            ((ByteBuffer) this.f16815s).position(i7);
            ((ByteBuffer) this.f16815s).limit(i7 + i6);
            slice = ((ByteBuffer) this.f16815s).slice();
        }
        for (MessageDigest update : messageDigestArr) {
            slice.position(0);
            update.update(slice);
        }
    }

    public void k(Object obj) {
        switch (this.f16814r) {
            case 6:
                if (((C1203ha) obj).f14405r.Q()) {
                    ((m) this.f16815s).f2831b = 1;
                    return;
                }
                return;
            case 16:
                Bh bh = (Bh) obj;
                String message = ((Qi) this.f16815s).getMessage();
                if (message == null) {
                    message = "Internal show error.";
                }
                bh.h(I7.K(12, message, (C0171w0) null));
                return;
            case 17:
                ((Yh) obj).E0((C1423mc) this.f16815s);
                return;
            case 18:
                ((C1211hi) obj).u0((C1017d7) this.f16815s);
                return;
            default:
                ((F9) obj).L0((C0695Ac) this.f16815s);
                return;
        }
    }

    public void p(Object obj) {
        switch (this.f16814r) {
            case 11:
                ((AtomicInteger) ((Q2.m) this.f16815s).f5089b).set(1);
                return;
            case 15:
                Boolean bool = (Boolean) obj;
                ((C1210hh) this.f16815s).f14420r.a();
                return;
            case Build.API_LEVELS.API_22 /*22*/:
                String str = (String) obj;
                synchronized (this) {
                    C1651rl rlVar = (C1651rl) this.f16815s;
                    rlVar.f16285c = true;
                    L1.m.f2706B.j.getClass();
                    rlVar.d("com.google.android.gms.ads.MobileAds", (int) (SystemClock.elapsedRealtime() - ((C1651rl) this.f16815s).f16286d), "", true);
                    ((C1651rl) this.f16815s).f16291i.execute(new C1575pw(25, this, str));
                }
                return;
            default:
                try {
                    ((C1220hr) this.f16815s).k((SQLiteDatabase) obj);
                    return;
                } catch (Exception e4) {
                    j.f("Error executing function on offline buffered ping database: ".concat(String.valueOf(e4.getMessage())));
                    return;
                }
        }
    }

    public void r() {
        Wh wh = ((Dk) this.f16815s).f9352g;
        synchronized (wh) {
            try {
                if (!wh.f12621z) {
                    ScheduledFuture scheduledFuture = wh.f12613A;
                    if (scheduledFuture == null || scheduledFuture.isCancelled()) {
                        wh.f12619x = -1;
                    } else {
                        wh.f12613A.cancel(false);
                        long j = wh.f12617v;
                        wh.f12616u.getClass();
                        wh.f12619x = j - SystemClock.elapsedRealtime();
                    }
                    ScheduledFuture scheduledFuture2 = wh.f12614B;
                    if (scheduledFuture2 == null || scheduledFuture2.isCancelled()) {
                        wh.f12620y = -1;
                    } else {
                        wh.f12614B.cancel(false);
                        long j5 = wh.f12618w;
                        wh.f12616u.getClass();
                        wh.f12620y = j5 - SystemClock.elapsedRealtime();
                    }
                    wh.f12621z = true;
                }
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
    }

    public void t(Throwable th) {
        switch (this.f16814r) {
            case 11:
                ((AtomicInteger) ((Q2.m) this.f16815s).f5089b).set(-1);
                return;
            case 15:
                return;
            case Build.API_LEVELS.API_22 /*22*/:
                synchronized (this) {
                    C1651rl rlVar = (C1651rl) this.f16815s;
                    rlVar.f16285c = true;
                    L1.m.f2706B.j.getClass();
                    rlVar.d("com.google.android.gms.ads.MobileAds", (int) (SystemClock.elapsedRealtime() - ((C1651rl) this.f16815s).f16286d), "Internal Error.", false);
                    ((C1651rl) this.f16815s).f16287e.c(new Exception());
                }
                return;
            default:
                j.f("Failed to get offline buffered ping database: ".concat(String.valueOf(th.getMessage())));
                return;
        }
    }

    public void u(C0776Lg lg) {
        switch (this.f16814r) {
            case Build.API_LEVELS.API_28 /*28*/:
                Li li = (Li) lg;
                synchronized (((C1347ko) this.f16815s)) {
                    ((C1347ko) this.f16815s).f14848A = li;
                    li.a();
                }
                return;
            default:
                C1603qg qgVar = (C1603qg) lg;
                synchronized (((Pp) this.f16815s)) {
                    try {
                        C1603qg qgVar2 = ((Pp) this.f16815s).f11418B;
                        if (qgVar2 != null) {
                            qgVar2.b();
                        }
                        Pp pp = (Pp) this.f16815s;
                        pp.f11418B = qgVar;
                        C0767Ke ke = qgVar.j;
                        if (ke != null) {
                            ke.z0(pp);
                        }
                        Pp pp2 = (Pp) this.f16815s;
                        pp2.f11424w.b(new C1646rg(qgVar, pp2, pp2.f11424w, pp2.f11426y));
                        qgVar.a();
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return;
        }
    }

    public C1747tt(Context context) {
        this.f16814r = 0;
        if (Xr.f12762t == null) {
            Xr.f12762t = new Xr(context, 2);
        }
        this.f16815s = Xr.f12762t;
        C1528ot.c(context);
    }

    public long a() {
        return (long) ((ByteBuffer) this.f16815s).capacity();
    }

    /* renamed from: a  reason: collision with other method in class */
    public void m36a() {
        switch (this.f16814r) {
            case 7:
                F.m("Rejecting reference for JS Engine.");
                boolean booleanValue = ((Boolean) r.f3035d.f3038c.a(H7.w7)).booleanValue();
                C1553pa paVar = (C1553pa) this.f16815s;
                if (booleanValue) {
                    paVar.j("SdkJavascriptFactory.createNewReference.FailureCallback", new IllegalStateException("Unable to create JS engine reference."));
                    return;
                } else {
                    paVar.i();
                    return;
                }
            case Build.API_LEVELS.API_28 /*28*/:
                synchronized (((C1347ko) this.f16815s)) {
                    ((C1347ko) this.f16815s).f14848A = null;
                }
                return;
            default:
                synchronized (((Pp) this.f16815s)) {
                    ((Pp) this.f16815s).f11418B = null;
                }
                return;
        }
    }

    public C1747tt(ByteBuffer byteBuffer) {
        this.f16814r = 3;
        this.f16815s = byteBuffer.slice();
    }

    private final void H(Throwable th) {
    }
}
