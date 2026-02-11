package com.google.android.gms.internal.ads;

import L1.m;
import M1.r;
import N2.c;
import P1.F;
import Q1.a;
import android.content.Context;
import android.content.Intent;
import java.util.ArrayList;
import m2.C2399a;

/* renamed from: com.google.android.gms.internal.ads.uo  reason: case insensitive filesystem */
public final class C1786uo implements C1655rp {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f17071a;

    /* renamed from: b  reason: collision with root package name */
    public final Object f17072b;

    /* renamed from: c  reason: collision with root package name */
    public final Object f17073c;

    public /* synthetic */ C1786uo(int i6, Object obj, Object obj2) {
        this.f17071a = i6;
        this.f17072b = obj;
        this.f17073c = obj2;
    }

    public final int a() {
        switch (this.f17071a) {
            case 0:
                return 4;
            case 1:
                return 10;
            case 2:
                return 54;
            case 3:
                return 21;
            case 4:
                return 60;
            case 5:
                return 23;
            case 6:
                return 41;
            default:
                return 48;
        }
    }

    public final c e() {
        switch (this.f17071a) {
            case 0:
                ((C2399a) this.f17072b).getClass();
                return C7.t0(new C1830vo((Dq) this.f17073c, System.currentTimeMillis()));
            case 1:
                if (((Boolean) r.f3035d.f3038c.a(H7.f9944S2)).booleanValue()) {
                    return C7.t0(new Ao(1, (ArrayList) null));
                }
                return C7.C0(((C1907xd) this.f17073c).e(), new C1537p1(10), (C1838vw) this.f17072b);
            case 2:
                return ((C0710Cd) this.f17072b).b(new V4(12, this));
            case 3:
                return ((C0710Cd) this.f17072b).b(new V4(18, this));
            case 4:
                F.m("HsdpMigrationSignal.produce");
                if (!((Boolean) r.f3035d.f3038c.a(H7.wc)).booleanValue()) {
                    return C7.t0(new Zo((Boolean) null, 1));
                }
                boolean z3 = false;
                try {
                    if (((Intent) this.f17073c).resolveActivity(((Context) this.f17072b).getPackageManager()) != null) {
                        F.m("HSDP intent is supported");
                        z3 = true;
                    }
                } catch (Exception e4) {
                    m.f2706B.f2714g.h("HsdpMigrationSignal.isHsdpMigrationSupported", e4);
                }
                return C7.t0(new Zo(Boolean.valueOf(z3), 1));
            case 5:
                return ((C0710Cd) this.f17072b).b(new V4(20, this));
            case 6:
                C1662rw t02 = C7.t0((String) this.f17073c);
                C1537p1 p1Var = new C1537p1(12);
                C1838vw vwVar = (C1838vw) this.f17072b;
                return C7.j0(C7.C0(t02, p1Var, vwVar), Throwable.class, new M9(13, (Object) this), vwVar);
            default:
                return ((C0710Cd) this.f17072b).b(new Ep(1, this));
        }
    }

    public C1786uo(a aVar, C0710Cd cd) {
        this.f17071a = 2;
        this.f17073c = aVar;
        this.f17072b = cd;
    }
}
