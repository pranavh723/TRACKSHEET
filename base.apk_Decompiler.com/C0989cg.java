package com.google.android.gms.internal.ads;

import L1.m;
import M1.C0127a;
import M1.C0171w0;
import M1.r;
import P1.K;
import Q1.j;
import android.app.Activity;
import android.content.Context;
import android.hardware.display.DisplayManager;
import android.net.Uri;
import android.os.RemoteException;
import android.view.View;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: com.google.android.gms.internal.ads.cg  reason: case insensitive filesystem */
public final class C0989cg implements C1779uh, Lh, Dh, C0127a, Bh, C1956yi {

    /* renamed from: A  reason: collision with root package name */
    public final W7 f13694A;

    /* renamed from: B  reason: collision with root package name */
    public final WeakReference f13695B;

    /* renamed from: C  reason: collision with root package name */
    public final WeakReference f13696C;

    /* renamed from: D  reason: collision with root package name */
    public final Kq f13697D;
    public boolean E;

    /* renamed from: F  reason: collision with root package name */
    public final AtomicBoolean f13698F = new AtomicBoolean();

    /* renamed from: r  reason: collision with root package name */
    public final Context f13699r;

    /* renamed from: s  reason: collision with root package name */
    public final C1838vw f13700s;

    /* renamed from: t  reason: collision with root package name */
    public final Executor f13701t;

    /* renamed from: u  reason: collision with root package name */
    public final ScheduledExecutorService f13702u;

    /* renamed from: v  reason: collision with root package name */
    public final C1964yq f13703v;

    /* renamed from: w  reason: collision with root package name */
    public final C1700sq f13704w;

    /* renamed from: x  reason: collision with root package name */
    public final Or f13705x;

    /* renamed from: y  reason: collision with root package name */
    public final Gq f13706y;

    /* renamed from: z  reason: collision with root package name */
    public final T4 f13707z;

    public C0989cg(Context context, C1838vw vwVar, Executor executor, ScheduledExecutorService scheduledExecutorService, C1964yq yqVar, C1700sq sqVar, Or or, Gq gq, View view, C0767Ke ke, T4 t4, W7 w7, Kq kq) {
        this.f13699r = context;
        this.f13700s = vwVar;
        this.f13701t = executor;
        this.f13702u = scheduledExecutorService;
        this.f13703v = yqVar;
        this.f13704w = sqVar;
        this.f13705x = or;
        this.f13706y = gq;
        this.f13707z = t4;
        this.f13695B = new WeakReference(view);
        this.f13696C = new WeakReference(ke);
        this.f13694A = w7;
        this.f13697D = kq;
    }

    public final void B(C1642rc rcVar, String str, String str2) {
        C2008zq zqVar;
        C1700sq sqVar = this.f13704w;
        List<String> list = sqVar.f16609h;
        Or or = this.f13705x;
        or.getClass();
        ArrayList arrayList = new ArrayList();
        or.f11263h.getClass();
        long currentTimeMillis = System.currentTimeMillis();
        try {
            String str3 = rcVar.f16239r;
            String num = Integer.toString(rcVar.f16240s);
            boolean booleanValue = ((Boolean) r.f3035d.f3038c.a(H7.f9833B3)).booleanValue();
            St st = Nt.f11162r;
            if (booleanValue) {
                Aq aq = or.f11262g;
                if (!(aq == null || (zqVar = aq.f8901a) == null)) {
                    st = new Vt(zqVar);
                }
            } else {
                C2008zq zqVar2 = or.f11261f;
                if (zqVar2 != null) {
                    st = new Vt(zqVar2);
                }
            }
            String str4 = (String) st.a(new C1537p1(17)).b();
            String str5 = (String) st.a(new C1537p1(18)).b();
            for (String a6 : list) {
                arrayList.add(J7.I(Or.a(Or.a(Or.a(Or.a(Or.a(Or.a(a6, "@gw_rwd_userid@", Uri.encode(str4)), "@gw_rwd_custom_data@", Uri.encode(str5)), "@gw_tmstmp@", Long.toString(currentTimeMillis)), "@gw_rwd_itm@", Uri.encode(str3)), "@gw_rwd_amt@", num), "@gw_sdkver@", or.f11257b), or.f11260e, sqVar.f16591W, sqVar.f16637w0));
            }
        } catch (RemoteException e4) {
            j.g("Unable to determine award type and amount.", e4);
        }
        this.f13706y.a(arrayList);
    }

    public final void b() {
        C1700sq sqVar = this.f13704w;
        this.f13706y.a(this.f13705x.b(this.f13703v, sqVar, sqVar.f16611i));
    }

    public final void c() {
        C1700sq sqVar = this.f13704w;
        this.f13706y.a(this.f13705x.b(this.f13703v, sqVar, sqVar.f16607g));
    }

    public final List e() {
        Integer num;
        boolean booleanValue = ((Boolean) r.f3035d.f3038c.a(H7.db)).booleanValue();
        C1700sq sqVar = this.f13704w;
        if (booleanValue) {
            K k5 = m.f2706B.f2710c;
            Context context = this.f13699r;
            if (K.c(context)) {
                Object systemService = context.getSystemService("display");
                if (systemService instanceof DisplayManager) {
                    num = Integer.valueOf(((DisplayManager) systemService).getDisplays().length);
                } else {
                    num = null;
                }
                if (num != null) {
                    int min = Math.min(num.intValue(), 20);
                    ArrayList arrayList = new ArrayList();
                    for (String parse : sqVar.f16601d) {
                        arrayList.add(Uri.parse(parse).buildUpon().appendQueryParameter("dspct", Integer.toString(min)).toString());
                    }
                    return arrayList;
                }
            }
        }
        return sqVar.f16601d;
    }

    public final void h(C0171w0 w0Var) {
        if (((Boolean) r.f3035d.f3038c.a(H7.f10142x1)).booleanValue()) {
            int i6 = w0Var.f3040r;
            ArrayList arrayList = new ArrayList();
            C1700sq sqVar = this.f13704w;
            for (String a6 : sqVar.f16620o) {
                arrayList.add(Or.a(a6, "@gw_mpe@", "2." + i6));
            }
            this.f13706y.a(this.f13705x.b(this.f13703v, sqVar, arrayList));
        }
    }

    public final void j() {
        int i6;
        C1700sq sqVar = this.f13704w;
        List list = sqVar.f16601d;
        if (list != null && !list.isEmpty()) {
            D7 d7 = H7.f9826A3;
            r rVar = r.f3035d;
            String str = null;
            if (((Boolean) rVar.f3038c.a(d7)).booleanValue()) {
                WeakReference weakReference = this.f13695B;
                str = this.f13707z.f11951b.e(this.f13699r, (View) weakReference.get(), (Activity) null);
            }
            String str2 = str;
            D7 d72 = H7.f10127v0;
            F7 f7 = rVar.f3038c;
            if ((!((Boolean) f7.a(d72)).booleanValue() || !((C1788uq) this.f13703v.f17901b.f13672t).f17083h) && ((Boolean) C1238i8.f14528h.p()).booleanValue()) {
                if (((Boolean) C1238i8.f14527g.p()).booleanValue() && ((i6 = sqVar.f16597b) == 1 || i6 == 2 || i6 == 5)) {
                    C0767Ke ke = (C0767Ke) this.f13696C.get();
                }
                C1443mw mwVar = (C1443mw) C7.F0(C1443mw.r(C1662rw.f16339s), ((Long) f7.a(H7.f9979Y0)).longValue(), TimeUnit.MILLISECONDS, this.f13702u);
                mwVar.a(new C1575pw(0, mwVar, new Xi(this, str2, 14, false)), this.f13700s);
                return;
            }
            List e4 = e();
            this.f13706y.a(this.f13705x.c(this.f13703v, this.f13704w, false, str2, (String) null, e4));
        }
    }

    public final synchronized void j0() {
        Kq kq;
        long j;
        try {
            if (this.E) {
                ArrayList arrayList = new ArrayList(e());
                arrayList.addAll(this.f13704w.f16605f);
                this.f13706y.a(this.f13705x.c(this.f13703v, this.f13704w, true, (String) null, (String) null, arrayList));
            } else {
                Gq gq = this.f13706y;
                Or or = this.f13705x;
                C1964yq yqVar = this.f13703v;
                C1700sq sqVar = this.f13704w;
                gq.a(or.b(yqVar, sqVar, sqVar.f16617m));
                if (((Boolean) r.f3035d.f3038c.a(H7.f9859F3)).booleanValue() && (kq = this.f13697D) != null) {
                    List<String> list = ((C1700sq) kq.f10599t).f16617m;
                    String b6 = ((Cn) kq.f10600u).b();
                    ArrayList arrayList2 = new ArrayList();
                    for (String a6 : list) {
                        arrayList2.add(Or.a(a6, "@gw_adnetstatus@", b6));
                    }
                    Cn cn = (Cn) this.f13697D.f10600u;
                    synchronized (cn) {
                        j = cn.f9226h;
                    }
                    ArrayList arrayList3 = new ArrayList();
                    Iterator it = arrayList2.iterator();
                    while (it.hasNext()) {
                        arrayList3.add(Or.a((String) it.next(), "@gw_ttr@", Long.toString(j, 10)));
                    }
                    Gq gq2 = this.f13706y;
                    Or or2 = this.f13705x;
                    Kq kq2 = this.f13697D;
                    gq2.a(or2.b((C1964yq) kq2.f10598s, (C1700sq) kq2.f10599t, arrayList3));
                }
                Gq gq3 = this.f13706y;
                Or or3 = this.f13705x;
                C1964yq yqVar2 = this.f13703v;
                C1700sq sqVar2 = this.f13704w;
                gq3.a(or3.b(yqVar2, sqVar2, sqVar2.f16605f));
            }
            this.E = true;
        } catch (Throwable th) {
            while (true) {
                throw th;
            }
        }
    }

    public final void k(int i6, int i7) {
        View view;
        if (i6 <= 0 || !((view = (View) this.f13695B.get()) == null || view.getHeight() == 0 || view.getWidth() == 0)) {
            j();
            return;
        }
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        this.f13702u.schedule(new C0945bg(this, i6, i7, 0), (long) i7, timeUnit);
    }

    public final void onAdClicked() {
        boolean booleanValue = ((Boolean) r.f3035d.f3038c.a(H7.f10127v0)).booleanValue();
        C1964yq yqVar = this.f13703v;
        if ((!booleanValue || !((C1788uq) yqVar.f17901b.f13672t).f17083h) && ((Boolean) C1238i8.f14524d.p()).booleanValue()) {
            W7 w7 = this.f13694A;
            w7.getClass();
            Fv a02 = C7.a0(C1443mw.r((C1443mw) C7.F0(C1443mw.r(C1662rw.f16339s), ((Long) C1238i8.f14523c.p()).longValue(), TimeUnit.MILLISECONDS, w7.f12513c)), Throwable.class, new C1537p1(4), C0724Ed.f9487g);
            a02.a(new C1575pw(0, a02, new C1528ot(11, (Object) this)), this.f13700s);
            return;
        }
        C1700sq sqVar = this.f13704w;
        ArrayList b6 = this.f13705x.b(yqVar, sqVar, sqVar.f16599c);
        int i6 = 1;
        if (true == m.f2706B.f2714g.a(this.f13699r)) {
            i6 = 2;
        }
        this.f13706y.b(i6, b6);
    }

    /* JADX WARNING: type inference failed for: r1v0, types: [java.util.AbstractCollection, java.util.List] */
    public final void t() {
        C1700sq sqVar = this.f13704w;
        this.f13706y.a(this.f13705x.b(this.f13703v, sqVar, sqVar.f16633u0));
    }

    public final void v() {
        if (this.f13698F.compareAndSet(false, true)) {
            D7 d7 = H7.f9884J3;
            r rVar = r.f3035d;
            int intValue = ((Integer) rVar.f3038c.a(d7)).intValue();
            F7 f7 = rVar.f3038c;
            if (intValue > 0) {
                k(intValue, ((Integer) f7.a(H7.f9891K3)).intValue());
            } else if (((Boolean) f7.a(H7.f9877I3)).booleanValue()) {
                this.f13701t.execute(new C0900ag(this, 0));
            } else {
                j();
            }
        }
    }

    public final void a() {
    }

    public final void p() {
    }

    public final void r() {
    }
}
