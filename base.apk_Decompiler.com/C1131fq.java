package com.google.android.gms.internal.ads;

import L1.m;
import M1.C0153n;
import M1.b1;
import M1.r;
import Q1.j;
import android.content.Context;
import android.os.Bundle;
import android.util.Pair;
import java.util.HashSet;
import java.util.concurrent.Executor;

/* renamed from: com.google.android.gms.internal.ads.fq  reason: case insensitive filesystem */
public final class C1131fq {

    /* renamed from: a  reason: collision with root package name */
    public final Context f14199a;

    /* renamed from: b  reason: collision with root package name */
    public final Executor f14200b;

    /* renamed from: c  reason: collision with root package name */
    public final C1558pf f14201c;

    /* renamed from: d  reason: collision with root package name */
    public final C1217ho f14202d;

    /* renamed from: e  reason: collision with root package name */
    public final C1175gq f14203e;

    /* renamed from: f  reason: collision with root package name */
    public P7 f14204f;

    /* renamed from: g  reason: collision with root package name */
    public final C1789ur f14205g;

    /* renamed from: h  reason: collision with root package name */
    public final Bq f14206h;

    /* renamed from: i  reason: collision with root package name */
    public C1306jr f14207i;

    public C1131fq(Context context, Executor executor, C1558pf pfVar, C1217ho hoVar, C1175gq gqVar, Bq bq) {
        this.f14199a = context;
        this.f14200b = executor;
        this.f14201c = pfVar;
        this.f14202d = hoVar;
        this.f14206h = bq;
        this.f14203e = gqVar;
        this.f14205g = pfVar.c();
    }

    public final boolean a() {
        C1306jr jrVar = this.f14207i;
        if (jrVar == null || jrVar.f14729t.isDone()) {
            return false;
        }
        return true;
    }

    public final boolean b(b1 b1Var, String str, I7 i7, C1435mo moVar) {
        C1953yf yfVar;
        C1745tr trVar;
        b1 b1Var2 = b1Var;
        String str2 = str;
        Executor executor = this.f14200b;
        if (str2 == null) {
            j.f("Ad unit ID should not be null for interstitial ad.");
            executor.execute(new Tl(10, (Object) this));
            return false;
        } else if (a()) {
            return false;
        } else {
            D7 d7 = H7.G8;
            r rVar = r.f3035d;
            boolean booleanValue = ((Boolean) rVar.f3038c.a(d7)).booleanValue();
            C1558pf pfVar = this.f14201c;
            if (booleanValue && b1Var2.f2951w) {
                ((Cl) pfVar.f15910v.e()).e(true);
            }
            Pair pair = new Pair("api-call", Long.valueOf(b1Var2.f2945Q));
            m.f2706B.j.getClass();
            Bundle f6 = C7.f(pair, new Pair("dynamite-enter", Long.valueOf(System.currentTimeMillis())));
            Bq bq = this.f14206h;
            bq.f9016c = str2;
            bq.f9015b = ((C0999cq) i7).f13733c;
            bq.f9014a = b1Var2;
            bq.f9032t = f6;
            Dq a6 = bq.a();
            int h02 = C7.h0(a6);
            Context context = this.f14199a;
            C1570pr y2 = J7.y(context, h02, 4, b1Var2);
            boolean booleanValue2 = ((Boolean) rVar.f3038c.a(H7.U7)).booleanValue();
            C1217ho hoVar = this.f14202d;
            if (booleanValue2) {
                C1558pf pfVar2 = pfVar.f15873b;
                C1516oh ohVar = new C1516oh();
                ohVar.f15689a = context;
                ohVar.f15690b = a6;
                C1516oh ohVar2 = new C1516oh(ohVar);
                C1429mi miVar = new C1429mi();
                miVar.b(hoVar, executor);
                miVar.c(hoVar, executor);
                C1473ni niVar = new C1473ni(miVar);
                Sn sn = new Sn(0, this.f14204f);
                yfVar = new C1953yf(pfVar2, new Fi(7, (byte) 0), niVar, ohVar2, new C1528ot(22, false), sn, (C0955bq) null, (Sp) null);
            } else {
                C1429mi miVar2 = new C1429mi();
                HashSet hashSet = miVar2.f15248h;
                HashSet hashSet2 = miVar2.f15245e;
                C1175gq gqVar = this.f14203e;
                if (gqVar != null) {
                    hashSet2.add(new C2000zi(gqVar, executor));
                    hashSet.add(new C2000zi(gqVar, executor));
                    miVar2.a(gqVar, executor);
                }
                C1558pf pfVar3 = pfVar.f15873b;
                C1516oh ohVar3 = new C1516oh();
                ohVar3.f15689a = context;
                ohVar3.f15690b = a6;
                C1516oh ohVar4 = new C1516oh(ohVar3);
                miVar2.b(hoVar, executor);
                hashSet2.add(new C2000zi(hoVar, executor));
                hashSet.add(new C2000zi(hoVar, executor));
                miVar2.a(hoVar, executor);
                miVar2.f15243c.add(new C2000zi(hoVar, executor));
                miVar2.d(hoVar, executor);
                miVar2.c(hoVar, executor);
                miVar2.f15252m.add(new C2000zi(hoVar, executor));
                miVar2.f15251l.add(new C2000zi(hoVar, executor));
                C1473ni niVar2 = new C1473ni(miVar2);
                Sn sn2 = new Sn(0, this.f14204f);
                Fi fi = new Fi(7, (byte) 0);
                yfVar = new C1953yf(pfVar3, fi, niVar2, ohVar4, new C1528ot(22, false), sn2, (C0955bq) null, (Sp) null);
            }
            if (((Boolean) C1062e8.f13994c.p()).booleanValue()) {
                trVar = (C1745tr) yfVar.f17803S.e();
                trVar.i(4);
                trVar.b(b1Var2.f2936G);
                trVar.f(b1Var2.f2934D);
            } else {
                trVar = null;
            }
            C0846Vg vg = (C0846Vg) yfVar.f17815c0.e();
            C1306jr a7 = vg.a(vg.b());
            this.f14207i = a7;
            C1570pr prVar = y2;
            a7.a(new C1575pw(0, a7, new C0153n(this, moVar, trVar, prVar, yfVar, 15, false)), executor);
            return true;
        }
    }
}
