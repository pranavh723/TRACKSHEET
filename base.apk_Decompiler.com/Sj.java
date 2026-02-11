package com.google.android.gms.internal.ads;

import L1.a;
import M1.e1;
import N2.c;

public final /* synthetic */ class Sj implements C1093ew {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f11864a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ e1 f11865b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ C1700sq f11866c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ C1788uq f11867d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ String f11868e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ String f11869f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ Object f11870g;

    public /* synthetic */ Sj(Object obj, e1 e1Var, C1700sq sqVar, C1788uq uqVar, String str, String str2, int i6) {
        this.f11864a = i6;
        this.f11870g = obj;
        this.f11865b = e1Var;
        this.f11866c = sqVar;
        this.f11867d = uqVar;
        this.f11868e = str;
        this.f11869f = str2;
    }

    public final c k(Object obj) {
        switch (this.f11864a) {
            case 0:
                Tj tj = (Tj) this.f11870g;
                e1 e1Var = this.f11865b;
                C1700sq sqVar = this.f11866c;
                C1788uq uqVar = this.f11867d;
                String str = this.f11868e;
                String str2 = this.f11869f;
                C0767Ke a6 = tj.j.a(e1Var, sqVar, uqVar);
                C1761u6 u6Var = new C1761u6((Object) a6);
                C1607qk qkVar = tj.f12000l.f16550a;
                C0865Ye I = a6.I();
                a aVar = new a(tj.f11990a, (C0849Wc) null);
                C2004zm zmVar = tj.f12003o;
                C2004zm zmVar2 = zmVar;
                I.k(qkVar, qkVar, qkVar, qkVar, qkVar, false, (C1940y9) null, aVar, (X4) null, (C0849Wc) null, zmVar2, tj.f12002n, tj.f12001m, (C1896x9) null, qkVar, (C1457n9) null, (C1457n9) null, (C1896x9) null, (C0852Wf) null);
                a6.l0("/getNativeAdViewSignals", C1808v9.f17181s);
                a6.l0("/getNativeClickMeta", C1808v9.f17182t);
                C0865Ye I2 = a6.I();
                synchronized (I2.f12915u) {
                    I2.f12898J = true;
                }
                a6.I().f12918x = new C0788Ne(u6Var, 1);
                a6.U0(str, str2);
                return u6Var;
            default:
                C0949bk bkVar = (C0949bk) this.f11870g;
                C0767Ke a7 = bkVar.f13539c.a(this.f11865b, this.f11866c, this.f11867d);
                C1761u6 u6Var2 = new C1761u6((Object) a7);
                if (bkVar.f13537a.f9372b != null) {
                    bkVar.a(a7);
                    a7.S0(new C0920b(5, 0, 0));
                } else {
                    C1607qk qkVar2 = bkVar.f13540d.f16550a;
                    C0865Ye I6 = a7.I();
                    a aVar2 = new a(bkVar.f13541e, (C0849Wc) null);
                    C2004zm zmVar3 = bkVar.f13544h;
                    C2004zm zmVar4 = zmVar3;
                    I6.k(qkVar2, qkVar2, qkVar2, qkVar2, qkVar2, false, (C1940y9) null, aVar2, (X4) null, (C0849Wc) null, zmVar4, bkVar.f13543g, bkVar.f13542f, (C1896x9) null, qkVar2, (C1457n9) null, (C1457n9) null, (C1896x9) null, (C0852Wf) null);
                    C0949bk.b(a7);
                }
                a7.I().f12918x = new Wj(bkVar, a7, u6Var2, 1);
                a7.U0(this.f11868e, this.f11869f);
                return u6Var2;
        }
    }
}
