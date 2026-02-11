package com.google.android.gms.internal.ads;

import B2.H0;
import Q1.j;
import com.google.android.gms.internal.measurement.L1;
import java.util.concurrent.Executor;
import p2.C2573a;

/* renamed from: com.google.android.gms.internal.ads.ln  reason: case insensitive filesystem */
public final class C1390ln extends C1950yc implements Jh {

    /* renamed from: r  reason: collision with root package name */
    public Mn f15108r;

    /* renamed from: s  reason: collision with root package name */
    public L1 f15109s;

    /* renamed from: t  reason: collision with root package name */
    public C0986cd f15110t;

    public final synchronized void B2() {
        Mn mn = this.f15108r;
        if (mn != null) {
            mn.f10853t.r();
        }
    }

    public final synchronized void F0(C2573a aVar) {
        Mn mn = this.f15108r;
        if (mn != null) {
            mn.f10853t.l1(new Gh(2));
        }
    }

    public final synchronized void G2(C2573a aVar, int i6) {
        L1 l12 = this.f15109s;
        if (l12 != null) {
            l12.o(i6);
        }
    }

    public final synchronized void J1() {
        C0986cd cdVar = this.f15110t;
        if (cdVar != null) {
            j.i("Fail to initialize adapter ".concat(String.valueOf(((Rm) cdVar.f13673u).f11660a)));
        }
    }

    public final synchronized void U2(L1 l12) {
        this.f15109s = l12;
    }

    public final synchronized void U3(C2573a aVar) {
        L1 l12 = this.f15109s;
        if (l12 != null) {
            synchronized (l12) {
                ((C0731Fd) l12.f18174t).b((Object) null);
            }
        }
    }

    public final synchronized void X0(C2573a aVar, C0695Ac ac) {
        Mn mn = this.f15108r;
        if (mn != null) {
            mn.f10854u.L0(ac);
        }
    }

    public final synchronized void b1(C2573a aVar) {
        Mn mn = this.f15108r;
        if (mn != null) {
            mn.b1(aVar);
        }
    }

    public final synchronized void c0(C2573a aVar) {
        Mn mn = this.f15108r;
        if (mn != null) {
            mn.f10851r.p3();
        }
    }

    public final synchronized void e0(C2573a aVar) {
        Mn mn = this.f15108r;
        if (mn != null) {
            mn.f10854u.L0((C0695Ac) null);
        }
    }

    /* JADX INFO: finally extract failed */
    public final synchronized void h1(C2573a aVar) {
        try {
            C0986cd cdVar = this.f15110t;
            if (cdVar != null) {
                Executor executor = ((Gn) cdVar.f13674v).f9786c;
                C1700sq sqVar = (C1700sq) cdVar.f13672t;
                executor.execute(new H0(cdVar, (C1964yq) cdVar.f13671s, sqVar, (Rm) cdVar.f13673u, 23));
            }
        } catch (Throwable th) {
            while (true) {
                throw th;
            }
        }
    }

    public final synchronized void y1(C2573a aVar) {
        Mn mn = this.f15108r;
        if (mn != null) {
            mn.f10854u.p();
        }
    }

    public final synchronized void zze(C2573a aVar) {
        Mn mn = this.f15108r;
        if (mn != null) {
            mn.f10852s.onAdClicked();
        }
    }
}
