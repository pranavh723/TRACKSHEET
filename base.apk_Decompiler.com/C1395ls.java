package com.google.android.gms.internal.ads;

import N2.c;
import java.util.Collections;
import java.util.Date;

/* renamed from: com.google.android.gms.internal.ads.ls  reason: case insensitive filesystem */
public final class C1395ls implements C1527os {

    /* renamed from: e  reason: collision with root package name */
    public static final C1395ls f15126e = new C1395ls(new Object());

    /* renamed from: a  reason: collision with root package name */
    public boolean f15127a;

    /* renamed from: b  reason: collision with root package name */
    public boolean f15128b;

    /* renamed from: c  reason: collision with root package name */
    public Object f15129c;

    /* renamed from: d  reason: collision with root package name */
    public final Object f15130d;

    public C1395ls(C1571ps psVar) {
        this.f15130d = psVar;
    }

    public void d(boolean z3) {
        Date date;
        if (!this.f15128b && z3) {
            Date date2 = new Date();
            Date date3 = (Date) this.f15129c;
            if (date3 == null || date2.after(date3)) {
                this.f15129c = date2;
                if (this.f15127a) {
                    for (C1133fs fsVar : Collections.unmodifiableCollection(C1483ns.f15461c.f15463b)) {
                        C1834vs vsVar = fsVar.f14211d;
                        Date date4 = (Date) this.f15129c;
                        if (date4 != null) {
                            date = (Date) date4.clone();
                        } else {
                            date = null;
                        }
                        vsVar.c(date);
                    }
                }
            }
        }
        this.f15128b = z3;
    }

    public C1395ls(Kq kq, Sn sn, Rp rp) {
        this.f15127a = false;
        this.f15128b = false;
        this.f15129c = rp;
        c c2 = ((X4) sn.f11889s).c(rp.f11671b, rp.f11670a, (C1472nh) null);
        Sn sn2 = sn;
        Rp rp2 = rp;
        L1.c cVar = new L1.c((Object) this, (Object) sn2, (Object) kq, (Object) rp2, 5);
        C1838vw vwVar = rp2.f11674e;
        this.f15130d = C7.j0(C7.E0(c2, cVar, vwVar), Exception.class, new M9(this, sn2), vwVar);
    }
}
