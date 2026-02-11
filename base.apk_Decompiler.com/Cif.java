package com.google.android.gms.internal.ads;

import L1.e;
import M1.r;
import P1.H;
import Q1.m;
import android.content.Context;
import io.flutter.Build;
import java.util.Collections;
import java.util.Set;

/* renamed from: com.google.android.gms.internal.ads.if  reason: invalid class name */
public final class Cif implements C1461nD {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f14569a;

    /* renamed from: b  reason: collision with root package name */
    public final C1417mD f14570b;

    public /* synthetic */ Cif(C0986cd cdVar, C1417mD mDVar, int i6) {
        this.f14569a = i6;
        this.f14570b = mDVar;
    }

    public H a() {
        return ((C1907xd) this.f14570b.e()).d();
    }

    public C1995zd b() {
        return ((C1907xd) this.f14570b.e()).f17590c;
    }

    public final Object e() {
        Set set;
        C1417mD mDVar = this.f14570b;
        switch (this.f14569a) {
            case 0:
                return a();
            case 1:
                return new T4((e) mDVar.e());
            case 2:
                C1695sl slVar = (C1695sl) mDVar.e();
                C0710Cd cd = C0724Ed.f9481a;
                I7.A(cd);
                if (((Boolean) r.f3035d.f3038c.a(H7.f9857F1)).booleanValue()) {
                    set = Collections.singleton(new C2000zi(slVar, cd));
                } else {
                    set = Collections.EMPTY_SET;
                }
                I7.A(set);
                return set;
            case 3:
                return new C1566pn((Kk) mDVar.e());
            case 4:
                return new Ln((Kk) mDVar.e());
            case 5:
                C0710Cd cd2 = C0724Ed.f9481a;
                I7.A(cd2);
                return new Mq((C1475nk) mDVar.e(), cd2);
            case 6:
                return b();
            case 7:
                return new m((String) mDVar.e());
            case 8:
                return new C0782Mf((Cl) mDVar.e(), 0);
            case 9:
                return new C0803Pf(0, (Cl) mDVar.e());
            case 10:
                return new C0796Of(1, (C1656rq) mDVar.e());
            case 11:
                Context context = (Context) mDVar.e();
                return new C0796Of();
            case 12:
                return new C0782Mf((Cl) mDVar.e(), 1);
            case 13:
                return new C0700Ba(((C1904xa) mDVar.e()).f17571a);
            case 14:
                Set singleton = Collections.singleton(new C2000zi((C0741Gg) mDVar.e(), C0724Ed.f9487g));
                I7.A(singleton);
                return singleton;
            case 15:
                return new C2000zi((C0734Fg) mDVar.e(), C0724Ed.f9486f);
            case 16:
                return new C2000zi((C0734Fg) mDVar.e(), C0724Ed.f9486f);
            case 17:
                Set singleton2 = Collections.singleton(new C2000zi((C0741Gg) mDVar.e(), C0724Ed.f9487g));
                I7.A(singleton2);
                return singleton2;
            case 18:
                C0710Cd cd3 = C0724Ed.f9481a;
                I7.A(cd3);
                return new C2000zi((C0762Jg) mDVar.e(), cd3);
            case 19:
                return new C0832Tg((Hh) mDVar.e());
            case 20:
                C0710Cd cd4 = C0724Ed.f9481a;
                I7.A(cd4);
                return new C2000zi((Sh) mDVar.e(), cd4);
            case 21:
                C0710Cd cd5 = C0724Ed.f9481a;
                I7.A(cd5);
                return new C2000zi((Sh) mDVar.e(), cd5);
            case Build.API_LEVELS.API_22 /*22*/:
                return new C2000zi((C0853Wg) mDVar.e(), C0724Ed.f9487g);
            case Build.API_LEVELS.API_23 /*23*/:
                return new C2000zi((C0853Wg) mDVar.e(), C0724Ed.f9487g);
            case 24:
                return new C2000zi((C0853Wg) mDVar.e(), C0724Ed.f9487g);
            case Build.API_LEVELS.API_25 /*25*/:
                return new C2000zi((C0853Wg) mDVar.e(), C0724Ed.f9487g);
            case Build.API_LEVELS.API_26 /*26*/:
                return new C2000zi((C0853Wg) mDVar.e(), C0724Ed.f9487g);
            case Build.API_LEVELS.API_27 /*27*/:
                return new C2000zi((C0853Wg) mDVar.e(), C0724Ed.f9487g);
            case Build.API_LEVELS.API_28 /*28*/:
                C2000zi ziVar = new C2000zi((C0901ah) mDVar.e(), C0724Ed.f9487g);
                int i6 = Pu.f11444t;
                return new C1530ov(ziVar);
            default:
                C2000zi ziVar2 = new C2000zi((C0901ah) mDVar.e(), C0724Ed.f9487g);
                int i7 = Pu.f11444t;
                return new C1530ov(ziVar2);
        }
    }

    public /* synthetic */ Cif(C1417mD mDVar, int i6) {
        this.f14569a = i6;
        this.f14570b = mDVar;
    }
}
