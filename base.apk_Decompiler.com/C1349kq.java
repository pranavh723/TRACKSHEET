package com.google.android.gms.internal.ads;

import L1.m;
import M1.C0153n;
import M1.b1;
import M1.e1;
import M1.r;
import N2.c;
import Q1.j;
import android.content.Context;
import android.os.Bundle;
import android.util.Pair;
import java.util.concurrent.Executor;

/* renamed from: com.google.android.gms.internal.ads.kq  reason: case insensitive filesystem */
public final class C1349kq {

    /* renamed from: a  reason: collision with root package name */
    public final Context f14865a;

    /* renamed from: b  reason: collision with root package name */
    public final Executor f14866b;

    /* renamed from: c  reason: collision with root package name */
    public final C1558pf f14867c;

    /* renamed from: d  reason: collision with root package name */
    public final C1175gq f14868d;

    /* renamed from: e  reason: collision with root package name */
    public final Zp f14869e;

    /* renamed from: f  reason: collision with root package name */
    public final C2008zq f14870f;

    /* renamed from: g  reason: collision with root package name */
    public final C1789ur f14871g;

    /* renamed from: h  reason: collision with root package name */
    public final Bq f14872h;

    /* renamed from: i  reason: collision with root package name */
    public c f14873i;

    public C1349kq(Context context, Executor executor, C1558pf pfVar, Zp zp, C1175gq gqVar, Bq bq, C2008zq zqVar) {
        this.f14865a = context;
        this.f14866b = executor;
        this.f14867c = pfVar;
        this.f14869e = zp;
        this.f14868d = gqVar;
        this.f14872h = bq;
        this.f14870f = zqVar;
        this.f14871g = pfVar.c();
    }

    /* JADX WARNING: type inference failed for: r5v1, types: [com.google.android.gms.internal.ads.jq, java.lang.Object] */
    public final boolean a(b1 b1Var, String str, I7 i7, C1435mo moVar) {
        C1745tr trVar;
        b1 b1Var2 = b1Var;
        String str2 = str;
        C1219hq hqVar = (C1219hq) i7;
        Executor executor = this.f14866b;
        if (str2 == null) {
            j.f("Ad unit ID should not be null for rewarded video ad.");
            executor.execute(new Tl(11, (Object) this));
            return false;
        }
        c cVar = this.f14873i;
        if (cVar != null && !cVar.isDone()) {
            return false;
        }
        boolean booleanValue = ((Boolean) C1062e8.f13994c.p()).booleanValue();
        Zp zp = this.f14869e;
        if (!booleanValue || zp.h() == null) {
            trVar = null;
        } else {
            trVar = (C1745tr) ((C0698Af) zp.h()).f8836g.e();
            trVar.i(5);
            trVar.b(b1Var2.f2936G);
            trVar.f(b1Var2.f2934D);
        }
        boolean z3 = b1Var2.f2951w;
        Context context = this.f14865a;
        C7.o(context, z3);
        if (((Boolean) r.f3035d.f3038c.a(H7.G8)).booleanValue() && b1Var2.f2951w) {
            ((Cl) this.f14867c.f15910v.e()).e(true);
        }
        Pair pair = new Pair("api-call", Long.valueOf(b1Var2.f2945Q));
        m.f2706B.j.getClass();
        Bundle f6 = C7.f(pair, new Pair("dynamite-enter", Long.valueOf(System.currentTimeMillis())));
        Bq bq = this.f14872h;
        bq.f9016c = str2;
        bq.f9015b = new e1("reward_mb", 0, 0, true, 0, 0, (e1[]) null, false, false, false, false, false, false, false, false);
        bq.f9014a = b1Var2;
        bq.f9032t = f6;
        Dq a6 = bq.a();
        C1570pr y2 = J7.y(context, C7.h0(a6), 5, b1Var2);
        ? obj = new Object();
        obj.f14726a = a6;
        c d6 = zp.d(new C0841Vb(obj, (Object) null, 28, false), new C1262iq(0, this));
        this.f14873i = d6;
        d6.a(new C1575pw(0, d6, new C0153n(this, moVar, trVar, y2, obj, 16, false)), executor);
        return true;
    }

    public final C1645rf b(Xp xp) {
        C1645rf rfVar = new C1645rf(this.f14867c.f15873b, 1);
        C1516oh ohVar = new C1516oh();
        ohVar.f15689a = this.f14865a;
        ohVar.f15690b = ((C1305jq) xp).f14726a;
        ohVar.f15692d = this.f14870f;
        rfVar.f16257f = new C1516oh(ohVar);
        rfVar.f16256e = new C1473ni(new C1429mi());
        return rfVar;
    }
}
