package com.google.android.gms.internal.ads;

import L1.m;
import M1.r;
import P1.H;
import android.content.Context;
import java.util.concurrent.Executor;

/* renamed from: com.google.android.gms.internal.ads.en  reason: case insensitive filesystem */
public final class C1084en implements C1461nD {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f14036a;

    /* renamed from: b  reason: collision with root package name */
    public final C1417mD f14037b;

    /* renamed from: c  reason: collision with root package name */
    public final C1505oD f14038c;

    /* renamed from: d  reason: collision with root package name */
    public final C1417mD f14039d;

    public /* synthetic */ C1084en(C1417mD mDVar, C1417mD mDVar2, C1505oD oDVar, int i6) {
        this.f14036a = i6;
        this.f14037b = mDVar;
        this.f14039d = mDVar2;
        this.f14038c = oDVar;
    }

    public Zp a() {
        C1819vd vdVar;
        C1819vd vdVar2;
        switch (this.f14036a) {
            case 4:
                Context context = (Context) this.f14038c.f15523a;
                Oq oq = (Oq) this.f14037b.e();
                C0911ar arVar = (C0911ar) this.f14039d.e();
                D7 d7 = H7.Z5;
                r rVar = r.f3035d;
                if (((Boolean) rVar.f3038c.a(d7)).booleanValue()) {
                    vdVar = m.f2706B.f2714g.d().n();
                } else {
                    H d6 = m.f2706B.f2714g.d();
                    synchronized (d6.f4491a) {
                        vdVar = d6.f4503n;
                    }
                }
                boolean z3 = false;
                if (vdVar != null && vdVar.j) {
                    z3 = true;
                }
                if (((Integer) rVar.f3038c.a(H7.p6)).intValue() > 0) {
                    if (!((Boolean) rVar.f3038c.a(H7.Y5)).booleanValue() || z3) {
                        Zq a6 = arVar.a(Sq.f11902t, context, oq, new Sn(27, new X4(29)));
                        Xi xi = new Xi(new C1528ot(25, false));
                        C0710Cd cd = C0724Ed.f9481a;
                        Kq kq = a6.f13103a;
                        return new C1498o6(xi, new Kq(kq, (C1838vw) cd), a6.f13104b, ((Tq) kq.f10599t).f12031x, cd);
                    }
                }
                return new C1528ot(25, false);
            default:
                Context context2 = (Context) this.f14038c.f15523a;
                Oq oq2 = (Oq) this.f14037b.e();
                C0911ar arVar2 = (C0911ar) this.f14039d.e();
                D7 d72 = H7.Z5;
                r rVar2 = r.f3035d;
                if (((Boolean) rVar2.f3038c.a(d72)).booleanValue()) {
                    vdVar2 = m.f2706B.f2714g.d().n();
                } else {
                    H d8 = m.f2706B.f2714g.d();
                    synchronized (d8.f4491a) {
                        vdVar2 = d8.f4503n;
                    }
                }
                boolean z6 = false;
                if (vdVar2 != null && vdVar2.j) {
                    z6 = true;
                }
                if (((Integer) rVar2.f3038c.a(H7.b6)).intValue() > 0) {
                    if (!((Boolean) rVar2.f3038c.a(H7.Y5)).booleanValue() || z6) {
                        Zq a7 = arVar2.a(Sq.f11900r, context2, oq2, new Sn(27, new X4(29)));
                        Xi xi2 = new Xi(new C1528ot(25, false));
                        C0710Cd cd2 = C0724Ed.f9481a;
                        Kq kq2 = a7.f13103a;
                        return new C1498o6(xi2, new Kq(kq2, (C1838vw) cd2), a7.f13104b, ((Tq) kq2.f10599t).f12031x, cd2);
                    }
                }
                return new C1528ot(25, false);
        }
    }

    public final Object e() {
        switch (this.f14036a) {
            case 0:
                return new C0907an((Context) this.f14037b.e(), (C1777uf) this.f14038c.f15523a, (Executor) this.f14039d.e(), 1);
            case 1:
                return new C0907an((Context) this.f14037b.e(), (C1514of) this.f14038c.f15523a, (Executor) this.f14039d.e(), 2);
            case 2:
                return new Gn((Context) this.f14037b.e(), (Executor) this.f14039d.e(), (C0698Af) this.f14038c.f15523a, 0);
            case 3:
                return new Gn((Context) this.f14037b.e(), (Executor) this.f14039d.e(), (C0698Af) this.f14038c.f15523a, 1);
            case 4:
                return a();
            default:
                return a();
        }
    }

    public /* synthetic */ C1084en(C1417mD mDVar, C1505oD oDVar, C1417mD mDVar2, int i6) {
        this.f14036a = i6;
        this.f14037b = mDVar;
        this.f14038c = oDVar;
        this.f14039d = mDVar2;
    }

    public /* synthetic */ C1084en(C1505oD oDVar, C1417mD mDVar, C1417mD mDVar2, int i6) {
        this.f14036a = i6;
        this.f14038c = oDVar;
        this.f14037b = mDVar;
        this.f14039d = mDVar2;
    }
}
