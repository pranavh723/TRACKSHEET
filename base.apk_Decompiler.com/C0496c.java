package a1;

import B2.C0041j0;
import M1.C0153n;
import N2.b;
import Q3.C0364b;
import V4.i;
import Y0.A;
import Y0.C;
import Y0.C0459b;
import Y0.C0462e;
import Y0.M;
import Z0.C0480b;
import Z0.C0482d;
import Z0.C0484f;
import Z0.C0487i;
import Z0.C0488j;
import android.content.Context;
import android.os.Handler;
import android.text.TextUtils;
import c1.C0643a;
import c1.C0644b;
import c1.C0645c;
import c1.h;
import c1.m;
import c1.o;
import com.google.android.gms.internal.ads.C0986cd;
import g1.k;
import g1.r;
import h1.j;
import i1.C2336a;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.TimeUnit;
import w4.C2801C;
import x5.C2927q;
import x5.W;

/* renamed from: a1.c  reason: case insensitive filesystem */
public final class C0496c implements C0484f, h, C0480b {

    /* renamed from: F  reason: collision with root package name */
    public static final String f7234F = A.g("GreedyScheduler");

    /* renamed from: A  reason: collision with root package name */
    public final HashMap f7235A = new HashMap();

    /* renamed from: B  reason: collision with root package name */
    public Boolean f7236B;

    /* renamed from: C  reason: collision with root package name */
    public final m f7237C;

    /* renamed from: D  reason: collision with root package name */
    public final C2336a f7238D;
    public final C0041j0 E;

    /* renamed from: r  reason: collision with root package name */
    public final Context f7239r;

    /* renamed from: s  reason: collision with root package name */
    public final HashMap f7240s = new HashMap();

    /* renamed from: t  reason: collision with root package name */
    public final C0494a f7241t;

    /* renamed from: u  reason: collision with root package name */
    public boolean f7242u;

    /* renamed from: v  reason: collision with root package name */
    public final Object f7243v = new Object();

    /* renamed from: w  reason: collision with root package name */
    public final i f7244w = new i(new C0488j(0));

    /* renamed from: x  reason: collision with root package name */
    public final C0482d f7245x;

    /* renamed from: y  reason: collision with root package name */
    public final i f7246y;

    /* renamed from: z  reason: collision with root package name */
    public final C0459b f7247z;

    /* JADX WARNING: type inference failed for: r5v2, types: [java.lang.Object, B2.j0] */
    public C0496c(Context context, C0459b bVar, C0153n nVar, C0482d dVar, i iVar, C2336a aVar) {
        this.f7239r = context;
        C c2 = bVar.f6806d;
        Q3.A a6 = bVar.f6809g;
        this.f7241t = new C0494a(this, a6, c2);
        n5.h.e("runnableScheduler", a6);
        long millis = TimeUnit.MINUTES.toMillis(90);
        ? obj = new Object();
        obj.f1171s = a6;
        obj.f1172t = iVar;
        obj.f1170r = millis;
        obj.f1173u = new Object();
        obj.f1174v = new LinkedHashMap();
        this.E = obj;
        this.f7238D = aVar;
        this.f7237C = new m(nVar);
        this.f7247z = bVar;
        this.f7245x = dVar;
        this.f7246y = iVar;
    }

    public final void a(String str) {
        List<C0487i> b6;
        Runnable runnable;
        if (this.f7236B == null) {
            this.f7236B = Boolean.valueOf(j.a(this.f7239r, this.f7247z));
        }
        boolean booleanValue = this.f7236B.booleanValue();
        String str2 = f7234F;
        if (!booleanValue) {
            A.e().f(str2, "Ignoring schedule request in non-main process");
            return;
        }
        if (!this.f7242u) {
            this.f7245x.a(this);
            this.f7242u = true;
        }
        A e4 = A.e();
        e4.a(str2, "Cancelling work ID " + str);
        C0494a aVar = this.f7241t;
        if (!(aVar == null || (runnable = (Runnable) aVar.f7231d.remove(str)) == null)) {
            ((Handler) aVar.f7229b.f5106s).removeCallbacks(runnable);
        }
        i iVar = this.f7244w;
        iVar.getClass();
        n5.h.e("workSpecId", str);
        synchronized (iVar.f6148t) {
            b6 = ((C0488j) iVar.f6147s).b(str);
        }
        for (C0487i iVar2 : b6) {
            this.E.a(iVar2);
            i iVar3 = this.f7246y;
            iVar3.getClass();
            iVar3.G(iVar2, -512);
        }
    }

    public final void b(r... rVarArr) {
        long max;
        if (this.f7236B == null) {
            this.f7236B = Boolean.valueOf(j.a(this.f7239r, this.f7247z));
        }
        if (!this.f7236B.booleanValue()) {
            A.e().f(f7234F, "Ignoring schedule request in a secondary process");
            return;
        }
        if (!this.f7242u) {
            this.f7245x.a(this);
            this.f7242u = true;
        }
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        for (r rVar : rVarArr) {
            if (!this.f7244w.e(C2801C.u(rVar))) {
                synchronized (this.f7243v) {
                    try {
                        k u6 = C2801C.u(rVar);
                        C0495b bVar = (C0495b) this.f7235A.get(u6);
                        if (bVar == null) {
                            int i6 = rVar.f19578k;
                            this.f7247z.f6806d.getClass();
                            bVar = new C0495b(System.currentTimeMillis(), i6);
                            this.f7235A.put(u6, bVar);
                        }
                        max = (((long) Math.max((rVar.f19578k - bVar.f7232a) - 5, 0)) * 30000) + bVar.f7233b;
                    } catch (Throwable th) {
                        while (true) {
                            throw th;
                        }
                    }
                }
                long max2 = Math.max(rVar.a(), max);
                this.f7247z.f6806d.getClass();
                long currentTimeMillis = System.currentTimeMillis();
                if (rVar.f19570b == M.f6771r) {
                    if (currentTimeMillis < max2) {
                        C0494a aVar = this.f7241t;
                        if (aVar != null) {
                            HashMap hashMap = aVar.f7231d;
                            Runnable runnable = (Runnable) hashMap.remove(rVar.f19569a);
                            Q3.A a6 = aVar.f7229b;
                            if (runnable != null) {
                                ((Handler) a6.f5106s).removeCallbacks(runnable);
                            }
                            b bVar2 = new b(aVar, rVar, 8, false);
                            hashMap.put(rVar.f19569a, bVar2);
                            aVar.f7230c.getClass();
                            ((Handler) a6.f5106s).postDelayed(bVar2, max2 - System.currentTimeMillis());
                        }
                    } else if (!n5.h.a(C0462e.j, rVar.j)) {
                        C0462e eVar = rVar.j;
                        if (eVar.f6822d) {
                            A.e().a(f7234F, "Ignoring " + rVar + ". Requires device idle.");
                        } else if (!eVar.f6827i.isEmpty()) {
                            A.e().a(f7234F, "Ignoring " + rVar + ". Requires ContentUri triggers.");
                        } else {
                            hashSet.add(rVar);
                            hashSet2.add(rVar.f19569a);
                        }
                    } else if (!this.f7244w.e(C2801C.u(rVar))) {
                        A.e().a(f7234F, "Starting work for " + rVar.f19569a);
                        i iVar = this.f7244w;
                        iVar.getClass();
                        C0487i H3 = iVar.H(C2801C.u(rVar));
                        this.E.b(H3);
                        i iVar2 = this.f7246y;
                        iVar2.getClass();
                        C0364b bVar3 = new C0364b(iVar2, H3, (Object) null, 8);
                        C2336a aVar2 = (C2336a) iVar2.f6148t;
                        aVar2.getClass();
                        ((h1.k) ((C0986cd) aVar2).f13671s).execute(bVar3);
                    }
                }
            }
        }
        synchronized (this.f7243v) {
            try {
                if (!hashSet.isEmpty()) {
                    A.e().a(f7234F, "Starting tracking for " + TextUtils.join(",", hashSet2));
                    Iterator it = hashSet.iterator();
                    while (it.hasNext()) {
                        r rVar2 = (r) it.next();
                        k u7 = C2801C.u(rVar2);
                        if (!this.f7240s.containsKey(u7)) {
                            this.f7240s.put(u7, o.a(this.f7237C, rVar2, (C2927q) ((C0986cd) this.f7238D).f13672t, this));
                        }
                    }
                }
            } finally {
            }
        }
    }

    public final void c(k kVar, boolean z3) {
        W w6;
        C0487i F6 = this.f7244w.F(kVar);
        if (F6 != null) {
            this.E.a(F6);
        }
        synchronized (this.f7243v) {
            w6 = (W) this.f7240s.remove(kVar);
        }
        if (w6 != null) {
            A e4 = A.e();
            String str = f7234F;
            e4.a(str, "Stopping tracking for " + kVar);
            w6.f((CancellationException) null);
        }
        if (!z3) {
            synchronized (this.f7243v) {
                this.f7235A.remove(kVar);
            }
        }
    }

    public final boolean d() {
        return false;
    }

    public final void e(r rVar, C0645c cVar) {
        k u6 = C2801C.u(rVar);
        boolean z3 = cVar instanceof C0643a;
        i iVar = this.f7246y;
        C0041j0 j0Var = this.E;
        String str = f7234F;
        i iVar2 = this.f7244w;
        if (!z3) {
            A e4 = A.e();
            e4.a(str, "Constraints not met: Cancelling work ID " + u6);
            C0487i F6 = iVar2.F(u6);
            if (F6 != null) {
                j0Var.a(F6);
                int i6 = ((C0644b) cVar).f8487a;
                iVar.getClass();
                iVar.G(F6, i6);
            }
        } else if (!iVar2.e(u6)) {
            A e6 = A.e();
            e6.a(str, "Constraints met: Scheduling work ID " + u6);
            C0487i H3 = iVar2.H(u6);
            j0Var.b(H3);
            iVar.getClass();
            C0364b bVar = new C0364b(iVar, H3, (Object) null, 8);
            C2336a aVar = (C2336a) iVar.f6148t;
            aVar.getClass();
            ((h1.k) ((C0986cd) aVar).f13671s).execute(bVar);
        }
    }
}
