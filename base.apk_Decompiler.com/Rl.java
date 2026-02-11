package com.google.android.gms.internal.ads;

import L1.m;
import M1.r;
import N2.c;
import android.content.Context;
import com.google.android.gms.internal.measurement.E1;

public final class Rl implements C1461nD {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f11655a = 0;

    /* renamed from: b  reason: collision with root package name */
    public final C1417mD f11656b;

    /* renamed from: c  reason: collision with root package name */
    public final C1604qh f11657c;

    /* renamed from: d  reason: collision with root package name */
    public final C1338kf f11658d;

    /* renamed from: e  reason: collision with root package name */
    public final C1417mD f11659e;

    public Rl(C1417mD mDVar, C1338kf kfVar, C1604qh qhVar, C1417mD mDVar2) {
        this.f11656b = mDVar;
        this.f11658d = kfVar;
        this.f11657c = qhVar;
        this.f11659e = mDVar2;
    }

    public C1698so a() {
        return new C1698so((Object) (Ro) this.f11656b.e(), (Object) this.f11657c.a(), (Object) this.f11658d.b(), (Object) (C1907xd) this.f11659e.e(), 1);
    }

    public final Object e() {
        c cVar;
        switch (this.f11655a) {
            case 0:
                T4 t4 = (T4) this.f11656b.e();
                Context b6 = this.f11658d.b();
                Dq a6 = this.f11657c.a();
                long longValue = ((Long) this.f11659e.e()).longValue();
                C0710Cd cd = C0724Ed.f9481a;
                I7.A(cd);
                D7 d7 = H7.f9883J2;
                r rVar = r.f3035d;
                int intValue = ((Integer) rVar.f3038c.a(d7)).intValue();
                if (intValue == -1 || Integer.toString(intValue).equals(E1.S(E1.U(a6.f9374d)))) {
                    m.f2706B.j.getClass();
                    if (System.currentTimeMillis() - longValue < ((long) ((Integer) rVar.f3038c.a(H7.f9896L2)).intValue())) {
                        cVar = cd.b(new Ql(t4, b6, 0));
                        I7.A(cVar);
                        return cVar;
                    }
                }
                cVar = cd.b(new Ql(t4, b6, 1));
                I7.A(cVar);
                return cVar;
            default:
                return a();
        }
    }

    public Rl(C1417mD mDVar, C1604qh qhVar, C1338kf kfVar, C1417mD mDVar2) {
        this.f11656b = mDVar;
        this.f11657c = qhVar;
        this.f11658d = kfVar;
        this.f11659e = mDVar2;
    }
}
